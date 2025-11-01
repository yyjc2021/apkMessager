package p000X;

/* loaded from: classes11.dex */
public abstract class TI3 {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "MMDD";
            case 2:
                return "DDMMYYYY";
            case 3:
                return "MMYYYY";
            case 4:
                return "MMDDYYYY";
            case 5:
                return "MMYY";
            default:
                return "DDMM";
        }
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "MMDD";
            case 2:
                return "DDMMYYYY";
            case 3:
                return "MMYYYY";
            case 4:
                return "MMDDYYYY";
            case 5:
                return "MMYY";
            default:
                return "DDMM";
        }
    }
}
