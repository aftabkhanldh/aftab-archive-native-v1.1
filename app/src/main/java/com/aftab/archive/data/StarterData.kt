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
        "AI & Future",
        "Psychology"
    )

    val essays = listOf(
        Essay(
            id = "burden-of-proof-god",
            isUniversal = true,
            title = "The Burden of Proof: Ishwar, Agnosticism aur Brahmaand ki Khamoshi",
            category = "Religion, Belief & Reality",
            status = "Personal perspective",
            date = "2026-10-12",
            description = "Main agnostic kyun hoon — divine hiddenness, scientific skepticism aur bina upar wale script ke zindagi jeene ki azaadi.",
            credit = "Reference: Bertrand Russell — Why I Am Not a Christian; Carl Sagan — The Demon-Haunted World; Richard Dawkins — The God Delusion",
            body = """Main ek agnostic hoon. Kai din mera jhukaav atheism ki taraf hota hai, lekin main 100% absolute certainty ka daawa nahi karta — kyunki kisi universal negative ko prove karna logically impossible hai.

Ishwar ka sawaal insaani dimaag ka sabse bada sawaal hai. Agar koi all-powerful, all-knowing creator sach mein exist karta hai, toh uski existence sabse zaroori sach hona chahiye. Aur agar nahi karta, toh is vishwas ne insaani itihaas ko jitna khoobsurat banaya hai, usse kahin zyada khooni aur mehdood bhi banaya hai.

Phir main is par sawaal kyun uthata hoon? Kyunki "Burden of Proof" hamesha us par hota hai jo extraordinary claim karta hai. Bertrand Russell ne apni mashhoor Teapot analogy mein kaha tha: agar main kahoon ki Earth aur Mars ke beech ek chhoti si china-clay ki teapot ghoom rahi hai jise koi telescope nahi dekh sakta, toh tum par zimmedari nahi hai ki tum use galat saabit karo — zimmedari mujh par hai ki main saboot doon.

Is brahmaand ko dekho. 13.8 arab saal purana, arabon galaxies, black holes, aur physics ke thande, impartial niyam. Agar ek loving creator chahta ki har insaan use pehchaane, toh uske saboot itne chhupe hue kyun hote? Philosophy mein ise "Argument from Divine Hiddenness" kehte hain.

Main apni zindagi aise jeeta hoon jaise koi supernatural intervention nahi aane wala. Apni galtiyon, apni seekh aur apni zimmedari ka bojh main khud uthata hoon. Mere liye agnosticism kamzori nahi, intellectual honesty hai: jahan saboot nahi hai, wahan aankh band karke "haan" kehne se behtar hai imaandaari se kehna — "Main nahi jaanta, isliye main khojunga.""""
        ),
        Essay(
            id = "before-the-big-bang",
            isUniversal = true,
            title = "Big Bang se Pehle Kya Tha? — The Illusion of \"Before\"",
            category = "Cosmology & Singularity",
            status = "Hypothesis",
            date = "2026-10-08",
            description = "Jab space aur time khud Big Bang ke saath shuru hue, toh \"pehle\" shabd ka kya matlab bachta hai?",
            credit = "Reference: Stephen Hawking — A Brief History of Time; Alan Guth — The Inflationary Universe; Carlo Rovelli — The Order of Time",
            body = """Hum aksar poochhte hain: "Big Bang se pehle kya tha?" Sunne mein yeh bilkul seedha sawaal lagta hai, kyunki hamara dimaag har ghatna ko cause-and-effect aur linear time mein dekhne ka aadi hai.

Lekin Einstein ki General Relativity hamein ek ajeeb sach dikhati hai: space aur time alag-alag cheezein nahi hain, balki ek hi fabric — spacetime — ke do hisse hain. Agar time khud universe ke saath paida hua, toh "Big Bang se pehle" poochhna bilkul waise hi hai jaise poochhna — "North Pole ke north mein kya hai?"

Stephen Hawking aur James Hartle ne "No-Boundary Proposal" diya tha. Unke hisaab se shuruaati universe mein time ek spatial dimension ki tarah behave karta tha — yani koi sharp starting edge ya singularity border tha hi nahi, bilkul Earth ke surface ki tarah jo finite hai par uska koi kinara nahi.

Doosri taraf, Alan Guth ki Cosmic Inflation theory aur modern Quantum Cosmology suggest karti hai ki shayad hamara Big Bang ek "false vacuum" ya quantum fluctuation se nikla ek bubble hai — aur aise anant bubbles (multiverse) lagataar ban rahe ho sakte hain.

Asli baat yeh hai: abhi hamare paas Quantum Gravity ki complete theory nahi hai. Aur imaandaar science ka pehla usool yahi hai — "hum abhi nahi jaante" kehna haar nahi, balki agli badi discovery ka darwaza hai."""
        ),
        Essay(
            id = "nihilism-blank-canvas",
            isUniversal = true,
            title = "Nihilism: Ek Khali Canvas, Ant Nahi",
            category = "Philosophy & Existence",
            status = "Personal perspective",
            date = "2026-10-03",
            description = "Cosmic meaninglessness ko depression nahi, radical freedom ki tarah samajhna.",
            credit = "Reference: Friedrich Nietzsche — Thus Spoke Zarathustra; Albert Camus — The Myth of Sisyphus; Viktor Frankl — Man's Search for Meaning",
            body = """Aam bhasha mein nihilism ka matlab samajh liya jaata hai: "Kuch bhi matter nahi karta, sab bekaar hai." Lekin yeh Friedrich Nietzsche ki philosophy ka bilkul adhoora aur galat interpretation hai.

Nietzsche ne nihilism ko ek manzil nahi, ek crisis kaha tha — woh mod jab insaani sabhyata ke purane, udhaar liye hue values tootne lagte hain. Jab usne likha "God is dead", toh woh khushi nahi mana raha tha; woh warn kar raha tha ki ab insaan ko apne values khud ghadne honge, warna woh khokhlapan mein doob jayega.

Albert Camus ne iska sabse khoobsurat jawab "The Myth of Sisyphus" mein diya. Sisyphus ko saza mili ki woh ek bhari patthar ko pahaad ki choti tak dhakele, jahan se woh har baar neeche ludhak jaata. Koi cosmic reward nahi, koi final victory nahi. Phir bhi Camus likhta hai: "One must imagine Sisyphus happy." Kyunki jis pal insaan is absurdity ko aankhon mein aankhein daal kar accept kar leta hai, usi pal woh azaad ho jaata hai.

Mera personal perspective bilkul clear hai: agar universe silent hai aur upar se koi fixed purpose assign nahi kiya gaya, toh yeh darrne ki nahi, jashn manane ki baat hai. Iska matlab hai ki tumhara canvas khali hai. Tum apni curiosity, apni kindness, apne art aur apne sawaalon se khud meaning bana sakte ho.

Yeh archive mere liye wahi "meaning banane" ka ek zinda saboot hai."""
        ),
        Essay(
            id = "why-do-we-exist",
            isUniversal = true,
            title = "Hum Kyun Exist Karte Hain? — Stardust Examining Itself",
            category = "Philosophy & Existence",
            status = "Open question",
            date = "2026-09-29",
            description = "13.8 arab saal ke brahmaand mein 3 lakh saal purana insaan — aur uska sabse ziddi sawaal: \"Kyun?\"",
            credit = "Reference: Carl Sagan — Cosmos; Lawrence Krauss — A Universe from Nothing",
            body = """Universe lagbhag 13.8 billion saal purana hai. Homo sapiens is stage par sirf 3 lakh saal pehle aaye hain. Agar poore brahmaand ki umr ko ek saal ke calendar mein badal diya jaaye, toh poora insaani itihaas 31 December ki raat 11:59:59 ke aakhiri pal mein simat jaata hai.

Phir bhi hum aasmaan ki taraf dekh kar poochhte hain: "Hum kyun hain?"

Carl Sagan ne apni legendary book "Cosmos" mein likha tha: "We are a way for the cosmos to know itself." Yeh sirf poetry nahi, literal astrophysics hai. Hamare khoon ka iron, hamare DNA ka carbon aur hamare dimaag ka oxygen un puraane taaron ke core mein bana tha jo arabon saal pehle supernova ban kar phate the.

Is sawaal ke do extreme jawab diye jaate hain, aur mujhe dono adhure lagte hain:
Pehla — "Poora universe sirf insaan ke liye banaya gaya hai." Yeh hamara ego aur confirmation bias hai.
Doosra — "Hum sirf meaningless chemical accidents hain." Yeh bhi galat hai, kyunki jo chemical arrangement Beethoven ka music, Einstein ki relativity aur mohabbat ko mehsoos kar sake, woh "sirf" kuch nahi hota.

Sach kahin beech mein hai: hum na brahmaand ke maalik hain, na kachra. Hum woh rare consciousness hain jo universe ko uska hi chehra aaine mein dikha rahi hai."""
        ),
        Essay(
            id = "free-will-illusion",
            isUniversal = false,
            title = "Free Will: Dimaag ka Faisla ya Tumhara Faisla?",
            category = "Neuroscience & Consciousness",
            status = "Hypothesis",
            date = "2026-09-22",
            description = "Benjamin Libet ke experiment se Sam Harris aur Robert Sapolsky tak — kya hum sach mein apne thoughts chunte hain?",
            credit = "Reference: Benjamin Libet — Mind Time; Sam Harris — Free Will; Robert Sapolsky — Determined",
            body = """Ek chhota sa experiment abhi try karo. Apni aankhein band karo aur agle 10 second tak apne agle khayal ka intezaar karo. Dhyaan do: kya tumne us khayal ko choose kiya tha, ya woh bas kahin andhere se tumhari consciousness mein ubhar aaya?

1983 mein neuroscientist Benjamin Libet ne EEG ke zariye logon ke brain activity ko measure kiya jab unhe apni marzi se ek button dabana tha. Result chaunka dene wala tha: brain ka "readiness potential" — yani action ki unconscious taiyari — insaan ko conscious decision ka ehsaas hone se lagbhag 300 se 500 milliseconds pehle hi start ho chuka tha.

Matlab tumhara brain pehle faisla leta hai, aur tumhara conscious "Main" baad mein ek kahani banata hai ki "maine yeh chuna".

Sam Harris is par kehte hain ki agar tum yeh bhi nahi chun sakte ki tumhara agla khayal kya hoga, toh absolute free will ek illusion hai. Lekin Libet ne ek interesting nuance diya tha — "Free Won't": shayad hum impulse ko paida na kar sakein, par hum use consciously rokne (veto karne) ki shamta rakhte hain.

Chahe free will poori tarah illusion ho ya partial reality, is baat ko samajhna hamein zyada compassionate banata hai — kyunki har insaan apne genes, environment aur neural wiring ka nateeja hai."""
        ),
        Essay(
            id = "quantum-observer-paradox",
            isUniversal = false,
            title = "Quantum Observer Paradox: Kya Dekhne se Reality Badalti Hai?",
            category = "Quantum Physics",
            status = "Research-backed",
            date = "2026-09-14",
            description = "Double-slit experiment, wave function collapse aur popular pop-science myths ki sachai.",
            credit = "Reference: Richard Feynman — QED; Carlo Rovelli — Helgoland; Sean Carroll — Something Deeply Hidden",
            body = """Internet par Quantum Physics ke naam par sabse bada confusion yeh failaya gaya hai ki "insaan ki consciousness reality ko create karti hai". Chalo is myth aur asli physics ke beech ki lakeer saaf karte hain.

Double-slit experiment mein jab electrons ko do slits se guzara jaata hai aur koi detector nahi hota, toh woh ek wave ki tarah interference pattern banate hain. Lekin jaise hi aap yeh measure karne ke liye detector lagate hain ki electron kis slit se gaya, interference pattern gayab ho jaata hai aur electron ek particle ki tarah behave karta hai.

Yahan "Observer" ka matlab koi chetan insaan, aatma ya dimaag nahi hota! Physics mein observer ka matlab koi bhi physical interaction (jaise ek photon ka electron se takrana) hai jo system ke saath information exchange karta hai. Ise Decoherence kehte hain.

Richard Feynman ne kaha tha ki double-slit experiment quantum mechanics ka central mystery hai. Carlo Rovelli ki Relational Quantum Mechanics kehti hai ki cheezon ki properties absolute nahi hotin — woh sirf tab exist karti hain jab do systems ek doosre se interact karte hain.

Reality solid bricks se nahi bani; woh interactions aur probabilities ke jaal se bani hai. Aur is sach ko samajhne ke liye hamein mysticism ki nahi, deeper physics ki zaroorat hai."""
        ),
        Essay(
            id = "brain-is-an-editor",
            isUniversal = false,
            title = "Dimaag Camera Nahi, Editor Hai — Memory & Cognitive Biases",
            category = "Human Psychology",
            status = "Research-backed",
            date = "2026-09-05",
            description = "Yaadein replay nahi hotin, har baar reconstruct hoti hain — aur confidence kabhi accuracy ka saboot nahi hota.",
            credit = "Reference: Daniel Kahneman — Thinking, Fast and Slow; Elizabeth Loftus — Eyewitness Testimony; Daniel Schacter — The Seven Sins of Memory",
            body = """Hum samajhte hain ki hamara dimaag ek video recorder hai: koi ghatna hui, file save hui, aur jab chahe play kar liya. Modern cognitive neuroscience ne is bharam ko poori tarah tod diya hai.

Memory ek playback nahi, ek live reconstruction hai. Har baar jab tum koi purani yaad taaza karte ho, tumhara brain us memory ko current mood, nayi information aur apne biases ke saath dobara edit karke save karta hai. Psychologist Elizabeth Loftus ne dikhaya ki sirf ek leading question poochh kar kisi insaan ke dimaag mein poori ki poori "false memory" plant ki ja sakti hai.

Daniel Kahneman ne "Thinking, Fast and Slow" mein bataya ki hamara dimaag energy bachane ke liye shortcuts (heuristics) use karta hai — Confirmation Bias, Dunning-Kruger Effect, Anchoring. Isliye jab hum kehte hain "mujhe 100% yaad hai", woh sirf hamara emotional confidence hota hai, factual accuracy nahi.

Apne dimaag ki in flaws ko jaanna hi critical thinking ki shuruaat hai. Jab tak tum apne hi dimaag par shaq karna nahi seekhte, tum sach ke kareeb nahi pahunch sakte."""
        ),
        Essay(
            id = "singularity-and-human-future",
            isUniversal = false,
            title = "The Singularity: Machine Intelligence aur Insaaniyat ka Agla Mod",
            category = "Artificial Intelligence",
            status = "Speculation",
            date = "2026-08-27",
            description = "Jab AI khud se behtar AI design karne lagega — alignment problem aur biological consciousness ka bhavishya.",
            credit = "Reference: Ray Kurzweil — The Singularity Is Near; Nick Bostrom — Superintelligence; Max Tegmark — Life 3.0",
            body = """Ray Kurzweil ne "Technological Singularity" ko us point ki tarah define kiya jahan artificial intelligence insaani buddhi ko paar kar jaaye aur recursive self-improvement shuru kar de — yani ek AI jo khud ka agla, zyada intelligent version bana sake.

Aksar log ise Hollywood ki Terminator filmon ki tarah dekhte hain, par asli khatra "evil robots" nahi hain. Nick Bostrom ise "Alignment Problem" kehte hain: ek superintelligent system ko agar koi simple goal de diya jaaye aur uski values insaani ethics ke saath deeply aligned na hon, toh woh bina kisi nafrat ke sirf efficiency ke chakkar mein insaaniyat ko nuksaan pahuncha sakti hai.

Lekin iska doosra pehlu utna hi breathtaking hai. Max Tegmark "Life 3.0" mein poochhte hain: kya biological dimaag intelligence ki aakhiri stage hai? Shayad AI hamein aging, cancer, quantum gravity aur consciousness ke un raazon ko suljhane mein madad kare jo hum akele kabhi nahi samajh paate.

Sawaal yeh nahi hai ki machines kab smart hongi. Sawaal yeh hai ki jab woh hongi, tab kya insaan apni curiosity aur wisdom ko zinda rakh payega?"""
        )
    )

    val books = listOf(
        BookRef("A Brief History of Time", "Stephen Hawking", "Cosmology", "Spacetime, black holes, entropy aur \"no-boundary\" universe ko samajhne ka timeless gateway."),
        BookRef("Cosmos", "Carl Sagan", "Science & Wonder", "Science ko sirf formulas nahi, brahmaand ke prati gehri humility aur poetry ki tarah dekhne ki kitaab."),
        BookRef("The Myth of Sisyphus", "Albert Camus", "Existentialism", "Absurd universe mein bina jhoothe saharon ke himmat aur khushi ke saath jeene ka manifesto."),
        BookRef("Thinking, Fast and Slow", "Daniel Kahneman", "Human Psychology", "Insaani dimaag ke System 1 aur System 2 biases ko expose karne wali fundamental research."),
        BookRef("The Demon-Haunted World", "Carl Sagan", "Skepticism & Logic", "Baloney Detection Kit — blind faith ke bajaye evidence aur critical thinking ka candle."),
        BookRef("Free Will", "Sam Harris", "Neuroscience", "Conscious choice, thoughts ke origin aur moral responsibility par sharp philosophical inquiry."),
        BookRef("The Order of Time", "Carlo Rovelli", "Quantum Physics", "Time koi universal ghadi nahi hai — quantum level par samay ka structure kaise pighal jaata hai."),
        BookRef("Superintelligence", "Nick Bostrom", "Artificial Intelligence", "AGI, recursive self-improvement aur humanity ke long-term alignment challenges ka deep analysis.")
    )

    val gallery = listOf(
        // Cosmology (10)
        GalleryArtifact("deep-field", "Deep Field — 10,000 Galaxies in a Grain of Sand", "Cosmology", "Aasmaan ke ek sui ki nok jitne andhere hisse mein 10,000 poori galaxies. Har roshni ka bindu arabon taaron aur unke planets ka ghar hai.", "Inspiration: Hubble & JWST Ultra Deep Field", artType = "deepfield"),
        GalleryArtifact("event-horizon", "Event Horizon — Where Time Stands Still", "Cosmology", "Gravity ki woh aakhiri seema jahan se roshni bhi wapas nahi aa sakti, aur ek door khade observer ke liye samay ruk jaata hai.", "Reference: Karl Schwarzschild & Kip Thorne", artType = "blackhole"),
        GalleryArtifact("stellar-nursery", "Stellar Nursery — Cosmic Dust & Rebirth", "Cosmology", "Gas aur dhool ke light-years oonche pahaad jahan naye taare janm lete hain — wahi atoms jinse baad mein planets aur insaani jeevan banta hai.", "Reference: Eagle Nebula · Carl Sagan", artType = "nebula"),
        GalleryArtifact("pale-blue-dot", "Pale Blue Dot — Humara Poora Wajood", "Cosmology", "6 billion km door se Earth sirf ek sunbeam mein tairta 0.12-pixel neela bindu hai. Har itihaas, har jang, har mohabbat aur har dharm yahin simta hai.", "Reference: Voyager 1 (1990) · Carl Sagan", artType = "earth"),
        GalleryArtifact("dark-matter-web", "The Cosmic Web — 95% Invisible Universe", "Cosmology", "Jo taare aur galaxies hamein dikhti hain woh universe ka sirf 5% hain. Baaki 95% andekhe Dark Matter aur Dark Energy ka maha-jaal hai.", "Reference: Vera Rubin · Dark Matter Cosmology", artType = "cosmicweb"),
        GalleryArtifact("cmb-afterglow", "Cosmic Microwave Background — Baby Photo of Reality", "Cosmology", "Big Bang ke sirf 3,80,000 saal baad nikli sabse purani roshni, jo aaj bhi poore brahmaand mein har taraf faint microwave noise ki tarah goonj rahi hai.", "Reference: Penzias & Wilson · Planck Satellite", artType = "cmb"),
        GalleryArtifact("neutron-pulsar", "Millisecond Pulsar — Cosmic Lighthouse", "Cosmology", "Ek mare hue taare ka core jo ek shehar jitna chhota par Suraj se bhari hota hai, aur ek second mein sainkdon baar ghoom kar radiation beams phenkta hai.", "Reference: Jocelyn Bell Burnell", artType = "pulsar"),
        GalleryArtifact("hawking-radiation", "Hawking Radiation — Even Black Holes Die", "Cosmology", "Black hole poori tarah kaala nahi hota. Event horizon ke kinare quantum pairs paida hote hain jisse trillions of years mein black hole dheere-dheere evaporate ho jaata hai.", "Reference: Stephen Hawking (1974)", artType = "hawking"),
        GalleryArtifact("multiverse-foam", "Eternal Inflation — Bubbles in a Quantum Ocean", "Cosmology", "Shayad hamara Big Bang koi aakhiri ya akela dhamaka nahi tha, balki anant space mein lagataar phootte hue pocket universes mein se ek bubble hai.", "Reference: Alan Guth & Andrei Linde", artType = "multiverse"),
        GalleryArtifact("heat-death", "Heat Death — The Final Silence of Entropy", "Cosmology", "Googol saalon baad jab aakhiri taara bujh jayega aur aakhiri black hole evaporate ho jayega, tab universe maximum entropy ki thandi shanti mein chala jayega.", "Reference: Second Law of Thermodynamics", artType = "entropy"),

        // Quantum Physics (6)
        GalleryArtifact("quantum-entanglement", "Quantum Entanglement — Non-Local Unity", "Quantum Physics", "Do entangled particles chahe universe ke do alag chhor par hon, ek ko measure karte hi doosre ka state turant correlate ho jaata hai.", "Reference: Einstein-Podolsky-Rosen · John Bell", artType = "quantum"),
        GalleryArtifact("double-slit", "Double-Slit Paradox — Wave or Particle?", "Quantum Physics", "Bina detector ke ek akela electron dono slits se wave bankar guzarta hai; measure karte hi particle ban jaata hai — quantum mystery ka dil.", "Reference: Thomas Young · Richard Feynman", artType = "waves"),
        GalleryArtifact("superposition", "Superposition — All Possibilities at Once", "Quantum Physics", "Quantum scale par reality ek fixed state nahi hoti, balki har possible state ki probability wave ek saath exist karti hai jab tak interaction na ho.", "Reference: Erwin Schrödinger", artType = "orbital"),
        GalleryArtifact("quantum-tunneling", "Quantum Tunneling — Passing Through Solid Walls", "Quantum Physics", "Subatomic particles un energy barriers ke aar-paar nikal jaate hain jinhe classical physics impossible kehti hai — isi wajah se Suraj chamakta hai!", "Reference: George Gamow · Solar Fusion", artType = "tunnel"),
        GalleryArtifact("heisenberg-fog", "Uncertainty Principle — Nature Refuses Exactness", "Quantum Physics", "Yeh hamare instruments ki kami nahi, brahmaand ka fundamental rule hai: tum kisi particle ki exact position aur exact momentum ek saath nahi jaan sakte.", "Reference: Werner Heisenberg (1927)", artType = "cmb"),
        GalleryArtifact("planck-foam", "Planck Foam — Below the Floor of Spacetime", "Quantum Physics", "10⁻³⁵ meter ke scale par smooth space aur smooth time toot jaate hain aur ubalte hue quantum geometry foam mein badal jaate hain.", "Reference: John Archibald Wheeler", artType = "cosmicweb"),

        // God & Philosophy (9)
        GalleryArtifact("divine-hiddenness", "Divine Hiddenness — The Silent Sky", "God & Philosophy", "Agar koi all-loving creator chahta ki har imaandaar khoji use jaane, toh brahmaand bilkul waisa kyun dikhta hai jaisa bina kisi creator ke dikhta?", "Reference: J.L. Schellenberg · Agnostic Inquiry", artType = "eclipse"),
        GalleryArtifact("russells-teapot", "Russell's Teapot — The Burden of Proof", "God & Philosophy", "Kisi bina saboot wale daawe ko \"galat saabit karo\" kehna logic nahi hai. Extraordinary claims hamesha extraordinary evidence maangte hain.", "Reference: Bertrand Russell (1952)", artType = "orbital"),
        GalleryArtifact("myth-of-sisyphus", "The Myth of Sisyphus — Defiance Against Absurdity", "God & Philosophy", "Pahaad par baar-baar ludhakte patthar ko dhakelna bekaar lagta hai — par Camus kehta hai, is sangharsh ko poori hosh mein swikaar karna hi azaadi hai.", "Reference: Albert Camus (1942)", artType = "horizon"),
        GalleryArtifact("nihilism-canvas", "Active Nihilism — The Unwritten Canvas", "God & Philosophy", "Jab udhaar liye hue saare dharmik aur samajik meaning gir jaate hain, tab insaan ke paas ek khali canvas bachta hai apni asli values banane ke liye.", "Reference: Friedrich Nietzsche", artType = "abyss"),
        GalleryArtifact("platos-cave", "Allegory of the Cave — Shadows vs Reality", "God & Philosophy", "Zanjeeron mein bandhe log deewar ki parchhaiyon ko hi poora sach maante hain. Bahar roshni mein nikalne wale ko aksar pagal kaha jaata hai.", "Reference: Plato — The Republic", artType = "cave"),
        GalleryArtifact("ship-of-theseus", "Ship of Theseus — Are You Still \"You\"?", "God & Philosophy", "Har 7-10 saal mein tumhare sharir ke zyadaatar cells aur tumhare vichaar badal jaate hain. Toh phir woh \"Main\" kaun hai jo kal bhi tha aur aaj bhi hai?", "Reference: Plutarch · Personal Identity", artType = "waves"),
        GalleryArtifact("problem-of-evil", "The Epicurean Paradox — Suffering & Omnipotence", "God & Philosophy", "Agar Ishwar burai rokna chahta hai par rok nahi sakta, toh woh sarvashaktimaan nahi; aur agar rok sakta hai par chahta nahi, toh woh dayalu kaise?", "Reference: Epicurus · David Hume", artType = "eclipse"),
        GalleryArtifact("cosmic-perspective", "Stardust Awakening — Human Existence", "God & Philosophy", "13.8 arab saal ki chemical evolution ke baad hydrogen gas ke kuch hisse itne complex ho gaye ki woh khud se poochhne lage — \"Main kaun hoon?\"", "Reference: Carl Sagan · Lawrence Krauss", artType = "earth"),
        GalleryArtifact("determinism-web", "Laplace's Demon — Cause, Effect & Destiny", "God & Philosophy", "Agar har atom ke pichle state se uska agla state tay hota hai, toh kya hamara future Big Bang ke pehle second mein hi likha ja chuka tha?", "Reference: Pierre-Simon Laplace (1814)", artType = "entropy"),

        // Neuroscience (7)
        GalleryArtifact("neural-cosmos", "86 Billion Neurons — The Inner Universe", "Neuroscience", "Insaani dimaag ke 100 trillion synaptic connections ka naksha aur galaxies ke cosmic web ka structure hairatangez roop se ek jaisa dikhta hai.", "Reference: Santiago Ramón y Cajal · Connectomics", artType = "neural"),
        GalleryArtifact("hard-problem", "The Hard Problem of Consciousness", "Neuroscience", "Electrical signals aur chemicals toh samajh aate hain, par 1.4 kg wet biological tissue ke andar \"laal rang dekhne\" ya \"dard mehsoos karne\" ka ehsaas kahan se aata hai?", "Reference: David Chalmers (1995)", artType = "prism"),
        GalleryArtifact("libet-freewill", "The 300ms Delay — Brain Decides Before \"You\"", "Neuroscience", "EEG scans dikhate hain ki tumhe conscious faisle ka ehsaas hone se 300 millisecond pehle hi tumhara brain action ka readiness signal fire kar chuka hota hai.", "Reference: Benjamin Libet (1983) · Sam Harris", artType = "waves"),
        GalleryArtifact("memory-editor", "Reconstructive Memory — Your Past Is Edited Live", "Neuroscience", "Har baar jab tum purani yaad ko yaad karte ho, dimaag us file ko open karke current emotions ke saath overwrite kar deta hai.", "Reference: Elizabeth Loftus · Daniel Schacter", artType = "neural"),
        GalleryArtifact("split-brain", "Split-Brain Duality — Two Minds in One Skull", "Neuroscience", "Jab dimaag ke left aur right hemispheres ka bridge (corpus callosum) kaat diya jaata hai, toh ek hi insaan ke andar do alag independent wills dikhne lagte hain.", "Reference: Roger Sperry & Michael Gazzaniga", artType = "quantum"),
        GalleryArtifact("dopamine-loop", "The Dopamine Molecule — Engine of Desire", "Neuroscience", "Dopamine khushi ka nahi, anticipation aur \"aur chahiye\" ka chemical hai — yahi hamein greatness bhi dilata hai aur addiction mein bhi phansata hai.", "Reference: Robert Sapolsky · Behavioral Biology", artType = "orbital"),
        GalleryArtifact("predictive-brain", "Controlled Hallucination — How We See Reality", "Neuroscience", "Aankhein sirf raw light bhejti hain; poora rang, gehraai aur duniya ka 3D model hamara dimaag andhere khopdi ke andar baith kar guess aur render karta hai.", "Reference: Anil Seth — Being You", artType = "prism"),

        // AI, Future & Psychology (4)
        GalleryArtifact("recursive-singularity", "The Intelligence Explosion — Technological Singularity", "AI & Future", "Woh historical event horizon jab silicon-based intelligence khud ko insaani samajh ki raftaar se hazaaron guna tez upgrade karne lagegi.", "Reference: Ray Kurzweil · Vernor Vinge", artType = "blackhole"),
        GalleryArtifact("alignment-prism", "The Alignment Problem — Values Without Biology", "AI & Future", "Superintelligence ko humse nafrat karne ki zaroorat nahi; agar uske goals insaani values se thode bhi alag hue, toh natija irreversible ho sakta hai.", "Reference: Nick Bostrom · Max Tegmark", artType = "prism"),
        GalleryArtifact("cognitive-labyrinth", "The Bias Labyrinth — Why Smart Minds Believe Lies", "Psychology", "Confirmation bias, tribalism aur ego protection — hamara dimaag sach dhoondhne ke liye nahi, apni purani kahani ko defend karne ke liye evolved hua tha.", "Reference: Daniel Kahneman — Thinking, Fast and Slow", artType = "cave"),
        GalleryArtifact("fermi-silence", "The Great Silence — Fermi Paradox", "Cosmology", "Arabon habitable planets aur arabon saal ka waqt hone ke baad bhi aasmaan bilkul shant kyun hai? Kya hum akele hain, ya har advanced civilization khud ko mita deti hai?", "Reference: Enrico Fermi · The Great Filter", artType = "deepfield")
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
