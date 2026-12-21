package com.example.data.curriculum

import com.example.data.model.ClinicalPhrase
import com.example.data.model.PatientReply
import com.example.data.model.PhraseCategory

/**
 * Stage 1 lessons 5-6 and stage 2 lessons 8, 9 and 12 from the curriculum PDF.
 */
val phrasesStage1To2Gaps: List<ClinicalPhrase> = listOf(
    // --- STAGE 1, LESSON 5: BODY PARTS ---
    ClinicalPhrase(
        id = "p_body_where_three",
        stageId = 1,
        category = PhraseCategory.SYSTEMS,
        clinicalIntent = "Locate the problem using three common body areas",
        marathi = "डोकं, छाती की पोट — कुठे त्रास होतोय?",
        transliteration = "Doka, chhaatee kee pot — kuthe traas hotoy?",
        english = "Head, chest or stomach — where is the trouble?",
        patientReplies = listOf(
            PatientReply("पोटात डॉक्टर.", "Potaat doctor.", "In my stomach, doctor."),
            PatientReply("छातीत दुखतंय.", "Chhaateet dukhtay.", "My chest hurts."),
        ),
        usageNote = "Giving two or three choices is faster than an open question when the patient is in pain. Point to each area as you say it.",
        wordBankDistractors = listOf("कान", "पाठ", "घसा"),
    ),
    ClinicalPhrase(
        id = "p_body_point_here",
        stageId = 1,
        category = PhraseCategory.SYSTEMS,
        clinicalIntent = "Ask the patient to point at the exact site",
        marathi = "जिथे दुखतंय तिथे बोट ठेवा.",
        transliteration = "Jithe dukhtay tithe bot thevaa.",
        english = "Put your finger where it hurts.",
        patientReplies = listOf(
            PatientReply("इथे.", "Ithe.", "Here."),
            PatientReply("इथे आणि थोडं मागे.", "Ithe aani thodam maage.", "Here and a little behind."),
        ),
        usageNote = "Pointing avoids the confusion between 'पोट' (abdomen) and 'पोटात' (inside the abdomen) that students often mix up.",
        wordBankDistractors = listOf("डोकं", "हात", "पाय"),
    ),
    ClinicalPhrase(
        id = "p_body_ear_nose_throat",
        stageId = 1,
        category = PhraseCategory.SYSTEMS,
        clinicalIntent = "Screen the ear, nose and throat quickly",
        marathi = "कान, नाक की घसा — कुठे जास्त त्रास?",
        transliteration = "Kaan, naak kee ghasaa — kuthe jaast traas?",
        english = "Ear, nose or throat — where is it worst?",
        patientReplies = listOf(
            PatientReply("घसा दुखतोय आणि गिळायला त्रास होतो.", "Ghasaa dukhtoy aani gilaaylaa traas hoto.", "My throat hurts and it is hard to swallow."),
        ),
        usageNote = "Useful in the first minute of a fever or cold consultation. Follow with 'तोंड उघडा' if the throat is the answer.",
        wordBankDistractors = listOf("छाती", "पोट", "कंबर"),
    ),

    // --- STAGE 1, LESSON 6: EVERYDAY CLINICAL WORDS ---
    ClinicalPhrase(
        id = "p_word_medicine_taken",
        stageId = 1,
        category = PhraseCategory.HISTORY,
        clinicalIntent = "Ask whether any medicine has already been taken",
        marathi = "आतापर्यंत काही औषध घेतलं का?",
        transliteration = "Aataaparyant kaahii aushadh ghetlam kaa?",
        english = "Have you taken any medicine so far?",
        patientReplies = listOf(
            PatientReply("घरचं गोळी घेतली.", "Gharacham golee ghetlee.", "I took a tablet at home."),
            PatientReply("काहीच घेतलं नाही.", "Kaahich ghetlam naahii.", "I have taken nothing."),
        ),
        usageNote = "Ask this before any new prescription. Patients often forget a painkiller taken the night before.",
        wordBankDistractors = listOf("पाणी", "जेवण", "आराम"),
    ),
    ClinicalPhrase(
        id = "p_word_first_time_hospital",
        stageId = 1,
        category = PhraseCategory.HISTORY,
        clinicalIntent = "Find out whether this is a first visit",
        marathi = "या हॉस्पिटलमध्ये आधी आले आहात का?",
        transliteration = "Yaa hospitalmadhe aadhee aale aahaat kaa?",
        english = "Have you come to this hospital before?",
        patientReplies = listOf(
            PatientReply("नाही, पहिल्यांदा आलोय.", "Naahii, pahilyaandaa aaloy.", "No, this is my first time."),
            PatientReply("आधी आलो होतो, दोन वर्षांपूर्वी.", "Aadhee aalo hoto, don varshaanpoorvee.", "I came before, two years ago."),
        ),
        usageNote = "If there is an old case paper, ask for it now: 'जुनी केस पेपर आहे का?' (Junee case paper aahe kaa?).",
        wordBankDistractors = listOf("गाव", "काम", "घर"),
    ),
    ClinicalPhrase(
        id = "p_word_when_started",
        stageId = 1,
        category = PhraseCategory.HISTORY,
        clinicalIntent = "Place the symptom in time with simple words",
        marathi = "हे कधी सुरू झालं — आज, काल की आधी?",
        transliteration = "He kadhee suru jhaalam — aaj, kaal kee aadhee?",
        english = "When did this start — today, yesterday or earlier?",
        patientReplies = listOf(
            PatientReply("काल रात्रीपासून.", "Kaal raatreepasoon.", "Since last night."),
            PatientReply("तीन दिवसांपासून.", "Teen divsaanpasoon.", "For three days."),
        ),
        usageNote = "Rural patients often answer in relation to events, not dates. Ask 'काल किंवा परवा?' if the answer is vague.",
        wordBankDistractors = listOf("उद्या", "आता", "नंतर"),
    ),

    // --- STAGE 2, LESSON 8: UNDERSTANDING THE PATIENT ---
    ClinicalPhrase(
        id = "p_understand_from_start",
        stageId = 2,
        category = PhraseCategory.CONSULTATION,
        clinicalIntent = "Invite the patient's own account of the illness",
        marathi = "शांतपणे सुरुवातीपासून सांगा.",
        transliteration = "Shaantpane suruvaateepasoon saangaa.",
        english = "Please tell me calmly, from the beginning.",
        patientReplies = listOf(
            PatientReply("बरं डॉक्टर, असं झालं की...", "Baram doctor, asam jhaalam kee...", "Alright doctor, it happened like this..."),
        ),
        usageNote = "Say this before asking anything specific. The unprompted opening usually holds the diagnosis.",
        wordBankDistractors = listOf("परत", "थोडं", "नंतर"),
    ),
    ClinicalPhrase(
        id = "p_understand_what_bothers_most",
        stageId = 2,
        category = PhraseCategory.CONSULTATION,
        clinicalIntent = "Find the symptom that matters most to the patient",
        marathi = "यात तुम्हाला सर्वात जास्त काय त्रास होतोय?",
        transliteration = "Yaat tumhaalaa sarvaat jaast kaay traas hotoy?",
        english = "Out of all this, what troubles you the most?",
        patientReplies = listOf(
            PatientReply("रात्री झोप येत नाही, ते जास्त त्रासदायक आहे.", "Raatree zop yet naahii, te jaast traasdaayak aahe.", "Not being able to sleep at night is the worst part."),
        ),
        usageNote = "The patient's priority is not always the most urgent finding, but it decides what they will follow through on.",
        wordBankDistractors = listOf("सर्वात", "कमी", "आधी"),
    ),
    ClinicalPhrase(
        id = "p_understand_listening",
        stageId = 2,
        category = PhraseCategory.CONSULTATION,
        clinicalIntent = "Signal that you are still listening",
        marathi = "बरं, मी ऐकतोय. पुढे सांगा.",
        transliteration = "Baram, mee aiktoy. Pudhe saangaa.",
        english = "Alright, I am listening. Please go on.",
        patientReplies = listOf(
            PatientReply("आणि मग डॉक्टर...", "Aani mag doctor...", "And then, doctor..."),
        ),
        usageNote = "A short prompt like this keeps the patient talking without interrupting the story to ask a closed question.",
        wordBankDistractors = listOf("पुरे", "थांबा", "पुन्हा"),
    ),

    // --- STAGE 2, LESSON 9: PERMISSION AND POLITENESS ---
    ClinicalPhrase(
        id = "p_perm_ask_questions",
        stageId = 2,
        category = PhraseCategory.CONSULTATION,
        clinicalIntent = "Ask permission before starting the interview",
        marathi = "मी तुम्हाला काही प्रश्न विचारू का?",
        transliteration = "Mee tumhaalaa kaahii prashn vichaaroo kaa?",
        english = "May I ask you a few questions?",
        patientReplies = listOf(
            PatientReply("हो, विचारा डॉक्टर.", "Ho, vichaaraa doctor.", "Yes, please ask, doctor."),
        ),
        usageNote = "Asking first turns an interrogation into a consultation. It matters most with elderly and first-time patients.",
        wordBankDistractors = listOf("सांगू", "बघू", "देऊ"),
    ),
    ClinicalPhrase(
        id = "p_perm_call_senior",
        stageId = 2,
        category = PhraseCategory.ESCALATION,
        clinicalIntent = "Ask permission to involve the senior doctor",
        marathi = "मी आमच्या सीनियर डॉक्टरांना बोलावू का?",
        transliteration = "Mee aamchyaa senior doctoraannaa bolaavoo kaa?",
        english = "May I call our senior doctor?",
        patientReplies = listOf(
            PatientReply("हो, बोलवा.", "Ho, bolvaa.", "Yes, please call them."),
        ),
        usageNote = "Permission is for the patient, not for your senior. Never leave a worried patient without telling them who you are fetching and why.",
        wordBankDistractors = listOf("थांबू", "जाऊ", "सांगू"),
    ),
    ClinicalPhrase(
        id = "p_perm_examine_now",
        stageId = 2,
        category = PhraseCategory.CONSULTATION,
        clinicalIntent = "Ask permission to examine and set expectations",
        marathi = "आता तपासणी करू का? जास्त वेळ लागणार नाही.",
        transliteration = "Aattaa tapaasni karoo kaa? Jaast vel laagnaar naahii.",
        english = "Shall I examine you now? It will not take long.",
        patientReplies = listOf(
            PatientReply("हो, करा.", "Ho, karaa.", "Yes, go ahead."),
        ),
        usageNote = "Saying how long it takes removes most of the fear. Pair it with 'पडदा लावतो' for any examination under clothing.",
        wordBankDistractors = listOf("औषध", "रिपोर्ट", "इंजेक्शन"),
    ),

    // --- STAGE 2, LESSON 12: UNDERSTANDING RESPONSES ---
    ClinicalPhrase(
        id = "p_resp_yes_or_no",
        stageId = 2,
        category = PhraseCategory.CONSULTATION,
        clinicalIntent = "Get a clear answer from a patient who rambles",
        marathi = "फक्त हो की नाही सांगा, मी समजून घेतो.",
        transliteration = "Phakt ho kee naahii saangaa, mee samajoon gheto.",
        english = "Just say yes or no, I will understand.",
        patientReplies = listOf(
            PatientReply("नाही.", "Naahii.", "No."),
            PatientReply("हो, थोडसं.", "Ho, thodasam.", "Yes, a little."),
        ),
        usageNote = "Say it gently. It reads as impatience if your tone is flat, so keep the face relaxed.",
        wordBankDistractors = listOf("कदाचित", "नंतर", "पुन्हा"),
    ),
    ClinicalPhrase(
        id = "p_resp_not_sure",
        stageId = 2,
        category = PhraseCategory.CONSULTATION,
        clinicalIntent = "Reassure a patient who is unsure of an answer",
        marathi = "काही खात्री नाही? काळजी नको, अंदाज सांगा.",
        transliteration = "Kaahii khaatri naahii? Kaajaljee nako, andaaj saangaa.",
        english = "Not sure? Do not worry, just give me your best guess.",
        patientReplies = listOf(
            PatientReply("असं वाटतं, पण नक्की माहीत नाही.", "Asam vaattam, pan nakkee maahit naahii.", "I think so, but I am not certain."),
        ),
        usageNote = "Patients hide uncertainty to avoid looking careless. An allowed 'I do not know' is more accurate than a forced answer.",
        wordBankDistractors = listOf("खोटं", "नक्की", "पुरेसं"),
    ),
    ClinicalPhrase(
        id = "p_resp_summarise_back",
        stageId = 2,
        category = PhraseCategory.CONSULTATION,
        clinicalIntent = "Confirm your understanding with the patient",
        marathi = "म्हणजे दोन दिवसांपासून ताप आणि अंगदुखी, बरोबर?",
        transliteration = "Mhanje don divsaanpasoon taap aani angdukhee, barobar?",
        english = "So that is two days of fever and body ache, correct?",
        patientReplies = listOf(
            PatientReply("हो, बरोबर.", "Ho, barobar.", "Yes, that is right."),
            PatientReply("ताप दोन दिवस, पण अंगदुखी आजच सुरू झाली.", "Taap don divas, pan angdukhee aajach suru jhaalee.", "Fever for two days, but the body ache started today."),
        ),
        usageNote = "Replace the two symptoms with whatever the patient actually said. The correction they give is often the most useful sentence of the interview.",
        wordBankDistractors = listOf("कदाचित", "नाही", "उद्या"),
    ),
)
