package p000X;

/* renamed from: X.I0k */
/* loaded from: classes8.dex */
public final class C37917I0k extends AbstractC37931I1b {
    public C40120J1j A00;
    public C37935I1f A01;
    public C37936I1g A02;

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        C24750yX.A0G(c40334JAd, 0);
        I1F i1fA00 = JCK.A00(this.A04);
        i1fA00.A0s(EnumC39791Iuy.A04);
        C37935I1f c37935I1f = this.A01;
        if (c37935I1f != null) {
            i1fA00.A09 = new C37938I1i(c37935I1f);
        }
        C37936I1g c37936I1g = this.A02;
        if (c37936I1g != null) {
            i1fA00.A0A = new C37939I1j(c37936I1g);
        }
        C40120J1j c40120J1j = this.A00;
        if (c40120J1j == null) {
            throw AnonymousClass001.A0O();
        }
        i1fA00.A01 = new C40601JKs(c40120J1j.A00);
        i1fA00.A0B = null;
        i1fA00.A00 = 36;
        return i1fA00.ACd(c40334JAd);
    }
}
