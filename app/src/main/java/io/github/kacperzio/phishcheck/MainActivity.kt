package io.github.kacperzio.phishcheck

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private const val ROUND_SIZE = 10
private const val PHISHING_PER_ROUND = 6
private const val PRIVACY_URL = "https://kacperzio.github.io/phishcheck/datenschutz.html"

private val Navy = Color(0xFF1E3A8A)
private val NavyLight = Color(0xFF93B4FF)
private val Alarm = Color(0xFFDC2626)
private val AlarmLight = Color(0xFFFF8A80)
private val Safe = Color(0xFF15803D)
private val SafeLight = Color(0xFF6EE7A0)

private val LightColors: ColorScheme = lightColorScheme(
    primary = Navy,
    onPrimary = Color.White,
    secondary = Alarm,
    background = Color(0xFFF5F7FB),
    surface = Color.White,
    surfaceVariant = Color(0xFFE6EBF5),
)

private val DarkColors: ColorScheme = darkColorScheme(
    primary = NavyLight,
    onPrimary = Color(0xFF0B1220),
    secondary = AlarmLight,
    background = Color(0xFF0B1220),
    surface = Color(0xFF151E31),
    surfaceVariant = Color(0xFF1F2A42),
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val dark = isSystemInDarkTheme()
            MaterialTheme(colorScheme = if (dark) DarkColors else LightColors) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PhishCheckApp(dark)
                }
            }
        }
    }
}

/** Picks a fresh, mixed round of messages. */
private fun newRound(): List<Int> {
    val phishing = ALL_MESSAGES.indices.filter { ALL_MESSAGES[it].phishing }.shuffled()
        .take(PHISHING_PER_ROUND)
    val real = ALL_MESSAGES.indices.filter { !ALL_MESSAGES[it].phishing }.shuffled()
        .take(ROUND_SIZE - PHISHING_PER_ROUND)
    return (phishing + real).shuffled()
}

private enum class Screen { START, QUIZ, RESULT }

@Composable
private fun PhishCheckApp(dark: Boolean) {
    val lang = stringResource(R.string.lang_code)

    var screen by rememberSaveable { mutableStateOf(Screen.START) }
    var round by rememberSaveable { mutableStateOf(newRound()) }
    var index by rememberSaveable { mutableIntStateOf(0) }
    var score by rememberSaveable { mutableIntStateOf(0) }
    // null = not answered yet, true/false = user said "phishing"
    var answer by rememberSaveable { mutableStateOf<Boolean?>(null) }

    fun restart() {
        round = newRound(); index = 0; score = 0; answer = null
        screen = Screen.QUIZ
    }

    BackHandler(enabled = screen != Screen.START) { screen = Screen.START }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 600.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            when (screen) {
                Screen.START -> StartScreen(onStart = { restart() })
                Screen.QUIZ -> QuizScreen(
                    message = ALL_MESSAGES[round[index]],
                    number = index + 1,
                    total = round.size,
                    lang = lang,
                    dark = dark,
                    answer = answer,
                    onAnswer = { saidPhishing ->
                        answer = saidPhishing
                        if (saidPhishing == ALL_MESSAGES[round[index]].phishing) score++
                    },
                    onNext = {
                        if (index + 1 < round.size) {
                            index++; answer = null
                        } else {
                            screen = Screen.RESULT
                        }
                    }
                )
                Screen.RESULT -> ResultScreen(
                    score = score,
                    total = round.size,
                    onAgain = { restart() },
                    onHome = { screen = Screen.START }
                )
            }
        }
    }
}

@Composable
private fun ColumnScope.StartScreen(onStart: () -> Unit) {
    val context = LocalContext.current
    val privacyUrl = when (stringResource(R.string.lang_code)) {
        "de" -> PRIVACY_URL
        "ru" -> "$PRIVACY_URL#ru"
        else -> "$PRIVACY_URL#en"
    }
    Spacer(Modifier.height(32.dp))
    Box(
        modifier = Modifier
            .size(96.dp)
            .background(Navy, CircleShape)
            .align(Alignment.CenterHorizontally),
        contentAlignment = Alignment.Center
    ) {
        Text("🎣", fontSize = 48.sp)
    }
    Spacer(Modifier.height(20.dp))
    Text(
        stringResource(R.string.app_name),
        style = MaterialTheme.typography.headlineLarge,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.fillMaxWidth(),
        textAlign = TextAlign.Center
    )
    Spacer(Modifier.height(8.dp))
    Text(
        stringResource(R.string.tagline),
        style = MaterialTheme.typography.titleMedium,
        modifier = Modifier.fillMaxWidth(),
        textAlign = TextAlign.Center
    )
    Spacer(Modifier.height(24.dp))
    Text(stringResource(R.string.intro, ROUND_SIZE), style = MaterialTheme.typography.bodyLarge)
    Spacer(Modifier.height(32.dp))
    Button(
        onClick = onStart,
        modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp)
    ) {
        Text(stringResource(R.string.start), fontSize = 18.sp)
    }
    Spacer(Modifier.height(24.dp))
    Text(
        stringResource(R.string.fictional_note),
        style = MaterialTheme.typography.bodySmall,
        modifier = Modifier.fillMaxWidth(),
        textAlign = TextAlign.Center
    )
    TextButton(
        onClick = {
            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(privacyUrl)))
        },
        modifier = Modifier.align(Alignment.CenterHorizontally)
    ) {
        Text(stringResource(R.string.privacy))
    }
}

