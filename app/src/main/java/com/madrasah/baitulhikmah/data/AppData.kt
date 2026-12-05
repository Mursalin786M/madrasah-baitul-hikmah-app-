package com.madrasah.baitulhikmah.data

enum class AppLang(val code: String, val displayName: String, val isRtl: Boolean) {
    BN("bn", "বাংলা", false),
    EN("en", "English", false),
    HI("hi", "हिन्दी", false),
    UR("ur", "اردو", true),
    AR("ar", "العربية", true)
}

data class LangStrings(
    val madrasahName: String,
    val madrasahSub: String,
    val heroBadge: String,
    val heroAddress: String,
    val noticeTitle: String,
    val defaultNotice: String,
    val navHome: String,
    val navFeed: String,
    val navAdmission: String,
    val navKitab: String,
    val navMore: String,
    val qaAdmission: String,
    val qaFeed: String,
    val qaCall: String,
    val qaWhatsapp: String,
    val mapTitle: String,
    val mapSub: String,
    val ytTitle: String,
    val feedTitle: String,
    val feedSub: String,
    val admTitle: String,
    val kitabTitle: String
)

data class FeedPost(val assetFile: String, val title: String)
data class PdfItem(val title: String, val subtitle: String, val pages: List<String>)
data class PlaylistItem(val title: String, val url: String)
data class OnlineBook(val title: String, val subtitle: String, val url: String)

object AppData {
    const val PRIMARY_PHONE = "8609689116"
    const val SECONDARY_PHONE = "7074002629"
    const val UPI_ID = "8609689116@okbizaxis"
    const val SECRET_PIN = "743251"
    const val MAPS_URL = "https://maps.app.goo.gl/uv4hCLAYaBM8uny26"
    const val DEVELOPER_NAME = "Mufti Mursalin"

