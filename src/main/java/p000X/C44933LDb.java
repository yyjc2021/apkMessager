package p000X;

/* renamed from: X.LDb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44933LDb {
    public final C44945LDp A00;
    public final C44935LDd A01;

    public C44933LDb(C44945LDp c44945LDp, C44935LDd c44935LDd) {
        this.A01 = c44935LDd;
        this.A00 = c44945LDp;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C44933LDb) {
                C44933LDb c44933LDb = (C44933LDb) obj;
                if (!C24750yX.areEqual(this.A01, c44933LDb.A01) || !C24750yX.areEqual(this.A00, c44933LDb.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, C18N.A06(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FoaNavigationParams(transitionUpdate=");
        sbA0k.append(this.A01);
        sbA0k.append(", bottomSheetUpdate=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
