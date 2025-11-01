package p000X;

/* renamed from: X.I0t, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC37923I0t extends AbstractC37931I1b {
    public int A00;
    public JWP A01;
    public EnumC40079Izt A02;
    public C41673JlX A03;
    public C41673JlX A04;
    public boolean A05;
    public EnumC40081Izv A06;

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        int iA00;
        int iA002;
        C24750yX.A0G(c40334JAd, 0);
        I1T i1tA01 = AbstractC41831JpM.A01(super.A04);
        JWP jwp = this.A01;
        if (jwp == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ((I13) i1tA01).A01 = jwp;
        EnumC40081Izv enumC40081Izv = this.A06;
        if (enumC40081Izv == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ((I13) i1tA01).A03 = enumC40081Izv;
        EnumC40079Izt enumC40079Izt = this.A02;
        if (enumC40079Izt == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ((I13) i1tA01).A02 = enumC40079Izt;
        if (this.A05) {
            C41673JlX c41673JlX = this.A04;
            if (c41673JlX == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            iA00 = c40334JAd.A01(c41673JlX);
        } else {
            iA00 = c40334JAd.A00(EnumC41571rt.A0c);
        }
        ((I13) i1tA01).A00 = iA00;
        i1tA01.A0n("FDSContainedIcon");
        i1tA01.A0Z(this.A00);
        i1tA01.A0X(this.A00);
        AbstractC88894Cm abstractC88894CmACd = i1tA01.ACd(c40334JAd);
        if (abstractC88894CmACd == null) {
            return null;
        }
        C62O c62oA0j = AbstractC36438HSt.A0j();
        c62oA0j.setShape(1);
        if (this.A05) {
            C41673JlX c41673JlX2 = this.A03;
            if (c41673JlX2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            iA002 = c40334JAd.A01(c41673JlX2);
        } else {
            iA002 = c40334JAd.A00(EnumC41571rt.A0a);
        }
        c62oA0j.setColor(iA002);
        abstractC88894CmACd.A1Q(c62oA0j);
        return abstractC88894CmACd;
    }

    public final void A0q(SY2 sy2) {
        this.A01 = AbstractC42040JuP.A03(sy2, this);
    }

    public final void A0r(EnumC40081Izv enumC40081Izv) {
        C24750yX.A0G(enumC40081Izv, 0);
        this.A06 = enumC40081Izv;
    }
}
