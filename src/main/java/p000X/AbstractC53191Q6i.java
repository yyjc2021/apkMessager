package p000X;

/* renamed from: X.Q6i, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53191Q6i {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "non_chunked";
            case 2:
                return "chunked";
            case 3:
                return "parallel_chunked";
            default:
                return "none";
        }
    }
}
