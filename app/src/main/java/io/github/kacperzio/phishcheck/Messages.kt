package io.github.kacperzio.phishcheck

/** Text in German and English. */
data class L(val de: String, val en: String = de) {
    fun get(lang: String): String = when (lang) {
        "de" -> de
        "ru" -> RU_TEXTS[de] ?: en
        else -> en
    }
}

enum class Channel { MAIL, SMS }

data class QuizMessage(
    val phishing: Boolean,
    val channel: Channel,
    val sender: L,
    val subject: L?,
    val body: L,
    val explanation: L,
)

/**
 * All companies, people and addresses are fictional.
 */
val ALL_MESSAGES: List<QuizMessage> = listOf(
    // ---------- PHISHING ----------
    QuizMessage(
        phishing = true, channel = Channel.SMS,
        sender = L("+44 7700 900123"),
        subject = null,
        body = L(
            "PaketBlitz: Ihr Paket konnte nicht zugestellt werden. Bitte zahlen Sie 1,99 € Zollgebühr: paketblitz-zustellung.info/p7",
            "PaketBlitz: Your parcel could not be delivered. Please pay a customs fee of £1.99: paketblitz-delivery.info/p7"
        ),
        explanation = L(
            "Ausländische Nummer, fremde Domain statt der echten Firmenseite und eine Mini-Gebühr. Die kleine Summe soll dich nur dazu bringen, deine Kartendaten einzugeben.",
            "Foreign number, an unfamiliar domain instead of the real company site, and a tiny fee. The small amount is only bait to get your card details."
        )
    ),
    QuizMessage(
        phishing = true, channel = Channel.MAIL,
        sender = L("sicherheit@stadtbank-nord-verify.com", "security@stadtbank-nord-verify.com"),
        subject = L("⚠️ Ihr Konto wurde gesperrt!", "⚠️ Your account has been locked!"),
        body = L(
            "Sehr geehrter Kunde,\n\nwegen verdächtiger Aktivitäten wurde Ihr Konto gesperrt. Bestätigen Sie innerhalb von 24 Stunden Ihre Identität, sonst wird das Konto endgültig geschlossen.\n\n[Jetzt entsperren]",
            "Dear customer,\n\ndue to suspicious activity your account has been locked. Confirm your identity within 24 hours or your account will be closed permanently.\n\n[Unlock now]"
        ),
        explanation = L(
            "Unpersönliche Anrede, Drohung und Zeitdruck. Die Domain „stadtbank-nord-verify.com“ gehört nicht der Bank. Banken verlangen nie, dass du dich über einen Link in einer Mail anmeldest.",
            "Generic greeting, a threat and time pressure. The domain “stadtbank-nord-verify.com” does not belong to the bank. Banks never ask you to log in through a link in an email."
        )
    ),
    QuizMessage(
        phishing = true, channel = Channel.SMS,
        sender = L("+49 1521 0000847"),
        subject = null,
        body = L(
            "Hallo Mama, mein Handy ist kaputt, das ist meine neue Nummer. Kannst du mir schnell helfen? Ich muss heute noch eine Rechnung bezahlen 🙏",
            "Hi Mum, my phone broke, this is my new number. Can you help me quickly? I have to pay a bill today 🙏"
        ),
        explanation = L(
            "Die „Hallo Mama“-Masche: Eine unbekannte Nummer gibt sich als Familienmitglied aus und bittet bald um Geld. Ruf dein Kind unter der alten, bekannten Nummer an.",
            "The “Hi Mum” scam: an unknown number pretends to be a family member and soon asks for money. Call your child on the old, known number."
        )
    ),
    QuizMessage(
        phishing = true, channel = Channel.MAIL,
        sender = L("billing@kinora-support.net"),
        subject = L("Zahlung fehlgeschlagen – Abo wird pausiert", "Payment failed – subscription paused"),
        body = L(
            "Hallo,\n\nleider konnten wir deine letzte Zahlung nicht verarbeiten. Aktualisiere deine Zahlungsdaten, damit du weiter streamen kannst.\n\n[Zahlungsdaten aktualisieren]",
            "Hi,\n\nwe were unable to process your last payment. Update your payment details to keep streaming.\n\n[Update payment details]"
        ),
        explanation = L(
            "„kinora-support.net“ ist nicht die Domain des Streamingdienstes. Prüfe Zahlungsprobleme immer direkt in der App oder auf der Webseite, die du selbst eintippst.",
            "“kinora-support.net” is not the streaming service’s domain. Always check payment issues directly in the app or on the website you type in yourself."
        )
    ),
    QuizMessage(
        phishing = true, channel = Channel.MAIL,
        sender = L("gewinn@shopnova-aktion.biz", "prize@shopnova-promo.biz"),
        subject = L("🎉 Herzlichen Glückwunsch, Sie haben gewonnen!", "🎉 Congratulations, you’ve won!"),
        body = L(
            "Sie wurden als Gewinner eines neuen Smartphones ausgewählt! Zahlen Sie nur 2,00 € Versandkosten, um Ihren Preis zu erhalten.",
            "You have been selected as the winner of a brand-new smartphone! Just pay £2.00 shipping to receive your prize."
        ),
        explanation = L(
            "Ein Gewinn bei einem Gewinnspiel, an dem du nie teilgenommen hast, und dafür sollst du zahlen. Echte Gewinne kosten keine Versandgebühr.",
            "A prize from a contest you never entered, and you have to pay for it. Real prizes don’t require a shipping fee."
        )
    ),
    QuizMessage(
        phishing = true, channel = Channel.MAIL,
        sender = L("m.berger.office@freemail-direkt.net"),
        subject = L("Dringend – vertraulich", "Urgent – confidential"),
        body = L(
            "Hallo,\n\nich sitze gerade in einem Meeting und brauche dringend 5 Gutscheinkarten zu je 100 € für einen Kunden. Bitte behandle das diskret und schick mir die Codes per Mail.\n\nMarkus Berger\nGeschäftsführer",
            "Hi,\n\nI’m in a meeting and urgently need 5 gift cards worth £100 each for a client. Please keep this confidential and email me the codes.\n\nMarkus Berger\nCEO"
        ),
        explanation = L(
            "Typischer „CEO-Fraud“: Der angebliche Chef schreibt von einer privaten Adresse, fordert Geheimhaltung und will Gutscheincodes. Die sind wie Bargeld und nicht zurückzuholen.",
            "Classic “CEO fraud”: the supposed boss writes from a private address, demands secrecy and wants gift card codes. They work like cash and can’t be recovered."
        )
    ),
    QuizMessage(
        phishing = true, channel = Channel.SMS,
        sender = L("MeinMobil"),
        subject = null,
        body = L(
            "Ihre Mobilfunkrechnung über 487,23 € ist überfällig. Details und Widerspruch: meinmobil-rechnung.top",
            "Your mobile bill of £487.23 is overdue. Details and disputes: mymobile-billing.top"
        ),
        explanation = L(
            "Ein schockierend hoher Betrag soll dich in Panik versetzen. Die Endung „.top“ passt nicht zum Anbieter. Der Absendername einer SMS lässt sich übrigens leicht fälschen.",
            "A shockingly high amount is meant to make you panic. The “.top” domain doesn’t fit the provider. And the sender name of a text message is easy to fake."
        )
    ),
    QuizMessage(
        phishing = true, channel = Channel.MAIL,
        sender = L("it-helpdesk@mail-speicher-service.co", "it-helpdesk@mailbox-storage-service.co"),
        subject = L("Postfach zu 98 % voll", "Mailbox 98% full"),
        body = L(
            "Ihr Postfach hat das Speicherlimit fast erreicht. Neue E-Mails werden ab morgen abgelehnt. Melden Sie sich hier an, um kostenlos Speicher zu erweitern.\n\n[Speicher erweitern]",
            "Your mailbox has almost reached its storage limit. New emails will be rejected from tomorrow. Sign in here to expand your storage for free.\n\n[Expand storage]"
        ),
        explanation = L(
            "Der angebliche IT-Support nutzt eine fremde Domain und will dein Passwort über einen Link. Echte IT-Abteilungen fragen nie so nach deinen Zugangsdaten.",
            "The so-called IT support uses an outside domain and wants your password via a link. Real IT departments never ask for your login like that."
        )
    ),
    QuizMessage(
        phishing = true, channel = Channel.MAIL,
        sender = L("buchhaltung@kraemer-gmbh-rechnung.de", "accounts@kraemer-ltd-invoice.co"),
        subject = L("Offene Rechnung Nr. 2026-1187", "Outstanding invoice no. 2026-1187"),
        body = L(
            "Guten Tag,\n\nleider ist unsere Rechnung noch offen. Details finden Sie im Anhang. Bitte begleichen Sie den Betrag umgehend.\n\n📎 Rechnung_2026_11.zip",
            "Hello,\n\nour invoice is still unpaid. Please find the details attached and settle the amount immediately.\n\n📎 Invoice_2026_11.zip"
        ),
        explanation = L(
            "Eine Rechnung von einer Firma, bei der du nichts bestellt hast, als ZIP-Anhang. In solchen Archiven steckt oft Schadsoftware. Unerwartete Anhänge nie öffnen.",
            "An invoice from a company you never ordered from, as a ZIP attachment. Such archives often contain malware. Never open unexpected attachments."
        )
    ),
    QuizMessage(
        phishing = true, channel = Channel.SMS,
        sender = L("Steuerportal"),
        subject = null,
        body = L(
            "Sie haben Anspruch auf eine Steuerrückerstattung von 312,50 €. Jetzt innerhalb von 48 Std. beantragen: steuer-erstattung-online.org",
            "You are eligible for a tax refund of £312.50. Claim within 48 hours: tax-refund-online.org"
        ),
        explanation = L(
            "Steuerbehörden verschicken keine Erstattungen per SMS mit Link. Geld als Köder plus Frist ist ein klassisches Muster.",
            "Tax authorities don’t send refunds by text message with a link. Money as bait plus a deadline is a classic pattern."
        )
    ),
    QuizMessage(
        phishing = true, channel = Channel.MAIL,
        sender = L("security@shopnova.account-check.ru"),
        subject = L("Neue Anmeldung bei Ihrem Konto", "New sign-in to your account"),
        body = L(
            "Wir haben eine Anmeldung von einem unbekannten Gerät festgestellt. Waren Sie das nicht? Sichern Sie Ihr Konto sofort:\n\nhttps://shopnova.account-check.ru/login",
            "We detected a sign-in from an unknown device. Wasn’t you? Secure your account now:\n\nhttps://shopnova.account-check.ru/login"
        ),
        explanation = L(
            "Der Subdomain-Trick: „shopnova“ steht zwar vorne, entscheidend ist aber der Teil direkt vor der Endung, hier „account-check.ru“. Die Seite gehört also nicht ShopNova.",
            "The subdomain trick: “shopnova” is at the front, but what matters is the part right before the ending, here “account-check.ru”. So the site doesn’t belong to ShopNova."
        )
    ),
    QuizMessage(
        phishing = true, channel = Channel.MAIL,
        sender = L("info@stadtbank-nord-sicherheit.de", "info@stadtbank-nord-security.com"),
        subject = L("Neues Sicherheitsverfahren aktivieren", "Activate new security procedure"),
        body = L(
            "Ab dem 15. gilt ein neues Sicherheitsverfahren. Scannen Sie einfach den QR-Code mit Ihrem Handy, um es zu aktivieren.\n\n[ QR-CODE ]",
            "A new security procedure applies from the 15th. Simply scan the QR code with your phone to activate it.\n\n[ QR CODE ]"
        ),
        explanation = L(
            "„Quishing“: Ein QR-Code versteckt den Link, sodass du die Adresse vorher nicht prüfen kannst. Dazu kommt wieder eine Domain, die nicht der Bank gehört.",
            "“Quishing”: a QR code hides the link so you can’t check the address first. On top of that, the domain doesn’t belong to the bank."
        )
    ),
    QuizMessage(
        phishing = true, channel = Channel.SMS,
        sender = L("+1 202 555 0147"),
        subject = null,
        body = L(
            "Ihr Krypto-Wallet hat 0,8 BTC erhalten! Zum Auszahlen bitte 49 € Bearbeitungsgebühr überweisen: wallet-auszahlung.io",
            "Your crypto wallet has received 0.8 BTC! To withdraw, please pay a £49 processing fee: wallet-payout.io"
        ),
        explanation = L(
            "Geld aus dem Nichts, das du erst nach einer Gebühr bekommst. Das ist Vorschussbetrug: Die Gebühr ist weg, das Krypto-Geld gab es nie.",
            "Money out of nowhere that you only get after paying a fee. That’s advance-fee fraud: the fee is gone, and the crypto never existed."
        )
    ),
    QuizMessage(
        phishing = true, channel = Channel.MAIL,
        sender = L("copyright@fotogram-support-team.com"),
        subject = L("Urheberrechtsverstoß – Account wird gelöscht", "Copyright violation – account will be deleted"),
        body = L(
            "Ihr FotoGram-Account verstößt gegen unsere Urheberrechtsrichtlinien und wird in 24 Stunden gelöscht. Wenn Sie glauben, dass dies ein Fehler ist, legen Sie hier Einspruch ein.\n\n[Einspruch einlegen]",
            "Your FotoGram account violates our copyright policy and will be deleted in 24 hours. If you believe this is a mistake, appeal here.\n\n[Submit appeal]"
        ),
        explanation = L(
            "Angst um den eigenen Account plus 24-Stunden-Frist. Das „Einspruchsformular“ fragt am Ende dein Passwort ab. Prüfe Meldungen nur in der App selbst.",
            "Fear of losing your account plus a 24-hour deadline. The “appeal form” ends up asking for your password. Check such notices only inside the app itself."
        )
    ),
    QuizMessage(
        phishing = true, channel = Channel.SMS,
        sender = L("+49 1575 0002391"),
        subject = null,
        body = L(
            "Hey, sorry, ich hab dir aus Versehen einen 6-stelligen Code geschickt. Kannst du ihn mir kurz weiterleiten? 😅",
            "Hey, sorry, I accidentally sent you a 6-digit code. Could you forward it to me real quick? 😅"
        ),
        explanation = L(
            "Mit dem Code will jemand dein Messenger- oder anderes Konto übernehmen. Verifizierungscodes gibst du niemals weiter, an niemanden.",
            "Someone wants to take over your messenger or another account with that code. Never share verification codes, with anyone."
        )
    ),
    QuizMessage(
        phishing = true, channel = Channel.MAIL,
        sender = L("jobs@homeoffice-nebenverdienst.net", "jobs@work-from-home-income.net"),
        subject = L("Nebenjob: 500 € pro Woche von zu Hause", "Side job: £500 a week from home"),
        body = L(
            "Wir suchen Paketagenten! Sie nehmen Pakete für unsere Kunden an und senden sie weiter. Keine Erfahrung nötig, Bezahlung wöchentlich.",
            "We’re looking for parcel agents! You receive parcels for our customers and forward them. No experience needed, paid weekly."
        ),
        explanation = L(
            "Zu viel Geld für zu wenig Arbeit. Als „Paketagent“ leitest du Waren weiter, die mit gestohlenen Daten gekauft wurden, und machst dich selbst strafbar.",
            "Too much money for too little work. As a “parcel agent” you forward goods bought with stolen data and make yourself liable."
        )
    ),
    QuizMessage(
        phishing = true, channel = Channel.MAIL,
        sender = L("service@stadtbank-n0rd.de"),
        subject = L("Bitte bestätigen Sie Ihre Kontaktdaten", "Please confirm your contact details"),
        body = L(
            "Guten Tag,\n\nim Rahmen unserer jährlichen Datenpflege bitten wir Sie, Ihre Kontaktdaten zu bestätigen. Vielen Dank für Ihre Mithilfe.\n\n[Daten bestätigen]",
            "Hello,\n\nas part of our annual data review, we kindly ask you to confirm your contact details. Thank you for your help.\n\n[Confirm details]"
        ),
        explanation = L(
            "Freundlich und ohne Druck, aber schau genau hin: „n0rd“ mit einer Null statt einem O. Solche Tippfehler-Domains sehen auf den ersten Blick echt aus.",
            "Polite and no pressure, but look closely: “n0rd” with a zero instead of an O. Typo domains like this look real at first glance."
        )
    ),
    QuizMessage(
        phishing = true, channel = Channel.SMS,
        sender = L("ShopNova"),
        subject = null,
        body = L(
            "Ihre ShopNova-Lieferung wartet. Installieren Sie unsere Tracking-App, um die Zustellung zu bestätigen: shopnova-track.app/download.apk",
            "Your ShopNova delivery is waiting. Install our tracking app to confirm delivery: shopnova-track.app/download.apk"
        ),
        explanation = L(
            "Eine App-Datei (.apk) außerhalb des Play Stores ist ein großes Warnsignal. Solche Apps können SMS mitlesen und Bankdaten stehlen.",
            "An app file (.apk) outside the Play Store is a huge red flag. Such apps can read your texts and steal banking data."
        )
    ),

    // ---------- REAL ----------
    QuizMessage(
        phishing = false, channel = Channel.SMS,
        sender = L("PaketBlitz"),
        subject = null,
        body = L(
            "Ihre Sendung 4471 kommt heute zwischen 13 und 15 Uhr. Den Status sehen Sie in der PaketBlitz-App.",
            "Your shipment 4471 arrives today between 1 and 3 pm. You can see the status in the PaketBlitz app."
        ),
        explanation = L(
            "Reine Info, kein Link, keine Gebühr, keine Bitte um Daten. Wer unsicher ist, schaut einfach selbst in der App nach.",
            "Information only: no link, no fee, no request for data. If you’re unsure, just check the app yourself."
        )
    ),
    QuizMessage(
        phishing = false, channel = Channel.MAIL,
        sender = L("service@stadtbank-nord.de"),
        subject = L("Ihr Kontoauszug für November ist da", "Your November statement is ready"),
        body = L(
            "Guten Tag Frau Lehmann,\n\nIhr Kontoauszug steht in Ihrem Online-Banking bereit. Melden Sie sich wie gewohnt in der App an.\n\nHinweis: Wir senden Ihnen niemals Links zur Anmeldung.",
            "Dear Ms Lehmann,\n\nyour statement is available in your online banking. Sign in to the app as usual.\n\nNote: we never send you sign-in links."
        ),
        explanation = L(
            "Persönliche Anrede, die echte Domain und kein Link. Die Bank schickt dich in die App, die du selbst öffnest. So sieht seriöse Kommunikation aus.",
            "Personal greeting, the real domain and no link. The bank sends you to the app you open yourself. That’s what trustworthy communication looks like."
        )
    ),
    QuizMessage(
        phishing = false, channel = Channel.SMS,
        sender = L("Stadtbank Nord"),
        subject = null,
        body = L(
            "Ihr Freigabecode lautet 482913. Geben Sie ihn niemals weiter. Wir rufen Sie nie an, um danach zu fragen.",
            "Your approval code is 482913. Never share it. We will never call you to ask for it."
        ),
        explanation = L(
            "Echt, wenn du gerade selbst eine Anmeldung oder Überweisung gestartet hast. Kommt so ein Code, ohne dass du etwas getan hast, kennt vielleicht jemand dein Passwort: dann sofort ändern.",
            "Real if you just started a sign-in or transfer yourself. If such a code arrives without you doing anything, someone may know your password: change it right away."
        )
    ),
    QuizMessage(
        phishing = false, channel = Channel.MAIL,
        sender = L("bestellung@shopnova.de", "orders@shopnova.co.uk"),
        subject = L("Bestellbestätigung #20931", "Order confirmation #20931"),
        body = L(
            "Hallo Jonas,\n\ndanke für deine Bestellung:\n1× Bluetooth-Kopfhörer – 39,99 €\n\nWir melden uns, sobald das Paket unterwegs ist.",
            "Hi Jonas,\n\nthanks for your order:\n1× Bluetooth headphones – £39.99\n\nWe’ll let you know once your parcel is on its way."
        ),
        explanation = L(
            "Passt zu einer Bestellung, die du gerade aufgegeben hast: richtiger Name, echte Domain, kein Handlungsdruck. Bei Zweifeln im Kundenkonto nachsehen.",
            "Matches an order you just placed: correct name, real domain, no pressure to act. If in doubt, check your customer account."
        )
    ),
    QuizMessage(
        phishing = false, channel = Channel.MAIL,
        sender = L("news@kinora.de", "news@kinora.co.uk"),
        subject = L("Neue Folgen deiner Lieblingsserie sind da 🍿", "New episodes of your favourite show are here 🍿"),
        body = L(
            "Hallo Jonas,\n\nab heute kannst du Staffel 3 streamen. Viel Spaß!\n\nNewsletter abbestellen: in den Kontoeinstellungen",
            "Hi Jonas,\n\nseason 3 is streaming from today. Enjoy!\n\nUnsubscribe: in your account settings"
        ),
        explanation = L(
            "Ein normaler Newsletter: keine Daten gefragt, kein Druck, keine Drohung. Selbst wenn du darauf nicht reagierst, passiert nichts.",
            "A normal newsletter: no data requested, no pressure, no threat. Even if you ignore it, nothing happens."
        )
    ),
    QuizMessage(
        phishing = false, channel = Channel.SMS,
        sender = L("Praxis Dr. Weber", "Dr Weber’s Surgery"),
        subject = null,
        body = L(
            "Erinnerung: Ihr Termin ist am Donnerstag um 10:30 Uhr. Absagen bitte telefonisch.",
            "Reminder: your appointment is on Thursday at 10:30. Please call to cancel."
        ),
        explanation = L(
            "Eine Terminerinnerung ohne Link und ohne Bitte um Daten. Wenn du tatsächlich einen Termin hast, ist das ganz normal.",
            "An appointment reminder with no link and no request for data. If you actually have an appointment, this is completely normal."
        )
    ),
    QuizMessage(
        phishing = false, channel = Channel.MAIL,
        sender = L("anna.schulz@lindner-druck.de", "anna.schulz@lindner-print.co.uk"),
        subject = L("Folien für Montag", "Slides for Monday"),
        body = L(
            "Hi,\n\nanbei wie besprochen die Folien für das Meeting am Montag. Sag Bescheid, wenn du noch Änderungen hast.\n\nLG Anna\n\n📎 Praesentation_Montag.pptx",
            "Hi,\n\nas discussed, here are the slides for Monday’s meeting. Let me know if you have any changes.\n\nBest, Anna\n\n📎 Presentation_Monday.pptx"
        ),
        explanation = L(
            "Eine Kollegin von der Firmenadresse schickt einen Anhang, den ihr vorher abgesprochen habt. Erwartet und passend, also echt. Bei Zweifeln kurz nachfragen.",
            "A colleague using the company address sends an attachment you agreed on earlier. Expected and fitting, so it’s real. If in doubt, just ask."
        )
    ),
    QuizMessage(
        phishing = false, channel = Channel.MAIL,
        sender = L("rechnung@meinmobil.de", "billing@mymobile.co.uk"),
        subject = L("Ihre Rechnung für Dezember", "Your December bill"),
        body = L(
            "Guten Tag Herr Yilmaz,\n\nIhre Rechnung über 24,99 € wird wie gewohnt am 5. abgebucht. Sie müssen nichts weiter tun.",
            "Dear Mr Yilmaz,\n\nyour bill of £24.99 will be collected as usual on the 5th. You don’t need to do anything."
        ),
        explanation = L(
            "Der übliche Betrag, persönliche Anrede, kein Link zum Bezahlen. „Sie müssen nichts tun“ ist das Gegenteil von Phishing-Druck.",
            "The usual amount, a personal greeting, no payment link. “You don’t need to do anything” is the opposite of phishing pressure."
        )
    ),
    QuizMessage(
        phishing = false, channel = Channel.MAIL,
        sender = L("noreply@fotogram.com"),
        subject = L("Passwort zurücksetzen", "Reset your password"),
        body = L(
            "Hallo,\n\ndu hast gerade angefordert, dein Passwort zurückzusetzen. Der Link ist 15 Minuten gültig. Warst du das nicht, ignoriere diese Mail.\n\n[Passwort zurücksetzen]",
            "Hi,\n\nyou just asked to reset your password. The link is valid for 15 minutes. If this wasn’t you, ignore this email.\n\n[Reset password]"
        ),
        explanation = L(
            "Echt, weil du kurz vorher selbst auf „Passwort vergessen“ getippt hast und die Domain stimmt. Kommt so eine Mail ohne dein Zutun, einfach ignorieren.",
            "Real because you just tapped “Forgot password” yourself and the domain is correct. If such an email arrives without you doing anything, just ignore it."
        )
    ),
    QuizMessage(
        phishing = false, channel = Channel.SMS,
        sender = L("Lena 🌻"),
        subject = null,
        body = L(
            "Bin 10 Minuten später, Zug hat Verspätung 🙈",
            "Running 10 minutes late, train’s delayed 🙈"
        ),
        explanation = L(
            "Ein bekannter, gespeicherter Kontakt, keine Bitte um Geld oder Daten. Ganz normaler Alltag.",
            "A known, saved contact with no request for money or data. Just everyday life."
        )
    ),
    QuizMessage(
        phishing = false, channel = Channel.MAIL,
        sender = L("trainer@tsv-musterhausen.de", "coach@musterhausen-fc.co.uk"),
        subject = L("Training fällt morgen aus", "No training tomorrow"),
        body = L(
            "Hallo zusammen,\n\nwegen der Hallensanierung fällt das Training morgen aus. Nächste Woche geht es normal weiter.\n\nSportliche Grüße\nTom",
            "Hi everyone,\n\ntraining is cancelled tomorrow because the hall is being renovated. Back to normal next week.\n\nCheers,\nTom"
        ),
        explanation = L(
            "Eine Info aus deinem Verein ohne Link, Anhang oder Bitte. Hier will niemand etwas von dir.",
            "A note from your club with no link, attachment or request. Nobody wants anything from you here."
        )
    ),
    QuizMessage(
        phishing = false, channel = Channel.MAIL,
        sender = L("versand@shopnova.de", "dispatch@shopnova.co.uk"),
        subject = L("Deine Bestellung ist unterwegs 📦", "Your order is on its way 📦"),
        body = L(
            "Hallo Jonas,\n\ndeine Bestellung #20931 wurde versendet. Die Sendungsverfolgung findest du in deinem Kundenkonto.",
            "Hi Jonas,\n\nyour order #20931 has been dispatched. You can find tracking in your customer account."
        ),
        explanation = L(
            "Gleiche Bestellnummer wie in der Bestätigung, echte Domain, und für die Sendungsverfolgung geht es ins Kundenkonto statt über einen fremden Link.",
            "Same order number as in the confirmation, the real domain, and tracking is in your customer account instead of behind an unfamiliar link."
        )
    ),
)
