package com.facebook.privacy.uiidetection.appjob;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import p000X.AbstractC070709g;
import p000X.AbstractC16250gj;
import p000X.AbstractC165627oS;
import p000X.AbstractC33623Fsi;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0NX;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C32892FeC;
import p000X.DUT;
import p000X.G3X;
import p000X.GzM;
import p000X.HOK;
import p000X.InterfaceC12540aG;
import p000X.InterfaceC90164Io;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class UiiDetectorInitAppJob {
    public static final void A00() {
        GzM gzM = new GzM();
        synchronized (AbstractC070709g.class) {
            AbstractC070709g.A00.add(gzM);
        }
        C271918d c271918dA00 = C271918d.A00(69121);
        C271918d c271918dA002 = C271918d.A00(66216);
        AbstractC165627oS.A0L().A02();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C0NX c0nx = (C0NX) c271918dA002.get();
        InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) C272118f.A01(16518);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36315872633301318L);
        int iA04 = AbstractC93754aD.A04(c0nx, interfaceC12540aG, 1);
        C32892FeC c32892FeC = new C32892FeC();
        c32892FeC.A01 = c0nx;
        c32892FeC.A00 = interfaceC12540aG;
        c32892FeC.A02 = zAc4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Object obj = c271918dA00.get();
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.privacy.uiidetection.heuristics.intf.UiiHeuristicProvider");
        List listA1H = AbstractC16250gj.A1H((HOK) obj, new DUT());
        int iAxI = (int) mobileConfigUnsafeContext.AxI(36597347609939757L);
        Arrays.copyOf(AnonymousClass001.A1a(Integer.valueOf(listA1H.size()), iAxI), iA04);
        G3X g3x = new G3X();
        g3x.A02 = listA1H;
        g3x.A01 = c32892FeC;
        g3x.A00 = iAxI;
        g3x.A03 = new Random();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        synchronized (AbstractC33623Fsi.A01) {
            AbstractC33623Fsi.A00 = g3x;
        }
    }
}
