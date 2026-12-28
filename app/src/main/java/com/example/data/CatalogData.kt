package com.example.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BakeryDining
import androidx.compose.material.icons.rounded.Coffee
import androidx.compose.material.icons.rounded.Fastfood
import androidx.compose.material.icons.rounded.LocalPizza
import androidx.compose.material.icons.rounded.LunchDining
import androidx.compose.material.icons.rounded.RamenDining
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.RiceBowl
import androidx.compose.material.icons.rounded.SetMeal
import androidx.compose.ui.graphics.Color
import com.example.R
import com.example.data.model.BannerPromo
import com.example.data.model.BrandedStoreTile
import com.example.data.model.CouponOffer
import com.example.data.model.DeliveryAddress
import com.example.data.model.FoodCategory
import com.example.data.model.MenuItem
import com.example.data.model.MenuOption
import com.example.data.model.MenuOptionGroup
import com.example.data.model.OrderRecord
import com.example.data.model.OrderStage
import com.example.data.model.Vendor
import com.example.data.model.VendorType
import com.example.ui.theme.EdaGreen
import com.example.ui.theme.EdaGreenSoft
import com.example.ui.theme.EdaLavenderSoft
import com.example.ui.theme.EdaPeachSoft
import com.example.ui.theme.EdaPinkSoft
import com.example.ui.theme.EdaRed
import com.example.ui.theme.EdaRedSoft
import com.example.ui.theme.EdaYellowSoft

object CatalogData {

    val categories: List<FoodCategory> = listOf(
        FoodCategory("burger", "Burgerlar", Icons.Rounded.LunchDining, EdaPeachSoft, Color(0xFFC8531E), R.drawable.img_gourmet_burger),
        FoodCategory("chicken", "Tovuq", Icons.Rounded.Restaurant, Color(0xFFFFF3E0), Color(0xFFD97706), R.drawable.img_gourmet_burger),
        FoodCategory("pizza", "Pitsa", Icons.Rounded.LocalPizza, Color(0xFFFFF0D9), Color(0xFFC26A00), R.drawable.img_gourmet_burger),
        FoodCategory("osh", "Palov", Icons.Rounded.RiceBowl, EdaYellowSoft, Color(0xFF9C7B00), R.drawable.img_uzbek_plov),
        FoodCategory("lavash", "Lavash", Icons.Rounded.Fastfood, EdaGreenSoft, EdaGreen, R.drawable.img_gourmet_burger),
        FoodCategory("sushi", "Sushi", Icons.Rounded.SetMeal, EdaRedSoft, EdaRed, R.drawable.img_sushi_platter),
        FoodCategory("asian", "Osiyo", Icons.Rounded.RamenDining, EdaLavenderSoft, Color(0xFF6B3FD6), R.drawable.img_sushi_platter),
        FoodCategory("coffee", "Kofe", Icons.Rounded.Coffee, Color(0xFFF3ECE6), Color(0xFF6B4226)),
        FoodCategory("bakery", "Shirinlik", Icons.Rounded.BakeryDining, EdaPinkSoft, Color(0xFFC2306E))
    )

    val defaultCoupons: List<CouponOffer> = listOf(
        CouponOffer(
            id = "c1",
            discountTitle = "Chegirma 30%",
            conditionText = "Birinchi buyurtmaga 50 000 so'mdan",
            code = "BORRASON",
            bgStart = Color(0xFF62EB4C),
            bgEnd = Color(0xFF22BE3A),
            isDarkText = true
        ),
        CouponOffer(
            id = "c2",
            discountTitle = "Chegirma 25 000 so'm",
            conditionText = "Barcha restoranlardan 70 000 so'mdan",
            code = "TEZ25",
            bgStart = Color(0xFF7BF56B),
            bgEnd = Color(0xFF2EC948),
            isDarkText = true
        ),
        CouponOffer(
            id = "c3",
            discountTitle = "Bepul yetkazish",
            conditionText = "Istalgan buyurtma summasiga",
            code = "BEPUL",
            bgStart = Color(0xFFFCE000),
            bgEnd = Color(0xFFFFB800),
            isDarkText = true
        ),
        CouponOffer(
            id = "c4",
            discountTitle = "Olib ketishda −15%",
            conditionText = "Restorandan o'zingiz olib ketganda",
            code = "TAKE15",
            bgStart = Color(0xFF34D399),
            bgEnd = Color(0xFF059669),
            isDarkText = false
        )
    )

