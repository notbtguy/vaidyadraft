package com.example.data.curriculum

import com.example.data.model.ClinicalPhrase
import com.example.data.model.PatientReply
import com.example.data.model.PhraseCategory

/**
 * Stage 3 lessons 16, 19, 20, 21, 22, 23 and 24 from the curriculum PDF.
 */
val phrasesStage3Gaps: List<ClinicalPhrase> = listOf(
    // --- LESSON 16: RESPIRATORY SYMPTOMS ---
    ClinicalPhrase(
        id = "p_resp_cough_days",
        stageId = 3,
        category = PhraseCategory.SYSTEMS,
        clinicalIntent = "Establish the duration of a cough",
        marathi = "खोकला किती दिवसांपासून आहे?",
        transliteration = "Khoklaa kiti divsaanpasoon aahe?",
        english = "For how many days have you had the cough?",
        patientReplies = listOf(
            PatientReply("आठ दिवसांपासून.", "Aath divsaanpasoon.", "For eight days."),
            PatientReply("महिनाभरापासून आहे, बरा होत नाही.", "Mahinaabharaapasoon aahe, baraa hot naahii.", "It has been a month and it is not settling."),
        ),
        usageNote = "A cough over three weeks changes the differential. Ask it as a duration question, not 'is it long?'",
        wordBankDistractors = listOf("ताप", "दम", "कफ"),
    ),
    ClinicalPhrase(
        id = "p_resp_breath_on_walking",
        stageId = 3,
        category = PhraseCategory.SYSTEMS,
        clinicalIntent = "Grade breathlessness against everyday activity",
        marathi = "चालल्यावर किंवा जिने चढल्यावर दम लागतो का?",
        transliteration = "Chaalyavar kinvaa jine chadhlyavar dam laagto kaa?",
        english = "Do you get breathless when you walk or climb stairs?",
        patientReplies = listOf(
            PatientReply("जिने चढल्यावर खूप दम लागतो.", "Jine chadhlyavar khoop dam laagto.", "Climbing stairs makes me very breathless."),
            PatientReply("आता अंथरुणावरही दम लागतो.", "Aattaa antharunaavarahi dam laagto.", "Now I am breathless even in bed."),
        ),
        usageNote = "The answer grades severity for you. Breathless at rest is an emergency, not an OPD complaint.",
        wordBankDistractors = listOf("खोकला", "झोप", "भूक"),
    ),
    ClinicalPhrase(
        id = "p_resp_chest_on_breathing",
        stageId = 3,
        category = PhraseCategory.SYSTEMS,
        clinicalIntent = "Screen for pleuritic chest pain",
        marathi = "खोल श्वास घेताना छातीत दुखतं का?",
        transliteration = "Khol shvaas ghetaanaa chhaateet dukhta kaa?",
        english = "Does your chest hurt when you breathe deeply?",
        patientReplies = listOf(
            PatientReply("हो, खोल श्वास घेताना टोचतं.", "Ho, khol shvaas ghetaanaa tochatam.", "Yes, it stabs when I breathe in."),
        ),
        usageNote = "Pleuritic pain with fever needs urgent review. Escalate rather than reassure.",
        wordBankDistractors = listOf("पोट", "पाठ", "घसा"),
    ),

    // --- LESSON 19: PAST MEDICAL AND SURGICAL HISTORY ---
    ClinicalPhrase(
        id = "p_past_major_illness",
        stageId = 3,
        category = PhraseCategory.HISTORY,
        clinicalIntent = "Screen for previous major illness",
        marathi = "आधी कधी मोठा आजार झाला आहे का?",
        transliteration = "Aadhee kadhee mothaa aajaar jhaalaa aahe kaa?",
        english = "Have you ever had a major illness before?",
        patientReplies = listOf(
            PatientReply("पाच वर्षांपूर्वी कावीळ झाली होती.", "Paach varshaanpoorvee kaaveel jhaalee hotee.", "I had jaundice five years ago."),
            PatientReply("काही नाही, आजवर भेटलो नाही डॉक्टरकडे.", "Kaahii naahii, aajavar bhetlo naahii doctorakade.", "Nothing, I have never seen a doctor."),
        ),
        usageNote = "Never treated is itself a finding. It tells you how much baseline investigation this patient needs.",
        wordBankDistractors = listOf("ऑपरेशन", "औषध", "ताप"),
    ),
    ClinicalPhrase(
        id = "p_past_surgery",
        stageId = 3,
        category = PhraseCategory.HISTORY,
        clinicalIntent = "Ask about previous operations",
        marathi = "कधी ऑपरेशन झालं आहे का? कशासाठी?",
        transliteration = "Kadhee operation jhaalam aahe kaa? Kashaasaathee?",
        english = "Have you ever had an operation? What was it for?",
        patientReplies = listOf(
            PatientReply("दहा वर्षांपूर्वी पोटाचं ऑपरेशन झालं.", "Dahaa varshaanpoorvee potaacham operation jhaalam.", "I had an abdominal operation ten years ago."),
        ),
        usageNote = "A scar without a story is a red flag for a patient who does not know their own history. Ask to see it.",
        wordBankDistractors = listOf("औषध", "तपासणी", "इंजेक्शन"),
    ),
    ClinicalPhrase(
        id = "p_past_admission",
        stageId = 3,
        category = PhraseCategory.HISTORY,
        clinicalIntent = "Ask about previous hospital admissions",
        marathi = "या आधी रुग्णालयात दाखल व्हायचं झालं होतं का?",
        transliteration = "Yaa aadhee rugnaalayaat daakhal vhaaycham jhaalam hotam kaa?",
        english = "Have you been admitted to hospital before this?",
        patientReplies = listOf(
            PatientReply("गेल्या वर्षी तीन दिवस दाखल होतो.", "Gelyaa varshee teen divas daakhal hoto.", "I was admitted for three days last year."),
        ),
        usageNote = "Ask why they were admitted and whether they were discharged on medicines. Both change today's plan.",
        wordBankDistractors = listOf("घरी", "गावी", "कामावर"),
    ),

    // --- LESSON 20: MEDICATION HISTORY ---
    ClinicalPhrase(
        id = "p_med_daily_list",
        stageId = 3,
        category = PhraseCategory.HISTORY,
        clinicalIntent = "List the medicines the patient takes daily",
        marathi = "आता रोज कोणती औषधं घेता? नावं सांगा.",
        transliteration = "Aattaa roj konti aushadha ghetaa? Naavam saangaa.",
        english = "Which medicines do you take every day? Tell me the names.",
        patientReplies = listOf(
            PatientReply("एक पांढरी गोळी सकाळी घेतो.", "Ek paandharee golee sakaalee gheto.", "I take one white tablet in the morning."),
            PatientReply("नाव माहीत नाही, पाकिट आणलं आहे.", "Naav maahit naahii, paakit aaanlam aahe.", "I do not know the name, I brought the strip."),
        ),
        usageNote = "Ask to see the strips or the old prescription. Colour and shape are unreliable, the strip never lies.",
        wordBankDistractors = listOf("रिपोर्ट", "ताप", "ऑपरेशन"),
    ),
    ClinicalPhrase(
        id = "p_med_missed_doses",
        stageId = 3,
        category = PhraseCategory.HISTORY,
        clinicalIntent = "Find out whether doses are being missed",
        marathi = "कधी गोळी घ्यायची चुकली आहे का?",
        transliteration = "Kadhee golee ghyaaychee chuklee aahe kaa?",
        english = "Have you ever missed a dose?",
        patientReplies = listOf(
            PatientReply("कधीकधी विसरतो.", "Kadhikadhee visarto.", "Sometimes I forget."),
            PatientReply("नियमित घेतो, एकही चुकत नाही.", "Niyamit gheto, ekehi chukat naahii.", "I take them regularly, I never miss one."),
        ),
        usageNote = "Ask without judgement. A missed-dose answer is a chance to simplify the regimen, not to scold.",
        wordBankDistractors = listOf("घेतली", "आठवतं", "पुरेशी"),
    ),
    ClinicalPhrase(
        id = "p_med_who_prescribed",
        stageId = 3,
        category = PhraseCategory.HISTORY,
        clinicalIntent = "Find out who prescribed the current medicines",
        marathi = "ही औषधं कोणी लिहून दिली?",
        transliteration = "Hee aushadha koni lihoon dilee?",
        english = "Who prescribed these medicines?",
        patientReplies = listOf(
            PatientReply("गावच्या डॉक्टरांनी दिली.", "Gaavachyaa doctoraannii dilee.", "The doctor in my village gave them."),
            PatientReply("मीच औषधांच्या दुकानातून घेतली.", "Meech aushadhaanchyaa dukaan-aatoon ghetlee.", "I bought them myself from the medical shop."),
        ),
        usageNote = "Self-medication, especially steroids and antibiotics from a shop, changes what you are looking at.",
        wordBankDistractors = listOf("कोणी", "कधी", "कुठे"),
    ),

    // --- LESSON 21: ALLERGIES AND ADVERSE REACTIONS ---
    ClinicalPhrase(
        id = "p_allergy_rash_after_medicine",
        stageId = 3,
        category = PhraseCategory.HISTORY,
        clinicalIntent = "Screen for a drug reaction rather than a vague allergy",
        marathi = "कोणतंही औषध घेतल्यावर अंगावर पुरळ आलं आहे का?",
        transliteration = "Kontahi aushadh ghetlyaavar angaavar pural aalam aahe kaa?",
        english = "Have you ever had a rash after taking any medicine?",
        patientReplies = listOf(
            PatientReply("हो, एका गोळीनंतर अंगभर पुरळ आलं होतं.", "Ho, ekaa goleenaantar angabhar pural aalam hotam.", "Yes, one tablet gave me a rash all over."),
            PatientReply("कधी झालं नाही.", "Kadhee jhaalam naahii.", "Never happened."),
        ),
        usageNote = "A described reaction is usable information. 'Allergy' with no reaction is not, so ask what actually happened.",
        wordBankDistractors = listOf("इंजेक्शन", "खोकला", "ताप"),
    ),
    ClinicalPhrase(
        id = "p_allergy_food",
        stageId = 3,
        category = PhraseCategory.HISTORY,
        clinicalIntent = "Screen for food allergy",
        marathi = "कोणत्याही खाण्याची ॲलर्जी आहे का?",
        transliteration = "Kontyaahi khaanyaachee allergy aahe kaa?",
        english = "Are you allergic to any food?",
        patientReplies = listOf(
            PatientReply("शेंगदाण्याने त्रास होतो.", "Shengdaanyaanne traas hoto.", "Groundnuts cause a problem for me."),
        ),
        usageNote = "Worth asking before any contrast study or anaesthesia, and before advising a diet.",
        wordBankDistractors = listOf("औषध", "पाणी", "दूध"),
    ),
    ClinicalPhrase(
        id = "p_allergy_what_happened",
        stageId = 3,
        category = PhraseCategory.HISTORY,
        clinicalIntent = "Characterise the allergic reaction",
        marathi = "मग काय होतं — खाज, श्वास लागणं की काही और?",
        transliteration = "Mag kaay hotam — khaaj, shvaas laagnam kee kaahii aur?",
        english = "What happens then, itching, breathing trouble, or something else?",
        patientReplies = listOf(
            PatientReply("अंग खाजतं आणि श्वास गरगरतो.", "Ang khaajatam aani shvaas gargarato.", "I itch and my breathing gets wheezy."),
        ),
        usageNote = "Breathing involvement is the answer that changes management. Record it in the case paper in words the next doctor can act on.",
        wordBankDistractors = listOf("उलटी", "ताप", "डोकं दुखणं"),
    ),

    // --- LESSON 22: FAMILY HISTORY ---
    ClinicalPhrase(
        id = "p_family_same_illness",
        stageId = 3,
        category = PhraseCategory.HISTORY,
        clinicalIntent = "Ask whether the same illness runs in the family",
        marathi = "घरात कोणाला हाच आजार आहे का?",
        transliteration = "Gharaat konaalaa haach aajaar aahe kaa?",
        english = "Does anyone at home have the same illness?",
        patientReplies = listOf(
            PatientReply("आईला पण ताप येतोय.", "Aaila pan taap yetoy.", "My mother has fever too."),
            PatientReply("घरात कोणालाच नाही.", "Gharaat konaalaach naahii.", "Nobody at home has it."),
        ),
        usageNote = "Infectious illness in the household changes who needs screening and what you tell the family.",
        wordBankDistractors = listOf("गावात", "शेजारी", "कामावर"),
    ),
    ClinicalPhrase(
        id = "p_family_diabetes_bp",
        stageId = 3,
        category = PhraseCategory.HISTORY,
        clinicalIntent = "Screen inherited metabolic risk",
        marathi = "आई-वडिलांना मधुमेह किंवा उच्च रक्तदाब आहे का?",
        transliteration = "Aai-vadilaannaa madhumeh kinvaa uchchh raktadaab aahe kaa?",
        english = "Do your parents have diabetes or high blood pressure?",
        patientReplies = listOf(
            PatientReply("वडिलांना मधुमेह आहे.", "Vadilaannaa madhumeh aahe.", "My father has diabetes."),
        ),
        usageNote = "Ask about siblings too if the patient is young. Early diabetes and heart disease in the family change your index of suspicion.",
        wordBankDistractors = listOf("कर्करोग", "दमा", "क्षयरोग"),
    ),
    ClinicalPhrase(
        id = "p_family_heart_kidney",
        stageId = 3,
        category = PhraseCategory.HISTORY,
        clinicalIntent = "Ask about heart and kidney disease in the family",
        marathi = "घरात हृदयविकार किंवा मूत्रपिंडाचा आजार आहे का?",
        transliteration = "Gharaat hridayvikaar kinvaa mootrapindaa-chaa aajaar aahe kaa?",
        english = "Is there heart or kidney disease in the family?",
        patientReplies = listOf(
            PatientReply("आजोबांना हृदयविकार होता.", "Aajobaannaa hridayvikaar hotaa.", "My grandfather had heart disease."),
        ),
        usageNote = "Useful before any medicine that loads the kidney, and when the patient is young with hypertension.",
        wordBankDistractors = listOf("मधुमेह", "कावीळ", "दमा"),
    ),

    // --- LESSON 23: PERSONAL AND SOCIAL HISTORY ---
    ClinicalPhrase(
        id = "p_social_occupation",
        stageId = 3,
        category = PhraseCategory.HISTORY,
        clinicalIntent = "Understand work exposure without sounding nosy",
        marathi = "तुमचं काम काय आहे? कामात धूळ किंवा रसायनं आहेत का?",
        transliteration = "Tumcham kaam kaay aahe? Kaamaat dhool kinvaa rasayn aahet kaa?",
        english = "What work do you do? Is there dust or chemicals at work?",
        patientReplies = listOf(
            PatientReply("शेतात काम करतो.", "Shetaat kaam karto.", "I work in the fields."),
            PatientReply("फॅक्टरीत धूळ खूप आहे.", "Factory-t dhool khoop aahe.", "There is a lot of dust in the factory."),
        ),
        usageNote = "Ask it as curiosity about their day, not as a form. Occupational exposure explains a lot of breathlessness and skin disease.",
        wordBankDistractors = listOf("गाव", "घर", "शाळा"),
    ),
    ClinicalPhrase(
        id = "p_social_tobacco_detail",
        stageId = 3,
        category = PhraseCategory.HISTORY,
        clinicalIntent = "Quantify tobacco use in neutral language",
        marathi = "तंबाखू किंवा सिगारेट किती वर्षांपासून, दिवसाला किती?",
        transliteration = "Tambakhoo kinvaa cigarette kiti varshaanpasoon, divsaalaa kiti?",
        english = "For how many years, and how many a day?",
        patientReplies = listOf(
            PatientReply("वीस वर्षांपासून, दिवसाला दहा.", "Vees varshaanpasoon, divsaalaa dahaa.", "Twenty years, ten a day."),
            PatientReply("सोडून दिली, पाच वर्षं झाली.", "Sodoon dilee, paach varsham jhaalee.", "I quit five years ago."),
        ),
        usageNote = "Ask quantity, not whether they use it. A number is usable; yes or no is not, and it invites defensiveness.",
        wordBankDistractors = listOf("चहा", "कॉफी", "मिठाई"),
    ),
    ClinicalPhrase(
        id = "p_social_diet_sleep",
        stageId = 3,
        category = PhraseCategory.HISTORY,
        clinicalIntent = "Ask about diet and sleep in everyday terms",
        marathi = "रोजचं जेवण आणि झोप कशी आहे?",
        transliteration = "Rojcham jevan aani zop kashee aahe?",
        english = "How are your daily food and sleep?",
        patientReplies = listOf(
            PatientReply("कामामुळे जेवण वेळेवर होत नाही, झोपही कमी.", "Kaamaamule jevan velewar hot naahii, zophi kamee.", "Work makes my meals irregular and I sleep little."),
        ),
        usageNote = "One open question here often explains weight loss, fatigue and poor sugar control better than a checklist.",
        wordBankDistractors = listOf("व्यायाम", "प्रवास", "कुटुंब"),
    ),

    // --- LESSON 24: MENSTRUAL AND OBSTETRIC HISTORY ---
    ClinicalPhrase(
        id = "p_menses_regular",
        stageId = 3,
        category = PhraseCategory.HISTORY,
        clinicalIntent = "Ask about menstrual regularity respectfully",
        marathi = "मासिक पाळी नियमित येते का?",
        transliteration = "Maasik paalee niyamit yete kaa?",
        english = "Are your periods regular?",
        patientReplies = listOf(
            PatientReply("हो, नियमित येते.", "Ho, niyamit yete.", "Yes, they are regular."),
            PatientReply("दोन महिन्यांपासून आलेली नाही.", "Don mahinyaanpasoon aalelee naahii.", "I have not had one for two months."),
        ),
        usageNote = "Ask privately, with no relative in the room unless the patient asks for them. Explain why you are asking before you start.",
        wordBankDistractors = listOf("ताप", "खोकला", "झोप"),
    ),
    ClinicalPhrase(
        id = "p_menses_last_date",
        stageId = 3,
        category = PhraseCategory.HISTORY,
        clinicalIntent = "Establish the last menstrual period",
        marathi = "शेवटची पाळी कधी आली होती?",
        transliteration = "Shevatchee paalee kadhee aalee hotee?",
        english = "When did your last period start?",
        patientReplies = listOf(
            PatientReply("गेल्या महिन्याच्या पाच तारखेला.", "Gelyaa mahinyaachyaa paach taarakhelaa.", "On the fifth of last month."),
        ),
        usageNote = "Every woman of childbearing age gets this question before an X-ray, a scan or any new medicine. Ask it the same way every time.",
        wordBankDistractors = listOf("आज", "उद्या", "काल"),
    ),
    ClinicalPhrase(
        id = "p_menses_pain",
        stageId = 3,
        category = PhraseCategory.HISTORY,
        clinicalIntent = "Ask about period pain without embarrassment",
        marathi = "पाळीच्या वेळी खूप दुखतं का?",
        transliteration = "Paaleechyaa veli khoop dukhta kaa?",
        english = "Do you get a lot of pain during your periods?",
        patientReplies = listOf(
            PatientReply("पहिल्या दिवशी खूप दुखतं, गोळी घ्यावी लागते.", "Pahilyaa divashee khoop dukhtam, golee ghyaavee laagte.", "The first day is very painful, I have to take a tablet."),
        ),
        usageNote = "Severe period pain that stops daily work is not normal and should not be dismissed as something to bear.",
        wordBankDistractors = listOf("औषध", "आराम", "पाणी"),
    ),
)
