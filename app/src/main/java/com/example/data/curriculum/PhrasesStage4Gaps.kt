package com.example.data.curriculum

import com.example.data.model.ClinicalPhrase
import com.example.data.model.PatientReply
import com.example.data.model.PhraseCategory

/**
 * Stage 4 lessons 27-30, 33 and 34 from the curriculum PDF.
 */
val phrasesStage4Gaps: List<ClinicalPhrase> = listOf(
    // --- LESSON 27: GENERAL EXAMINATION ---
    ClinicalPhrase(
        id = "p_exam_sit_then_stand",
        stageId = 4,
        category = PhraseCategory.EXAM,
        clinicalIntent = "Move the patient through a general examination calmly",
        marathi = "आधी बसा, मग उभे राहा.",
        transliteration = "Aadhee basaa, mag ubhe raahaa.",
        english = "Sit first, then stand up.",
        patientReplies = listOf(
            PatientReply("उभं राहिलं की चक्कर येते.", "Ubham raahilam kee chakkar yete.", "I feel dizzy when I stand."),
        ),
        usageNote = "One instruction at a time. If standing brings dizziness, that is postural hypotension and worth recording before you continue.",
        wordBankDistractors = listOf("झोपा", "चाला", "फिरा"),
    ),
    ClinicalPhrase(
        id = "p_exam_walk_few_steps",
        stageId = 4,
        category = PhraseCategory.EXAM,
        clinicalIntent = "Observe gait over a short distance",
        marathi = "चार पावलं चालून दाखवा.",
        transliteration = "Chaar paavlam chaaloon daakhvaa.",
        english = "Walk a few steps for me.",
        patientReplies = listOf(
            PatientReply("एकट्याने चालताना भीती वाटते.", "Ekatyaane chaaltaanaa bheetee vaatte.", "I am afraid to walk alone."),
        ),
        usageNote = "Stand within arm's reach and clear the floor first. Say so: 'मी जवळच आहे' (Mee javalach aahe).",
        wordBankDistractors = listOf("बसा", "उठा", "वळा"),
    ),
    ClinicalPhrase(
        id = "p_exam_turn_around",
        stageId = 4,
        category = PhraseCategory.EXAM,
        clinicalIntent = "Ask the patient to turn for a back or spine look",
        marathi = "आता हळूहळू वळा आणि सरळ उभे राहा.",
        transliteration = "Aattaa haloohaloo valaa aani saral ubhe raahaa.",
        english = "Now turn slowly and stand straight.",
        patientReplies = listOf(
            PatientReply("कंबर वळवताना दुखते.", "Kambar valavtaanaa dukhte.", "My lower back hurts when I turn."),
        ),
        usageNote = "Slowly is the word that prevents a fall. Hold the patient's arm while they turn if they are unsteady.",
        wordBankDistractors = listOf("बसा", "झोपा", "धावा"),
    ),

    // --- LESSON 28: VITALS ---
    ClinicalPhrase(
        id = "p_vitals_temperature",
        stageId = 4,
        category = PhraseCategory.EXAM,
        clinicalIntent = "Explain the temperature check",
        marathi = "आता थर्मामीटरने ताप बघतो.",
        transliteration = "Aattaa thermometer-ne taap baghto.",
        english = "Now I will check your temperature with a thermometer.",
        patientReplies = listOf(
            PatientReply("तोंडातून घ्या का?", "Tondaatoon ghyaa kaa?", "Should it go in the mouth?"),
        ),
        usageNote = "Say where it goes before you move. Under the arm is fine for most adults and less uncomfortable.",
        wordBankDistractors = listOf("नाडी", "रक्तदाब", "ऑक्सिजन"),
    ),
    ClinicalPhrase(
        id = "p_vitals_pulse",
        stageId = 4,
        category = PhraseCategory.EXAM,
        clinicalIntent = "Explain and perform the pulse check",
        marathi = "नाडी बघायला हात द्या.",
        transliteration = "Naadee baghaaylaa haat dyaa.",
        english = "Please give me your wrist so I can check your pulse.",
        patientReplies = listOf(
            PatientReply("हात थंड आहे ना?", "Haat thand aahe naa?", "My hand is cold, is that alright?"),
        ),
        usageNote = "Say what you are doing and how long it takes. Cold hands are common and do not change the reading.",
        wordBankDistractors = listOf("पाय", "बोट", "खांदा"),
    ),
    ClinicalPhrase(
        id = "p_vitals_oxygen_clip",
        stageId = 4,
        category = PhraseCategory.EXAM,
        clinicalIntent = "Explain the oxygen saturation probe",
        marathi = "बोटावर छोटी क्लिप लावतो, हलवू नका.",
        transliteration = "Botaavar chhotee clip laavto, halvoo nakaa.",
        english = "I am putting a small clip on your finger, please do not move it.",
        patientReplies = listOf(
            PatientReply("लाल दिवा लागतो का?", "Laal divaa laagto kaa?", "Does it light up red?"),
        ),
        usageNote = "Nail polish and cold fingers give a false low reading. Warm the hand first and read the waveform, not just the number.",
        wordBankDistractors = listOf("कान", "नाक", "छाती"),
    ),

    // --- LESSON 29: CARDIOVASCULAR EXAMINATION ---
    ClinicalPhrase(
        id = "p_cardio_lie_flat",
        stageId = 4,
        category = PhraseCategory.EXAM,
        clinicalIntent = "Position the patient for cardiac auscultation",
        marathi = "सरळ झोपा, छातीचा भाग उघडा ठेवावा लागेल.",
        transliteration = "Saral zopaa, chhaateechaa bhaag ughdaa thevaavaa laagel.",
        english = "Lie flat, I will need the chest area uncovered.",
        patientReplies = listOf(
            PatientReply("चादर घ्या.", "Chaadar ghyaa.", "Please use the sheet."),
        ),
        usageNote = "Explain and cover in the same breath. Keep the exposed area as small as the examination allows.",
        wordBankDistractors = listOf("बसा", "उभे राहा", "वळा"),
    ),
    ClinicalPhrase(
        id = "p_cardio_stethoscope_cold",
        stageId = 4,
        category = PhraseCategory.EXAM,
        clinicalIntent = "Prepare the patient for the stethoscope",
        marathi = "हा स्टेथोस्कोप आहे. थंड असेल तर सांगा.",
        transliteration = "Haa stethoscope aahe. Thand asel tar saangaa.",
        english = "This is a stethoscope. Tell me if it feels cold.",
        patientReplies = listOf(
            PatientReply("हो, जरा थंड आहे.", "Ho, jaraa thand aahe.", "Yes, it is a little cold."),
        ),
        usageNote = "Warm the chest piece in your palm for a second. It costs nothing and the patient relaxes.",
        wordBankDistractors = listOf("इंजेक्शन", "थर्मामीटर", "पट्टी"),
    ),
    ClinicalPhrase(
        id = "p_cardio_breathe_normally",
        stageId = 4,
        category = PhraseCategory.EXAM,
        clinicalIntent = "Keep breathing normal during auscultation",
        marathi = "स्वस्थ श्वास घ्या, तोंडाने नको.",
        transliteration = "Swasth shvaas ghyaa, tondaane nako.",
        english = "Breathe normally, not through your mouth.",
        patientReplies = listOf(
            PatientReply("असं बरोबर आहे का?", "Asam barobar aahe kaa?", "Is this right?"),
        ),
        usageNote = "Mouth breathing adds noise and hides murmurs. Watch the chest rather than the patient's face to judge the rhythm.",
        wordBankDistractors = listOf("खोल", "थांबवा", "धरा"),
    ),

    // --- LESSON 30: RESPIRATORY EXAMINATION ---
    ClinicalPhrase(
        id = "p_resp_back_listen",
        stageId = 4,
        category = PhraseCategory.EXAM,
        clinicalIntent = "Ask the patient to turn so you can listen to the back",
        marathi = "पाठीवर ऐकायचं आहे, पाठ वळवून बसा.",
        transliteration = "Paatheevara aikaaycham aahe, paath valavoon basaa.",
        english = "I need to listen to your back, please turn and sit.",
        patientReplies = listOf(
            PatientReply("असं बसलेलं ठीक आहे का?", "Asam baslelam theek aahe kaa?", "Is sitting like this alright?"),
        ),
        usageNote = "Move the stethoscope, not the patient, wherever you can. Turning repeatedly tires an unwell patient.",
        wordBankDistractors = listOf("झोपा", "उभे राहा", "चाला"),
    ),
    ClinicalPhrase(
        id = "p_resp_cough_forcefully",
        stageId = 4,
        category = PhraseCategory.EXAM,
        clinicalIntent = "Ask for a strong cough during examination",
        marathi = "आता जोरात खोकला.",
        transliteration = "Aattaa joraat khoklaa.",
        english = "Now cough forcefully.",
        patientReplies = listOf(
            PatientReply("खोकल्यावर छातीत दुखतं.", "Khoklyaavar chhaateet dukhtam.", "Coughing makes my chest hurt."),
        ),
        usageNote = "Offer a tissue before you ask. Patients hold back a cough when they have nothing to cough into.",
        wordBankDistractors = listOf("श्वास", "बोल", "हसा"),
    ),
    ClinicalPhrase(
        id = "p_resp_say_ninetynine",
        stageId = 4,
        category = PhraseCategory.EXAM,
        clinicalIntent = "Test vocal resonance",
        marathi = "मोठ्याने 'नव्याण्णव' म्हणा.",
        transliteration = "Mothyaane 'navyaannav' mhanaa.",
        english = "Say 'ninety-nine' loudly.",
        patientReplies = listOf(
            PatientReply("नव्याण्णव.", "Navyaannav.", "Ninety-nine."),
        ),
        usageNote = "If the patient does not know the word, any steady 'aaa' works. Compare both sides, not one.",
        wordBankDistractors = listOf("एक", "दोन", "शंभर"),
    ),

    // --- LESSON 33: COMFORT DURING EXAMINATION ---
    ClinicalPhrase(
        id = "p_comfort_will_stop",
        stageId = 4,
        category = PhraseCategory.EXAM,
        clinicalIntent = "Give the patient control over the examination",
        marathi = "तुम्ही थांबायला सांगितलं तर मी लगेच थांबतो.",
        transliteration = "Tumhee thaambaylaa saangitlam tar mee lagech thaambto.",
        english = "If you ask me to stop, I will stop at once.",
        patientReplies = listOf(
            PatientReply("ठीक आहे डॉक्टर.", "Theek aahe doctor.", "Alright, doctor."),
        ),
        usageNote = "Say it before you touch, not after. A patient who knows they can stop tenses up less.",
        wordBankDistractors = listOf("चालू", "पुढे", "परत"),
    ),
    ClinicalPhrase(
        id = "p_comfort_cover_after",
        stageId = 4,
        category = PhraseCategory.EXAM,
        clinicalIntent = "Promise privacy and covering",
        marathi = "तपासणी झाल्यावर लगेच चादर पांघरतो.",
        transliteration = "Tapaasni jhaalyaavar lagech chaadar paangharto.",
        english = "I will cover you as soon as the examination is done.",
        patientReplies = listOf(
            PatientReply("धन्यवाद.", "Dhanyavaad.", "Thank you."),
        ),
        usageNote = "Do it while you say it. Promised privacy that arrives late is not privacy.",
        wordBankDistractors = listOf("पडदा", "दार", "खोली"),
    ),
    ClinicalPhrase(
        id = "p_comfort_thank_patient",
        stageId = 4,
        category = PhraseCategory.EXAM,
        clinicalIntent = "Close the examination with thanks",
        marathi = "सहकार्याबद्दल धन्यवाद, तुम्ही खूप सहकार्य केलं.",
        transliteration = "Sahakaaryaabaddal dhanyavaad, tumhee khoop sahakaary kelaam.",
        english = "Thank you for cooperating, you helped a lot.",
        patientReplies = listOf(
            PatientReply("काही हरकत नाही डॉक्टर.", "Kaahii harkat naahii doctor.", "That is no trouble, doctor."),
        ),
        usageNote = "It closes the examination as a conversation rather than an inspection, and patients come back more easily.",
        wordBankDistractors = listOf("माफ", "क्षमा", "नमस्कार"),
    ),

    // --- LESSON 34: WARD-ROUND COMMUNICATION ---
    ClinicalPhrase(
        id = "p_ward_introduce_team",
        stageId = 4,
        category = PhraseCategory.CONSULTATION,
        clinicalIntent = "Introduce the team on a ward round",
        marathi = "हे आमचे सीनियर डॉक्टर आहेत, ते तुमची तपासणी करतील.",
        transliteration = "He aamche senior doctor aahet, te tumchee tapaasni karteel.",
        english = "This is our senior doctor, they will examine you.",
        patientReplies = listOf(
            PatientReply("हो, बरं.", "Ho, baram.", "Yes, alright."),
        ),
        usageNote = "Say the senior's role before the senior speaks. A patient who knows who is in charge answers more freely.",
        wordBankDistractors = listOf("परिचारिका", "बाई", "शेजारी"),
    ),
    ClinicalPhrase(
        id = "p_ward_how_feeling_today",
        stageId = 4,
        category = PhraseCategory.CONSULTATION,
        clinicalIntent = "Open the daily ward review",
        marathi = "आज कसं वाटतंय? कालपेक्षा बरं आहे का?",
        transliteration = "Aaj kasan vaattanay? Kaalpeksha baram aahe kaa?",
        english = "How do you feel today? Better than yesterday?",
        patientReplies = listOf(
            PatientReply("आज जरा बरं वाटतंय.", "Aaj jaraa baram vaattanay.", "I feel a little better today."),
            PatientReply("कालपेक्षा जास्त त्रास होतोय.", "Kaalpeksha jaast traas hotoy.", "I am worse than yesterday."),
        ),
        usageNote = "Ask the patient first, before reading the chart. Their answer and the chart disagree often enough to matter.",
        wordBankDistractors = listOf("रात्री", "झोप", "औषध"),
    ),
    ClinicalPhrase(
        id = "p_ward_new_since_night",
        stageId = 4,
        category = PhraseCategory.CONSULTATION,
        clinicalIntent = "Pick up an overnight change",
        marathi = "रात्रीपासून काही नवीन त्रास झाला का?",
        transliteration = "Raatreepasoon kaahii naveen traas jhaalaa kaa?",
        english = "Has anything new happened since last night?",
        patientReplies = listOf(
            PatientReply("रात्री ताप आला होता.", "Raatree taap aalaa hotaa.", "I had fever at night."),
        ),
        usageNote = "Ask the nurse too. Overnight events are the ones that change the plan and are the easiest to miss.",
        wordBankDistractors = listOf("सकाळ", "दुपार", "संध्याकाळ"),
    )
)
