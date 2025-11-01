package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.SXu, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56832SXu implements AnonymousClass088 {
    public static final /* synthetic */ EnumC56832SXu[] A00;
    public final String mValue;

    static {
        EnumC56832SXu enumC56832SXuA00 = A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, XplatRemoteAsset.UNKNOWN, 0);
        EnumC56832SXu enumC56832SXuA002 = A00("VRICH", "vrich", 1);
        EnumC56832SXu enumC56832SXuA003 = A00("JSTERP", "jsterp", 2);
        EnumC56832SXu enumC56832SXuA004 = A00("KAOJAO", "kaojao", 3);
        EnumC56832SXu enumC56832SXuA005 = A00("ZWIZ", "zwiz", 4);
        EnumC56832SXu enumC56832SXuA006 = A00("SIGMA_TEST_APP", "sigma_test_app", 5);
        EnumC56832SXu enumC56832SXuA007 = A00("PANCAKE", "pancake", 6);
        EnumC56832SXu enumC56832SXuA008 = A00("SAPO", "sapo", 7);
        EnumC56832SXu enumC56832SXuA009 = A00("HARAVAN", "haravan", 8);
        EnumC56832SXu enumC56832SXuA0010 = A00("NHANH_VN", "nhanh_vn", 9);
        EnumC56832SXu enumC56832SXuA0011 = A00("FCHAT", "fchat", 10);
        EnumC56832SXu enumC56832SXuA0012 = A00("KIOTVIET", "kiotviet", 11);
        EnumC56832SXu enumC56832SXuA0013 = A00("AHACHAT", "ahachat", 12);
        EnumC56832SXu enumC56832SXuA0014 = A00("TPOS", "tpos", 13);
        EnumC56832SXu enumC56832SXuA0015 = A00("CARESOFT", "caresoft", 14);
        EnumC56832SXu enumC56832SXuA0016 = A00("BIGLEAD", "biglead", 15);
        EnumC56832SXu enumC56832SXuA0017 = A00("GHTK", "ghtk", 16);
        EnumC56832SXu enumC56832SXuA0018 = A00("SMAX", "smax", 17);
        EnumC56832SXu enumC56832SXuA0019 = A00("PAGE", "page365", 18);
        EnumC56832SXu enumC56832SXuA0020 = A00("MANYCHAT", "manychat", 19);
        EnumC56832SXu enumC56832SXuA0021 = A00("JAMBOLIVE", "jambolive", 20);
        EnumC56832SXu enumC56832SXuA0022 = A00("LIVEAUCTION", "liveauction", 21);
        EnumC56832SXu enumC56832SXuA0023 = A00("SLEEKFLOW", "sleekflow", 22);
        EnumC56832SXu enumC56832SXuA0024 = A00("RESPOND_IO", "respond_io", 23);
        EnumC56832SXu enumC56832SXuA0025 = A00("NXLINK", "nxlink", 24);
        EnumC56832SXu enumC56832SXuA0026 = A00("QISCUS", "qiscus", 25);
        EnumC56832SXu enumC56832SXuA0027 = A00("HANG_POPOK", "hang popok", 26);
        EnumC56832SXu[] enumC56832SXuArr = new EnumC56832SXu[34];
        System.arraycopy(new EnumC56832SXu[]{A00("CONEKTA", "conekta", 27), A00("PAYU", "payu", 28), A00("GUPSHUP", "gupshup", 29), A00("INSTAMOJO", "instamojo", 30), A00("RAZORPAY", "razorpay", 31), A00("STRIPE", "stripe", 32), A00("MONEY_168", "168_money", 33)}, C18O.A1X(new EnumC56832SXu[]{enumC56832SXuA00, enumC56832SXuA002, enumC56832SXuA003, enumC56832SXuA004, enumC56832SXuA005, enumC56832SXuA006, enumC56832SXuA007, enumC56832SXuA008, enumC56832SXuA009, enumC56832SXuA0010, enumC56832SXuA0011, enumC56832SXuA0012, enumC56832SXuA0013, enumC56832SXuA0014, enumC56832SXuA0015, enumC56832SXuA0016, enumC56832SXuA0017, enumC56832SXuA0018, enumC56832SXuA0019, enumC56832SXuA0020, enumC56832SXuA0021, enumC56832SXuA0022, enumC56832SXuA0023, enumC56832SXuA0024, enumC56832SXuA0025, enumC56832SXuA0026, enumC56832SXuA0027}, enumC56832SXuArr) ? 1 : 0, enumC56832SXuArr, 27, 7);
        A00 = enumC56832SXuArr;
    }

    public EnumC56832SXu(String str, int i, String str2) {
        this.mValue = str2;
    }

    public static EnumC56832SXu A00(String str, String str2, int i) {
        return new EnumC56832SXu(str, i, str2);
    }

    public static EnumC56832SXu valueOf(String str) {
        return (EnumC56832SXu) Enum.valueOf(EnumC56832SXu.class, str);
    }

    public static EnumC56832SXu[] values() {
        return (EnumC56832SXu[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
