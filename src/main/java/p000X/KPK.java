package p000X;

/* loaded from: classes8.dex */
public final class KPK implements InterfaceC44398Kw1 {
    public final int A00;
    public final C40945JZa A01;
    public final boolean A02;

    public KPK(C40945JZa c40945JZa, int i, boolean z) {
        C24750yX.A0G(c40945JZa, 3);
        this.A00 = i;
        this.A02 = z;
        this.A01 = c40945JZa;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KPK) {
                KPK kpk = (KPK) obj;
                if (this.A00 != kpk.A00 || this.A02 != kpk.A02 || !C24750yX.areEqual(this.A01, kpk.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.InterfaceC44398Kw1
    public int getIndex() {
        return this.A00;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AbstractC56782gY.A01(this.A00 * 31, this.A02));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TaskRow(index=");
        sbA0k.append(this.A00);
        sbA0k.append(", isActive=");
        sbA0k.append(this.A02);
        sbA0k.append(", task=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
