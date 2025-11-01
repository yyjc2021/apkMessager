package p000X;

import com.facebook.errorreporting.lacrima.detector.mobileconfig.LightMobileConfigDetector;
import redex.C$StoreFenceHelper;

/* renamed from: X.0sp */
/* loaded from: classes.dex */
public final class C22130sp implements InterfaceC21720s7 {
    public final C24320xZ A00;

    @Override // p000X.InterfaceC21720s7
    public void A7l(C20970qr c20970qr, Integer num) {
        C24750yX.A0G(c20970qr, 1);
    }

    @Override // p000X.InterfaceC21720s7
    public void A7m(C0r3 c0r3, C21710s6 c21710s6) {
        C24750yX.A0G(c0r3, 1);
        C24320xZ c24320xZ = this.A00;
        C16390h0 c16390h0 = c24320xZ.A02;
        if (c16390h0.A72 && c16390h0.A9T) {
            C20970qr c20970qr = new C20970qr(EnumC20980qs.A0e);
            c20970qr.A00 = c24320xZ.A03.ABT ? new InterfaceC20940qo() { // from class: X.0so
                @Override // p000X.InterfaceC20940qo
                public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                    C24750yX.A0G(c21070r1, 0);
                    C19740oc c19740ocA04 = c21070r1.A04();
                    LightMobileConfigDetector lightMobileConfigDetector = new LightMobileConfigDetector();
                    lightMobileConfigDetector.collectorManager = c19740ocA04;
                    lightMobileConfigDetector.TAG = "MobileConfigDetector";
                    lightMobileConfigDetector.lastValue = "[]";
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return lightMobileConfigDetector;
                }
            } : new C269117a(this, 13);
            c20970qr.A02 = C0RG.A0C;
            C20970qr.A03(c20970qr, c0r3);
        }
    }

    public C22130sp(C24320xZ c24320xZ) {
        this.A00 = c24320xZ;
    }
}