    fun strings(lang: AppLang): LangStrings = when (lang) {
        AppLang.BN -> LangStrings(
            madrasahName = "মাদ্রাসা বাইতুল হিকমাহ্",
            madrasahSub = "ভবানীপুর, উত্তর ২৪ পরগণা",
            heroBadge = "প্রতিষ্ঠা ২০২৪ • Regd. IV-190202098/24",
            heroAddress = "পো: ভবানীপুর, ভায়া: গোপালপুর, থানা: হাড়োয়া, পিন: ৭৪৩৪৪৫",
            noticeTitle = "জরুরি নোটিশ (লাইভ)",
            defaultNotice = "নতুন শিক্ষাবর্ষে নূরানী, হিফয ও মক্তব বিভাগে ভর্তি চলছে।",
            navHome = "হোম", navFeed = "ফিড", navAdmission = "ভর্তি", navKitab = "কিতাব", navMore = "আরও",
            qaAdmission = "ভর্তি তথ্য ও ফর্ম", qaFeed = "নসিহত ফিড", qaCall = "সরাসরি কল", qaWhatsapp = "হোয়াটসঅ্যাপ",
            mapTitle = "মাদ্রাসার লোকেশন ও পথ-নির্দেশ", mapSub = "Google Maps-এ সরাসরি রাস্তা দেখুন",
            ytTitle = "মাদ্রাসার YouTube প্লেলিস্ট ও ভিডিও",
            feedTitle = "গুরুত্বপূর্ণ নসিহতমূলক কথা", feedSub = "উপদেশ, ইসলামী উক্তি ও বিশেষ ফতোয়া",
            admTitle = "ভর্তি সংক্রান্ত তথ্য ও আবেদন", kitabTitle = "কিতাব, ফতোয়া ও PDF লাইব্রেরি"
        )
        AppLang.EN -> LangStrings(
            madrasahName = "Madrasah Baitul Hikmah",
            madrasahSub = "Bhabanipur, North 24 Parganas",
            heroBadge = "Est. 2024 • Regd. IV-190202098/24",
            heroAddress = "P.O. Bhabanipur, Via-Gopalpur, P.S. Haroa, PIN 743445",
            noticeTitle = "Live Notice",
            defaultNotice = "Admissions are open for Noorani, Hifz & Maktab departments.",
            navHome = "Home", navFeed = "Feed", navAdmission = "Admission", navKitab = "Books", navMore = "More",
            qaAdmission = "Admission & Form", qaFeed = "Nasihat Feed", qaCall = "Direct Call", qaWhatsapp = "WhatsApp",
            mapTitle = "Madrasah Location & Directions", mapSub = "Open route in Google Maps",
            ytTitle = "Madrasah YouTube Playlists",
            feedTitle = "Important Nasihat & Advice", feedSub = "Islamic reminders & Fatwa",
            admTitle = "Admission Details & Form", kitabTitle = "Kitab, Fatwa & PDF Library"
        )
        AppLang.HI -> LangStrings(
            madrasahName = "मदरसा बैतुल हिकमा",
            madrasahSub = "भवानीपुर, उत्तर 24 परगना",
            heroBadge = "स्थापना 2024 • Regd. IV-190202098/24",
            heroAddress = "पोस्ट: भवानीपुर, वाया: गोपालपुर, थाना: हाड़ोआ, पिन: 743445",
            noticeTitle = "ज़रूरी सूचना (लाइव)",
            defaultNotice = "नूरानी, हिफ़्ज़ और मकतब विभाग में दाखिला जारी है।",
            navHome = "होम", navFeed = "फ़ीड", navAdmission = "दाखिला", navKitab = "किताबें", navMore = "और",
            qaAdmission = "दाखिला और फॉर्म", qaFeed = "नसीहत फ़ीड", qaCall = "सीधा कॉल", qaWhatsapp = "व्हाट्सएप",
            mapTitle = "मदरसा लोकेशन और रास्ता", mapSub = "Google Maps में रास्ता देखें",
            ytTitle = "मदरसा YouTube प्लेलिस्ट",
            feedTitle = "महत्वपूर्ण नसीहत और बातें", feedSub = "इस्लामी उपदेश और फ़तवा",
            admTitle = "दाखिला जानकारी और फॉर्म", kitabTitle = "किताब, फ़तवा और PDF लाइब्रेरी"
        )
        AppLang.UR -> LangStrings(
            madrasahName = "مدرسہ بیت الحکمہ",
            madrasahSub = "بھوانی پور، شمالی ۲۴ پرگنہ",
            heroBadge = "قیام ۲۰۲۴ • Regd. IV-190202098/24",
            heroAddress = "پوسٹ: بھوانی پور، وایا: گوپال پور، تھانہ: ہاڑوا، پن: ۷۴۳۴۴۵",
            noticeTitle = "اہم اعلان (لائیو)",
            defaultNotice = "نورانی، حفظ اور مکتب شعبوں میں داخلے جاری ہیں۔",
            navHome = "ہوم", navFeed = "فیڈ", navAdmission = "داخلہ", navKitab = "کتب", navMore = "مزید",
            qaAdmission = "داخلہ و فارم", qaFeed = "نصیحت فیڈ", qaCall = "براہ راست کال", qaWhatsapp = "واٹس ایپ",
            mapTitle = "مدرسہ کا پتہ اور نقشہ", mapSub = "Google Maps میں راستہ دیکھیں",
            ytTitle = "مدرسہ یوٹیوب پلے لسٹس",
            feedTitle = "اہم نصیحت آموز باتیں", feedSub = "اسلامی اقوال اور فتاویٰ",
            admTitle = "داخلہ کی تفصیلات و فارم", kitabTitle = "کتب، فتاویٰ اور پی ڈی ایف لائبریری"
        )
        AppLang.AR -> LangStrings(
            madrasahName = "مدرسة بيت الحكمة",
            madrasahSub = "بهباني بور، بنغال الغربية",
            heroBadge = "تأسست ٢٠٢٤ • Regd. IV-190202098/24",
            heroAddress = "بهباني بور، هاروا، شمال ٢٤ برغنة، الهند ٧٤٣٤٤٥",
            noticeTitle = "إعلان هام",
            defaultNotice = "التسجيل مفتوح لأقسام النورانية وتحفيظ القرآن والمكتب.",
            navHome = "الرئيسية", navFeed = "المنشورات", navAdmission = "القبول", navKitab = "الكتب", navMore = "المزيد",
            qaAdmission = "القبول والتسجيل", qaFeed = "النصائح", qaCall = "اتصال مباشر", qaWhatsapp = "واتساب",
            mapTitle = "موقع المدرسة والاتجاهات", mapSub = "افتح المسار في خرائط جوجل",
            ytTitle = "قوائم يوتيوب المدرسة",
            feedTitle = "نصائح ومواعظ هامة", feedSub = "مواعظ إسلامية وفتاوى",
            admTitle = "تفاصيل القبول والتسجيل", kitabTitle = "مكتبة الكتب والفتاوى PDF"
        )
    }

    val playlists = listOf(
        PlaylistItem("بیانات۔ حضرت مفتی فخر السلام قاسمی", "https://www.youtube.com/playlist?list=PLkc2Z_ov4DWGsehLabF2-MpjqIGTNAXVZ"),
        PlaylistItem("আল হিকমাহ নূরে হেরা", "https://www.youtube.com/playlist?list=PLkc2Z_ov4DWHzJhZzqIZJ5nZ2YiFYCsGr"),
        PlaylistItem("মাদ্রাসা কার্যক্রম ও বিশেষ অনুষ্ঠান", "https://www.youtube.com/playlist?list=PLkc2Z_ov4DWFLUxTk_hlSU_DOc5_tPt7p")
    )

    val campusPhotos = listOf(
        "145772.jpg", "145760.jpg", "145757.jpg",
        "145761.jpg", "145758.jpg", "145759.jpg"
    )

