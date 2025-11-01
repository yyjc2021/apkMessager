package p000X;

/* renamed from: X.1c7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C33481c7 implements C4E0 {
    public static C4E0 A00;
    public static final C33481c7 A01 = new C33481c7();

    public static final synchronized C4E0 A00() {
        C4E0 c4e0;
        if (C1CO.A06().Ac4(18309617381561454L)) {
            c4e0 = C3Q5.A00;
        } else {
            c4e0 = A00;
            if (c4e0 == null) {
                throw AnonymousClass001.A0T("Fresco context provider must be set");
            }
        }
        return c4e0;
    }

    public static final synchronized void A01(C4E0 c4e0) {
        C24750yX.A0G(c4e0, 0);
        if (A00 != null) {
            AbstractC17300kB.A05("FrescoVitoProvider", "Fresco Vito already initialized! Vito must be initialized only once.");
        }
        A00 = c4e0;
    }

    @Override // p000X.C4E0
    public synchronized HTa Afj() {
        return A00().Afj();
    }

    @Override // p000X.C4E0
    public synchronized InterfaceC164557mN Agd() {
        return A00().Agd();
    }

    @Override // p000X.C4E0
    public synchronized C1076553s AsV() {
        return A00().AsV();
    }

    @Override // p000X.C4E0
    public synchronized InterfaceC164697mc B6s() {
        return A00().B6s();
    }
}
