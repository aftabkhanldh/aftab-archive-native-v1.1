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

    val heroQuestions = listOf(
        "Big Bang se pehle kya tha, ya \"pehle\" ka matlab hi nahi?",
        "Kya free will sach mein exist karta hai?",
        "Kya Ishwar ek hakikat hai ya insaani kalpana ka sahara?",
        "Kya consciousness dimaag ki paidaaish hai ya universe ka niyam?",
        "Nihilism ke baad insaan apna matlab khud kaise banata hai?"
    )

    val aiSuggestions = listOf(
        "What is nihilism?",
        "Aftab God ke existence par kya sochte hain?",
        "Big Bang se pehle kya tha?",
        "Explain quantum observer paradox",
        "Does free will really exist?"
    )

    val galleryCategories = listOf(
        "All",
        "Cosmology",
        "Quantum Physics",
        "God & Philosophy",
        "Neuroscience",
        "Evolution & Life",
        "AI & Future",
        "Psychology"
    )

    val books = listOf(
        BookRef("A Brief History of Time", "Stephen Hawking", "Cosmology", "Spacetime, black holes, entropy aur \"no-boundary\" universe ko samajhne ka timeless gateway."),
        BookRef("Cosmos", "Carl Sagan", "Science & Wonder", "Science ko sirf formulas nahi, brahmaand ke prati gehri humility aur poetry ki tarah dekhne ki kitaab."),
        BookRef("The Myth of Sisyphus", "Albert Camus", "Existentialism", "Absurd universe mein bina jhoothe saharon ke himmat aur khushi ke saath jeene ka manifesto."),
        BookRef("Thinking, Fast and Slow", "Daniel Kahneman", "Human Psychology", "Insaani dimaag ke System 1 aur System 2 biases ko expose karne wali fundamental research."),
        BookRef("The Demon-Haunted World", "Carl Sagan", "Skepticism & Logic", "Baloney Detection Kit — blind faith ke bajaye evidence aur critical thinking ka candle."),
        BookRef("Free Will", "Sam Harris", "Neuroscience", "Conscious choice, thoughts ke origin aur moral responsibility par sharp philosophical inquiry."),
        BookRef("The Order of Time", "Carlo Rovelli", "Quantum Physics", "Time koi universal ghadi nahi hai — quantum level par samay ka structure kaise pighal jaata hai."),
        BookRef("Superintelligence", "Nick Bostrom", "Artificial Intelligence", "AGI, recursive self-improvement aur humanity ke long-term alignment challenges ka deep analysis."),
        BookRef("Behave", "Robert Sapolsky", "Neuroscience & Evolution", "Ek insaani action se ek second pehle ke neurons se lekar laakhon saal purane evolution tak ka poora hisaab."),
        BookRef("Sapiens", "Yuval Noah Harari", "Evolution & History", "Shared fictions, myths aur bhasha ne kaise Homo sapiens ko dharti ka sabse prabhavshali species banaya.")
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
}
