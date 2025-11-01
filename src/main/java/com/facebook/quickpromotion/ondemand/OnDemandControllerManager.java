package com.facebook.quickpromotion.ondemand;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.sdk.controllers.QPSdkOnDemandSurfaceController;
import com.facebook.quickpromotion.sdk.fetcher.ondemand.OnDemandFetcher;
import java.util.HashMap;
import java.util.Set;
import p000X.AbstractC42681u7;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C119195jf;
import p000X.C121175nK;
import p000X.C121415nj;
import p000X.C121605o2;
import p000X.C17980lP;
import p000X.C18N;
import p000X.C18P;
import p000X.C1C7;
import p000X.C23000AvB;
import p000X.C24750yX;
import p000X.C26125CSw;
import p000X.C272118f;
import p000X.C27317CsX;
import p000X.C273418w;
import p000X.C43081up;
import p000X.C47344MgY;
import p000X.C47347Mgb;
import p000X.C47833Mp3;
import p000X.C4D0;
import p000X.C55248Rdy;
import p000X.EnumC46596MHe;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC50847OfJ;
import p000X.InterfaceC55701Rn2;
import p000X.MPM;
import p000X.N97;
import p000X.NyN;
import p000X.OMW;
import p000X.OOC;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OnDemandControllerManager {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public HashMap A04;

    public static final void A00(InterstitialTrigger interstitialTrigger, InterfaceC50847OfJ interfaceC50847OfJ, OnDemandControllerManager onDemandControllerManager, InterfaceC55701Rn2 interfaceC55701Rn2, EnumC46596MHe enumC46596MHe) {
        C43081up c43081upA10 = AbstractC93754aD.A10();
        AbstractC42681u7.A02(null, null, new C55248Rdy(enumC46596MHe, interstitialTrigger, c43081upA10, interfaceC50847OfJ, onDemandControllerManager, interfaceC55701Rn2, (String) null, (InterfaceC09350Kg) null, 1), c43081upA10, 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(InterstitialTrigger interstitialTrigger, InterfaceC50847OfJ interfaceC50847OfJ, EnumC46596MHe enumC46596MHe, String str, InterfaceC09350Kg interfaceC09350Kg, C4D0 c4d0) {
        C23000AvB c23000AvB;
        QPSdkOnDemandSurfaceController qPSdkOnDemandSurfaceController;
        if (C23000AvB.A01(19, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 19);
            }
        }
        Object objA04 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(objA04);
            synchronized (this) {
                HashMap map = this.A04;
                String str2 = enumC46596MHe.nuxId;
                Object qPSdkOnDemandSurfaceController2 = map.get(str2);
                if (qPSdkOnDemandSurfaceController2 == null) {
                    C273418w.A0G(this.A03);
                    FbUserSession fbUserSession = this.A00;
                    String str3 = enumC46596MHe.nuxId;
                    AbstractC93754aD.A1N(fbUserSession, str3, 1);
                    OnDemandFetcher onDemandFetcher = (OnDemandFetcher) C272118f.A01(131944);
                    C26125CSw c26125CSw = (C26125CSw) C1C7.A05(fbUserSession, 131945);
                    qPSdkOnDemandSurfaceController2 = new QPSdkOnDemandSurfaceController((C47347Mgb) C272118f.A01(131946), new C27317CsX(C18P.A0O(), C17980lP.A00, (C47344MgY) C272118f.A01(131943), c26125CSw, onDemandFetcher), str3, OOC.A00, OMW.A00);
                    map.put(str2, qPSdkOnDemandSurfaceController2);
                }
                qPSdkOnDemandSurfaceController = (QPSdkOnDemandSurfaceController) qPSdkOnDemandSurfaceController2;
            }
            C47833Mp3 c47833Mp3 = (C47833Mp3) C273418w.A0D(this.A01);
            FbUserSession fbUserSession2 = this.A00;
            String str4 = enumC46596MHe.nuxId;
            C24750yX.A0G(fbUserSession2, 0);
            C18P.A1I(str4, interstitialTrigger);
            C121175nK c121175nK = (C121175nK) C273418w.A0D(c47833Mp3.A00);
            NyN nyN = new NyN();
            nyN.A00 = str4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C121415nj c121415njA00 = c121175nK.A00(fbUserSession2, interstitialTrigger, nyN, str, 0L, 0L, false);
            N97 n97 = N97.A00;
            Set setA13 = C18N.A13(interstitialTrigger);
            C24750yX.A0G(c4d0, 1);
            MPM mpm = new MPM();
            mpm.A00 = c4d0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c23000AvB.A00 = 1;
            objA04 = qPSdkOnDemandSurfaceController.A04(c121415njA00, mpm, interfaceC50847OfJ, n97, setA13, c23000AvB);
            if (objA04 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA04);
        }
        C119195jf c119195jf = ((C121605o2) objA04).A00;
        if (c119195jf != null) {
            return c119195jf.A00;
        }
        return null;
    }
}