    val feedPosts = listOf(
        FeedPost("209949.jpg", "মক্তব মাদ্রাসা কী? — মাওঃ মোঃ তাহের সাহেব (রহঃ)"),
        FeedPost("209953.jpg", "শেষ পরিণতি — হজরত মাওঃ মুহাম্মদ তাহির সাহেব (রহঃ)"),
        FeedPost("209927.jpg", "মোবাইলে ইমোজি ব্যবহারের শরয়ী বিধান"),
        FeedPost("209951.jpg", "দ্বীনি শিক্ষার গুরুত্ব ও অভিভাবকদের দায়িত্ব"),
        FeedPost("209947.jpg", "শেষ পরিণতি — স্মরণে রাখিও শুধু শেষ পরিণতি"),
        FeedPost("85428.jpg", "ব্যর্থতা মানে শেষ নয় — নতুন করে শুরু করার সুযোগ"),
        FeedPost("85429.jpg", "প্রকৃত শক্তিশালী ব্যক্তি — সহীহ বুখারী"),
        FeedPost("85431.jpg", "শিক্ষা শুধু রেজাল্টের জন্য নয় — মানুষ হওয়ার জন্য"),
        FeedPost("85432.jpg", "ইলম দৌলত থেকে উত্তম"),
        FeedPost("85433.jpg", "প্রশান্ত অন্তরের দোয়া (আরবি)"),
        FeedPost("85434.jpg", "অহংকার করে লাভ নেই — মৃত্যু নিশ্চিত"),
        FeedPost("85435.jpg", "উত্তম জীবনের দোয়া (আরবি)"),
        FeedPost("85438.jpg", "মানুষের প্রতি তিনটি ইহসান"),
        FeedPost("85440.jpg", "প্রকৃত ইলমের পরিচয়"),
        FeedPost("85439.jpg", "খওফে ইলাহী ও নেক আমল"),
        FeedPost("192493.jpg", "সহজ বিবাহ ও যৌতুক বর্জন — উর্দু ও বাংলা"),
        FeedPost("191544.jpg", "একটি সিজদায় আল্লাহর নৈকট্য"),
        FeedPost("191543.jpg", "একমাত্র আল্লাহই সিজদায় সন্তুষ্ট হন"),
        FeedPost("191542.jpg", "স্রষ্টা ও সৃষ্টির সম্পর্ক")
    )

    val fatwaMiras = PdfItem(
        title = "মীরাস ও আমাদের সমাজ (দারুল ইফতা জামপুর)",
        subtitle = "বিশেষ ফতোয়া • মোট ১০ পেজ",
        pages = (1..10).map { "fatwa_miras_$it.jpg" }
    )

    val examResult2026 = PdfItem(
        title = "বাৎসরিক পরীক্ষার ফলাফল (Y-2026)",
        subtitle = "হিফয বিভাগ (পশ্চিমবঙ্গ রাবেতায়ে মাদারিস) • ২ পেজ",
        pages = listOf("result_y2026_1.jpg", "result_y2026_2.jpg")
    )

    val localAmolPdfs = listOf(
        PdfItem("মুমিনের ২৪ ঘন্টার আমল", "১ পেজ • সরাসরি পড়ুন", listOf("pdf_amol24_1.jpg")),
        PdfItem("মুসলমানের পরিচয়", "১ পেজ • সরাসরি পড়ুন", listOf("pdf_porichoy_1.jpg")),
        PdfItem("মুমিনের জীবনের রুটিন", "১ পেজ • সরাসরি পড়ুন", listOf("pdf_routine_1.jpg"))
    )

    val hadithBooks = listOf(
        OnlineBook("সহীহ বুখারী শরীফ (বাংলা অনুবাদ)", "ইসলামিক ফাউন্ডেশন / তাওহীদ পাবলিকেশন্স", "https://archive.org/details/SahihBukhariBangla"),
        OnlineBook("সহীহ মুসলিম শরীফ (বাংলা)", "পূর্ণাঙ্গ খণ্ডসমূহ", "https://archive.org/details/SahihMuslimBangla"),
        OnlineBook("রিয়াযুস সালেহীন (ইমাম নববী রহঃ)", "বাংলা অনুবাদ ও ব্যাখ্যা", "https://archive.org/details/RiyadusSalihinBangla"),
        OnlineBook("মিশকাতুল মাসাবীহ (বাংলা)", "হাদীস সংকলন", "https://archive.org/details/MishkatulMasabihBangla")
    )

    val quranBooks = listOf(
        OnlineBook("আল কুরআনুল কারীম (বাংলা তরজমাসহ)", "সহজ বাংলা অনুবাদ PDF", "https://archive.org/details/AlQuranBanglaTranslation"),
        OnlineBook("৩০তম পারা (আমপারা — তাজবীদসহ)", "হিফয ও নূরানী ছাত্রদের জন্য", "https://archive.org/details/AmparaTajweed"),
        OnlineBook("তাফসীরে মাআরেফুল কুরআন", "মুফতী মুহাম্মদ শফী (রহঃ)", "https://archive.org/details/MaarifulQuranBangla")
    )
}