    private val plovOptionGroups = listOf(
        MenuOptionGroup(
            id = "g_portion",
            title = "Porsiya hajmi",
            isRequired = true,
            isMultiSelect = false,
            options = listOf(
                MenuOption("p_07", "Standart (0.7 porsiya)", 0),
                MenuOption("p_10", "To'liq (1.0 porsiya)", 9000),
                MenuOption("p_15", "Katta (1.5 porsiya)", 22000)
            )
        ),
        MenuOptionGroup(
            id = "g_extras",
            title = "Qo'shimchalar",
            isRequired = false,
            isMultiSelect = true,
            options = listOf(
                MenuOption("ex_qazi", "Qazi (2 bo'lak)", 14000),
                MenuOption("ex_egg", "Bedana tuxumi (3 dona)", 8000),
                MenuOption("ex_dolma", "Dolma (2 dona)", 12000),
                MenuOption("ex_achichuk", "Achichuk salat", 11000)
            )
        )
    )

    private val burgerOptionGroups = listOf(
        MenuOptionGroup(
            id = "g_combo",
            title = "Kombo qilish",
            isRequired = true,
            isMultiSelect = false,
            options = listOf(
                MenuOption("cb_single", "Faqat taom", 0),
                MenuOption("cb_meal", "Fri + Cola 0.4L bilan", 18000)
            )
        ),
        MenuOptionGroup(
            id = "g_cheese",
            title = "Qo'shimcha masalliqlar",
            isRequired = false,
            isMultiSelect = true,
            options = listOf(
                MenuOption("ch_cheddar", "Qo'shimcha Chedder pishloq", 6000),
                MenuOption("ch_jalapeno", "Achchiq Xalapenyo", 4000),
                MenuOption("ch_sauce", "Chili-sarimsoq sous", 5000)
            )
        )
    )

    private val sushiOptionGroups = listOf(
        MenuOptionGroup(
            id = "g_soy",
            title = "Sous va zanjabil",
            isRequired = false,
            isMultiSelect = true,
            options = listOf(
                MenuOption("s_soy", "Qo'shimcha soya sousi", 4000),
                MenuOption("s_wasabi", "Vasabi", 3000),
                MenuOption("s_spicy", "Spaysi sous", 6000)
            )
        )
    )

