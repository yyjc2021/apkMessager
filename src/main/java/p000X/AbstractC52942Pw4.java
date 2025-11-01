package p000X;

/* renamed from: X.Pw4, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52942Pw4 {
    public static Integer A00(String str) {
        if (str.equals("NONE")) {
            return C0RG.A00;
        }
        if (str.equals("INPUT")) {
            return C0RG.A01;
        }
        if (str.equals("MODEL")) {
            return C0RG.A0C;
        }
        if (str.equals("INPUT_AND_MODEL")) {
            return C0RG.A0N;
        }
        throw AnonymousClass001.A0L(str);
    }
}
