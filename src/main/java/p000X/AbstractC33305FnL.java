package p000X;

/* renamed from: X.FnL, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33305FnL {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "finished";
            case 2:
                return "finished_with_real_time_update";
            case 3:
                return "failed";
            case 4:
                return "canceled";
            case 5:
                return "loading_continuous";
            default:
                return "loading";
        }
    }
}
