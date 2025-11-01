package p000X;

/* renamed from: X.5Fj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC110395Fj {
    public static Integer A00(String str) {
        if (str.equals("Autofill")) {
            return C0RG.A00;
        }
        if (str.equals("WalletDefault")) {
            return C0RG.A01;
        }
        if (str.equals("WalletRecent")) {
            return C0RG.A0C;
        }
        if (str.equals("WalletCrossApp")) {
            return C0RG.A0N;
        }
        if (str.equals("WalletLeadGen")) {
            return C0RG.A0Y;
        }
        throw AnonymousClass001.A0L(str);
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "WalletDefault";
            case 2:
                return "WalletRecent";
            case 3:
                return "WalletCrossApp";
            case 4:
                return "WalletLeadGen";
            default:
                return "Autofill";
        }
    }
}
