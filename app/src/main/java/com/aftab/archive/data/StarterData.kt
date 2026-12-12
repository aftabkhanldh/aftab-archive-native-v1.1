package com.aftab.archive.data

object StarterData {
    val categories = listOf(
        "Quantum Physics",
        "Cosmology & Singularity",
        "Philosophy & Existence",
        "Neuroscience & Consciousness",
        "Human Psychology",
        "Artificial Intelligence",
        "Religion, Belief & Reality",
        "My Own Theories & Thoughts"
    )

    val statuses = listOf(
        "Research-backed",
        "Personal perspective",
        "Hypothesis",
        "Open question",
        "Speculation"
    )

    val galleryCategories = listOf(
        "All",
        "Cosmology",
        "Quantum Physics",
        "Neuroscience",
        "Evolution & Life",
        "God & Philosophy",
        "AI & Consciousness"
    )

    val books = listOf(
        BookRef(
            title = "A Brief History of Time",
            author = "Stephen Hawking",
            domainEn = "Cosmology",
            domainHi = "ब्रह्मांड विज्ञान",
            noteEn = "The timeless gateway to spacetime, black holes, entropy, and the no-boundary universe.",
            noteHi = "स्पेसटाइम, ब्लैक होल, एन्ट्रॉपी और 'नो-बाउंड्री' ब्रह्मांड को समझने की कालजयी पुस्तक।"
        ),
        BookRef(
            title = "Cosmos",
            author = "Carl Sagan",
            domainEn = "Science & Wonder",
            domainHi = "विज्ञान व विस्मय",
            noteEn = "Seeing science not as dry formulas, but as deep humility and poetry before the cosmos.",
            noteHi = "विज्ञान को केवल सूत्रों नहीं, बल्कि ब्रह्मांड के प्रति गहरी विनम्रता और कविता की तरह देखने की किताब।"
        ),
        BookRef(
            title = "The Myth of Sisyphus",
            author = "Albert Camus",
            domainEn = "Existentialism",
            domainHi = "अस्तित्ववाद",
            noteEn = "A manifesto for living with lucidity and defiance inside a silent, absurd universe.",
            noteHi = "बेतुके (Absurd) ब्रह्मांड में बिना झूठे सहारों के साहस और जागरूकता के साथ जीने का घोषणापत्र।"
        ),
        BookRef(
            title = "Thinking, Fast and Slow",
            author = "Daniel Kahneman",
            domainEn = "Human Psychology",
            domainHi = "मानव मनोविज्ञान",
            noteEn = "Exposing the hidden cognitive shortcuts and biases between System 1 and System 2 thinking.",
            noteHi = "मानव मस्तिष्क के System 1 और System 2 पूर्वाग्रहों को उजागर करने वाला मौलिक शोध।"
        ),
        BookRef(
            title = "The Demon-Haunted World",
            author = "Carl Sagan",
            domainEn = "Skepticism & Logic",
            domainHi = "संशयवाद व तर्क",
            noteEn = "A candle in the dark — choosing evidence, falsifiability, and critical inquiry over blind dogma.",
            noteHi = "अंधविश्वास के बजाय प्रमाण, तर्क और आलोचनात्मक सोच को चुनने का मार्गदर्शक।"
        ),
        BookRef(
            title = "Determined & Behave",
            author = "Robert Sapolsky",
            domainEn = "Neurobiology",
            domainHi = "न्यूरोबायोलॉजी",
            noteEn = "How biology, hormones, history, and neural wiring shape every human choice down to the millisecond.",
            noteHi = "कैसे जीवविज्ञान, जीन और न्यूरल वायरिंग इंसान के हर निर्णय को सेकंडों पहले आकार देते हैं।"
        ),
        BookRef(
            title = "The Order of Time",
            author = "Carlo Rovelli",
            domainEn = "Quantum Physics",
            domainHi = "क्वांटम भौतिकी",
            noteEn = "Why time is not a universal ticking clock — and how causality melts at the quantum scale.",
            noteHi = "समय कोई सार्वभौमिक घड़ी नहीं है — क्वांटम स्तर पर समय की संरचना कैसे पिघल जाती है।"
        ),
        BookRef(
            title = "Sapiens",
            author = "Yuval Noah Harari",
            domainEn = "Evolution & History",
            domainHi = "विकासवाद व इतिहास",
            noteEn = "How shared fictions, evolutionary wiring, and curiosity lifted Homo sapiens across the planet.",
            noteHi = "कैसे साझा कहानियों, विकासवाद और जिज्ञासा ने होमो सेपियन्स को पृथ्वी पर सबसे प्रभावशाली प्रजाति बनाया।"
        ),
        BookRef(
            title = "Ethics",
            author = "Baruch Spinoza",
            domainEn = "Philosophy & Nature",
            domainHi = "दर्शन व प्रकृति",
            noteEn = "Deus sive Natura — reality itself as one unified, lawful substance without anthropomorphic myths.",
            noteHi = "ईश्वर और प्रकृति की एकता — जहाँ ब्रह्मांड के नियम ही परम यथार्थ हैं।"
        ),
        BookRef(
            title = "Superintelligence",
            author = "Nick Bostrom",
            domainEn = "Artificial Intelligence",
            domainHi = "कृत्रिम बुद्धिमत्ता (AI)",
            noteEn = "Recursive self-improvement, the alignment problem, and humanity's long-term technological horizon.",
            noteHi = "AGI, एलाइनमेंट समस्या और मानवता के दीर्घकालिक भविष्य का गहरा विश्लेषण।"
        )
    )