    val defaultRestaurants: List<Vendor> = listOf(
        Vendor(
            id = "v_maxway",
            name = "Max Way",
            type = VendorType.RESTAURANT,
            cuisine = "Fastfud, Halol",
            categoryIds = listOf("burger", "chicken", "lavash"),
            rating = 4.7,
            reviewCount = 4120,
            etaMin = 20,
            etaMax = 30,
            distanceKm = "0.8 km",
            deliveryFee = 0,
            freeDeliveryFrom = 50000,
            minOrder = 25000,
            discountPercent = 30,
            promoBadgeAmount = "-30%",
            promoText = "Yangi mijozlarga -30% chegirma",
            isOpen247 = true,
            hasPickup = true,
            isUltima = false,
            address = "Amir Temur shoh ko'chasi, 45",
            workingHours = "24/7",
            heroImageRes = R.drawable.img_gourmet_burger,
            badgeText = "Top",
            menu = listOf(
                MenuItem(
                    id = "m_mw_1",
                    vendorId = "v_maxway",
                    category = "Mashhur",
                    name = "Club Sandwich tovuqli",
                    description = "Qarsildoq toster non, shirali tovuq go'shti, pishloq, kartoshka fri va maxsus sous.",
                    price = 38000,
                    oldPrice = 54000,
                    weight = "390 g",
                    calories = "640 kkal",
                    imageRes = R.drawable.img_gourmet_burger,
                    isPopular = true,
                    likePercent = 97,
                    likeCount = 1120,
                    optionGroups = burgerOptionGroups
                ),
                MenuItem(
                    id = "m_mw_2",
                    vendorId = "v_maxway",
                    category = "Burgerlar",
                    name = "Max Burger Double",
                    description = "Ikki qavatli mol go'shti kotleti, chedder pishloq va yangi sabzavotlar.",
                    price = 44000,
                    oldPrice = 56000,
                    weight = "330 g",
                    calories = "710 kkal",
                    imageRes = R.drawable.img_gourmet_burger,
                    isPopular = true,
                    likePercent = 95,
                    likeCount = 680,
                    optionGroups = burgerOptionGroups
                ),
                MenuItem(
                    id = "m_mw_3",
                    vendorId = "v_maxway",
                    category = "Tovuq",
                    name = "Strips & Nuggets Box",
                    description = "Oltin qarsildoq tovuq bo'laklari va kartoshka fri pishloqli sous bilan.",
                    price = 49000,
                    weight = "420 g",
                    calories = "790 kkal",
                    imageRes = R.drawable.img_gourmet_burger,
                    isPopular = true,
                    likePercent = 96,
                    likeCount = 540
                ),
                MenuItem(
                    id = "m_mw_4",
                    vendorId = "v_maxway",
                    category = "Lavash",
                    name = "Katta lavash mol go'shti",
                    description = "Yupqa lavash xamiri, mol go'shti, qarsildoq chips va sous.",
                    price = 34000,
                    weight = "370 g",
                    calories = "590 kkal",
                    imageRes = R.drawable.img_gourmet_burger,
                    likePercent = 94,
                    likeCount = 430
                )
            )
        ),
        Vendor(
            id = "v_osh",
            name = "Besh Qozon — Osh Markazi",
            type = VendorType.RESTAURANT,
            cuisine = "Milliy taomlar, Osh, Salatlar",
            categoryIds = listOf("osh"),
            rating = 4.9,
            reviewCount = 3420,
            etaMin = 20,
            etaMax = 35,
            distanceKm = "1.2 km",
            deliveryFee = 0,
            freeDeliveryFrom = 50000,
            minOrder = 25000,
            discountPercent = 15,
            promoBadgeAmount = "-15%",
            promoBadgeCode = "BORRASON",
            promoText = "50 000 so'mdan bepul yetkazish",
            isOpen247 = false,
            isUltima = true,
            address = "Iftixor ko'chasi, 1 (Teleminora yonida)",
            workingHours = "09:00 – 23:00",
            heroImageRes = R.drawable.img_uzbek_plov,
            badgeText = "Ultima",
            menu = listOf(
                MenuItem(
                    id = "m_osh_1",
                    vendorId = "v_osh",
                    category = "Mashhur",
                    name = "To'y oshi (maxsus)",
                    description = "Lazer guruch, yumshoq mol go'shti, sariq sabzi, no'xat, mayiz va ziravorlar bilan.",
                    price = 38000,
                    oldPrice = 44000,
                    weight = "400 g",
                    calories = "620 kkal",
                    imageRes = R.drawable.img_uzbek_plov,
                    isPopular = true,
                    likePercent = 99,
                    likeCount = 1420,
                    optionGroups = plovOptionGroups
                ),
                MenuItem(
                    id = "m_osh_2",
                    vendorId = "v_osh",
                    category = "Mashhur",
                    name = "Choyxona oshi",
                    description = "An'anaviy qo'y yog'i va xushbo'y zira bilan tayyorlangan klassik osh.",
                    price = 42000,
                    weight = "420 g",
                    calories = "680 kkal",
                    imageRes = R.drawable.img_uzbek_plov,
                    isPopular = true,
                    likePercent = 97,
                    likeCount = 875,
                    optionGroups = plovOptionGroups
                ),
                MenuItem(
                    id = "m_osh_3",
                    vendorId = "v_osh",
                    category = "Asosiy taomlar",
                    name = "Qazi va tuxumli osh set",
                    description = "To'y oshi ustida qazi bo'laklari, bedana tuxumi va dolma.",
                    price = 56000,
                    oldPrice = 65000,
                    weight = "560 g",
                    calories = "810 kkal",
                    imageRes = R.drawable.img_uzbek_plov,
                    isPopular = true,
                    likePercent = 98,
                    likeCount = 640,
                    optionGroups = plovOptionGroups
                )
            )
        ),
        Vendor(
            id = "v_burger",
            name = "Black Star Burger",
            type = VendorType.RESTAURANT,
            cuisine = "Burgerlar, Grill, Halol",
            categoryIds = listOf("burger", "chicken"),
            rating = 4.9,
            reviewCount = 2580,
            etaMin = 20,
            etaMax = 30,
            distanceKm = "0.9 km",
            deliveryFee = 0,
            freeDeliveryFrom = 60000,
            minOrder = 30000,
            discountPercent = 20,
            promoBadgeAmount = "-20%",
            promoBadgeCode = "TEZ25",
            promoText = "Kombo buyurtmalarga −25 000 so'm",
            isOpen247 = true,
            isUltima = true,
            address = "Amir Temur shoh ko'chasi, 88",
            workingHours = "24/7",
            heroImageRes = R.drawable.img_gourmet_burger,
            badgeText = "Top",
            menu = listOf(
                MenuItem(
                    id = "m_bg_1",
                    vendorId = "v_burger",
                    category = "Mashhur",
                    name = "Double Smash Chizburger",
                    description = "Ikki qavat mramor mol go'shti kotleti, erigan Chedder pishloq va brioshe bulochka.",
                    price = 48000,
                    oldPrice = 58000,
                    weight = "360 g",
                    calories = "740 kkal",
                    imageRes = R.drawable.img_gourmet_burger,
                    isPopular = true,
                    likePercent = 96,
                    likeCount = 812,
                    optionGroups = burgerOptionGroups
                ),
                MenuItem(
                    id = "m_bg_2",
                    vendorId = "v_burger",
                    category = "Mashhur",
                    name = "BBQ Klassik Burger",
                    description = "Tutunli barbekyu sousi, qarsildoq bodring va shirali kotlet.",
                    price = 42000,
                    weight = "310 g",
                    calories = "610 kkal",
                    imageRes = R.drawable.img_gourmet_burger,
                    isPopular = true,
                    likePercent = 93,
                    likeCount = 420,
                    optionGroups = burgerOptionGroups
                )
            )
        ),
        Vendor(
            id = "v_sushi",
            name = "Yapona Mama Sushi",
            type = VendorType.RESTAURANT,
            cuisine = "Yapon, Sushi, Rollar",
            categoryIds = listOf("sushi", "asian"),
            rating = 4.8,
            reviewCount = 2354,
            etaMin = 25,
            etaMax = 40,
            distanceKm = "2.1 km",
            deliveryFee = 0,
            freeDeliveryFrom = 80000,
            minOrder = 45000,
            discountPercent = 25,
            promoBadgeAmount = "-25%",
            promoText = "Sushi setlariga −25% aksiya",
            closingSoonLabel = "Yopilishiga 35 daq",
            isOpen247 = false,
            isUltima = true,
            address = "Oybek ko'chasi, 24",
            workingHours = "10:00 – 00:00",
            heroImageRes = R.drawable.img_sushi_platter,
            badgeText = "Ultima",
            menu = listOf(
                MenuItem(
                    id = "m_su_1",
                    vendorId = "v_sushi",
                    category = "Mashhur",
                    name = "Filadelfiya Losos Classic",
                    description = "Yangi losos, mayin krem-chiz, bodring va avokado (8 dona).",
                    price = 79000,
                    oldPrice = 98000,
                    weight = "290 g",
                    calories = "430 kkal",
                    imageRes = R.drawable.img_sushi_platter,
                    isPopular = true,
                    likePercent = 97,
                    likeCount = 1120,
                    optionGroups = sushiOptionGroups
                ),
                MenuItem(
                    id = "m_su_2",
                    vendorId = "v_sushi",
                    category = "Mashhur",
                    name = "Sakura Set (24 dona)",
                    description = "Filadelfiya, Kaliforniya va avokadoli maki rollar to'plami.",
                    price = 189000,
                    oldPrice = 249000,
                    weight = "820 g",
                    calories = "1280 kkal",
                    imageRes = R.drawable.img_sushi_platter,
                    isPopular = true,
                    likePercent = 95,
                    likeCount = 480,
                    optionGroups = sushiOptionGroups
                )
            )
        ),
        Vendor(
            id = "v_chopar",
            name = "Chopar Pizza & Lavash",
            type = VendorType.RESTAURANT,
            cuisine = "Pitsa, Lavash, Yevropa",
            categoryIds = listOf("pizza", "lavash"),
            rating = 4.8,
            reviewCount = 2765,
            etaMin = 25,
            etaMax = 35,
            distanceKm = "1.8 km",
            deliveryFee = 0,
            freeDeliveryFrom = 60000,
            minOrder = 30000,
            discountPercent = 15,
            promoBadgeAmount = "-15%",
            promoBadgeCode = "TEZ25",
            promoText = "2 ta pitsaga ichimlik sovg'a",
            isOpen247 = true,
            address = "Navoiy ko'chasi, 42",
            workingHours = "24/7",
            heroImageRes = R.drawable.img_gourmet_burger,
            badgeText = "Bepul",
            menu = listOf(
                MenuItem(
                    id = "m_ch_1",
                    vendorId = "v_chopar",
                    category = "Pitsa",
                    name = "Pepperoni & Pishloq",
                    description = "Qalin yumshoq xamir, motsarella pishlog'i va mazali pepperoni.",
                    price = 69000,
                    oldPrice = 79000,
                    weight = "520 g",
                    calories = "980 kkal",
                    imageRes = R.drawable.img_gourmet_burger,
                    isPopular = true,
                    likePercent = 94,
                    likeCount = 520,
                    optionGroups = burgerOptionGroups
                ),
                MenuItem(
                    id = "m_ch_2",
                    vendorId = "v_chopar",
                    category = "Lavash",
                    name = "Mol go'shtli katta lavash",
                    description = "Yupqa lavash xamiri, grilda pishirilgan go'sht va maxsus sous.",
                    price = 34000,
                    weight = "380 g",
                    calories = "610 kkal",
                    imageRes = R.drawable.img_gourmet_burger,
                    isPopular = true,
                    likePercent = 96,
                    likeCount = 415
                )
            )
        ),
        Vendor(
            id = "v_kamolon",
            name = "Kamolon Osh & Choyxona",
            type = VendorType.RESTAURANT,
            cuisine = "Milliy taomlar, Shashlik, Somsa",
            categoryIds = listOf("osh", "bakery"),
            rating = 4.9,
            reviewCount = 1420,
            etaMin = 25,
            etaMax = 40,
            distanceKm = "2.6 km",
            deliveryFee = 7000,
            freeDeliveryFrom = 80000,
            minOrder = 30000,
            discountPercent = 10,
            promoBadgeAmount = "-10%",
            promoText = "Yangi uzilgan choyxona taomlari",
            isOpen247 = false,
            isUltima = false,
            address = "Bunyodkor shoh ko'chasi, 9",
            workingHours = "09:30 – 22:30",
            heroImageRes = R.drawable.img_uzbek_plov,
            menu = listOf(
                MenuItem(
                    id = "m_km_1",
                    vendorId = "v_kamolon",
                    category = "Mashhur",
                    name = "Kamolon Devzira Osh",
                    description = "Qizil devzira guruch, sarimsoq va mol go'shti bilan o'choqda damlangan.",
                    price = 44000,
                    weight = "430 g",
                    calories = "690 kkal",
                    imageRes = R.drawable.img_uzbek_plov,
                    isPopular = true,
                    likePercent = 98,
                    likeCount = 735,
                    optionGroups = plovOptionGroups
                )
            )
        )
    )

