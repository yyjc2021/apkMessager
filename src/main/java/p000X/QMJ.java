package p000X;

/* loaded from: classes10.dex */
public abstract class QMJ {
    public int A00;

    public static String A00(int i) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("");
        sbA0k.append((char) ((i >> 24) & 255));
        sbA0k.append((char) ((i >> 16) & 255));
        sbA0k.append((char) ((i >> 8) & 255));
        return AnonymousClass001.A0g(sbA0k, (char) (i & 255));
    }

    public String toString() {
        return A00(this.A00);
    }
}
