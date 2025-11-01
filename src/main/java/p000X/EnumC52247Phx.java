package p000X;

import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Phx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52247Phx {
    public static final /* synthetic */ EnumC52247Phx[] A00;
    public static final EnumC52247Phx A01;
    public final String serverValue;

    static {
        EnumC52247Phx enumC52247PhxA00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A01 = enumC52247PhxA00;
        EnumC52247Phx enumC52247PhxA002 = A00("ALL", 1);
        EnumC52247Phx enumC52247PhxA003 = A00("APPS", 2);
        EnumC52247Phx enumC52247PhxA004 = A00("ARCHIVED", 3);
        EnumC52247Phx enumC52247PhxA005 = A00("ASSET3DS", 4);
        EnumC52247Phx enumC52247PhxA006 = A00("AUDIO", 5);
        EnumC52247Phx enumC52247PhxA007 = A00("BOOKS", 6);
        EnumC52247Phx enumC52247PhxA008 = A00("EVENTS", 7);
        EnumC52247Phx enumC52247PhxA009 = A00("EXTERNAL_URLS", 8);
        EnumC52247Phx enumC52247PhxA0010 = A00("FB_ARTICLES", 9);
        EnumC52247Phx enumC52247PhxA0011 = A00("FILES", 10);
        EnumC52247Phx enumC52247PhxA0012 = A00("FUNDRAISERS", 11);
        EnumC52247Phx enumC52247PhxA0013 = A00("GAMES", 12);
        EnumC52247Phx enumC52247PhxA0014 = A00("GROUP_POSTS", 13);
        EnumC52247Phx enumC52247PhxA0015 = A00("JOBS", 14);
        EnumC52247Phx enumC52247PhxA0016 = A00("LINKS", 15);
        EnumC52247Phx enumC52247PhxA0017 = A00("LISTS", 16);
        EnumC52247Phx enumC52247PhxA0018 = A00("MARKETPLACE_NEARBUY_DEALS", 17);
        EnumC52247Phx enumC52247PhxA0019 = A00("MEDIA", 18);
        EnumC52247Phx enumC52247PhxA0020 = A00("MESSAGES", 19);
        EnumC52247Phx enumC52247PhxA0021 = A00("MOVIES", 20);
        EnumC52247Phx enumC52247PhxA0022 = A00("MUSIC", 21);
        EnumC52247Phx enumC52247PhxA0023 = A00(PaymentDetailChangeTypes$Companion.OFFERS, 22);
        EnumC52247Phx enumC52247PhxA0024 = A00("PAGES", 23);
        EnumC52247Phx enumC52247PhxA0025 = A00("PHOTOS", 24);
        EnumC52247Phx enumC52247PhxA0026 = A00("PLACES", 25);
        EnumC52247Phx enumC52247PhxA0027 = A00("POSTS", 26);
        EnumC52247Phx[] enumC52247PhxArr = new EnumC52247Phx[35];
        System.arraycopy(new EnumC52247Phx[]{A00("PRODUCTS", 27), A00("PROFILES", 28), A00("RECIPES", 29), A00("REELS", 30), A00("REMINDERS", 31), A00("TRACK", 32), A00("TV_SHOWS", 33), A00("VIDEOS", 34)}, C18O.A1X(new EnumC52247Phx[]{enumC52247PhxA00, enumC52247PhxA002, enumC52247PhxA003, enumC52247PhxA004, enumC52247PhxA005, enumC52247PhxA006, enumC52247PhxA007, enumC52247PhxA008, enumC52247PhxA009, enumC52247PhxA0010, enumC52247PhxA0011, enumC52247PhxA0012, enumC52247PhxA0013, enumC52247PhxA0014, enumC52247PhxA0015, enumC52247PhxA0016, enumC52247PhxA0017, enumC52247PhxA0018, enumC52247PhxA0019, enumC52247PhxA0020, enumC52247PhxA0021, enumC52247PhxA0022, enumC52247PhxA0023, enumC52247PhxA0024, enumC52247PhxA0025, enumC52247PhxA0026, enumC52247PhxA0027}, enumC52247PhxArr) ? 1 : 0, enumC52247PhxArr, 27, 8);
        A00 = enumC52247PhxArr;
    }

    public EnumC52247Phx(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static EnumC52247Phx A00(String str, int i) {
        return new EnumC52247Phx(str, i, str);
    }

    public static EnumC52247Phx valueOf(String str) {
        return (EnumC52247Phx) Enum.valueOf(EnumC52247Phx.class, str);
    }

    public static EnumC52247Phx[] values() {
        return (EnumC52247Phx[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