    val defaultAddresses: List<DeliveryAddress> = listOf(
        DeliveryAddress(
            id = "addr_tashkent",
            label = "Toshkent",
            street = "Amir Temur shoh ko'chasi, 107B",
            entrance = "2",
            floor = "5",
            apartment = "18",
            comment = "Domofon 18# — iltimos qo'ng'iroq qiling"
        ),
        DeliveryAddress(
            id = "addr_work",
            label = "Ishxona",
            street = "Shahrisabz ko'chasi, 25 (IT Park)",
            entrance = "1",
            floor = "7",
            apartment = "704",
            comment = "Qabulxona oldida qoldirish mumkin"
        )
    )

    val defaultPastOrders: List<OrderRecord> = listOf(
        OrderRecord(
            id = "ord_demo_1",
            vendorId = "v_osh",
            vendorName = "Besh Qozon — Osh Markazi",
            vendorImageRes = R.drawable.img_uzbek_plov,
            itemsSummary = "2× To'y oshi (maxsus)",
            itemsCount = 2,
            totalAmount = 76000,
            addressLabel = "Toshkent • Amir Temur 107B",
            paymentLabel = "Click / Payme",
            stage = OrderStage.DELIVERED,
            createdAt = System.currentTimeMillis() - 86_400_000L * 2,
            userRating = 5,
            isActive = false
        )
    )

