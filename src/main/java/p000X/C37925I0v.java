package p000X;

/* renamed from: X.I0v */
/* loaded from: classes8.dex */
public final class C37925I0v extends AbstractC37931I1b {
    public C41673JlX A00;
    public EnumC39876IwL A01;
    public EnumC39937IxK A02;
    public AbstractC88894Cm A03;
    public C89744Gn A04;
    public boolean A05;
    public boolean A06;
    public CharSequence A07;

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        JXE jxe;
        C24750yX.A0G(c40334JAd, 0);
        C41922Jrn c41922Jrn = c40334JAd.A04;
        float fA05 = c41922Jrn.A05(this.A01.cornerRadius);
        C41681s6 c41681s6 = super.A04;
        float fA06 = c41922Jrn.A06(this.A01.cornerRadius, c41681s6);
        AbstractC88894Cm abstractC88894Cm = this.A03;
        if (abstractC88894Cm == null) {
            return null;
        }
        EnumC39937IxK enumC39937IxK = this.A02;
        if (!this.A06) {
            C62O c62oA0T = AbstractC22353AkE.A0T();
            c62oA0T.setColor(c40334JAd.A00(enumC39937IxK.background));
            c62oA0T.setCornerRadius(fA06);
            abstractC88894Cm.A1Q(c62oA0T);
        }
        AbstractC165607oQ.A1O(c41681s6);
        int i = (int) fA06;
        boolean z = this.A05;
        abstractC88894Cm.A1R(null);
        abstractC88894Cm.A2G(z);
        abstractC88894Cm.A1T(z ? new C37257Hly(i, 1) : null);
        abstractC88894Cm.A1U(null);
        if (this.A04 == null) {
            abstractC88894Cm.A2L(this.A07);
            abstractC88894Cm.A28("android.view.View");
            return abstractC88894Cm;
        }
        I1N i1nA00 = AbstractC40391JCi.A00(c41681s6);
        ((AbstractC37926I0w) i1nA00).A04 = abstractC88894Cm;
        i1nA00.A06 = this.A04;
        i1nA00.A08 = this.A07;
        if (this.A02.elevated) {
            jxe = new JXE(C0RG.A0C);
            jxe.A02 = fA05;
        } else {
            jxe = new JXE(C0RG.A00);
        }
        ((AbstractC37926I0w) i1nA00).A02 = jxe.A00();
        i1nA00.A09 = "android.widget.Button";
        return i1nA00.A0r();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C37925I0v A0q(C1GB c1gb) {
        boolean z;
        AnonymousClass205 anonymousClass205 = ((AbstractC63432tz) c1gb).A00;
        if (anonymousClass205 != null) {
            z = anonymousClass205.A04 != null;
        }
        this.A06 = z;
        C2GO c2goA0e = AbstractC165607oQ.A0e(c1gb, super.A04);
        this.A03 = c2goA0e;
        boolean z2 = false;
        AnonymousClass205 anonymousClass2052 = ((AbstractC88894Cm) c2goA0e).A00.A00;
        if (anonymousClass2052 != null && anonymousClass2052.A04 != null) {
            z2 = true;
        }
        this.A06 = z2;
        return this;
    }

    @Override // p000X.AbstractC37931I1b
    /* renamed from: A0r */
    public C37925I0v A0k(CharSequence charSequence) {
        this.A07 = charSequence;
        super.A0k(charSequence);
        return this;
    }
}
