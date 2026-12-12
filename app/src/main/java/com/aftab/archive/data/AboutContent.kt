package com.aftab.archive.data

data class StoryChapter(
    val number: Int,
    val kicker: String,
    val title: String,
    val paragraphs: List<String>,
    val highlightQuote: String
)

data class LegacyCopy(
    val kicker: String,
    val title: String,
    val body: String,
    val seal: String
)

object AboutContent {
    val credentials = listOf(
        "BSc Computer Science",
        "INTJ · Architect",
        "136 IQ",
        "Hafiz-e-Quran (27 Paara)",
        "Urdu Fokania",
        "Penetration Testing & Malware Analysis",
        "Android · AI · Photography"
    )

    val chaptersHi = listOf(
        StoryChapter(
            number = 1,
            kicker = "अध्याय 1 · उम्र 4–7 · बचपन और सख़्त तालीम",
            title = "मकतब, इबादत और बचपन की तन्हाई",
            paragraphs = listOf(
                "मेरा जन्म एक बेहद मज़हबी घर में हुआ। मेरे अब्बू एक सम्मानित मौलाना थे, मकतब चलाते थे और स्कूल के प्रिंसिपल भी थे। महज़ 4 साल की उम्र से मेरी धार्मिक तालीम और पाँच वक़्त की नमाज़ का सख़्त routine शुरू हो गया था — एक इतने छोटे बच्चे के लिए यह बोझ बहुत भारी था।",
                "जब मैं 6–7 साल का हुआ तो मुझे एक सख़्त मदरसा hostel भेज दिया गया। शाम को जब बाक़ी बच्चे आज़ादी के एक घंटे में खेलते थे, मैं एक ख़ामोश क़ब्रिस्तान के पास अकेला बैठकर अम्मी-अब्बू की तस्वीर सीने से लगाकर रोता रहता था। उस जुदाई और तन्हाई ने बचपन में ही मेरे अंदर एक गहरा सन्नाटा भर दिया था।"
            ),
            highlightQuote = "मैं एक ख़ामोश क़ब्रिस्तान के पास अकेला बैठकर अम्मी-अब्बू की तस्वीर सीने से लगाकर रोता रहता था।"
        ),
        StoryChapter(
            number = 2,
            kicker = "अध्याय 2 · उम्र 10–12 · इल्म और पहला बड़ा झटका",
            title = "सत्ताईस पारे, फ़ोकानिया और अब्बू का जाना",
            paragraphs = listOf(
                "10 से 12 साल की उम्र तक पहुँचते-पहुँचते मैंने उर्दू फ़ोकानिया पूरा कर लिया और क़ुरआन के 27 पारे हिफ़्ज़ कर लिए। जो तिलावत और तालीम लोग उम्र भर में सीखते हैं, मैंने बचपन में ही जिया था — इसलिए आगे चलकर मेरे सवाल कभी नासमझी से नहीं, बल्कि किताबों को क़रीब से जानने के बाद उठे।",
                "लेकिन तभी एक बड़ा झटका लगा — मेरे अब्बू का इंतक़ाल हो गया। रातों-रात घर की छत हिल गई। एक तरफ़ गहरा सदमा था और दूसरी तरफ़ अचानक मिली बिना-लगाम की freedom, जिसे सँभालने वाला कोई नहीं था।"
            ),
            highlightQuote = "मेरे अब्बू का इंतक़ाल हो गया — एक तरफ़ गहरा सदमा था और दूसरी तरफ़ अचानक मिली बिना-लगाम की freedom।"
        ),
        StoryChapter(
            number = 3,
            kicker = "अध्याय 3 · पंजाब · अँधेरा और ख़ुद के दम पर वापसी",
            title = "3 साल का नशा, ठोकरें और ख़ुद को बनाना",
            paragraphs = listOf(
                "पंजाब आकर उस बेकाबू freedom का मैंने ग़लत इस्तेमाल किया और धीरे-धीरे एक भयानक 3 साल के severe addiction और शराब के अँधेरे में गिरता चला गया — एक वक़्त ऐसा भी आया जब मेरी जान पर बन आई थी।",
                "फिर भी उस तूफ़ान के बीच मैंने किसी के आगे हाथ नहीं फैलाया। मैंने ख़ुद के दम पर mobile repair, phone flashing और financial work सीखा, ख़ुद कमाकर अपनी BSc Computer Science की पढ़ाई पूरी की। लेकिन ज़माने ने कभी मेरे ज़ख़्म या survival की लड़ाई नहीं देखी — लोगों ने हमेशा मेरी तुलना मेरे मौलाना अब्बू से की और मेरी पीठ पीछे कड़वे तानों से मुझे नापते रहे।"
            ),
            highlightQuote = "ज़माने ने कभी मेरे ज़ख़्म या survival की लड़ाई नहीं देखी — पीठ पीछे कड़वे तानों से मुझे नापते रहे।"
        ),
        StoryChapter(
            number = 4,
            kicker = "अध्याय 4 · INTJ दिमाग़ · पैटर्न और कड़वा सच",
            title = "कोड, इंसान और कुदरत का असली समीकरण",
            paragraphs = listOf(
                "जब मैं cybersecurity, penetration testing और malware analysis में उतरा, तो मैंने अपने INTJ (136 IQ) दिमाग़ को पहली बार सही मायने में समझा। टूटे हुए system को अंदर से पढ़ते-पढ़ते मुझे इंसान के व्यवहार और कुदरत के छुपे हुए patterns भी साफ़ दिखने लगे।",
                "इवोल्यूशन, साइंस और समाज को क़रीब से देखने पर कई मीठे भ्रम टूट गए: कुदरत ने ऊपर से कोई नैतिक किताब लिखकर नहीं भेजी, और ज़्यादातर रिश्तों व उम्मीदों के पीछे — चाहे वह माँ-बाप के अधूरे सपने हों, इज़्ज़त हो या बुढ़ापे का सहारा — कहीं न कहीं need और एक अनकहा सौदा काम करता है। जब आप यह pattern देख लेते हैं, तो झूठे नक़ाब पहनना मुमकिन नहीं रहता।"
            ),
            highlightQuote = "जब आप यह pattern देख लेते हैं, तो झूठे नक़ाब पहनना मुमकिन नहीं रहता।"
        ),
        StoryChapter(
            number = 5,
            kicker = "अध्याय 5 · एक इकलौता सच · मेरी माँ",
            title = "जहाँ मेरे सारे ठंडे सिद्धांत हार गए",
            paragraphs = listOf(
                "लेकिन मेरी हर ठंडी theory एक इंसान के सामने आकर टूट गई — मेरी माँ। जिस दिमाग़ ने मान लिया था कि दुनिया में हर रिश्ता सिर्फ़ need पर चलता है, मेरी माँ उस हर हिसाब-किताब से बाहर थीं।",
                "जब 3 साल का जानलेवा addiction मुझे मौत के मुँह तक ले गया था, तब मैंने ख़ुद उन्हें ठीक से समझा नहीं और उन्हें सिर्फ़ तकलीफ़ ही दी — फिर भी उन्होंने बिना किसी शर्त, बिना किसी सौदे के मेरा हर ज़ख़्म झेला और मुझे मौत से वापस खींच लाईं। कोई logic, कोई philosophy उस ख़ामोश मोहब्बत का क़र्ज़ कभी नहीं चुका सकती।"
            ),
            highlightQuote = "उन्होंने बिना किसी शर्त, बिना किसी सौदे के मेरा हर ज़ख़्म झेला और मुझे मौत से वापस खींच लाईं।"
        ),
        StoryChapter(
            number = 6,
            kicker = "अध्याय 6 · सुकून बनाम शोर · सुकरात और मैकियावेली",
            title = "कमरे की ख़ामोशी और ज़माने का पुराना दस्तूर",
            paragraphs = listOf(
                "आज मैं एक introvert की तरह ज़्यादातर अपने कमरे की ख़ामोशी में रहता हूँ, बाहर निकलता तक नहीं, बस अपने काम और सोच में डूबा रहता हूँ। मैंने अंधे विश्वास के बजाय अपने दिमाग़ और सबूत से चलना चुना — फिर भी बाहर लोगों की ज़ुबान पर मेरे बारे में तरह-तरह की बातें चलती रहती हैं।",
                "शायद ज़माने का दस्तूर ही पुराना है: सुकरात हो या मैकियावेली, दुनिया ने कभी उस इंसान को सुकून से नहीं छोड़ा जो भीड़ से अलग सोचता है, पैटर्न पढ़ लेता है और सवाल उठाने की हिम्मत रखता है।"
            ),
            highlightQuote = "सुकरात हो या मैकियावेली, दुनिया ने कभी उस इंसान को सुकून से नहीं छोड़ा जो पैटर्न पढ़ लेता है और सवाल उठाने की हिम्मत रखता है।"
        ),
        StoryChapter(
            number = 7,
            kicker = "अध्याय 7 · Break. Learn. Rebuild.",
            title = "तोड़ो, सीखो, फिर से बनाओ: The Aftab Archive",
            paragraphs = listOf(
                "बचपन की वह तन्हाई, 27 पारे की याददाश्त, नशे से लौटकर ज़िंदा बचना, माँ की दुआ और मोहब्बत, system को hack करके समझना, और ब्रह्मांड को लेकर मन में उठने वाले अनगिनत सवाल — इन सबको मैंने शोर से लड़ने में बर्बाद नहीं किया।",
                "मैंने उन्हें एक ज़िंदा आर्काइव में ढाल दिया — The Aftab Archive। ताकि जब मैं रहूँ या न रहूँ, यहाँ आने वाला हर खोजी ईमानदारी से सोचना, सवाल पूछना और सच के क़रीब जाना सीख सके। Break. Learn. Rebuild."
            ),
            highlightQuote = "मैंने उन्हें एक ज़िंदा आर्काइव में ढाल दिया — The Aftab Archive। Break. Learn. Rebuild."
        )
    )

