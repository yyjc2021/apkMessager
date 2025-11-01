package p000X;

/* renamed from: X.0Nn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC09950Nn {
    public static C09970Np A00;

    public static C09970Np A00() {
        C09970Np c09970Np = A00;
        if (c09970Np != null) {
            return c09970Np;
        }
        try {
            C09970Np c09970Np2 = new C09970Np(AbstractC09960No.A00(), "ActivityThread");
            A00 = c09970Np2;
            return c09970Np2;
        } catch (Exception unused) {
            return null;
        }
    }
}
