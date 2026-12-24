package com.noor.islamicforkids.data

object QuizData {

    val questions = listOf(
        // LITTLE (3-6)
        QuizQuestion(
            id = "q_l1",
            category = "أذكار",
            tier = AgeTier.LITTLE,
            question = "ماذا نقول قبل أن نبدأ الأكل؟",
            options = listOf("بِسْمِ اللَّهِ", "مَعَ السَّلَامَةِ", "مَسَاءُ الْخَيْرِ"),
            correctIndex = 0,
            explanation = "نقول (بسم الله) قبل الطعام ليبارك الله لنا فيه."
        ),
        QuizQuestion(
            id = "q_l2",
            category = "إيمان",
            tier = AgeTier.LITTLE,
            question = "من هو ربنا وخالقنا جميعًا؟",
            options = listOf("الشمس", "اللَّهُ سبحانه وتعالى", "البحر"),
            correctIndex = 1,
            explanation = "الله وحده هو الذي خلقنا وخلق كل ما في الكون."
        ),
        QuizQuestion(
            id = "q_l3",
            category = "أخلاق",
            tier = AgeTier.LITTLE,
            question = "ما التحية الجميلة التي نلقيها عندما ندخل البيت؟",
            options = listOf("السَّلَامُ عَلَيْكُمْ", "صَمْتًا", "لَا شَيْءَ"),
            correctIndex = 0,
            explanation = "تحيتنا في الإسلام هي: السلام عليكم ورحمة الله وبركاته."
        ),
        QuizQuestion(
            id = "q_l4",
            category = "سيرة",
            tier = AgeTier.LITTLE,
            question = "من هو آخر الأنبياء ونبينا الحبيب؟",
            options = listOf("موسى عليه السلام", "محمد ﷺ", "نوح عليه السلام"),
            correctIndex = 1,
            explanation = "نبينا محمد ﷺ هو خاتم الأنبياء ورحمة للعالمين."
        ),
        QuizQuestion(
            id = "q_l5",
            category = "صلاة",
            tier = AgeTier.LITTLE,
            question = "كم عدد الصلوات المفروضة في اليوم والليلة؟",
            options = listOf("3 صلوات", "5 صلوات", "2 صلاة"),
            correctIndex = 1,
            explanation = "الفجر، الظهر، العصر، المغرب، العشاء = 5 صلوات."
        ),
        QuizQuestion(
            id = "q_l6",
            category = "قرآن",
            tier = AgeTier.LITTLE,
            question = "ما اسم الكتاب الكريم الذي أنزله الله علينا؟",
            options = listOf("القرآن الكريم", "كتاب القصص", "القاموس"),
            correctIndex = 0,
            explanation = "القرآن الكريم كلام الله أنزله على نبينا محمد ﷺ."
        ),
        QuizQuestion(
            id = "q_l7",
            category = "أذكار",
            tier = AgeTier.LITTLE,
            question = "ماذا نقول عندما ننتهي من الطعام؟",
            options = listOf("الْحَمْدُ لِلَّهِ", "تُصْبِحُ عَلَى خَيْرٍ", "مَرْحَبًا"),
            correctIndex = 0,
            explanation = "نشكر الله بعد الطعام بقول: الحمد لله."
        ),
        QuizQuestion(
            id = "q_l8",
            category = "عبادات",
            tier = AgeTier.LITTLE,
            question = "ماذا نفعل قبل أن نصلي؟",
            options = listOf("ننام", "نتوضأ", "نركض"),
            correctIndex = 1,
            explanation = "الوضوء هو الطهارة الجميلة قبل الصلاة."
        ),

        // HERO (7-10)
        QuizQuestion(
            id = "q_h1",
            category = "صلاة",
            tier = AgeTier.HERO,
            question = "كم عدد ركعات صلاة المغرب؟",
            options = listOf("ركعتان", "3 ركعات", "4 ركعات"),
            correctIndex = 1,
            explanation = "صلاة المغرب فرضها 3 ركعات (ركعتان جهريتان ثم ركعة سرية)."
        ),
        QuizQuestion(
            id = "q_h2",
            category = "قرآن",
            tier = AgeTier.HERO,
            question = "ما هي أقصر سورة في القرآن الكريم؟",
            options = listOf("سورة الكوثر", "سورة الفاتحة", "سورة العصر"),
            correctIndex = 0,
            explanation = "سورة الكوثر تتكون من 3 آيات قصيرة، وهي أقصر سورة في القرآن."
        ),
        QuizQuestion(
            id = "q_h3",
            category = "أنبياء",
            tier = AgeTier.HERO,
            question = "من النبي الذي بنى السفينة بأمر الله؟",
            options = listOf("إبراهيم عليه السلام", "نوح عليه السلام", "يونس عليه السلام"),
            correctIndex = 1,
            explanation = "بنى سيدنا نوح عليه السلام السفينة ونجّا الله من آمن معه."
        ),
        QuizQuestion(
            id = "q_h4",
            category = "أركان",
            tier = AgeTier.HERO,
            question = "كم عدد أركان الإسلام؟",
            options = listOf("4 أركان", "5 أركان", "6 أركان"),
            correctIndex = 1,
            explanation = "الشهادتان، الصلاة، الزكاة، الصوم، وحج البيت لمن استطاع إليه سبيلا."
        ),
        QuizQuestion(
            id = "q_h5",
            category = "سيرة",
            tier = AgeTier.HERO,
            question = "ما هو اللقب الذي اشتُهر به النبي ﷺ في مكة؟",
            options = listOf("الفارس القوي", "الصادق الأمين", "الشاعر الحكيم"),
            correctIndex = 1,
            explanation = "لُقّب بالصادق الأمين لصدقه وحفظه لأمانات الناس."
        ),
        QuizQuestion(
            id = "q_h6",
            category = "قرآن",
            tier = AgeTier.HERO,
            question = "في أي سورة نقرأ: (اللَّهُ الصَّمَدُ)؟",
            options = listOf("سورة الفلق", "سورة الإخلاص", "سورة الناس"),
            correctIndex = 1,
            explanation = "توجد في الآية الثانية من سورة الإخلاص."
        ),
        QuizQuestion(
            id = "q_h7",
            category = "أنبياء",
            tier = AgeTier.HERO,
            question = "من النبي الذي ابتلعه الحوت ثم نجّاه الله؟",
            options = listOf("يونس عليه السلام", "موسى عليه السلام", "سليمان عليه السلام"),
            correctIndex = 0,
            explanation = "نجّاه الله بدعائه: لا إله إلا أنت سبحانك إني كنت من الظالمين."
        ),
        QuizQuestion(
            id = "q_h8",
            category = "وضوء",
            tier = AgeTier.HERO,
            question = "كم مرة نمسح الرأس في الوضوء؟",
            options = listOf("مرة واحدة", "ثلاث مرات", "مرتين"),
            correctIndex = 0,
            explanation = "مسح الرأس والأذنين يكون مرة واحدة، بينما غسل الوجه واليدين والقدمين 3 مرات."
        ),
        QuizQuestion(
            id = "q_h9",
            category = "أخلاق",
            tier = AgeTier.HERO,
            question = "ما معنى قول النبي ﷺ: «تبسمك في وجه أخيك صدقة»؟",
            options = listOf("الضحك بصوت عالٍ", "أن الابتسامة اللطيفة لها أجر عند الله", "تجاهل الناس"),
            correctIndex = 1,
            explanation = "الابتسامة تدخل السرور على القلوب ويُثيبنا الله عليها كالصدقة."
        ),

        // YOUTH (11-15)
        QuizQuestion(
            id = "q_y1",
            category = "تفسير",
            tier = AgeTier.YOUTH,
            question = "في سورة العصر، ما الأركان الأربعة للنجاة من الخسران؟",
            options = listOf(
                "الإيمان والعمل الصالح والتواصي بالحق والتواصي بالصبر",
                "المال والعلم والقوة والشهرة",
                "السفر والتجارة والقراءة والنوم"
            ),
            correctIndex = 0,
            explanation = "بيّنت سورة العصر أن النجاح الحقيقي يجمع بين الإيمان والعمل الصالح ونصح الآخرين بالحق والصبر."
        ),
        QuizQuestion(
            id = "q_y2",
            category = "سيرة",
            tier = AgeTier.YOUTH,
            question = "ما أول كلمة نزلت من القرآن الكريم على النبي ﷺ في غار حراء؟",
            options = listOf("صَلِّ", "اقْرَأْ", "اهْجُرْ"),
            correctIndex = 1,
            explanation = "أول آية نزلت هي: (اقْرَأْ بِاسْمِ رَبِّكَ الَّذِي خَلَقَ) مما يدل على قيمة العلم في الإسلام."
        ),
        QuizQuestion(
            id = "q_y3",
            category = "قرآن",
            tier = AgeTier.YOUTH,
            question = "ما معنى كلمة (الماعون) في سورة الماعون؟",
            options = listOf(
                "الأشياء البسيطة التي يستعيرها الناس ويتعاونون بها",
                "الجبال الشاهقة",
                "السفن الكبيرة"
            ),
            correctIndex = 0,
            explanation = "الماعون يشمل الأشياء اليومية الصغيرة التي يعين بها المسلم جاره."
        ),
        QuizQuestion(
            id = "q_y4",
            category = "فقه",
            tier = AgeTier.YOUTH,
            question = "كم عدد ركعات صلاة الفجر وصلاة العشاء على الترتيب؟",
            options = listOf("الفجر 2، العشاء 4", "الفجر 4، العشاء 2", "الفجر 3، العشاء 4"),
            correctIndex = 0,
            explanation = "فرض الفجر ركعتان، وفرض العشاء أربع ركعات."
        ),
        QuizQuestion(
            id = "q_y5",
            category = "أنبياء",
            tier = AgeTier.YOUTH,
            question = "ماذا قال سيدنا يوسف لإخوته حين قدر عليهم في مصر؟",
            options = listOf(
                "سأعاقبكم جميعًا",
                "لا تثريب عليكم اليوم يغفر الله لكم",
                "غادروا فورًا"
            ),
            correctIndex = 1,
            explanation = "اختار يوسف عليه السلام العفو الجميل عند المقدرة."
        ),
        QuizQuestion(
            id = "q_y6",
            category = "عقيدة",
            tier = AgeTier.YOUTH,
            question = "كم عدد أركان الإيمان في الإسلام؟",
            options = listOf("5 أركان", "6 أركان", "7 أركان"),
            correctIndex = 1,
            explanation = "الإيمان بالله، وملائكته، وكتبه، ورسله، واليوم الآخر، والقدر خيره وشره."
        ),
        QuizQuestion(
            id = "q_y7",
            category = "سيرة",
            tier = AgeTier.YOUTH,
            question = "ما هو الدرس الأهم من سورة النصر عند تحقيق الإنجازات؟",
            options = listOf(
                "التباهي أمام الناس",
                "التسبيح والحمد والاستغفار والتواضع لله",
                "التوقف عن العمل الصالح"
            ),
            correctIndex = 1,
            explanation = "أمرت السورة بتسبيح الله وحمده واستغفاره عند تحقق النصر والفتح."
        ),
        QuizQuestion(
            id = "q_y8",
            category = "تاريخ",
            tier = AgeTier.YOUTH,
            question = "في أي عام وُلد نبينا محمد ﷺ؟",
            options = listOf("عام الفيل", "عام الهجرة", "عام الحزن"),
            correctIndex = 0,
            explanation = "وُلد ﷺ في عام الفيل الذي حمى الله فيه الكعبة المشرفة من أصحاب الفيل."
        )
    )

