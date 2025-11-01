package p000X;

/* renamed from: X.4Qu, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4Qu extends C4HR {
    public AbstractC91914Qt A00;
    public AbstractC91894Qr A01;
    public boolean A02;

    public C4Qu(AbstractC91914Qt abstractC91914Qt, AbstractC38141kx abstractC38141kx) {
        super(C38551lc.A00);
        this.A00 = abstractC91914Qt;
        PKa pKa = new PKa(null, 0);
        pKa.A01 = false;
        pKa.A00 = abstractC38141kx;
        this.A01 = pKa;
    }

    public static AbstractC38141kx A00(C4Qu c4Qu) {
        AbstractC91894Qr abstractC91894Qr;
        if (c4Qu.A02 || (abstractC91894Qr = c4Qu.A01) == null) {
            return null;
        }
        return abstractC91894Qr.A07();
    }

    public static AbstractC38141kx A01(C4Qu c4Qu) {
        EnumC39391nP enumC39391nPAAH;
        AbstractC38141kx abstractC38141kxA00 = A00(c4Qu);
        if (abstractC38141kxA00 == null) {
            enumC39391nPAAH = null;
        } else {
            if (abstractC38141kxA00.A0b()) {
                return abstractC38141kxA00;
            }
            enumC39391nPAAH = abstractC38141kxA00.AAH();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC93724aA.A00(111));
        sbA0k.append(enumC39391nPAAH);
        throw c4Qu.A18(AnonymousClass001.A0e(") not numeric, cannot use numeric value accessors", sbA0k));
    }

    @Override // p000X.C4HR, p000X.AbstractC78133k5
    public AbstractC78133k5 A2B() {
        EnumC39391nP enumC39391nP;
        EnumC39391nP enumC39391nP2 = super.A01;
        if (enumC39391nP2 != EnumC39391nP.A06) {
            if (enumC39391nP2 == EnumC39391nP.A05) {
                this.A01 = this.A01.A02;
                enumC39391nP = EnumC39391nP.A01;
            }
            return this;
        }
        this.A01 = this.A01.A02;
        enumC39391nP = EnumC39391nP.A02;
        A2L(enumC39391nP);
        return this;
    }
}
