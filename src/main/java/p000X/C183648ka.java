package p000X;

/* renamed from: X.8ka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C183648ka extends C0JW implements InterfaceC21954AdD {
    public static final C183648ka A01 = new C183648ka(C1926496n.A00);
    public final AbstractC198739aD A00;

    public C183648ka(AbstractC198739aD abstractC198739aD) {
        this.A00 = abstractC198739aD;
    }

    public final boolean A00(String str) {
        if (str == null) {
            return false;
        }
        AbstractC198739aD abstractC198739aD = this.A00;
        return abstractC198739aD instanceof C197489Rw ? ((C197489Rw) abstractC198739aD).A00.contains(str) : (abstractC198739aD instanceof C197479Rv) && ((C197479Rv) abstractC198739aD).A00.get(str) == C9YH.A05;
    }

    @Override // p000X.InterfaceC21954AdD
    public int BS6() {
        return this.A00.hashCode();
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C183648ka) && C24750yX.areEqual(this.A00, ((C183648ka) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
