package p000X;

/* renamed from: X.16A, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C16A {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "UNDEFINED";
            case 1:
                return "SEAMLESS";
            case 2:
                return "BUILT_IN";
            default:
                return "DOWNLOADABLE";
        }
    }
}
