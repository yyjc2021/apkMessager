package p000X;

/* renamed from: X.7Zd */
/* loaded from: classes4.dex */
public final class C157267Zd {
    public final C53741Qa7 A00;
    public final C53741Qa7 A01;

    public C157267Zd(C53741Qa7 c53741Qa7, C53741Qa7 c53741Qa72) {
        AbstractC116205dI.A01(c53741Qa7);
        this.A00 = c53741Qa7;
        AbstractC116205dI.A01(c53741Qa72);
        this.A01 = c53741Qa72;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C157267Zd c157267Zd = (C157267Zd) obj;
                if (!this.A00.equals(c157267Zd.A00) || !this.A01.equals(c157267Zd.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[");
        C53741Qa7 c53741Qa7 = this.A00;
        sbA0k.append(c53741Qa7);
        C53741Qa7 c53741Qa72 = this.A01;
        sbA0k.append(c53741Qa7.equals(c53741Qa72) ? "" : AnonymousClass001.A0Z(c53741Qa72, ", ", AnonymousClass001.A0k()));
        return AnonymousClass001.A0e("]", sbA0k);
    }
}
