package p000X;

/* renamed from: X.Puj */
/* loaded from: classes10.dex */
public final class C52863Puj {
    public AbstractC53932QjC A00;
    public Object A01;
    public boolean A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C52863Puj c52863Puj = (C52863Puj) obj;
            if (this.A03 != c52863Puj.A03 || this.A02 != c52863Puj.A02 || !C24750yX.areEqual(this.A00, c52863Puj.A00)) {
                return false;
            }
            Object obj2 = this.A01;
            Object obj3 = c52863Puj.A01;
            if (obj2 != null) {
                return obj2.equals(obj3);
            }
            if (obj3 != null) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return ((((C18N.A06(this.A00) + (this.A03 ? 1 : 0)) * 31) + (this.A02 ? 1 : 0)) * 31) + AnonymousClass001.A03(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC50865Og0.A0r(this));
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append(" Type: ");
        sbA0k2.append(this.A00);
        AnonymousClass001.A1H(sbA0k, sbA0k2);
        AbstractC93764aE.A1A(" Nullable: ", sbA0k, this.A03);
        if (this.A02) {
            StringBuilder sbA0k3 = AnonymousClass001.A0k();
            sbA0k3.append(" DefaultValue: ");
            sbA0k3.append(this.A01);
            AnonymousClass001.A1H(sbA0k, sbA0k3);
        }
        return C24750yX.A03(sbA0k);
    }
}
