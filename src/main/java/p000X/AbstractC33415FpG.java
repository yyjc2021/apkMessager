package p000X;

/* renamed from: X.FpG, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33415FpG {
    public static final String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "15min";
            case 1:
                return "1hour";
            case 2:
                return "8hours";
            case 3:
                return "1day";
            case 4:
                return "8am";
            case 5:
                return "forever";
            default:
                return "";
        }
    }
}