    val popularSearches = listOf(
        "Max Way",
        "Palov",
        "Burger",
        "Tovuq",
        "Filadelfiya",
        "Pitsa",
        "Lavash",
        "Korzinka",
        "OxyMed"
    )

    val heroBanners: List<BannerPromo> = listOf(
        BannerPromo(
            id = "b_first",
            badgeText = "−50 000 so'm",
            title = "Chegirma",
            subtitle = "Do'kondan birinchi buyurtmaga",
            promoCode = "BORRASON",
            bgColor = Color(0xFFFCE000),
            badgeColor = Color(0xFF28B446),
            badgeTextColor = Color.White,
            titleColor = Color(0xFF1F1F24),
            subtitleColor = Color(0xFF3E3E48),
            targetVendorId = "s_korzinka"
        ),
        BannerPromo(
            id = "b_lavka",
            badgeText = "Chegirma 50%",
            title = "Tezkor Bozor",
            subtitle = "Yangi sabzavot, meva va ichimliklar",
            promoCode = "TEZ25",
            bgColor = Color(0xFF1E88E5),
            badgeColor = Color(0xFFFCE000),
            badgeTextColor = Color(0xFF1F1F24),
            titleColor = Color.White,
            subtitleColor = Color.White.copy(alpha = 0.88f),
            targetVendorId = "s_makro"
        ),
        BannerPromo(
            id = "b_pickup",
            badgeText = "−15%",
            title = "Olib ketishda",
            subtitle = "Restoranlardan navbatsiz olib keting",
            promoCode = "TAKE15",
            bgColor = Color(0xFF14A44D),
            badgeColor = Color.White,
            badgeTextColor = Color(0xFF14A44D),
            titleColor = Color.White,
            subtitleColor = Color.White.copy(alpha = 0.9f),
            targetVendorId = "v_maxway"
        )
    )

