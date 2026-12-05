package io.github.kacperzio.phishcheck

/** Russian texts, keyed by the German original in Messages.kt. Missing = English. */
val RU_TEXTS: Map<String, String> = mapOf(
    "PaketBlitz: Ihr Paket konnte nicht zugestellt werden. Bitte zahlen Sie 1,99 € Zollgebühr: paketblitz-zustellung.info/p7" to
        "PaketBlitz: Ваша посылка не может быть доставлена. Оплатите таможенный сбор 99 ₽: paketblitz-dostavka.info/p7",
    "Ausländische Nummer, fremde Domain statt der echten Firmenseite und eine Mini-Gebühr. Die kleine Summe soll dich nur dazu bringen, deine Kartendaten einzugeben." to
        "Иностранный номер, чужой домен вместо настоящего сайта компании и крошечный сбор. Маленькая сумма — лишь приманка, чтобы ты ввёл данные карты.",
    "sicherheit@stadtbank-nord-verify.com" to
        "security@stadtbank-nord-verify.com",
    "⚠️ Ihr Konto wurde gesperrt!" to
        "⚠️ Ваш счёт заблокирован!",
    "Sehr geehrter Kunde,\n\nwegen verdächtiger Aktivitäten wurde Ihr Konto gesperrt. Bestätigen Sie innerhalb von 24 Stunden Ihre Identität, sonst wird das Konto endgültig geschlossen.\n\n[Jetzt entsperren]" to
        "Уважаемый клиент,\n\nиз-за подозрительной активности ваш счёт заблокирован. Подтвердите свою личность в течение 24 часов, иначе счёт будет закрыт навсегда.\n\n[Разблокировать]",
    "Unpersönliche Anrede, Drohung und Zeitdruck. Die Domain „stadtbank-nord-verify.com“ gehört nicht der Bank. Banken verlangen nie, dass du dich über einen Link in einer Mail anmeldest." to
        "Обезличенное обращение, угроза и спешка. Домен «stadtbank-nord-verify.com» не принадлежит банку. Банки никогда не просят входить в аккаунт по ссылке из письма.",
    "+49 1521 0000847" to
        "+7 916 000-08-47",
    "Hallo Mama, mein Handy ist kaputt, das ist meine neue Nummer. Kannst du mir schnell helfen? Ich muss heute noch eine Rechnung bezahlen 🙏" to
        "Мам, привет, у меня сломался телефон, это мой новый номер. Можешь срочно помочь? Мне сегодня нужно оплатить счёт 🙏",
    "Die „Hallo Mama“-Masche: Eine unbekannte Nummer gibt sich als Familienmitglied aus und bittet bald um Geld. Ruf dein Kind unter der alten, bekannten Nummer an." to
        "Схема «Мам, это я»: незнакомый номер выдаёт себя за члена семьи и вскоре просит денег. Позвони ребёнку по старому, знакомому номеру.",
    "Zahlung fehlgeschlagen – Abo wird pausiert" to
        "Платёж не прошёл — подписка приостановлена",
    "Hallo,\n\nleider konnten wir deine letzte Zahlung nicht verarbeiten. Aktualisiere deine Zahlungsdaten, damit du weiter streamen kannst.\n\n[Zahlungsdaten aktualisieren]" to
        "Привет!\n\nК сожалению, мы не смогли провести твой последний платёж. Обнови платёжные данные, чтобы продолжить смотреть.\n\n[Обновить платёжные данные]",
    "„kinora-support.net“ ist nicht die Domain des Streamingdienstes. Prüfe Zahlungsprobleme immer direkt in der App oder auf der Webseite, die du selbst eintippst." to
        "«kinora-support.net» — не домен стримингового сервиса. Проблемы с оплатой всегда проверяй прямо в приложении или на сайте, адрес которого вводишь сам.",
    "gewinn@shopnova-aktion.biz" to
        "prize@shopnova-promo.biz",
    "🎉 Herzlichen Glückwunsch, Sie haben gewonnen!" to
        "🎉 Поздравляем, вы выиграли!",
    "Sie wurden als Gewinner eines neuen Smartphones ausgewählt! Zahlen Sie nur 2,00 € Versandkosten, um Ihren Preis zu erhalten." to
        "Вы выбраны победителем розыгрыша нового смартфона! Оплатите всего 199 ₽ за доставку, чтобы получить приз.",
    "Ein Gewinn bei einem Gewinnspiel, an dem du nie teilgenommen hast, und dafür sollst du zahlen. Echte Gewinne kosten keine Versandgebühr." to
        "Выигрыш в конкурсе, в котором ты не участвовал, да ещё и за деньги. За настоящие призы не берут плату за доставку.",
    "m.berger.office@freemail-direkt.net" to
        "m.berger.office@freemail-direkt.net",
    "Dringend – vertraulich" to
        "Срочно — конфиденциально",
    "Hallo,\n\nich sitze gerade in einem Meeting und brauche dringend 5 Gutscheinkarten zu je 100 € für einen Kunden. Bitte behandle das diskret und schick mir die Codes per Mail.\n\nMarkus Berger\nGeschäftsführer" to
        "Добрый день,\n\nя сейчас на совещании, и мне срочно нужны 5 подарочных карт по 5 000 ₽ для клиента. Пожалуйста, никому не говори и пришли мне коды по почте.\n\nМаркус Бергер\nГенеральный директор",
    "Typischer „CEO-Fraud“: Der angebliche Chef schreibt von einer privaten Adresse, fordert Geheimhaltung und will Gutscheincodes. Die sind wie Bargeld und nicht zurückzuholen." to
        "Классическое «мошенничество от имени директора»: якобы начальник пишет с личного адреса, требует секретности и просит коды подарочных карт. Они как наличные — вернуть их нельзя.",
    "MeinMobil" to
        "MoyMobil",
    "Ihre Mobilfunkrechnung über 487,23 € ist überfällig. Details und Widerspruch: meinmobil-rechnung.top" to
        "Ваш счёт за мобильную связь на 18 487 ₽ просрочен. Подробности и оспаривание: moymobil-schet.top",
    "Ein schockierend hoher Betrag soll dich in Panik versetzen. Die Endung „.top“ passt nicht zum Anbieter. Der Absendername einer SMS lässt sich übrigens leicht fälschen." to
        "Шокирующе большая сумма должна вызвать панику. Домен «.top» не подходит оператору. А имя отправителя в SMS легко подделать.",
    "it-helpdesk@mail-speicher-service.co" to
        "it-helpdesk@mailbox-storage-service.co",
    "Postfach zu 98 % voll" to
        "Почтовый ящик заполнен на 98 %",
    "Ihr Postfach hat das Speicherlimit fast erreicht. Neue E-Mails werden ab morgen abgelehnt. Melden Sie sich hier an, um kostenlos Speicher zu erweitern.\n\n[Speicher erweitern]" to
        "Ваш почтовый ящик почти исчерпал лимит. С завтрашнего дня новые письма не будут приниматься. Войдите здесь, чтобы бесплатно расширить хранилище.\n\n[Расширить хранилище]",
    "Der angebliche IT-Support nutzt eine fremde Domain und will dein Passwort über einen Link. Echte IT-Abteilungen fragen nie so nach deinen Zugangsdaten." to
        "Якобы IT-поддержка использует чужой домен и хочет получить твой пароль через ссылку. Настоящий IT-отдел никогда так не спрашивает данные для входа.",
    "buchhaltung@kraemer-gmbh-rechnung.de" to
        "buhgalteriya@kraemer-schet.ru",
    "Offene Rechnung Nr. 2026-1187" to
        "Неоплаченный счёт № 2026-1187",
    "Guten Tag,\n\nleider ist unsere Rechnung noch offen. Details finden Sie im Anhang. Bitte begleichen Sie den Betrag umgehend.\n\n📎 Rechnung_2026_11.zip" to
        "Добрый день,\n\nнаш счёт всё ещё не оплачен. Подробности во вложении. Пожалуйста, оплатите сумму незамедлительно.\n\n📎 Schet_2026_11.zip",
    "Eine Rechnung von einer Firma, bei der du nichts bestellt hast, als ZIP-Anhang. In solchen Archiven steckt oft Schadsoftware. Unerwartete Anhänge nie öffnen." to
        "Счёт от компании, у которой ты ничего не заказывал, да ещё ZIP-архивом. В таких архивах часто прячется вредоносная программа. Никогда не открывай неожиданные вложения.",
    "Steuerportal" to
        "Nalog-Portal",
    "Sie haben Anspruch auf eine Steuerrückerstattung von 312,50 €. Jetzt innerhalb von 48 Std. beantragen: steuer-erstattung-online.org" to
        "Вам положен налоговый возврат 9 312 ₽. Подайте заявку в течение 48 часов: nalog-vozvrat-online.org",
    "Steuerbehörden verschicken keine Erstattungen per SMS mit Link. Geld als Köder plus Frist ist ein klassisches Muster." to
        "Налоговая не присылает возвраты по SMS со ссылкой. Деньги как приманка плюс срок — классическая схема.",
    "Neue Anmeldung bei Ihrem Konto" to
        "Новый вход в ваш аккаунт",
    "Wir haben eine Anmeldung von einem unbekannten Gerät festgestellt. Waren Sie das nicht? Sichern Sie Ihr Konto sofort:\n\nhttps://shopnova.account-check.ru/login" to
        "Мы обнаружили вход с неизвестного устройства. Это были не вы? Немедленно защитите аккаунт:\n\nhttps://shopnova.account-check.ru/login",
    "Der Subdomain-Trick: „shopnova“ steht zwar vorne, entscheidend ist aber der Teil direkt vor der Endung, hier „account-check.ru“. Die Seite gehört also nicht ShopNova." to
        "Трюк с поддоменом: «shopnova» стоит в начале, но важна часть прямо перед окончанием — здесь «account-check.ru». Значит, сайт не принадлежит ShopNova.",
    "info@stadtbank-nord-sicherheit.de" to
        "info@stadtbank-nord-security.com",
    "Neues Sicherheitsverfahren aktivieren" to
        "Активируйте новую процедуру безопасности",
    "Ab dem 15. gilt ein neues Sicherheitsverfahren. Scannen Sie einfach den QR-Code mit Ihrem Handy, um es zu aktivieren.\n\n[ QR-CODE ]" to
        "С 15-го числа действует новая процедура безопасности. Просто отсканируйте QR-код телефоном, чтобы её активировать.\n\n[ QR-КОД ]",
    "„Quishing“: Ein QR-Code versteckt den Link, sodass du die Adresse vorher nicht prüfen kannst. Dazu kommt wieder eine Domain, die nicht der Bank gehört." to
        "«Квишинг»: QR-код прячет ссылку, и ты не можешь заранее проверить адрес. К тому же домен опять не принадлежит банку.",
    "Ihr Krypto-Wallet hat 0,8 BTC erhalten! Zum Auszahlen bitte 49 € Bearbeitungsgebühr überweisen: wallet-auszahlung.io" to
        "На ваш криптокошелёк поступило 0,8 BTC! Для вывода оплатите сбор 3 900 ₽: wallet-payout.io",
    "Geld aus dem Nichts, das du erst nach einer Gebühr bekommst. Das ist Vorschussbetrug: Die Gebühr ist weg, das Krypto-Geld gab es nie." to
        "Деньги из ниоткуда, которые можно получить только после оплаты сбора. Это мошенничество с предоплатой: сбор пропадёт, а криптовалюты никогда не было.",
    "Urheberrechtsverstoß – Account wird gelöscht" to
        "Нарушение авторских прав — аккаунт будет удалён",
    "Ihr FotoGram-Account verstößt gegen unsere Urheberrechtsrichtlinien und wird in 24 Stunden gelöscht. Wenn Sie glauben, dass dies ein Fehler ist, legen Sie hier Einspruch ein.\n\n[Einspruch einlegen]" to
        "Ваш аккаунт FotoGram нарушает нашу политику в отношении авторских прав и будет удалён через 24 часа. Если вы считаете, что это ошибка, подайте апелляцию здесь.\n\n[Подать апелляцию]",
    "Angst um den eigenen Account plus 24-Stunden-Frist. Das „Einspruchsformular“ fragt am Ende dein Passwort ab. Prüfe Meldungen nur in der App selbst." to
        "Страх потерять аккаунт плюс срок в 24 часа. «Форма апелляции» в итоге просит твой пароль. Проверяй такие уведомления только в самом приложении.",
    "+49 1575 0002391" to
        "+7 925 000-23-91",
    "Hey, sorry, ich hab dir aus Versehen einen 6-stelligen Code geschickt. Kannst du ihn mir kurz weiterleiten? 😅" to
        "Привет, сорри, я случайно отправил тебе 6-значный код. Можешь быстро переслать его мне? 😅",
    "Mit dem Code will jemand dein Messenger- oder anderes Konto übernehmen. Verifizierungscodes gibst du niemals weiter, an niemanden." to
        "С помощью этого кода кто-то хочет захватить твой мессенджер или другой аккаунт. Никогда никому не пересылай коды подтверждения.",
    "jobs@homeoffice-nebenverdienst.net" to
        "jobs@rabota-iz-doma-dohod.net",
    "Nebenjob: 500 € pro Woche von zu Hause" to
        "Подработка: 40 000 ₽ в неделю из дома",
    "Wir suchen Paketagenten! Sie nehmen Pakete für unsere Kunden an und senden sie weiter. Keine Erfahrung nötig, Bezahlung wöchentlich." to
        "Ищем агентов по посылкам! Вы принимаете посылки для наших клиентов и пересылаете их дальше. Опыт не нужен, оплата еженедельно.",
    "Zu viel Geld für zu wenig Arbeit. Als „Paketagent“ leitest du Waren weiter, die mit gestohlenen Daten gekauft wurden, und machst dich selbst strafbar." to
        "Слишком много денег за слишком простую работу. «Агент по посылкам» пересылает товары, купленные на украденные данные, и сам становится соучастником преступления.",
    "Bitte bestätigen Sie Ihre Kontaktdaten" to
        "Пожалуйста, подтвердите ваши контактные данные",
    "Guten Tag,\n\nim Rahmen unserer jährlichen Datenpflege bitten wir Sie, Ihre Kontaktdaten zu bestätigen. Vielen Dank für Ihre Mithilfe.\n\n[Daten bestätigen]" to
        "Добрый день,\n\nв рамках ежегодного обновления данных просим вас подтвердить ваши контактные данные. Благодарим за помощь.\n\n[Подтвердить данные]",
    "Freundlich und ohne Druck, aber schau genau hin: „n0rd“ mit einer Null statt einem O. Solche Tippfehler-Domains sehen auf den ersten Blick echt aus." to
        "Вежливо и без давления, но присмотрись: «n0rd» с нулём вместо буквы O. Такие домены-опечатки на первый взгляд выглядят настоящими.",
    "Ihre ShopNova-Lieferung wartet. Installieren Sie unsere Tracking-App, um die Zustellung zu bestätigen: shopnova-track.app/download.apk" to
        "Ваша доставка ShopNova ожидает. Установите наше приложение для отслеживания, чтобы подтвердить доставку: shopnova-track.app/download.apk",
    "Eine App-Datei (.apk) außerhalb des Play Stores ist ein großes Warnsignal. Solche Apps können SMS mitlesen und Bankdaten stehlen." to
        "Файл приложения (.apk) не из Play Маркета — серьёзный тревожный сигнал. Такие приложения могут читать твои SMS и красть банковские данные.",
    "Ihre Sendung 4471 kommt heute zwischen 13 und 15 Uhr. Den Status sehen Sie in der PaketBlitz-App." to
        "Ваше отправление 4471 будет доставлено сегодня с 13 до 15 часов. Статус можно посмотреть в приложении PaketBlitz.",
    "Reine Info, kein Link, keine Gebühr, keine Bitte um Daten. Wer unsicher ist, schaut einfach selbst in der App nach." to
        "Только информация: ни ссылки, ни сбора, ни просьбы о данных. Если сомневаешься — просто проверь в приложении сам.",
    "Ihr Kontoauszug für November ist da" to
        "Ваша выписка за ноябрь готова",
    "Guten Tag Frau Lehmann,\n\nIhr Kontoauszug steht in Ihrem Online-Banking bereit. Melden Sie sich wie gewohnt in der App an.\n\nHinweis: Wir senden Ihnen niemals Links zur Anmeldung." to
        "Здравствуйте, Анна Сергеевна!\n\nВаша выписка доступна в онлайн-банке. Войдите в приложение как обычно.\n\nВажно: мы никогда не присылаем ссылки для входа.",
    "Persönliche Anrede, die echte Domain und kein Link. Die Bank schickt dich in die App, die du selbst öffnest. So sieht seriöse Kommunikation aus." to
        "Личное обращение, настоящий домен и никакой ссылки. Банк направляет тебя в приложение, которое ты открываешь сам. Так выглядит честная коммуникация.",
    "Ihr Freigabecode lautet 482913. Geben Sie ihn niemals weiter. Wir rufen Sie nie an, um danach zu fragen." to
        "Ваш код подтверждения: 482913. Никому его не сообщайте. Мы никогда не звоним, чтобы узнать его.",
    "Echt, wenn du gerade selbst eine Anmeldung oder Überweisung gestartet hast. Kommt so ein Code, ohne dass du etwas getan hast, kennt vielleicht jemand dein Passwort: dann sofort ändern." to
        "Настоящее, если ты только что сам начал вход или перевод. Если такой код пришёл без твоих действий, возможно, кто-то знает твой пароль — сразу смени его.",
    "bestellung@shopnova.de" to
        "zakaz@shopnova.ru",
    "Bestellbestätigung #20931" to
        "Подтверждение заказа № 20931",
    "Hallo Jonas,\n\ndanke für deine Bestellung:\n1× Bluetooth-Kopfhörer – 39,99 €\n\nWir melden uns, sobald das Paket unterwegs ist." to
        "Привет, Илья!\n\nСпасибо за заказ:\n1× Bluetooth-наушники — 2 990 ₽\n\nМы сообщим, как только посылка будет в пути.",
    "Passt zu einer Bestellung, die du gerade aufgegeben hast: richtiger Name, echte Domain, kein Handlungsdruck. Bei Zweifeln im Kundenkonto nachsehen." to
        "Совпадает с заказом, который ты только что сделал: правильное имя, настоящий домен, никакого давления. Если сомневаешься — проверь в личном кабинете.",
    "news@kinora.de" to
        "news@kinora.ru",
    "Neue Folgen deiner Lieblingsserie sind da 🍿" to
        "Новые серии твоего любимого сериала уже здесь 🍿",
    "Hallo Jonas,\n\nab heute kannst du Staffel 3 streamen. Viel Spaß!\n\nNewsletter abbestellen: in den Kontoeinstellungen" to
        "Привет, Илья!\n\nС сегодняшнего дня можно смотреть 3-й сезон. Приятного просмотра!\n\nОтписаться от рассылки: в настройках аккаунта",
    "Ein normaler Newsletter: keine Daten gefragt, kein Druck, keine Drohung. Selbst wenn du darauf nicht reagierst, passiert nichts." to
        "Обычная рассылка: данные не запрашивают, не торопят, не угрожают. Даже если ты на неё не ответишь, ничего не случится.",
    "Praxis Dr. Weber" to
        "Клиника доктора Вебера",
    "Erinnerung: Ihr Termin ist am Donnerstag um 10:30 Uhr. Absagen bitte telefonisch." to
        "Напоминаем: ваш приём в четверг в 10:30. Отменить запись можно по телефону.",
    "Eine Terminerinnerung ohne Link und ohne Bitte um Daten. Wenn du tatsächlich einen Termin hast, ist das ganz normal." to
        "Напоминание о приёме без ссылки и без просьбы о данных. Если у тебя действительно назначен приём, это совершенно нормально.",
    "anna.schulz@lindner-druck.de" to
        "anna.schulz@lindner-print.ru",
    "Folien für Montag" to
        "Слайды на понедельник",
    "Hi,\n\nanbei wie besprochen die Folien für das Meeting am Montag. Sag Bescheid, wenn du noch Änderungen hast.\n\nLG Anna\n\n📎 Praesentation_Montag.pptx" to
        "Привет!\n\nКак договаривались, прикрепляю слайды для встречи в понедельник. Напиши, если нужно что-то поправить.\n\nАнна\n\n📎 Prezentaciya_ponedelnik.pptx",
    "Eine Kollegin von der Firmenadresse schickt einen Anhang, den ihr vorher abgesprochen habt. Erwartet und passend, also echt. Bei Zweifeln kurz nachfragen." to
        "Коллега с корпоративного адреса присылает вложение, о котором вы договорились заранее. Ожидаемо и уместно — значит, настоящее. Если сомневаешься, просто спроси.",
    "rechnung@meinmobil.de" to
        "schet@moymobil.ru",
    "Ihre Rechnung für Dezember" to
        "Ваш счёт за декабрь",
    "Guten Tag Herr Yilmaz,\n\nIhre Rechnung über 24,99 € wird wie gewohnt am 5. abgebucht. Sie müssen nichts weiter tun." to
        "Здравствуйте, Тимур Ринатович!\n\nСумма 590 ₽ будет списана, как обычно, 5-го числа. Вам ничего не нужно делать.",
    "Der übliche Betrag, persönliche Anrede, kein Link zum Bezahlen. „Sie müssen nichts tun“ ist das Gegenteil von Phishing-Druck." to
        "Обычная сумма, личное обращение, никакой ссылки для оплаты. «Вам ничего не нужно делать» — полная противоположность фишинговому давлению.",
    "Passwort zurücksetzen" to
        "Сброс пароля",
    "Hallo,\n\ndu hast gerade angefordert, dein Passwort zurückzusetzen. Der Link ist 15 Minuten gültig. Warst du das nicht, ignoriere diese Mail.\n\n[Passwort zurücksetzen]" to
        "Привет!\n\nТы только что запросил сброс пароля. Ссылка действует 15 минут. Если это был не ты, просто проигнорируй письмо.\n\n[Сбросить пароль]",
    "Echt, weil du kurz vorher selbst auf „Passwort vergessen“ getippt hast und die Domain stimmt. Kommt so eine Mail ohne dein Zutun, einfach ignorieren." to
        "Настоящее, потому что ты сам только что нажал «Забыли пароль?», и домен правильный. Если такое письмо пришло без твоих действий — просто проигнорируй его.",
    "Lena 🌻" to
        "Лена 🌻",
    "Bin 10 Minuten später, Zug hat Verspätung 🙈" to
        "Опоздаю на 10 минут, поезд задерживается 🙈",
    "Ein bekannter, gespeicherter Kontakt, keine Bitte um Geld oder Daten. Ganz normaler Alltag." to
        "Знакомый, сохранённый контакт, никаких просьб о деньгах или данных. Обычная повседневная жизнь.",
    "trainer@tsv-musterhausen.de" to
        "trener@fk-primernoe.ru",
    "Training fällt morgen aus" to
        "Завтра тренировки не будет",
    "Hallo zusammen,\n\nwegen der Hallensanierung fällt das Training morgen aus. Nächste Woche geht es normal weiter.\n\nSportliche Grüße\nTom" to
        "Всем привет!\n\nИз-за ремонта зала завтра тренировки не будет. На следующей неделе всё как обычно.\n\nСпортивный привет,\nТимофей",
    "Eine Info aus deinem Verein ohne Link, Anhang oder Bitte. Hier will niemand etwas von dir." to
        "Сообщение из твоей секции без ссылки, вложения или просьбы. Тут никому ничего от тебя не нужно.",
    "versand@shopnova.de" to
        "dostavka@shopnova.ru",
    "Deine Bestellung ist unterwegs 📦" to
        "Твой заказ в пути 📦",
    "Hallo Jonas,\n\ndeine Bestellung #20931 wurde versendet. Die Sendungsverfolgung findest du in deinem Kundenkonto." to
        "Привет, Илья!\n\nТвой заказ № 20931 отправлен. Отслеживание — в личном кабинете.",
    "Gleiche Bestellnummer wie in der Bestätigung, echte Domain, und für die Sendungsverfolgung geht es ins Kundenkonto statt über einen fremden Link." to
        "Тот же номер заказа, что и в подтверждении, настоящий домен, а отслеживание — в личном кабинете, а не по чужой ссылке.",
)