    val chaptersEn = listOf(
        StoryChapter(
            number = 1,
            kicker = "CHAPTER 1 · AGE 4–7 · CHILDHOOD & DISCIPLINE",
            title = "Childhood, Maktab & Strict Discipline",
            paragraphs = listOf(
                "I grew up in a deeply religious home where my father was a respected Maulana, a maktab teacher, and a school principal. Strict discipline and five-times-a-day namaz started when I was just four — an overwhelming routine for a child that small.",
                "By six or seven, I was sent away to a strict madrasa hostel. While other children ran out to play during their single evening hour of freedom, I sat alone near a quiet graveyard, holding my parents' photograph and crying in silence."
            ),
            highlightQuote = "I sat alone near a quiet graveyard, holding my parents' photograph and crying in silence."
        ),
        StoryChapter(
            number = 2,
            kicker = "CHAPTER 2 · AGE 10–12 · SCRIPTURE & LOSS",
            title = "27 Paara, Fokania & Losing Abbu",
            paragraphs = listOf(
                "By age 10 to 12, I had completed Urdu Fokania and memorized 27 Paara of the Quran. That matters to me because my later questions never came from ignorance — they came from living intimately inside scripture.",
                "Soon after, my father passed away, shattering everything overnight. Deep grief collided with sudden, unguided freedom, leaving nobody to steady a boy who had just lost his anchor."
            ),
            highlightQuote = "My father passed away, shattering everything overnight."
        ),
        StoryChapter(
            number = 3,
            kicker = "CHAPTER 3 · PUNJAB · THE ABYSS & SURVIVAL",
            title = "Punjab, Three Years in the Abyss & Rebuilding Alone",
            paragraphs = listOf(
                "Moving to Punjab, I misused that sudden freedom and spiraled into a brutal three-year battle with severe drug addiction and alcohol that nearly cost me my life.",
                "Yet even while fighting that darkness, I stood on my own two feet — learning mobile hardware repair, phone flashing, and financial work, self-funding my BSc Computer Science. Society only measured me harshly against my revered Maulana father and judged me behind my back without ever seeing the scars or the fight to survive."
            ),
            highlightQuote = "Society measured me harshly against my Maulana father without ever seeing the scars or the fight to survive."
        ),
        StoryChapter(
            number = 4,
            kicker = "CHAPTER 4 · INTJ MIND · PATTERNS & REALITY",
            title = "The Pattern Observer & Nature's Raw Equation",
            paragraphs = listOf(
                "Diving into cybersecurity, penetration testing, and malware analysis sharpened my INTJ (136 IQ) pattern-reading mind. Studying broken code, evolution, nature, and human behavior stripped away comforting illusions.",
                "Nature writes no moral script, and most human expectations — even around pride, imposed dreams, or future security — quietly revolve around need and unspoken bargains. Once you see through those patterns, wearing shallow social scripts becomes impossible."
            ),
            highlightQuote = "Once you see through those patterns, wearing shallow social scripts becomes impossible."
        ),
        StoryChapter(
            number = 5,
            kicker = "CHAPTER 5 · THE ONE EXCEPTION · MY MOTHER",
            title = "The One Exception: My Mother",
            paragraphs = listOf(
                "Every cold theory I built broke before one person: meri Maa. Even for a mind convinced that every bond runs only on need, my mother stood completely outside that equation.",
                "When three years of deadly addiction dragged me to the edge of death — even when I failed to understand her and only ended up hurting her — she absorbed every wound without condition and pulled me back from death itself. No philosophy or logic can ever repay that quiet, selfless love."
            ),
            highlightQuote = "She absorbed every wound without condition and pulled me back from death itself."
        ),
        StoryChapter(
            number = 6,
            kicker = "CHAPTER 6 · SOLITUDE · SOCRATES & MACHIAVELLI",
            title = "Solitude Behind Closed Doors — Socrates & Machiavelli",
            paragraphs = listOf(
                "Today I live quietly as an introvert, rarely even stepping outside my room, refusing blind dogma to live by evidence and my own mind. Yet whispers and misjudgment still follow me from crowds that fear independent thought.",
                "History keeps one ancient rule from Socrates to Machiavelli: the world has never understood or left in peace anyone who sees patterns clearly and dares to question."
            ),
            highlightQuote = "From Socrates to Machiavelli, the world has never left in peace anyone who sees patterns clearly and dares to question."
        ),
        StoryChapter(
            number = 7,
            kicker = "CHAPTER 7 · BREAK. LEARN. REBUILD.",
            title = "Break. Learn. Rebuild: The Aftab Archive",
            paragraphs = listOf(
                "I turned childhood solitude, 27 Paara memory, surviving addiction, Maa's grace, breaking software systems, and cosmic curiosity into something built to outlive social noise.",
                "Instead of fighting the crowd, I built The Aftab Archive — so any curious mind who arrives after me can question honestly, think clearly, and rebuild stronger. Break. Learn. Rebuild."
            ),
            highlightQuote = "Instead of fighting the crowd, I built The Aftab Archive. Break. Learn. Rebuild."
        )
    )