    val storeCoupons: List<CouponOffer> = listOf(
        CouponOffer(
            id = "sc1",
            discountTitle = "Chegirma\n50 000 so'm",
            conditionText = "Birinchi buyurtmaga 100 000 so'mdan",
            code = "BORRASON",
            bgStart = Color(0xFF62EB4C),
            bgEnd = Color(0xFF22BE3A),
            isDarkText = true
        ),
        CouponOffer(
            id = "sc2",
            discountTitle = "Bepul\nyetkazish",
            conditionText = "Do'konlardan 60 000 so'mdan",
            code = "BEPUL",
            bgStart = Color(0xFF7BF56B),
            bgEnd = Color(0xFF2EC948),
            isDarkText = true
        ),
        CouponOffer(
            id = "sc3",
            discountTitle = "Chegirma\n25 000 so'm",
            conditionText = "Istalgan buyurtmaga 70 000 so'mdan",
            code = "TEZ25",
            bgStart = Color(0xFFFCE000),
            bgEnd = Color(0xFFFFB800),
            isDarkText = true
        )
    )

    val brandedStores: List<BrandedStoreTile> = listOf(
        BrandedStoreTile("st_korzinka", "Korzinka", "10–20 daq", "−30%", Color(0xFF21A038), Color.White, "s_korzinka"),
        BrandedStoreTile("st_makro", "Makro", "20–35 daq", "−20%", Color(0xFFE53935), Color.White, "s_makro"),
        BrandedStoreTile("st_havas", "Havas", "15–25 daq", "−15%", Color(0xFF14532D), Color.White, "s_havas"),
        BrandedStoreTile("st_bi1", "bi1", "15–30 daq", "−25%", Color(0xFFF43F5E), Color.White, "s_bi1"),
        BrandedStoreTile("st_baraka", "Baraka", "20–35 daq", "−10%", Color(0xFF0F766E), Color.White, "s_baraka"),
        BrandedStoreTile("st_carrefour", "Carrefour", "25–40 daq", "−30%", Color(0xFF1D4ED8), Color.White, "s_carrefour")
    )

    val brandedPharmacies: List<BrandedStoreTile> = listOf(
        BrandedStoreTile("ph_oxymed", "OxyMed", "10–20 daq", "−15%", Color(0xFF0D9488), Color.White, "s_oxymed", isPharmacy = true),
        BrandedStoreTile("ph_dori", "Dori-Darmon", "15–25 daq", null, Color(0xFF15803D), Color.White, "s_dori", isPharmacy = true),
        BrandedStoreTile("ph_grand", "Grand Pharm", "20–30 daq", "−10%", Color(0xFF0284C7), Color.White, "s_oxymed", isPharmacy = true),
        BrandedStoreTile("ph_999", "Apteka 999", "15–30 daq", null, Color(0xFFDC2626), Color.White, "s_dori", isPharmacy = true),
        BrandedStoreTile("ph_tabletka", "Tabletka", "20–35 daq", "−20%", Color(0xFF7C3AED), Color.White, "s_oxymed", isPharmacy = true),
        BrandedStoreTile("ph_apteka", "Apteka.uz", "25–40 daq", null, Color(0xFF059669), Color.White, "s_dori", isPharmacy = true)
    )

    private val groceryItemsBase = listOf(
        MenuItem("gr_1", "s_korzinka", "Chegirmalar", "Qizil pomidor (saralangan)", "Yangi uzilgan issiqxona pomidorlari.", 14900, 18900, "700 g", "126 kkal", R.drawable.img_fresh_market, true, 92, 1267),
        MenuItem("gr_2", "s_korzinka", "Chegirmalar", "Banan Ekvador", "Shirin va pishgan bananlar.", 19500, 24000, "1 kg", "890 kkal", R.drawable.img_fresh_market, true, 96, 842),
        MenuItem("gr_3", "s_korzinka", "Sut mahsulotlari", "Sut 3.2% (tabiiy)", "Pasterizatsiyalangan yangi sut.", 13500, null, "1 L", "580 kkal", R.drawable.img_fresh_market, true, 98, 2140),
        MenuItem("gr_4", "s_korzinka", "Sut mahsulotlari", "Tuxum C1 (10 dona)", "Yangi ferma tuxumlari.", 17900, 21000, "10 dona", "750 kkal", R.drawable.img_fresh_market, false, 94, 610),
        MenuItem("gr_5", "s_korzinka", "Tayyor taom", "Mini-pitsa Pepperoni", "Issiq holda qadoqlangan tayyor pitsa.", 29000, 35000, "210 g", "490 kkal", R.drawable.img_gourmet_burger, true, 95, 520),
        MenuItem("gr_6", "s_korzinka", "Tayyor taom", "Kruassan shokoladli", "Yangi pishirilgan sariyog'li kruassan.", 12000, null, "80 g", "310 kkal", R.drawable.img_gourmet_burger, false, 97, 334),
        MenuItem("gr_7", "s_korzinka", "Meva va sabzavot", "Olma Golden", "Qarsildoq shirin olmalar.", 16500, 19500, "1 kg", "520 kkal", R.drawable.img_fresh_market, false, 91, 418),
        MenuItem("gr_8", "s_korzinka", "Meva va sabzavot", "Bodring issiqxona", "Yangi yashil bodring.", 15900, null, "500 g", "75 kkal", R.drawable.img_fresh_market, false, 89, 287),
        MenuItem("gr_9", "s_korzinka", "Shirinliklar", "Shokoladli batonchik", "Yong'oqli va karamelli shokolad.", 9500, 12000, "65 g", "320 kkal", R.drawable.img_fresh_market, true, 99, 1630),
        MenuItem("gr_10", "s_korzinka", "Ichimliklar", "Apelsin sharbati 1L", "100% tabiiy mevali sharbat.", 18500, 22000, "1 L", "450 kkal", R.drawable.img_fresh_market, false, 94, 498)
    )