    val voiceEpisodes = listOf(
        VoiceEpisode(
            id = "v-ep-1",
            title = "The Questions We Inherit",
            category = "Philosophy & Existence",
            duration = "04:18",
            date = "2026-10-10",
            mediaUrl = "",
            mediaType = "audio",
            description = "Aftab Khan · Recorded Reflection",
            transcript = """Bachpan se hamein jawab diye jaate hain — yeh sach hai, woh galat hai, aise jeena hai, us par vishwas karna hai. Lekin koi yeh nahi sikhata ki sawaal kaise poochhna hai.

Jab maine pehli baar systems ko reverse-engineer karna shuru kiya, tab samajh aaya ki jo cheez surface par solid dikhti hai, uske andar hazaaron chhote assumptions chal rahe hote hain. Hamari beliefs bhi bilkul waisi hi hain.

Yeh archive mera revolt nahi hai, meri imaandaari hai. Main un sawaalon ko record kar raha hoon jinke jawab shayad meri poori zindagi mein bhi na milein — par jinhe poochhna band kar dena zinda rehne ka matlab kho dena hai."""
        ),
        VoiceEpisode(
            id = "v-ep-2",
            title = "Silence of the Cosmos & Agnostic Honesty",
            category = "Religion, Belief & Reality",
            duration = "05:42",
            date = "2026-09-26",
            mediaUrl = "",
            mediaType = "audio",
            description = "Aftab Khan · Late Night Audio Note",
            transcript = """Raat ko jab shehar shant hota hai aur aasmaan saaf hota hai, tab ek ajeeb sa sukoon aur ek ajeeb si khamoshi mehsoos hoti hai.

Log poochhte hain: "Agar tum kisi God par blindly believe nahi karte, toh tumhe darr nahi lagta?" Sach bolun toh mujhe us jhoothe comfort se zyada darr lagta hai jo mujhe sach dhoondhne se rok de.

Agnosticism ka matlab yeh nahi ki dil patthar ho gaya hai. Iska matlab hai ki tumhara wonder itna bada hai ki tum use kisi chhote box mein band nahi karna chahte."""
        ),
        VoiceEpisode(
            id = "v-ep-3",
            title = "Why Our Brain Lies To Us Every Day",
            category = "Human Psychology",
            duration = "03:55",
            date = "2026-09-12",
            mediaUrl = "",
            mediaType = "audio",
            description = "Aftab Khan · Mind Notes",
            transcript = """Hamara dimaag sach dhoondhne ke liye evolve nahi hua tha; woh survive karne ke liye evolve hua tha. Jungle mein jhaadi hili toh sher maan kar bhaag jaana safer tha, verify karna nahi.

Aaj bhi wahi purana software hamare andar chal raha hai — biases, tribalism, confirmation bias. Jab hum apni hi thinking ko debug karna shuru karte hain, tab asli growth shuru hoti hai."""
        )
    )

    val fallbackEssays = emptyList<Essay>()
    val fallbackGallery = emptyList<GalleryArtifact>()
}
