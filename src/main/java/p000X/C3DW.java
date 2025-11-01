package p000X;

/* renamed from: X.3DW, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3DW {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "EB";
            case 2:
                return "RECEIVER_FETCH";
            case 3:
                return "LEGACY";
            default:
                return "NORMAL";
        }
    }
}