    private val pharmacyItemsBase = listOf(
        MenuItem("phm_1", "s_oxymed", "Qishki dorixona", "Vitamin C 1000 mg", "Immunitetni mustahkamlash uchun eruvchi tabletkalar.", 28000, 34000, "20 dona", "0 kkal", R.drawable.img_fresh_market, true, 97, 412),
        MenuItem("phm_2", "s_oxymed", "Qishki dorixona", "Burun spreyi dengiz suvi", "Nafas olishni yengillashtiruvchi yumshoq sprey.", 32000, null, "50 ml", "0 kkal", R.drawable.img_fresh_market, true, 95, 298),
        MenuItem("phm_3", "s_oxymed", "Shamollashda", "Issiq ichimlik (Limon)", "Shamollash alomatlarini yengillashtiruvchi kukun.", 41000, 48000, "10 paket", "0 kkal", R.drawable.img_fresh_market, true, 96, 621),
        MenuItem("phm_4", "s_oxymed", "Vitaminlar", "Omega-3 Forte", "Yurak va miya faoliyati uchun kapsulalar.", 69000, 82000, "30 kapsula", "0 kkal", R.drawable.img_fresh_market, false, 98, 514),
        MenuItem("phm_5", "s_oxymed", "Vitaminlar", "Vitamin D3 2000 IU", "Kundalik immunitet va suyak salomatligi.", 49000, null, "60 dona", "0 kkal", R.drawable.img_fresh_market, false, 99, 730),
        MenuItem("phm_6", "s_oxymed", "Birinchi yordam", "Leykoplaster bakteritsid", "Suvga chidamli yumshoq plasterlar to'plami.", 14000, null, "20 dona", "0 kkal", R.drawable.img_fresh_market, false, 94, 189)
    )

