package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.SXd, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56819SXd {
    public static final /* synthetic */ EnumC56819SXd[] A00;
    public static final EnumC56819SXd A01;
    public static final EnumC56819SXd A02;
    public static final EnumC56819SXd A03;
    public static final EnumC56819SXd A04;
    public static final EnumC56819SXd A05;
    public static final EnumC56819SXd A06;
    public static final EnumC56819SXd A07;
    public static final EnumC56819SXd A08;
    public static final EnumC56819SXd A09;
    public static final EnumC56819SXd A0A;
    public static final EnumC56819SXd A0B;
    public static final EnumC56819SXd A0C;
    public static final EnumC56819SXd A0D;
    public static final EnumC56819SXd A0E;
    public static final EnumC56819SXd A0F;
    public static final EnumC56819SXd A0G;
    public static final EnumC56819SXd A0H;
    public static final EnumC56819SXd A0I;
    public static final EnumC56819SXd A0J;
    public static final EnumC56819SXd A0K;
    public static final EnumC56819SXd A0L;
    public static final EnumC56819SXd A0M;
    public static final EnumC56819SXd A0N;
    public static final EnumC56819SXd A0O;
    public static final EnumC56819SXd A0P;
    public static final EnumC56819SXd A0Q;
    public static final EnumC56819SXd A0R;
    public static final EnumC56819SXd A0S;
    public static final EnumC56819SXd A0T;
    public static final EnumC56819SXd A0U;
    public static final EnumC56819SXd A0V;
    public static final EnumC56819SXd A0W;
    public static final EnumC56819SXd A0X;
    public static final EnumC56819SXd A0Y;
    public final boolean isTerminalStatus;

    static {
        EnumC56819SXd enumC56819SXd = new EnumC56819SXd("R_PENDING", 0, false);
        A0B = enumC56819SXd;
        EnumC56819SXd enumC56819SXdA01 = A01("R_PENDING_VERIFICATION", 1, false);
        A0H = enumC56819SXdA01;
        EnumC56819SXd enumC56819SXdA012 = A01("R_PENDING_VERIFICATION_PROCESSING", 2, false);
        A0I = enumC56819SXdA012;
        EnumC56819SXd enumC56819SXdA013 = A01("R_PENDING_MANUAL_REVIEW", 3, false);
        A0C = enumC56819SXdA013;
        EnumC56819SXd enumC56819SXdA014 = A01("R_CANCELED", 4, true);
        A01 = enumC56819SXdA014;
        EnumC56819SXd enumC56819SXdA015 = A01("R_CANCELED_SENDER_RISK", 5, true);
        A08 = enumC56819SXdA015;
        EnumC56819SXd enumC56819SXdA016 = A01("R_CANCELED_RECIPIENT_RISK", 6, true);
        A06 = enumC56819SXdA016;
        EnumC56819SXd enumC56819SXdA017 = A01("R_CANCELED_DECLINED", 7, true);
        A04 = enumC56819SXdA017;
        EnumC56819SXd enumC56819SXdA018 = A01("R_CANCELED_EXPIRED", 8, true);
        A05 = enumC56819SXdA018;
        EnumC56819SXd enumC56819SXdA019 = A01("R_CANCELED_SAME_CARD", 9, true);
        A07 = enumC56819SXdA019;
        EnumC56819SXd enumC56819SXdA0110 = A01("R_CANCELED_CUSTOMER_SERVICE", 10, true);
        A03 = enumC56819SXdA0110;
        EnumC56819SXd enumC56819SXdA0111 = A01("R_CANCELED_CHARGEBACK", 11, true);
        A02 = enumC56819SXdA0111;
        EnumC56819SXd enumC56819SXdA0112 = A01("R_CANCELED_SYSTEM_FAIL", 12, true);
        A09 = enumC56819SXdA0112;
        EnumC56819SXd enumC56819SXdA0113 = A01("R_COMPLETED", 13, true);
        A0A = enumC56819SXdA0113;
        EnumC56819SXd enumC56819SXdA0114 = A01("R_PENDING_NUX", 14, false);
        A0D = enumC56819SXdA0114;
        EnumC56819SXd enumC56819SXdA0115 = A01("R_PENDING_PROCESSING", 15, false);
        A0E = enumC56819SXdA0115;
        EnumC56819SXd enumC56819SXdA0116 = A01("R_PENDING_PUSH_FAIL", 16, false);
        A0F = enumC56819SXdA0116;
        EnumC56819SXd enumC56819SXdA0117 = A01("R_PENDING_PUSH_FAIL_CARD_EXPIRED", 17, false);
        A0G = enumC56819SXdA0117;
        EnumC56819SXd enumC56819SXdA0118 = A01("S_PENDING", 18, false);
        A0T = enumC56819SXdA0118;
        EnumC56819SXd enumC56819SXdA0119 = A01("S_PENDING_VERIFICATION", 19, false);
        A0V = enumC56819SXdA0119;
        EnumC56819SXd enumC56819SXdA0120 = A01("S_PENDING_VERIFICATION_PROCESSING", 20, false);
        A0W = enumC56819SXdA0120;
        EnumC56819SXd enumC56819SXdA0121 = A01("S_PENDING_MANUAL_REVIEW", 21, false);
        A0U = enumC56819SXdA0121;
        EnumC56819SXd enumC56819SXdA0122 = A01("S_CANCELED", 22, true);
        A0J = enumC56819SXdA0122;
        EnumC56819SXd enumC56819SXdA0123 = A01("S_CANCELED_SENDER_RISK", 23, true);
        A0Q = enumC56819SXdA0123;
        EnumC56819SXd enumC56819SXdA0124 = A01("S_CANCELED_RECIPIENT_RISK", 24, true);
        A0O = enumC56819SXdA0124;
        EnumC56819SXd enumC56819SXdA0125 = A01("S_CANCELED_DECLINED", 25, true);
        A0M = enumC56819SXdA0125;
        EnumC56819SXd enumC56819SXdA0126 = A01("S_CANCELED_EXPIRED", 26, true);
        A0N = enumC56819SXdA0126;
        EnumC56819SXd enumC56819SXdA0127 = A01("S_CANCELED_SAME_CARD", 27, true);
        A0P = enumC56819SXdA0127;
        EnumC56819SXd enumC56819SXdA0128 = A01("S_CANCELED_CUSTOMER_SERVICE", 28, true);
        A0L = enumC56819SXdA0128;
        EnumC56819SXd enumC56819SXdA0129 = A01("S_CANCELED_CHARGEBACK", 29, true);
        A0K = enumC56819SXdA0129;
        EnumC56819SXd enumC56819SXdA0130 = A01("S_CANCELED_SYSTEM_FAIL", 30, true);
        A0R = enumC56819SXdA0130;
        EnumC56819SXd enumC56819SXdA0131 = A01("S_COMPLETED", 31, true);
        A0S = enumC56819SXdA0131;
        EnumC56819SXd enumC56819SXdA0132 = A01("S_SENT", 32, false);
        A0X = enumC56819SXdA0132;
        EnumC56819SXd enumC56819SXdA0133 = A01("UNKNOWN_STATUS", 33, false);
        A0Y = enumC56819SXdA0133;
        EnumC56819SXd[] enumC56819SXdArr = new EnumC56819SXd[34];
        System.arraycopy(new EnumC56819SXd[]{enumC56819SXd, enumC56819SXdA01, enumC56819SXdA012, enumC56819SXdA013, enumC56819SXdA014, enumC56819SXdA015, enumC56819SXdA016, enumC56819SXdA017, enumC56819SXdA018, enumC56819SXdA019, enumC56819SXdA0110, enumC56819SXdA0111, enumC56819SXdA0112, enumC56819SXdA0113, enumC56819SXdA0114, enumC56819SXdA0115, enumC56819SXdA0116, enumC56819SXdA0117, enumC56819SXdA0118, enumC56819SXdA0119, enumC56819SXdA0120, enumC56819SXdA0121, enumC56819SXdA0122, enumC56819SXdA0123, enumC56819SXdA0124, enumC56819SXdA0125, enumC56819SXdA0126}, 0, enumC56819SXdArr, 0, 27);
        System.arraycopy(new EnumC56819SXd[]{enumC56819SXdA0127, enumC56819SXdA0128, enumC56819SXdA0129, enumC56819SXdA0130, enumC56819SXdA0131, enumC56819SXdA0132, enumC56819SXdA0133}, 0, enumC56819SXdArr, 27, 7);
        A00 = enumC56819SXdArr;
    }

    public EnumC56819SXd(String str, int i, boolean z) {
        this.isTerminalStatus = z;
    }

    public static EnumC56819SXd A00(String str) {
        for (EnumC56819SXd enumC56819SXd : values()) {
            if (enumC56819SXd.name().equalsIgnoreCase(str)) {
                return enumC56819SXd;
            }
        }
        return A0Y;
    }

    public static EnumC56819SXd A01(String str, int i, boolean z) {
        return new EnumC56819SXd(str, i, z);
    }

    public static EnumC56819SXd valueOf(String str) {
        return (EnumC56819SXd) Enum.valueOf(EnumC56819SXd.class, str);
    }

    public static EnumC56819SXd[] values() {
        return (EnumC56819SXd[]) A00.clone();
    }
}