    val memoryPairs = listOf(
        MatchPair("p1", "الصدق", "قول الحقيقة"),
        MatchPair("p2", "الوضوء", "مفتاح الصلاة"),
        MatchPair("p3", "الكوثر", "نهر في الجنة"),
        MatchPair("p4", "نوح", "بناء السفينة"),
        MatchPair("p5", "الصمد", "مقصد كل محتاج"),
        MatchPair("p6", "يونس", "بطن الحوت")
    )

    val badges = listOf(
        BadgeItem(
            id = "first_star",
            title = "بداية النور",
            description = "اجمع أول 15 نجمة",
            emoji = "🌟",
            requiredText = "15 نجمة",
            isUnlocked = { it.stars >= 15 }
        ),
        BadgeItem(
            id = "dhikr_friend",
            title = "صديق الأذكار",
            description = "أتم 3 أذكار يومية",
            emoji = "📿",
            requiredText = "3 أذكار",
            isUnlocked = { it.completedAdhkar.size >= 3 }
        ),
        BadgeItem(
            id = "tasbih_hero",
            title = "بطل التسبيح",
            description = "سبّح 33 تسبيحة بالمسبحة",
            emoji = "💚",
            requiredText = "33 تسبيحة",
            isUnlocked = { it.totalTasbihCount >= 33 }
        ),
        BadgeItem(
            id = "wudu_master",
            title = "الطاهر النظيف",
            description = "أكمل خطوات الوضوء كلها",
            emoji = "💧",
            requiredText = "10 خطوات وضوء",
            isUnlocked = { it.completedWuduSteps.size >= WorshipData.wuduSteps.size }
        ),
        BadgeItem(
            id = "prayer_champ",
            title = "محب الصلاة",
            description = "أكمل خطوات الصلاة كلها",
            emoji = "🕌",
            requiredText = "12 خطوة صلاة",
            isUnlocked = { it.completedPrayerSteps.size >= WorshipData.prayerSteps.size }
        ),
        BadgeItem(
            id = "story_lover",
            title = "قارئ القصص",
            description = "اقرأ 3 قصص من قصص الأنبياء",
            emoji = "📚",
            requiredText = "3 قصص",
            isUnlocked = { it.readStories.size >= 3 }
        ),
        BadgeItem(
            id = "quran_star",
            title = "نجم القرآن",
            description = "أتقن 3 سور من جزء عمّ",
            emoji = "📖",
            requiredText = "3 سور",
            isUnlocked = { it.masteredSurahs.size >= 3 }
        ),
        BadgeItem(
            id = "letters_explorer",
            title = "مستكشف الحروف",
            description = "تعلّم 7 حروف عربية",
            emoji = "🔤",
            requiredText = "7 حروف",
            isUnlocked = { it.learnedLetters.size >= 7 }
        ),
        BadgeItem(
            id = "akhlaq_role",
            title = "القدوة الجميلة",
            description = "طبّق 4 أخلاق إسلامية",
            emoji = "👑",
            requiredText = "4 أخلاق",
            isUnlocked = { it.practicedAkhlaq.size >= 4 }
        ),
        BadgeItem(
            id = "quiz_master",
            title = "عالم المستقبل",
            description = "شارك في المسابقة وحقق 4 إجابات صحيحة",
            emoji = "🏆",
            requiredText = "4 إجابات صحيحة",
            isUnlocked = { it.quizBestScore >= 4 }
        )
    )
}