    val defaultStores: List<Vendor> = listOf(
        Vendor(
            id = "s_korzinka",
            name = "Korzinka",
            type = VendorType.STORE,
            cuisine = "Supermarket • Yangi mahsulotlar",
            categoryIds = listOf("grocery"),
            rating = 4.8,
            reviewCount = 2450,
            etaMin = 15,
            etaMax = 25,
            distanceKm = "0.9 km",
            deliveryFee = 0,
            freeDeliveryFrom = 60000,
            minOrder = 25000,
            discountPercent = 30,
            promoBadgeAmount = "−30%",
            promoBadgeCode = "BORRASON",
            promoText = "Birinchi buyurtmaga chegirma",
            isOpen247 = false,
            hasPickup = false,
            address = "Amir Temur shoh ko'chasi, 45",
            workingHours = "08:00 – 23:00",
            heroImageRes = R.drawable.img_fresh_market,
            menu = groceryItemsBase
        ),
        Vendor(
            id = "s_makro",
            name = "Makro",
            type = VendorType.STORE,
            cuisine = "Supermarket • Oilaviy xarid",
            categoryIds = listOf("grocery"),
            rating = 4.7,
            reviewCount = 1680,
            etaMin = 20,
            etaMax = 35,
            distanceKm = "1.4 km",
            deliveryFee = 5000,
            freeDeliveryFrom = 80000,
            minOrder = 30000,
            discountPercent = 20,
            promoBadgeAmount = "−20%",
            promoBadgeCode = "TEZ25",
            address = "Chilonzor tumani, Qatortol 12",
            workingHours = "08:00 – 23:00",
            heroImageRes = R.drawable.img_fresh_market,
            menu = groceryItemsBase.map { it.copy(id = "mk_${it.id}", vendorId = "s_makro") }
        ),
        Vendor(
            id = "s_havas",
            name = "Havas",
            type = VendorType.STORE,
            cuisine = "Uy oldidagi do'kon",
            categoryIds = listOf("grocery"),
            rating = 4.6,
            reviewCount = 920,
            etaMin = 15,
            etaMax = 25,
            distanceKm = "0.6 km",
            deliveryFee = 0,
            freeDeliveryFrom = 45000,
            minOrder = 20000,
            discountPercent = 15,
            promoBadgeAmount = "−15%",
            address = "Yunusobod 11-mavze",
            workingHours = "08:00 – 22:30",
            heroImageRes = R.drawable.img_fresh_market,
            menu = groceryItemsBase.map { it.copy(id = "hv_${it.id}", vendorId = "s_havas") }
        ),
        Vendor(
            id = "s_bi1",
            name = "bi1",
            type = VendorType.STORE,
            cuisine = "Tezkor market • Yangi non",
            categoryIds = listOf("grocery"),
            rating = 4.7,
            reviewCount = 640,
            etaMin = 15,
            etaMax = 30,
            distanceKm = "1.1 km",
            deliveryFee = 0,
            freeDeliveryFrom = 50000,
            minOrder = 20000,
            discountPercent = 25,
            promoBadgeAmount = "−25%",
            address = "Mirzo Ulug'bek ko'chasi, 78",
            workingHours = "08:00 – 23:00",
            heroImageRes = R.drawable.img_fresh_market,
            menu = groceryItemsBase.map { it.copy(id = "bi_${it.id}", vendorId = "s_bi1") }
        ),
        Vendor(
            id = "s_baraka",
            name = "Baraka Market",
            type = VendorType.STORE,
            cuisine = "Market • Qulay narxlar",
            categoryIds = listOf("grocery"),
            rating = 4.6,
            reviewCount = 540,
            etaMin = 20,
            etaMax = 35,
            distanceKm = "1.8 km",
            deliveryFee = 4000,
            freeDeliveryFrom = 60000,
            minOrder = 25000,
            discountPercent = 10,
            promoBadgeAmount = "−10%",
            address = "Oybek ko'chasi, 24",
            workingHours = "08:00 – 22:30",
            heroImageRes = R.drawable.img_fresh_market,
            menu = groceryItemsBase.map { it.copy(id = "br_${it.id}", vendorId = "s_baraka") }
        ),
        Vendor(
            id = "s_carrefour",
            name = "Carrefour",
            type = VendorType.STORE,
            cuisine = "Gipermarket • Katta tanlov",
            categoryIds = listOf("grocery"),
            rating = 4.8,
            reviewCount = 1890,
            etaMin = 25,
            etaMax = 40,
            distanceKm = "2.5 km",
            deliveryFee = 0,
            freeDeliveryFrom = 90000,
            minOrder = 35000,
            discountPercent = 30,
            promoBadgeAmount = "−30%",
            address = "Qoratosh ko'chasi, 5A",
            workingHours = "09:00 – 23:00",
            heroImageRes = R.drawable.img_fresh_market,
            menu = groceryItemsBase.map { it.copy(id = "cf_${it.id}", vendorId = "s_carrefour") }
        ),
        Vendor(
            id = "s_oxymed",
            name = "OxyMed Dorixona",
            type = VendorType.STORE,
            cuisine = "Dorixona • Vitaminlar va dori-darmon",
            categoryIds = listOf("pharmacy"),
            rating = 4.9,
            reviewCount = 1120,
            etaMin = 10,
            etaMax = 20,
            distanceKm = "0.7 km",
            deliveryFee = 0,
            freeDeliveryFrom = 50000,
            minOrder = 20000,
            discountPercent = 15,
            promoBadgeAmount = "−15%",
            isOpen247 = true,
            address = "Shahrisabz ko'chasi, 18",
            workingHours = "24/7",
            heroImageRes = R.drawable.img_fresh_market,
            menu = pharmacyItemsBase
        ),
        Vendor(
            id = "s_dori",
            name = "Dori-Darmon",
            type = VendorType.STORE,
            cuisine = "Dorixona • 24/7 xizmat",
            categoryIds = listOf("pharmacy"),
            rating = 4.7,
            reviewCount = 780,
            etaMin = 15,
            etaMax = 25,
            distanceKm = "1.2 km",
            deliveryFee = 5000,
            freeDeliveryFrom = 70000,
            minOrder = 20000,
            isOpen247 = true,
            address = "Navoiy ko'chasi, 32",
            workingHours = "24/7",
            heroImageRes = R.drawable.img_fresh_market,
            menu = pharmacyItemsBase.map { it.copy(id = "dd_${it.id}", vendorId = "s_dori") }
        )
    )
}
