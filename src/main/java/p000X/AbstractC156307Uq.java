package p000X;

/* renamed from: X.7Uq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC156307Uq {
    public static final boolean A00(String str) {
        String str2;
        if (str == null) {
            return false;
        }
        for (Integer num : C0RG.A00(4)) {
            switch (num.intValue()) {
                case 1:
                    str2 = "android.test.canceled";
                    break;
                case 2:
                    str2 = "android.test.refunded";
                    break;
                case 3:
                    str2 = "android.test.item_unavailable";
                    break;
                default:
                    str2 = "android.test.purchased";
                    break;
            }
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }
}
