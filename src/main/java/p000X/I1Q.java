package p000X;

/* loaded from: classes8.dex */
public final class I1Q extends AbstractC37923I0t {
    public C40156J2v A00;
    public volatile EnumC39918Ix1 A01;
    public volatile boolean A02;

    public I1Q(C41681s6 c41681s6) {
        super(c41681s6);
        ((AbstractC37923I0t) this).A05 = true;
        this.A01 = EnumC39918Ix1.A02;
        this.A02 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0034 A[PHI: r0
      0x0034: PHI (r0v19 X.1rt) = (r0v13 X.1rt), (r0v20 X.1rt) binds: [B:74:0x0065, B:56:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0043 A[PHI: r1
      0x0043: PHI (r1v8 X.1rt) = (r1v6 X.1rt), (r1v9 X.1rt) binds: [B:68:0x0057, B:61:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC37923I0t, p000X.AbstractC37931I1b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        C24750yX.A0G(c40334JAd, 0);
        A0r(EnumC40081Izv.FILLED);
        C41922Jrn c41922Jrn = c40334JAd.A04;
        EnumC39791Iuy enumC39791Iuy = c40334JAd.A02;
        if (enumC39791Iuy == null) {
            enumC39791Iuy = EnumC39791Iuy.A04;
        }
        int iA01 = (int) c41922Jrn.A01((enumC39791Iuy == EnumC39791Iuy.A04 ? EnumC39882IwR.A05 : EnumC39882IwR.A04).themeSize);
        ((AbstractC37923I0t) this).A02 = iA01 != 24 ? iA01 != 32 ? EnumC40079Izt.SIZE_20 : EnumC40079Izt.SIZE_16 : EnumC40079Izt.SIZE_12;
        ((AbstractC37923I0t) this).A00 = iA01;
        C40156J2v c40156J2v = this.A00;
        if (c40156J2v == null || (enumC41571rt = c40156J2v.A01) == null) {
            EnumC41571rt enumC41571rt = this.A02 ? this.A01.iconColor : EnumC41571rt.A0c;
            if (enumC41571rt != null) {
                ((AbstractC37923I0t) this).A04 = new C41673JlX(enumC41571rt);
            }
        }
        C40156J2v c40156J2v2 = this.A00;
        if (c40156J2v2 == null || (enumC41571rt = c40156J2v2.A00) == null) {
            EnumC41571rt enumC41571rt2 = this.A02 ? this.A01.containerColor : EnumC41571rt.A0a;
            if (enumC41571rt2 != null) {
                ((AbstractC37923I0t) this).A03 = new C41673JlX(enumC41571rt2);
            }
        }
        return super.A0S(c40334JAd);
    }
}
