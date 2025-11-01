package p000X;

/* renamed from: X.Jcn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41138Jcn {
    public static Integer A00(String str) {
        if (str.equals("APPLY")) {
            return C0RG.A00;
        }
        if (str.equals("DONE")) {
            return C0RG.A01;
        }
        if (str.equals("SEND")) {
            return C0RG.A0C;
        }
        if (str.equals("NEXT")) {
            return C0RG.A0N;
        }
        throw AnonymousClass001.A0L(str);
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "DONE";
            case 2:
                return "SEND";
            case 3:
                return "NEXT";
            default:
                return "APPLY";
        }
    }
}