    val shayariHi = listOf(
        "कमरे की ख़ामोशी में भी लोगों को मेरी आहट चुभती रही,",
        "मैं भीड़ से अलग क्या चला, हर ज़ुबान पर मेरी कहानी बदलती रही।",
        "सत्ताईस पारों की तिलावत से लेकर ब्रह्मांड के सवालों तक,",
        "हर रिश्ता ज़रूरत का सौदा लगा — बस एक माँ थी, जो मौत के मुँह से मुझे खींच लाई।",
        "मैकियावेली हो या सुकरात, इस दुनिया का दस्तूर पुराना है —",
        "जो पैटर्न पढ़ ले और सवाल उठा दे, उसे ज़माना कभी चैन से जीने नहीं देता।"
    )

    val shayariEn = listOf(
        "Even behind closed doors, my silence unsettled the crowd;",
        "I only stepped off their script, yet every tongue rewrote my name.",
        "From twenty-seven chapters of memorized scripture to the edge of the cosmos,",
        "Every bond looked like a bargain of need — except one mother, who pulled me back from death itself.",
        "From Socrates to Machiavelli, history keeps one ancient rule:",
        "The world never forgives the solitary mind that sees too clearly and dares to question."
    )

    val legacyHi = LegacyCopy(
        kicker = "DIGITAL LEGACY · AFTERLIFE OF A MIND",
        title = "जिस दिन मैं नहीं रहूँगा, ये दिमाग़ फिर भी साँस लेगा।",
        body = "एक दिन ये जिस्म ख़ामोश हो जाएगा और उसी तारों की धूल में मिल जाएगा जहाँ से आया था — और ज़माना फिर भी वही पुराना शोर मचाता रहेगा। लेकिन ख़याल जिस्म के साथ नहीं मरते। मैंने ये Archive किसी temporary algorithm या social media की तालियों के लिए नहीं बनाया। यहाँ लिखा हर सवाल, हर निबंध और हर सच इस तरह महफ़ूज़ है कि मेरे जाने के कई दशक बाद भी, जब कोई अकेला दिमाग़ रात के सन्नाटे में ज़िंदगी, ब्रह्मांड और वजूद के मायने ढूँढेगा — तो उसे यहाँ मेरी आवाज़ और मेरा नज़रिया ज़िंदा मिलेगा।",
        seal = "“जिस्म फ़ानी है, सवाल अमर हैं।” — Aftab Khan"
    )

    val legacyEn = LegacyCopy(
        kicker = "DIGITAL LEGACY · AFTERLIFE OF A MIND",
        title = "Built to Outlive Its Creator.",
        body = "One day this body will fall silent and return to the stardust it was borrowed from — while the crowd keeps chasing noise. Thoughts do not have to die with the brain that sparked them. This archive was never built for fleeting algorithms or applause. Every essay, scar, and question preserved here is an enduring vessel — so decades after I am gone, whenever a solitary mind searches for truth in the dark, a piece of my consciousness will still be awake here.",
        seal = "“Flesh fades. Questions remain.” — Aftab Khan"
    )
}
