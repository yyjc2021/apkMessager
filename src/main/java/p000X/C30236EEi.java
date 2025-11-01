package p000X;

/* renamed from: X.EEi */
/* loaded from: classes7.dex */
public final class C30236EEi {
    public final C06A A00 = ECF.A0E(0);

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.EEi) */
    public static synchronized G12 A00(C30236EEi c30236EEi, String str) {
        G12 g12;
        synchronized (c30236EEi) {
            C06A c06a = c30236EEi.A00;
            g12 = (G12) c06a.get(str);
            if (g12 == null) {
                AbstractC272018e.A05(115473);
                C30231EEc c30231EEc = new C30231EEc(str);
                C44811xz c44811xz = new C44811xz(null, c30231EEc.A01);
                c44811xz.A05(false);
                g12 = new G12(c44811xz, c30231EEc);
                c06a.put(str, g12);
            }
        }
        return g12;
    }

    public void A01(String str, boolean z) {
        A00(this, str).A00.A05(z);
    }
}
