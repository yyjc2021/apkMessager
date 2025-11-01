package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Pn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10400Pn {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02 = C273318u.A00(272);

    public final void A03(FbUserSession fbUserSession, C19740oc c19740oc, C21070r1 c21070r1) {
        C24750yX.A0G(fbUserSession, 0);
        C10410Po c10410PoA02 = A02();
        EnumC20320pd enumC20320pd = EnumC20320pd.LARGE_REPORT;
        C22690tn.A01(c10410PoA02, c19740oc, enumC20320pd);
        C00L.A00(A02(), c19740oc, enumC20320pd);
        C059903x.A00(new C114795aY(this.A00), c19740oc, enumC20320pd);
        C20760qU c20760qU = new C20760qU(this, 0);
        C08300Ep c08300Ep = new C08300Ep();
        c08300Ep.A00 = c20760qU;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        EnumC20320pd enumC20320pd2 = EnumC20320pd.CRITICAL_REPORT;
        C22800u2.A03(c08300Ep, c19740oc, enumC20320pd2);
        C22690tn.A01(c08300Ep, c19740oc, enumC20320pd2);
        C059903x.A00(c08300Ep, c19740oc, enumC20320pd2);
        InterfaceC21340rU interfaceC21340rUA06 = c19740oc.A06(AbstractC10420Pp.class);
        if (interfaceC21340rUA06 == null) {
            HashMap mapA0w = AnonymousClass001.A0w();
            AbstractC19750od.A01(enumC20320pd2, C0RG.A0N, mapA0w);
            AbstractC23000uN.A00().C3q("SoftErrorDetector.addExtraCollector", AnonymousClass001.A0T("Unable to add extra collector to SoftErrorDetector"), mapA0w);
            C18960nH.A0F("lacrima", "Cannot find registered detector");
        } else {
            c19740oc.A07(c08300Ep, enumC20320pd2, interfaceC21340rUA06);
        }
        InterfaceC90164Io interfaceC90164IoA07 = C1CO.A07();
        if ("".equals(c21070r1.A0e.get())) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA07;
            if (mobileConfigUnsafeContext.Ac4(36312840393529245L)) {
                C059903x.A00(new R42(), c19740oc, enumC20320pd);
                boolean zAc4 = mobileConfigUnsafeContext.Ac4(2342155849608992678L);
                boolean zAc42 = mobileConfigUnsafeContext.Ac4(36312840395364263L);
                long jAxI = mobileConfigUnsafeContext.AxI(36594315370432667L);
                long jAxI2 = mobileConfigUnsafeContext.AxI(36594315370498204L);
                long jAxI3 = mobileConfigUnsafeContext.AxI(36594315370563741L);
                String strBGD = mobileConfigUnsafeContext.BGD(36875790347338354L);
                C24750yX.A0C(strBGD);
                QDI.A00(new P16(strBGD, jAxI, jAxI2, jAxI3, zAc4, zAc42));
            }
            if (mobileConfigUnsafeContext.Ac4(36312840393987998L)) {
                C114805aZ c114805aZA00 = C114805aZ.A00();
                C24750yX.A0C(c114805aZA00);
                C22690tn.A01(c114805aZA00, c19740oc, enumC20320pd);
                C059903x.A00(c114805aZA00, c19740oc, enumC20320pd);
                C00L.A00(c114805aZA00, c19740oc, enumC20320pd);
            }
            if (mobileConfigUnsafeContext.Ac4(36312840395233189L)) {
                C71313Pr c71313PrA00 = C71313Pr.A00();
                C24750yX.A0C(c71313PrA00);
                C22690tn.A01(c71313PrA00, c19740oc, enumC20320pd);
                C059903x.A00(c71313PrA00, c19740oc, enumC20320pd);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C1MV A00() {
        return (C1MV) this.A01.A0L();
    }

    private final C10410Po A02() {
        return (C10410Po) this.A02.A0L();
    }

    public C10400Pn() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A01 = C273518x.A00(66303);
    }
}
