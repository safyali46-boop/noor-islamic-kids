package com.noor.islamicforkids.data

object AdhkarData {

    val tasbihPresets = listOf(
        TasbihPreset("subhan", "سُبْحَانَ اللَّهِ", "تنزيه الله عن كل نقص", 33),
        TasbihPreset("hamd", "الْحَمْدُ لِلَّهِ", "الشكر والثناء لله على نعمه", 33),
        TasbihPreset("akbar", "اللَّهُ أَكْبَرُ", "الله أعظم من كل شيء", 34),
        TasbihPreset("istighfar", "أَسْتَغْفِرُ اللَّهَ", "طلب المغفرة من الله", 33),
        TasbihPreset("salawat", "اللَّهُمَّ صَلِّ عَلَى مُحَمَّدٍ", "الصلاة على نبينا الكريم ﷺ", 10),
        TasbihPreset("tahlil", "لَا إِلَهَ إِلَّا اللَّهُ", "أفضل الذكر وتوحيد الله", 33)
    )

    val adhkarList = listOf(
        // Morning
        DhikrItem(
            id = "m1",
            category = AdhkarCategory.MORNING,
            title = "دعاء الاستيقاظ",
            arabicText = "الْحَمْدُ لِلَّهِ الَّذِي أَحْيَانَا بَعْدَ مَا أَمَاتَنَا وَإِلَيْهِ النُّشُورُ",
            meaning = "الحمد لله الذي أعاد لنا الحياة بعد النوم وأيقظنا بخير.",
            repeatCount = 1,
            rewardNote = "نبدأ يومنا بالشكر لله",
            stars = 5
        ),
        DhikrItem(
            id = "m2",
            category = AdhkarCategory.MORNING,
            title = "ذكر الصباح الجميل",
            arabicText = "أَصْبَحْنَا وَأَصْبَحَ الْمُلْكُ لِلَّهِ، وَالْحَمْدُ لِلَّهِ، لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ",
            meaning = "دخل علينا الصباح والكون كله ملك لله وحده.",
            repeatCount = 1,
            rewardNote = "حفظ وبركة في بداية اليوم",
            stars = 5
        ),
        DhikrItem(
            id = "m3",
            category = AdhkarCategory.MORNING,
            title = "الرضا بالله والإسلام",
            arabicText = "رَضِيتُ بِاللَّهِ رَبًّا، وَبِالْإِسْلَامِ دِينًا، وَبِمُحَمَّدٍ ﷺ نَبِيًّا",
            meaning = "أنا فرح وسعيد بأن الله ربي، والإسلام ديني، ومحمدًا ﷺ نبيي.",
            repeatCount = 3,
            rewardNote = "من قالها ثلاثًا كان حقًا على الله أن يرضيه",
            stars = 10
        ),
        DhikrItem(
            id = "m4",
            category = AdhkarCategory.MORNING,
            title = "دعاء العلم النافع",
            arabicText = "اللَّهُمَّ إِنِّي أَسْأَلُكَ عِلْمًا نَافِعًا، وَرِزْقًا طَيِّبًا، وَعَمَلًا مُتَقَبَّلًا",
            meaning = "يا رب ارزقني علمًا ينفعني وطعامًا حلالًا وعملًا صالحًا تقبله مني.",
            repeatCount = 1,
            rewardNote = "يقال بعد صلاة الفجر وفي الصباح",
            stars = 5
        ),

        // Evening
        DhikrItem(
            id = "e1",
            category = AdhkarCategory.EVENING,
            title = "ذكر المساء",
            arabicText = "أَمْسَيْنَا وَأَمْسَى الْمُلْكُ لِلَّهِ، وَالْحَمْدُ لِلَّهِ، لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ",
            meaning = "دخل علينا المساء وكل ما في الكون ملك لله.",
            repeatCount = 1,
            rewardNote = "شكر الله عند غروب الشمس",
            stars = 5
        ),
        DhikrItem(
            id = "e2",
            category = AdhkarCategory.EVENING,
            title = "الحفظ من كل شر",
            arabicText = "بِسْمِ اللَّهِ الَّذِي لَا يَضُرُّ مَعَ اسْمِهِ شَيْءٌ فِي الْأَرْضِ وَلَا فِي السَّمَاءِ وَهُوَ السَّمِيعُ الْعَلِيمُ",
            meaning = "أستعين باسم الله الذي يحفظني من كل أذى.",
            repeatCount = 3,
            rewardNote = "حصن قوي للمسلم في الصباح والمساء",
            stars = 10
        ),
        DhikrItem(
            id = "e3",
            category = AdhkarCategory.EVENING,
            title = "سؤال العفو والعافية",
            arabicText = "اللَّهُمَّ إِنِّي أَسْأَلُكَ الْعَافِيَةَ فِي الدُّنْيَا وَالْآخِرَةِ",
            meaning = "يا الله احفظني في صحتي وديني وأهلي.",
            repeatCount = 1,
            rewardNote = "دعاء يحبه النبي ﷺ",
            stars = 5
        ),

        // Sleep
        DhikrItem(
            id = "s1",
            category = AdhkarCategory.SLEEP,
            title = "دعاء النوم",
            arabicText = "بِاسْمِكَ اللَّهُمَّ أَمُوتُ وَأَحْيَا",
            meaning = "باسمك يا الله أنام وبقدرتك أستيقظ.",
            repeatCount = 1,
            rewardNote = "ننام مطمئنين بذكر الله",
            stars = 5
        ),
        DhikrItem(
            id = "s2",
            category = AdhkarCategory.SLEEP,
            title = "تسبيح قبل النوم",
            arabicText = "سُبْحَانَ اللَّهِ (33) • الْحَمْدُ لِلَّهِ (33) • اللَّهُ أَكْبَرُ (34)",
            meaning = "وصية النبي ﷺ لابنته فاطمة رضي الله عنها تمنح القوة والراحة.",
            repeatCount = 1,
            rewardNote = "هدية نبوية رائعة قبل النوم",
            stars = 10
        ),
        DhikrItem(
            id = "s3",
            category = AdhkarCategory.SLEEP,
            title = "الاستعاذة بكلمات الله",
            arabicText = "أَعُوذُ بِكَلِمَاتِ اللَّهِ التَّامَّاتِ مِنْ شَرِّ مَا خَلَقَ",
            meaning = "أحتمي بالله العظيم من كل سوء.",
            repeatCount = 3,
            rewardNote = "أمان وهدوء في الليل",
            stars = 5
        ),

        // Daily Life
        DhikrItem(
            id = "d1",
            category = AdhkarCategory.DAILY,
            title = "قبل الطعام",
            arabicText = "بِسْمِ اللَّهِ",
            meaning = "نبدأ أكلنا باسم الله ليبارك لنا في الطعام.",
            repeatCount = 1,
            rewardNote = "وإن نسينا نقول: بسم الله أوله وآخره",
            stars = 5
        ),
        DhikrItem(
            id = "d2",
            category = AdhkarCategory.DAILY,
            title = "بعد الطعام",
            arabicText = "الْحَمْدُ لِلَّهِ الَّذِي أَطْعَمَنَا وَسَقَانَا وَجَعَلَنَا مُسْلِمِينَ",
            meaning = "شكر الله على نعمة الطعام والشراب والإسلام.",
            repeatCount = 1,
            rewardNote = "الشكر يزيد النعم",
            stars = 5
        ),
        DhikrItem(
            id = "d3",
            category = AdhkarCategory.DAILY,
            title = "عند الخروج من المنزل",
            arabicText = "بِسْمِ اللَّهِ، تَوَكَّلْتُ عَلَى اللَّهِ، وَلَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ",
            meaning = "أخرج من بيتي معتمدًا على حفظ الله وتوفيقه.",
            repeatCount = 1,
            rewardNote = "تقول لك الملائكة: هُديت وكُفيت ووُقيت",
            stars = 5
        ),
        DhikrItem(
            id = "d4",
            category = AdhkarCategory.DAILY,
            title = "دعاء ركوب السيارة والسفر",
            arabicText = "سُبْحَانَ الَّذِي سَخَّرَ لَنَا هَذَا وَمَا كُنَّا لَهُ مُقْرِنِينَ وَإِنَّا إِلَى رَبِّنَا لَمُنْقَلِبُونَ",
            meaning = "نسبح الله الذي سهّل لنا وسائل السفر والتنقل.",
            repeatCount = 1,
            rewardNote = "من سنة نبينا ﷺ في السفر",
            stars = 5
        ),
        DhikrItem(
            id = "d5",
            category = AdhkarCategory.DAILY,
            title = "دعاء للوالدين",
            arabicText = "رَبِّ ارْحَمْهُمَا كَمَا رَبَّيَانِي صَغِيرًا",
            meaning = "يا رب ارحم أمي وأبي واحفظهما كما اعتنيا بي.",
            repeatCount = 1,
            rewardNote = "أجمل هدية نقدمها لوالدينا كل يوم",
            stars = 10
        ),

        // After Prayer
        DhikrItem(
            id = "p1",
            category = AdhkarCategory.PRAYER,
            title = "الاستغفار بعد السلام",
            arabicText = "أَسْتَغْفِرُ اللَّهَ، أَسْتَغْفِرُ اللَّهَ، أَسْتَغْفِرُ اللَّهَ",
            meaning = "نطلب من الله أن يغفر لنا أي نقص في صلاتنا.",
            repeatCount = 3,
            rewardNote = "أول ما نقوله بعد السلام من الصلاة",
            stars = 5
        ),
        DhikrItem(
            id = "p2",
            category = AdhkarCategory.PRAYER,
            title = "دعاء السلام",
            arabicText = "اللَّهُمَّ أَنْتَ السَّلَامُ وَمِنْكَ السَّلَامُ تَبَارَكْتَ يَا ذَا الْجَلَالِ وَالْإِكْرَامِ",
            meaning = "يا الله أنت مصدر الأمن والسلام.",
            repeatCount = 1,
            rewardNote = "من أذكار بعد الصلاة الثابتة",
            stars = 5
        ),
        DhikrItem(
            id = "p3",
            category = AdhkarCategory.PRAYER,
            title = "دعاء العون على الذكر",
            arabicText = "اللَّهُمَّ أَعِنِّي عَلَى ذِكْرِكَ وَشُكْرِكَ وَحُسْنِ عِبَادَتِكَ",
            meaning = "يا رب ساعدني دائمًا أن أذكرك وأشكرك وأحسن عبادتك.",
            repeatCount = 1,
            rewardNote = "وصية غالية من النبي ﷺ لمعاذ بن جبل",
            stars = 10
        )
    )
}
