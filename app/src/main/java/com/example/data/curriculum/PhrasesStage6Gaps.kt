package com.example.data.curriculum

import com.example.data.model.ClinicalPhrase
import com.example.data.model.PatientReply
import com.example.data.model.PhraseCategory

/**
 * Stage 6 lessons 41-44 and 48 from the curriculum PDF.
 */
val phrasesStage6Gaps: List<ClinicalPhrase> = listOf(
    // --- LESSON 41: BASIC OPD CASE ---
    ClinicalPhrase(
        id = "p_opd_greet_name_age",
        stageId = 6,
        category = PhraseCategory.CONSULTATION,
        clinicalIntent = "Open an OPD consultation cleanly",
        marathi = "नमस्कार, तुमचं नाव आणि वय सांगा.",
        transliteration = "Namaskar, tumcham naav aani vay saangaa.",
        english = "Hello, please tell me your name and age.",
        patientReplies = listOf(
            PatientReply("सुनीता पाटील, पस्तीस वर्षं.", "Sunita Patil, pastis varsham.", "Sunita Patil, thirty-five years."),
        ),
        usageNote = "Write the name yourself rather than asking them to spell it. It saves a minute and avoids a misspelt file.",
        wordBankDistractors = listOf("गाव", "काम", "पत्ता"),
    ),
    ClinicalPhrase(
        id = "p_opd_main_complaint",
        stageId = 6,
        category = PhraseCategory.CONSULTATION,
        clinicalIntent = "Get the chief complaint in one sentence",
        marathi = "मुख्य त्रास काय आहे? एका वाक्यात सांगा.",
        transliteration = "Mukhya traas kaay aahe? Ekaa vaakyaat saangaa.",
        english = "What is the main problem? Tell me in one sentence.",
        patientReplies = listOf(
            PatientReply("दोन दिवसांपासून पोट दुखतंय.", "Don divsaanpasoon pot dukhtay.", "My stomach has been hurting for two days."),
        ),
        usageNote = "The chief complaint is what brought them today, not the list of everything they have ever had.",
        wordBankDistractors = listOf("औषध", "रिपोर्ट", "तपासणी"),
    ),
    ClinicalPhrase(
        id = "p_opd_summary_and_plan",
        stageId = 6,
        category = PhraseCategory.CONSULTATION,
        clinicalIntent = "Summarise the case back and name the next step",
        marathi = "म्हणजे दोन दिवसांपासून पोट दुखतंय, ताप नाही. आता तपासणी करू.",
        transliteration = "Mhanje don divsaanpasoon pot dukhtay, taap naahii. Aattaa tapaasni karoo.",
        english = "So it is two days of stomach pain with no fever. Let me examine you now.",
        patientReplies = listOf(
            PatientReply("हो, बरोबर.", "Ho, barobar.", "Yes, that is right."),
        ),
        usageNote = "Summarising in front of the patient is the cheapest safety check you have. They correct you before you commit.",
        wordBankDistractors = listOf("कदाचित", "नंतर", "पुन्हा"),
    ),

    // --- LESSON 42: FEVER AND RESPIRATORY CASE ---
    ClinicalPhrase(
        id = "p_case_fever_start",
        stageId = 6,
        category = PhraseCategory.HISTORY,
        clinicalIntent = "Establish fever onset and associated symptoms",
        marathi = "ताप कधी सुरू झाला आणि सोबत काय होतं?",
        transliteration = "Taap kadhee suru jhaalaa aani sobat kaay hotam?",
        english = "When did the fever start and what came with it?",
        patientReplies = listOf(
            PatientReply("तीन दिवसांपूर्वी, सोबत अंगदुखी आणि खोकला.", "Teen divsaanpoorvee, sobat angdukhee aani khoklaa.", "Three days ago, with body ache and cough."),
        ),
        usageNote = "One question gets onset and the cluster. Fever with cough, fever with rash and fever with jaundice are three different problems.",
        wordBankDistractors = listOf("काल", "आज", "उद्या"),
    ),
    ClinicalPhrase(
        id = "p_case_sputum_colour",
        stageId = 6,
        category = PhraseCategory.SYSTEMS,
        clinicalIntent = "Characterise the sputum",
        marathi = "कफ कसला येतो , पांढरा, पिवळा की रक्तमिश्रित?",
        transliteration = "Kaph kaslaa yeto , paandhraa, pivlaa kee raktamishrit?",
        english = "What is the sputum like, white, yellow or blood-stained?",
        patientReplies = listOf(
            PatientReply("पिवळा, जाड कफ येतो.", "Pivlaa, jaad kaph yeto.", "It is yellow and thick."),
        ),
        usageNote = "Blood in the sputum changes the urgency. Ask it plainly, patients rarely volunteer it.",
        wordBankDistractors = listOf("हिरवा", "कोरडा", "पातळ"),
    ),
    ClinicalPhrase(
        id = "p_case_breathing_now",
        stageId = 6,
        category = PhraseCategory.SYSTEMS,
        clinicalIntent = "Check current breathing effort",
        marathi = "आता श्वास घ्यायला त्रास होतोय का?",
        transliteration = "Aattaa shvaas ghyaaylaa traas hotoy kaa?",
        english = "Is it hard to breathe right now?",
        patientReplies = listOf(
            PatientReply("थोडा त्रास होतो, पण बोलू शकतो.", "Thodaa traas hoto, pan boloo shakto.", "A little, but I can talk."),
        ),
        usageNote = "Being able to speak a full sentence is a useful severity marker. Note it in the case paper.",
        wordBankDistractors = listOf("खोकला", "ताप", "दुखणं"),
    ),

    // --- LESSON 43: ABDOMINAL PAIN CASE ---
    ClinicalPhrase(
        id = "p_case_pain_point",
        stageId = 6,
        category = PhraseCategory.PAIN,
        clinicalIntent = "Localise abdominal pain precisely",
        marathi = "पोटात नक्की कुठे दुखतंय? बोट ठेवून दाखवा.",
        transliteration = "Potaat nakkee kuthe dukhtay? Bot thevoon daakhvaa.",
        english = "Where exactly does it hurt? Show me with your finger.",
        patientReplies = listOf(
            PatientReply("इथे, उजव्या बाजूला खाली.", "Ithe, ujvyaa baajoolaa khaalee.", "Here, low on the right side."),
        ),
        usageNote = "Right iliac fossa pain is not a stomach ache. Pointing separates the two before you ask anything else.",
        wordBankDistractors = listOf("डोकं", "छाती", "पाठ"),
    ),
    ClinicalPhrase(
        id = "p_case_pain_and_food",
        stageId = 6,
        category = PhraseCategory.PAIN,
        clinicalIntent = "Relate pain to meals",
        marathi = "जेवणानंतर दुखतं का, उपाशी असताना का?",
        transliteration = "Jevnaanantar dukhta kaa, upaashee astaanaa kaa?",
        english = "Does it hurt after eating, or when you are hungry?",
        patientReplies = listOf(
            PatientReply("उपाशी असताना जास्त दुखतं, जेवल्यावर बरं वाटतं.", "Upaashee astaanaa jaast dukhtam, jevlyaavar baram vaattam.", "It is worse when hungry and better after eating."),
        ),
        usageNote = "Relief with food points one way, worsening after food the other. This one question often decides the next test.",
        wordBankDistractors = listOf("झोप", "चालणं", "पाणी"),
    ),
    ClinicalPhrase(
        id = "p_case_vomit_stool",
        stageId = 6,
        category = PhraseCategory.SYSTEMS,
        clinicalIntent = "Screen for vomiting and bowel change",
        marathi = "उलटी झाली का? शौच कसं आहे?",
        transliteration = "Ultee jhaalee kaa? Shauch kasan aahe?",
        english = "Have you vomited? How are your bowel movements?",
        patientReplies = listOf(
            PatientReply("दोन वेळा उलटी झाली, शौच पातळ आहे.", "Don velaa ultee jhaalee, shauch paathal aahe.", "I vomited twice and my motions are loose."),
        ),
        usageNote = "Ask about vomiting and bowel habit together. Together they separate obstruction, infection and simple gastritis.",
        wordBankDistractors = listOf("खोकला", "ताप", "लघवी"),
    ),

    // --- LESSON 44: WARD PATIENT REVIEW ---
    ClinicalPhrase(
        id = "p_ward_pain_better",
        stageId = 6,
        category = PhraseCategory.CONSULTATION,
        clinicalIntent = "Track the symptom you are treating",
        marathi = "आज दुखणं कमी झालं आहे का?",
        transliteration = "Aaj dukhnam kamee jhaalam aahe kaa?",
        english = "Is the pain less today?",
        patientReplies = listOf(
            PatientReply("कालपेक्षा बरं आहे.", "Kaalpeksha baram aahe.", "It is better than yesterday."),
        ),
        usageNote = "Ask about the same symptom every day in the same words, so the answers can be compared.",
        wordBankDistractors = listOf("ताप", "खोकला", "झोप"),
    ),
    ClinicalPhrase(
        id = "p_ward_sleep_and_food",
        stageId = 6,
        category = PhraseCategory.CONSULTATION,
        clinicalIntent = "Check the basics that predict recovery",
        marathi = "काल रात्री झोप कशी झाली? जेवण झालं का?",
        transliteration = "Kaal raatree zop kashee jhaalee? Jevan jhaalam kaa?",
        english = "How did you sleep last night? Have you eaten?",
        patientReplies = listOf(
            PatientReply("झोप आली नाही, जेवण जरा जरा झालं.", "Zop aalee naahii, jevan jaraa jaraa jhaalam.", "I could not sleep, and I ate only a little."),
        ),
        usageNote = "Poor sleep and poor intake explain a lot of slow recovery and are fixed more often by nursing than by drugs.",
        wordBankDistractors = listOf("चालणं", "बोलणं", "वाचन"),
    ),
    ClinicalPhrase(
        id = "p_ward_update_team",
        stageId = 6,
        category = PhraseCategory.CONSULTATION,
        clinicalIntent = "Tell the patient you will carry their update to the team",
        marathi = "हे मी सीनियरांना सांगून उपचार ठरवतो.",
        transliteration = "He mee senioraannaa saangoon upchaar tharvto.",
        english = "I will tell the seniors and we will decide the treatment.",
        patientReplies = listOf(
            PatientReply("बरं डॉक्टर.", "Baram doctor.", "Alright, doctor."),
        ),
        usageNote = "Then actually say it on the round. A promise made at the bedside has to reach the team that day.",
        wordBankDistractors = listOf("घरी", "बाहेर", "उद्या"),
    ),

    // --- LESSON 48: PRE- AND POST-OPERATIVE INTERACTION ---
    ClinicalPhrase(
        id = "p_preop_explained_by_doctor",
        stageId = 6,
        category = PhraseCategory.COUNSELLING,
        clinicalIntent = "Point consent and procedure questions to the operating team",
        marathi = "ऑपरेशनची प्रक्रिया डॉक्टर समजावून सांगतील.",
        transliteration = "Operation-chee prakriyaa doctor samajaavoon sangeel.",
        english = "The doctor will explain the operation procedure to you.",
        patientReplies = listOf(
            PatientReply("मला भीती वाटते.", "Malaa bheetee vaatte.", "I am afraid."),
        ),
        usageNote = "Never explain a procedure you are not part of. Say who will explain it and when, then make sure they do.",
        wordBankDistractors = listOf("औषध", "रिपोर्ट", "तपासणी"),
    ),
    ClinicalPhrase(
        id = "p_postop_pain_medicine",
        stageId = 6,
        category = PhraseCategory.COUNSELLING,
        clinicalIntent = "Address post-operative pain as prescribed",
        marathi = "ऑपरेशननंतर दुखतंय का? डॉक्टरांनी दिलेलं औषध देऊ का?",
        transliteration = "Operationnanantar dukhtay kaa? Doctoraannii dilelam aushadh deoo kaa?",
        english = "Is it painful after the operation? Shall I give the medicine the doctor prescribed?",
        patientReplies = listOf(
            PatientReply("हो, खूप दुखतंय.", "Ho, khoop dukhtay.", "Yes, it hurts a lot."),
        ),
        usageNote = "You are giving what was prescribed, not choosing a drug. Say so, so the patient knows who decided.",
        wordBankDistractors = listOf("इंजेक्शन", "पट्टी", "ऑक्सिजन"),
    ),
    ClinicalPhrase(
        id = "p_postop_move_slowly",
        stageId = 6,
        category = PhraseCategory.COUNSELLING,
        clinicalIntent = "Encourage early safe mobilisation",
        marathi = "आज हळूहळू उठून थोडं चालायचं आहे.",
        transliteration = "Aaj haloohaloo uthoon thodam chaalaaycham aahe.",
        english = "Today you need to get up slowly and walk a little.",
        patientReplies = listOf(
            PatientReply("टाके ओढले जातील का?", "Taake odhle jaateel kaa?", "Will the stitches pull?"),
        ),
        usageNote = "Answer the fear, then help them sit up. Early walking prevents clots and chest infection.",
        wordBankDistractors = listOf("झोपा", "बसा", "धावा"),
    )
)
