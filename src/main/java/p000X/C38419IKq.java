package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.IKq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38419IKq extends C1H4 {
    public AbstractC189058vW A00;
    public InterfaceC44187KsV A01;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        IM3 im3;
        C24750yX.A0G(c479229a, 0);
        InterfaceC44187KsV interfaceC44187KsV = this.A01;
        if (interfaceC44187KsV instanceof KOQ) {
            KOQ koq = (KOQ) interfaceC44187KsV;
            long jA06 = AbstractC22357AkI.A06();
            C29X c29xA0V = AbstractC22360AkL.A0V(AbstractC165637oT.A0K(AbstractC22360AkL.A0T(null, 0, jA06), AbstractC22353AkE.A0l(0, AbstractC165627oS.A0E()), 0, jA06), C43991Kom.A01(this, 3));
            C43565KhW c43565KhW = C43565KhW.A00;
            C18O.A1P(koq, 1, c43565KhW);
            INU inu = new INU();
            inu.A01 = koq;
            inu.A04 = true;
            inu.A03 = true;
            inu.A00 = c29xA0V;
            inu.A05 = true;
            inu.A06 = false;
            inu.A02 = c43565KhW;
            im3 = inu;
        } else {
            if (interfaceC44187KsV instanceof KOR) {
                long j = IR2.A0A;
                long jA062 = AbstractC22357AkI.A06();
                return new IR2(AbstractC22360AkL.A0V(AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0r(0, jA062), 0, AbstractC165627oS.A0E()), C43991Kom.A01(this, 4)), (KOR) interfaceC44187KsV, 0, 0, null, false, true, true, true, true);
            }
            if (!(interfaceC44187KsV instanceof KOS)) {
                throw AnonymousClass001.A0L("Unsupported widget type");
            }
            KOS kos = (KOS) interfaceC44187KsV;
            AbstractC189058vW abstractC189058vW = this.A00;
            C29Y c29y = C29X.A02;
            C18P.A1J(kos, c29y);
            IM3 im32 = new IM3();
            im32.A02 = kos;
            im32.A01 = abstractC189058vW;
            im32.A00 = c29y;
            im3 = im32;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return im3;
    }
}