@Composable
private fun ColumnScope.QuizScreen(
    message: QuizMessage,
    number: Int,
    total: Int,
    lang: String,
    dark: Boolean,
    answer: Boolean?,
    onAnswer: (Boolean) -> Unit,
    onNext: () -> Unit,
) {
    val alarm = if (dark) AlarmLight else Alarm
    val safe = if (dark) SafeLight else Safe

    Text(
        stringResource(R.string.question_counter, number, total),
        style = MaterialTheme.typography.labelLarge
    )
    Spacer(Modifier.height(8.dp))
    LinearProgressIndicator(
        progress = { number.toFloat() / total },
        modifier = Modifier.fillMaxWidth()
    )
    Spacer(Modifier.height(16.dp))

    MessageCard(message, lang)

    Spacer(Modifier.height(20.dp))

    if (answer == null) {
        // Stacked vertically so long words (e.g. Russian) and large system fonts always fit.
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(
                onClick = { onAnswer(true) },
                colors = ButtonDefaults.buttonColors(containerColor = alarm),
                modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp)
            ) { Text("🚩 " + stringResource(R.string.answer_phishing), fontSize = 17.sp, textAlign = TextAlign.Center) }
            Button(
                onClick = { onAnswer(false) },
                colors = ButtonDefaults.buttonColors(containerColor = safe),
                modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp)
            ) { Text("✅ " + stringResource(R.string.answer_real), fontSize = 17.sp, textAlign = TextAlign.Center) }
        }
    } else {
        val correct = answer == message.phishing
        Card(
            colors = CardDefaults.cardColors(
                containerColor = (if (correct) safe else alarm).copy(alpha = 0.15f)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp)) {
                Text(
                    stringResource(if (correct) R.string.correct else R.string.wrong),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = if (correct) safe else alarm
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    stringResource(if (message.phishing) R.string.was_phishing else R.string.was_real),
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(Modifier.height(8.dp))
                Text(message.explanation.get(lang), style = MaterialTheme.typography.bodyLarge)
            }
        }
        Spacer(Modifier.height(16.dp))
        Button(onClick = onNext, modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp)) {
            Text(
                stringResource(if (number < total) R.string.next else R.string.show_result),
                fontSize = 17.sp
            )
        }
    }
}

@Composable
private fun MessageCard(message: QuizMessage, lang: String) {
    val isMail = message.channel == Channel.MAIL
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(
                (if (isMail) "✉️ " else "💬 ") +
                    stringResource(if (isMail) R.string.channel_mail else R.string.channel_sms),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.height(10.dp))
            Text(
                stringResource(R.string.from) + ": " + message.sender.get(lang),
                fontFamily = FontFamily.Monospace,
                fontSize = 14.sp
            )
            message.subject?.let {
                Spacer(Modifier.height(4.dp))
                Text(
                    stringResource(R.string.subject) + ": " + it.get(lang),
                    fontWeight = FontWeight.SemiBold
                )
            }
            Spacer(Modifier.height(10.dp))
            HorizontalDivider()
            Spacer(Modifier.height(10.dp))
            if (isMail) {
                Text(message.body.get(lang), style = MaterialTheme.typography.bodyLarge)
            } else {
                Box(
                    Modifier
                        .background(
                            MaterialTheme.colorScheme.surfaceVariant,
                            RoundedCornerShape(topStart = 4.dp, topEnd = 16.dp, bottomEnd = 16.dp, bottomStart = 16.dp)
                        )
                        .padding(12.dp)
                ) {
                    Text(message.body.get(lang), style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}

@Composable
private fun ColumnScope.ResultScreen(score: Int, total: Int, onAgain: () -> Unit, onHome: () -> Unit) {
    val ratio = score.toFloat() / total
    Spacer(Modifier.height(24.dp))
    Text(
        stringResource(R.string.result_title),
        style = MaterialTheme.typography.headlineMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.fillMaxWidth(),
        textAlign = TextAlign.Center
    )
    Spacer(Modifier.height(12.dp))
    Text(
        if (ratio >= 0.9f) "🏆" else if (ratio >= 0.6f) "👍" else "🎣",
        fontSize = 64.sp,
        modifier = Modifier.fillMaxWidth(),
        textAlign = TextAlign.Center
    )
    Spacer(Modifier.height(8.dp))
    Text(
        stringResource(R.string.result_score, score, total),
        style = MaterialTheme.typography.headlineSmall,
        modifier = Modifier.fillMaxWidth(),
        textAlign = TextAlign.Center
    )
    Spacer(Modifier.height(8.dp))
    Text(
        stringResource(
            when {
                ratio >= 0.9f -> R.string.result_great
                ratio >= 0.6f -> R.string.result_good
                else -> R.string.result_low
            }
        ),
        style = MaterialTheme.typography.bodyLarge,
        modifier = Modifier.fillMaxWidth(),
        textAlign = TextAlign.Center
    )
    Spacer(Modifier.height(24.dp))
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(
                stringResource(R.string.tips_title),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            listOf(R.string.tip_1, R.string.tip_2, R.string.tip_3, R.string.tip_4).forEach {
                Spacer(Modifier.height(8.dp))
                Text("• " + stringResource(it))
            }
        }
    }
    Spacer(Modifier.height(24.dp))
    Button(onClick = onAgain, modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp)) {
        Text(stringResource(R.string.play_again), fontSize = 17.sp)
    }
    Spacer(Modifier.height(8.dp))
    OutlinedButton(onClick = onHome, modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp)) {
        Text(stringResource(R.string.home))
    }
}
