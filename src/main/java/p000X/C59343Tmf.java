package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tmf, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59343Tmf implements InterfaceC60130U9u {
    public final TCA A00;
    public final C98784jW A01;
    public final TBJ A02;
    public final TDL A03;
    public final C57705Stf A04;
    public final C1O4 A05;
    public final TL6 A06;

    public C59343Tmf(TCA tca, C98784jW c98784jW, TBJ tbj, TDL tdl, C57705Stf c57705Stf, C1O4 c1o4, TL6 tl6) {
        this.A03 = tdl;
        this.A06 = tl6;
        this.A00 = tca;
        this.A04 = c57705Stf;
        this.A05 = c1o4;
        this.A02 = tbj;
        this.A01 = c98784jW;
    }

    public TLF A00() {
        C1O1 c1o1 = new C1O1();
        String strA0v = AbstractC36438HSt.A0v(this.A00.A00);
        boolean z = !((C1GO) this.A02.A00.get()).A0I();
        C98784jW c98784jW = this.A01;
        AbstractC93764aE.A0i();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1do = C1DO.A07;
        boolean zA1V = C18N.A1V(c1do, interfaceC90164IoA08, 2342168734501722858L);
        boolean zA1V2 = C18N.A1V(c1do, C1CO.A08(), 36314137466314872L);
        boolean zA1V3 = C18N.A1V(c1do, C1CO.A08(), 36314158941151358L);
        String strBGU = ((MobileConfigUnsafeContext) C1CO.A08()).BGU(c1do, 36874231266541896L);
        String strBGU2 = ((MobileConfigUnsafeContext) C1CO.A08()).BGU(c1do, 36874231266607433L);
        String strBGU3 = ((MobileConfigUnsafeContext) C1CO.A08()).BGU(c1do, 36874231266672970L);
        String strBGU4 = ((MobileConfigUnsafeContext) C1CO.A08()).BGU(c1do, 36874231266476359L);
        boolean zA1V4 = C18N.A1V(c1do, C1CO.A08(), 36314240545530032L);
        boolean zA1V5 = C18N.A1V(c1do, C1CO.A08(), 36314244840497329L);
        boolean zBooleanValue = C98784jW.A01(c98784jW).booleanValue();
        boolean zBooleanValue2 = C98784jW.A02(c98784jW).booleanValue();
        c98784jW.A00.get();
        InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
        C1DO c1doA01 = C1DO.A01(new C1DO());
        ((AbstractC62132rj) c1doA01).A00 = true;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA082;
        boolean zAcD = mobileConfigUnsafeContext.AcD(c1doA01.A02(), 36315713719576555L);
        C1DO c1do2 = new C1DO();
        if (!zAcD) {
            c1do2 = C1DO.A01(c1do2);
            ((AbstractC62132rj) c1do2).A00 = true;
        }
        boolean zAcD2 = mobileConfigUnsafeContext.AcD(c1do2.A02(), 36315713719511018L);
        C58414TDz c58414TDz = new C58414TDz();
        c58414TDz.A09 = zA1V;
        c58414TDz.A0D = zA1V2;
        c58414TDz.A0F = false;
        c58414TDz.A0E = zA1V3;
        c58414TDz.A03 = strBGU;
        c58414TDz.A04 = strBGU2;
        c58414TDz.A02 = strBGU3;
        c58414TDz.A05 = strBGU4;
        c58414TDz.A0A = zA1V4;
        c58414TDz.A08 = zA1V5;
        c58414TDz.A07 = false;
        c58414TDz.A0B = zBooleanValue;
        c58414TDz.A01 = 0;
        c58414TDz.A00 = 0;
        c58414TDz.A0C = zBooleanValue2;
        c58414TDz.A06 = zAcD2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new TLF(c58414TDz, new C30441Nv(), new C30441Nv(), c1o1, new C59351Tmn(), strA0v, z);
    }

    @Override // p000X.InterfaceC60130U9u
    public C30441Nv Atv() {
        C30441Nv c30441Nv = new C30441Nv();
        TDL tdl = this.A03;
        C59316Tm8 c59316Tm8 = new C59316Tm8();
        c59316Tm8.A00 = tdl;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30441Nv.A00(c59316Tm8);
        TL6 tl6 = this.A06;
        C59314Tm5 c59314Tm5 = new C59314Tm5();
        c59314Tm5.A00 = tl6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30441Nv.A00(c59314Tm5);
        C57705Stf c57705Stf = this.A04;
        C59317Tm9 c59317Tm9 = new C59317Tm9();
        c59317Tm9.A00 = c57705Stf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30441Nv.A00(c59317Tm9);
        C1O4 c1o4 = this.A05;
        Tm6 tm6 = new Tm6();
        tm6.A00 = c1o4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30441Nv.A00(tm6);
        C59315Tm7 c59315Tm7 = new C59315Tm7();
        c59315Tm7.A00 = tl6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30441Nv.A00(c59315Tm7);
        return c30441Nv;
    }

    @Override // p000X.InterfaceC60130U9u
    public C30441Nv BBX() {
        C30441Nv c30441Nv = new C30441Nv();
        c30441Nv.A00(new SOA());
        c30441Nv.A00(new SOC());
        return c30441Nv;
    }
}
