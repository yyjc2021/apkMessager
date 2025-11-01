package p000X;

/* loaded from: classes8.dex */
public abstract class I13 extends AbstractC37931I1b {
    public int A00;
    public JWP A01;
    public EnumC40079Izt A02;
    public EnumC40081Izv A03;
    public EnumC41571rt A04;
    public EnumC39823IvU A05;

    public I13(C41681s6 c41681s6) {
        super(c41681s6);
        this.A05 = EnumC39823IvU.A07;
    }

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        C41797Jnk c41797JnkA0d = AbstractC36438HSt.A0d(c40334JAd);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        return AbstractC36436HSr.A0i(new KYW(c40334JAd, c41797JnkA0d, c41797JnkA0d, this, c03gA0x), "render_fds_icon_build", c03gA0x);
    }

    public final void A0q() {
        A0t(EnumC40079Izt.SIZE_24);
    }

    public final void A0r() {
        A0u(EnumC40081Izv.FILLED);
    }

    public final void A0s(SY2 sy2) {
        this.A01 = AbstractC42040JuP.A03(sy2, this);
    }

    public final void A0t(EnumC40079Izt enumC40079Izt) {
        C24750yX.A0G(enumC40079Izt, 0);
        this.A02 = enumC40079Izt;
    }

    public final void A0u(EnumC40081Izv enumC40081Izv) {
        C24750yX.A0G(enumC40081Izv, 0);
        this.A03 = enumC40081Izv;
    }

    public final void A0v(EnumC41571rt enumC41571rt) {
        C24750yX.A0G(enumC41571rt, 0);
        this.A04 = enumC41571rt;
    }
}
