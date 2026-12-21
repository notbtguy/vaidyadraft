package com.example.data.curriculum

import com.example.data.model.ClinicalPhrase
import com.example.data.model.PatientReply
import com.example.data.model.PhraseCategory

/**
 * Stage 5 lessons 36-38 and 40 from the curriculum PDF.
 */
val PhrasesStage5Gaps: List<ClinicalPhrase> = listOf(
    // --- LESSON 36: EXPLAINING NEXT STEPS ---
    ClinicalPhrase(
        id = "p_next_talk_to_doctor",
        stageId = 5,
        category = PhraseCategory.COUNSELLING,
        clinicalIntent = "Promise an update after discussing with the clinician",
        marathi = "डॉक्टरांशी बोलून मग पुढचं सांगतो.",
        transliteration = "Doctoraanshee boloon mag pudhcham saangto.",
        english = "I will speak with the doctor and then tell you the next step.",
        patientReplies = listOf(
            PatientReply("किती वेळ लागेल?", "Kiti vel laagel?", "How long will it take?"),
        ),
        usageNote = "Give a time if you can. 'थोड्या वेळाने' with no number is what makes families stand in the corridor for hours.",
        wordBankDistractors = listOf("आता", "नंतर", "उद्या"),
    ),
    ClinicalPhrase(
        id = "p_next_your_turn",
        stageId = 5,
        category = PhraseCategory.COUNSELLING,
        clinicalIntent = "Explain the queue and what to do next",
        marathi = "तुमचा नंबर आला की आत बोलवू.",
        transliteration = "Tumchaa number aalaa kee aat bolavoo.",
        english = "We will call you in when it is your turn.",
        patientReplies = listOf(
            PatientReply("बाहेरच थांबायचं का?", "Baaherach thaambaycham kaa?", "Should I wait outside?"),
        ),
        usageNote = "Say where to wait and who will call. Elderly patients often miss their turn because nobody told them.",
        wordBankDistractors = listOf("घरी", "बाहेर", "पुढे"),
    ),
    ClinicalPhrase(
        id = "p_next_come_back_with_report",
        stageId = 5,
        category = PhraseCategory.COUNSELLING,
        clinicalIntent = "Tell the patient where to return with results",
        marathi = "रिपोर्ट घेऊन इथेच परत या.",
        transliteration = "Report gheoon ithech parat yaa.",
        english = "Come back here with the report.",
        patientReplies = listOf(
            PatientReply("किती वाजता यायचं?", "Kiti vaajataa yaaycham?", "What time should I come?"),
        ),
        usageNote = "Name the room and the time, not just 'come back'. Write it on the paper if the patient is elderly.",
        wordBankDistractors = listOf("घरी", "गावी", "दुकानात"),
    ),

    // --- LESSON 37: MEDICINE INSTRUCTIONS ---
    ClinicalPhrase(
        id = "p_med_dose_count",
        stageId = 5,
        category = PhraseCategory.COUNSELLING,
        clinicalIntent = "State the dose exactly as prescribed",
        marathi = "एका वेळी एक गोळी, दिवसातून दोन वेळा.",
        transliteration = "Ekaa veli ek golee, divsaatoon don velaa.",
        english = "One tablet at a time, twice a day.",
        patientReplies = listOf(
            PatientReply("सकाळी आणि रात्री का?", "Sakaalee aani raatree kaa?", "Morning and night?"),
        ),
        usageNote = "Repeat the clinician's instruction, never your own dose. Say the times of day, not just the count.",
        wordBankDistractors = listOf("तीन", "चार", "अर्धी"),
    ),
    ClinicalPhrase(
        id = "p_med_repeat_back_to_me",
        stageId = 5,
        category = PhraseCategory.COUNSELLING,
        clinicalIntent = "Check understanding by asking the patient to repeat",
        marathi = "एकदा सांगा , दिवसातून किती वेळा घ्यायच्या?",
        transliteration = "Ekdaa saangaa , divsaatoon kiti velaa ghyaaychyaa?",
        english = "Tell me once, how many times a day will you take them?",
        patientReplies = listOf(
            PatientReply("दोन वेळा, सकाळी आणि रात्री.", "Don velaa, sakaalee aani raatree.", "Twice, morning and night."),
        ),
        usageNote = "Teach-back is the only reliable way to know the instructions landed. Correct gently and ask again.",
        wordBankDistractors = listOf("कधी", "कुठे", "कसे"),
    ),
    ClinicalPhrase(
        id = "p_med_no_double_dose",
        stageId = 5,
        category = PhraseCategory.COUNSELLING,
        clinicalIntent = "Prevent double dosing after a missed tablet",
        marathi = "गोळी चुकली तर दुप्पट घेऊ नका.",
        transliteration = "Golee chuklee tar duppat gheoo nakaa.",
        english = "If you miss a tablet, do not take a double dose.",
        patientReplies = listOf(
            PatientReply("मग काय करायचं?", "Mag kaay karaaycham?", "What should I do then?"),
        ),
        usageNote = "Say what to do instead: take the next one at its usual time. Instruction without a replacement invites improvisation.",
        wordBankDistractors = listOf("लगेच", "पुन्हा", "सोडून"),
    ),

    // --- LESSON 38: DIET AND DAILY ROUTINE ---
    ClinicalPhrase(
        id = "p_diet_light_simple",
        stageId = 5,
        category = PhraseCategory.COUNSELLING,
        clinicalIntent = "Repeat clinician-directed diet advice plainly",
        marathi = "हलकं, साधं जेवण घ्या. तेलकट आणि तिखट कमी.",
        transliteration = "Halkam, saadham jevan ghyaa. Telkat aani thikat kamee.",
        english = "Eat light, simple food. Less oily and spicy.",
        patientReplies = listOf(
            PatientReply("घरचंच जेवण चाललं का?", "Gharacham jevan chaallam kaa?", "Is home food alright?"),
        ],
        usageNote = "Use the food the patient already eats. Advice built on unfamiliar items is advice nobody follows.",
        wordBankDistractors = listOf("तळलेलं", "गोड", "जास्त"),
    ),
    ClinicalPhrase(
        id = "p_diet_fluids",
        stageId = 5,
        category = PhraseCategory.COUNSELLING,
        clinicalIntent = "Explain fluid intake as the clinician directed",
        marathi = "दिवसभरात भरपूर पाणी आणि पातळ पदार्थ घ्या.",
        transliteration = "Divasbharaat bharpoor paanee aani paathal padaarth ghyaa.",
        english = "Take plenty of water and fluids through the day.",
        patientReplies = listOf(
            PatientReply("किती पाणी?", "Kiti paanee?", "How much water?"),
        ),
        usageNote = "Never give fluid advice the clinician did not give, especially in heart or kidney disease where restriction is the point.",
        wordBankDistractors = listOf("दूध", "चहा", "सरबत"),
    ),
    ClinicalPhrase(
        id = "p_diet_rest_and_walk",
        stageId = 5,
        category = PhraseCategory.COUNSELLING,
        clinicalIntent = "Balance rest with gentle activity",
        marathi = "आराम करा, पण दिवसातून थोडं चाला.",
        transliteration = "Aaraam karaa, pan divsaatoon thodam chaalaa.",
        english = "Rest, but walk a little every day.",
        patientReplies = listOf(
            PatientReply("किती चालायचं?", "Kiti chaalaaycham?", "How much should I walk?"),
        ),
        usageNote = "Give a distance in the patient's own terms, such as to the end of the lane and back.",
        wordBankDistractors = listOf("धावा", "झोपा", "बसा"),
    ),

    // --- LESSON 40: REASSURANCE AND UNCERTAINTY ---
    ClinicalPhrase(
        id = "p_reassure_worry_is_normal",
        stageId = 5,
        category = PhraseCategory.COUNSELLING,
        clinicalIntent = "Acknowledge fear without making a promise you cannot keep",
        marathi = "मला समजलं, अशा वेळी काळजी वाटणं स्वाभाविक आहे.",
        transliteration = "Malaa samajlam, ashaa veli kaajaljee vaattnam swaabhaavik aahe.",
        english = "I understand, it is natural to be worried at a time like this.",
        patientReplies = listOf(
            PatientReply("खूप भीती वाटते डॉक्टर.", "Khoop bheetee vaatte doctor.", "I am very frightened, doctor."),
        ),
        usageNote = "Name the fear before you give facts. Reassurance that skips this step sounds like brushing the patient off.",
        wordBankDistractors = listOf("घाबरू", "रडू", "हसू"),
    ),
    ClinicalPhrase(
        id = "p_reassure_will_check",
        stageId = 5,
        category = PhraseCategory.ESCALATION,
        clinicalIntent = "Refuse to guess while staying useful",
        marathi = "हे मी तपासून सांगतो, अंदाज लावणार नाही.",
        transliteration = "He mee tapaasoon saangto, andaaj laavnaar naahii.",
        english = "I will check and tell you. I will not guess.",
        patientReplies = listOf(
            PatientReply("बरं, पण लवकर सांगा.", "Baram, pan lavkar saangaa.", "Alright, but tell me soon."),
        ),
        usageNote = "This is the safest sentence an intern owns. Use it instead of a comforting answer you are not sure of.",
        wordBankDistractors = listOf("नक्की", "कदाचित", "माहीत"),
    ),
    ClinicalPhrase(
        id = "p_reassure_explain_after_review",
        stageId = 5,
        category = PhraseCategory.COUNSELLING,
        clinicalIntent = "Promise a full explanation after the senior review",
        marathi = "सीनियर डॉक्टर तपासणी करतील, मग सविस्तर समजावून सांगू.",
        transliteration = "Senior doctor tapaasni karteel, mag savistar samajaavoon saangoo.",
        english = "The senior doctor will examine you, then we will explain in detail.",
        patientReplies = listOf(
            PatientReply("कधी येतील?", "Kadhee yeteel?", "When will they come?"),
        ),
        usageNote = "Give an approximate time and stick to it. A promised review that does not happen is the complaint families make most.",
        wordBankDistractors = listOf("आता", "उद्या", "नंतर"),
    )
)
