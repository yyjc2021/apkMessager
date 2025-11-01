package p000X;

/* renamed from: X.JHm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40519JHm {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "FocusedAndFilled";
            case 2:
                return "FocusedOrFilled";
            case 3:
                return "Filled";
            case 4:
                return "FocusedAndFilledNotBlank";
            case 5:
                return "FocusedOrFilledNotBlank";
            case 6:
                return "FilledNotBlank";
            default:
                return "Visible";
        }
    }
}
