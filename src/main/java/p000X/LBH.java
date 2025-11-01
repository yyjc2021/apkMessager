package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class LBH implements InterfaceC50449OTe {
    public static final /* synthetic */ LBH[] A00;
    public static final LBH A01;
    public static final LBH A02;
    public static final LBH A03;
    public static final LBH A04;
    public static final LBH A05;
    public static final LBH A06;
    public static final LBH A07;
    public static final LBH A08;
    public static final LBH A09;
    public static final LBH A0A;
    public static final LBH A0B;
    public static final LBH A0C;
    public static final LBH A0D;
    public static final LBH A0E;
    public static final LBH A0F;
    public static final LBH A0G;
    public static final LBH A0H;
    public static final LBH A0I;
    public static final LBH A0J;
    public static final LBH A0K;
    public static final LBH A0L;
    public static final LBH A0M;
    public static final LBH A0N;
    public static final LBH A0O;
    public static final LBH A0P;
    public static final LBH A0Q;
    public static final LBH A0R;
    public static final LBH A0S;
    public static final LBH A0T;
    public static final LBH A0U;
    public static final LBH A0V;
    public static final LBH A0W;
    public static final LBH A0X;
    public static final LBH A0Y;
    public String mValue;

    static {
        LBH lbhA00 = A00("ENTRY_POINT_ADMIN_TEXT", "admin_text", 0);
        A02 = lbhA00;
        LBH lbhA002 = A00("ENTRY_POINT_BIRTHDAY", "birthday", 1);
        A03 = lbhA002;
        LBH lbhA003 = A00("ENTRY_POINT_BOOKMARK", "bookmark", 2);
        A04 = lbhA003;
        LBH lbhA004 = A00("ENTRY_POINT_BUBBLE", "bubble", 3);
        A05 = lbhA004;
        LBH lbhA005 = A00("ENTRY_POINT_C2C_BANNER", "c2c_banner", 4);
        A06 = lbhA005;
        LBH lbhA006 = A00("ENTRY_POINT_COMPOSER", "composer", 5);
        A09 = lbhA006;
        LBH lbhA007 = A00("ENTRY_POINT_COMPOSER_ARMADILLO", "composer_armadillo", 6);
        A0A = lbhA007;
        LBH lbhA008 = A00("ENTRY_POINT_P2P_HOME", "p2p_home", 7);
        A0J = lbhA008;
        LBH lbhA009 = A00("ENTRY_POINT_DEEPLINK", "deeplink", 8);
        A0B = lbhA009;
        LBH lbhA0010 = A00("ENTRY_POINT_EVENT_HOST", "event_host", 9);
        A0C = lbhA0010;
        LBH lbhA0011 = A00("ENTRY_POINT_META_RANGE_CTA", "meta_range_cta", 10);
        A0G = lbhA0011;
        LBH lbhA0012 = A00("ENTRY_POINT_MFS_CASH_OUT", "mfs_cash_out", 11);
        A0H = lbhA0012;
        LBH lbhA0013 = A00("ENTRY_POINT_OMNI_SUGGESTION", "omni_suggestion", 12);
        A0I = lbhA0013;
        LBH lbhA0014 = A00("ENTRY_POINT_REQUEST_BANNER", "request_banner", 13);
        A0O = lbhA0014;
        LBH lbhA0015 = A00("ENTRY_POINT_IRIS_BANNER", "iris_banner", 14);
        A0F = lbhA0015;
        LBH lbhA0016 = A00("ENTRY_POINT_PROFILE", "profile", 15);
        A0L = lbhA0016;
        LBH lbhA0017 = A00("ENTRY_POINT_SETTINGS", "settings", 16);
        A0P = lbhA0017;
        LBH lbhA0018 = A00("COMPOSER_DRAWER", "composer_drawer", 17);
        A01 = lbhA0018;
        LBH lbhA0019 = A00("ENTRY_POINT_HOME", "home", 18);
        A0D = lbhA0019;
        LBH lbhA0020 = A00("ENTRY_POINT_REMINDERS_SETTINGS", "reminders_settings", 19);
        A0M = lbhA0020;
        LBH lbhA0021 = A00("ENTRY_POINT_THREAD_DETAILS", "thread_details", 20);
        A0Q = lbhA0021;
        LBH lbhA0022 = A00("ENTRY_POINT_PAY_COMMAND", "pay_command", 21);
        A0K = lbhA0022;
        LBH lbhA0023 = A00("ENTRY_POINT_C2C_TOP_LEVEL", "c2c_top_level", 22);
        A08 = lbhA0023;
        LBH lbhA0024 = A00("ENTRY_POINT_TOP_LEVEL", "top_level_composer", 23);
        A0R = lbhA0024;
        LBH lbhA0025 = A00("ENTRY_POINT_TRIGGER", "thread_view_detection", 24);
        A0S = lbhA0025;
        LBH lbhA0026 = A00("ENTRY_POINT_INVOICE_CREATION", "invoice_creation", 25);
        A0E = lbhA0026;
        LBH lbhA0027 = A00("ENTRY_POINT_C2C_RESERVE_REQUEST_PAYMENT", "local_c2c_reserve", 26);
        A07 = lbhA0027;
        LBH lbhA0028 = A00("ENTRY_POINT_REMINDER_BANNER", "entry_point_reminder_banner", 27);
        A0N = lbhA0028;
        LBH lbhA0029 = A00("ENTRY_POINT_UNKNOWN_DEEPLINK", "unknown_deeplink", 28);
        A0T = lbhA0029;
        LBH lbhA0030 = A00("NON_ENTRY_POINT", "non_entry_point", 29);
        A0V = lbhA0030;
        LBH lbhA0031 = A00("PAYMENT_RECEIPT_VIEW", "payment_receipt_view", 30);
        A0W = lbhA0031;
        LBH lbhA0032 = A00("MESSENGER_HUB_FACEBOOK_PAY", "messenger_facebook_pay_hub", 31);
        A0U = lbhA0032;
        LBH lbhA0033 = A00("SPLIT_PAYMENTS_DEEPLINK", "split_payments_deeplink", 32);
        A0X = lbhA0033;
        LBH lbhA0034 = A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, XplatRemoteAsset.UNKNOWN, 33);
        A0Y = lbhA0034;
        LBH[] lbhArr = new LBH[34];
        System.arraycopy(new LBH[]{lbhA0028, lbhA0029, lbhA0030, lbhA0031, lbhA0032, lbhA0033, lbhA0034}, C18O.A1X(new LBH[]{lbhA00, lbhA002, lbhA003, lbhA004, lbhA005, lbhA006, lbhA007, lbhA008, lbhA009, lbhA0010, lbhA0011, lbhA0012, lbhA0013, lbhA0014, lbhA0015, lbhA0016, lbhA0017, lbhA0018, lbhA0019, lbhA0020, lbhA0021, lbhA0022, lbhA0023, lbhA0024, lbhA0025, lbhA0026, lbhA0027}, lbhArr) ? 1 : 0, lbhArr, 27, 7);
        A00 = lbhArr;
    }

    public LBH(String str, int i, String str2) {
        this.mValue = str2;
    }

    public static LBH A00(String str, String str2, int i) {
        return new LBH(str, i, str2);
    }

    public static LBH valueOf(String str) {
        return (LBH) Enum.valueOf(LBH.class, str);
    }

    public static LBH[] values() {
        return (LBH[]) A00.clone();
    }

    @Override // p000X.InterfaceC50449OTe
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
