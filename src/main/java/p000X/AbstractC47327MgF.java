package p000X;

/* renamed from: X.MgF, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47327MgF {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "FINISH_ACTIVITY";
            case 1:
                return "CANCEL_ACTIVITY";
            case 2:
                return AbstractC56223RyW.A00(26);
            case 3:
                return "RELOAD";
            case 4:
                return "RESET";
            case 5:
                return AbstractC165597oP.A00(71);
            case 6:
                return "FAILURE";
            default:
                return "FORM_DEFAULT_UPDATE";
        }
    }
}
