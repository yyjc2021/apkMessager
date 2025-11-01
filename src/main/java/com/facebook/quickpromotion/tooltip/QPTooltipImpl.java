package com.facebook.quickpromotion.tooltip;

import android.content.ComponentCallbacks2;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableMap;
import p000X.AbstractC10760Rg;
import p000X.AbstractC120575mF;
import p000X.AbstractC121185nL;
import p000X.AbstractC157667aQ;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC44812L6r;
import p000X.AbstractC460220k;
import p000X.AbstractC93724aA;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C03R;
import p000X.C05A;
import p000X.C08540Fu;
import p000X.C0AR;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0JZ;
import p000X.C0RG;
import p000X.C119195jf;
import p000X.C121295nX;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C22464Am4;
import p000X.C22471AmB;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C39N;
import p000X.C43081up;
import p000X.C46875MTz;
import p000X.C47968MrJ;
import p000X.C47969MrK;
import p000X.C48075MtC;
import p000X.C48283Mya;
import p000X.C48284Myb;
import p000X.C4D0;
import p000X.C50312OLr;
import p000X.C56332fO;
import p000X.EnumC16870jG;
import p000X.EnumC39933IxG;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC09530Lf;
import p000X.MRG;
import p000X.Mp4;
import p000X.NCR;
import p000X.NM5;
import p000X.OLW;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class QPTooltipImpl {
    public final C273418w A04 = C273518x.A00(131923);
    public final C273418w A03 = C273518x.A00(163849);
    public final C273418w A00 = C273318u.A00(131683);
    public final C273418w A02 = C273518x.A00(131692);
    public final C273418w A01 = AbstractC165607oQ.A0O();

    /* JADX WARN: Removed duplicated region for block: B:66:0x0240  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(Context context, FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, Mp4 mp4, InterfaceC09350Kg interfaceC09350Kg, C4D0 c4d0, boolean z, boolean z2) {
        OLW olw;
        QPTooltipImpl qPTooltipImpl;
        Integer num;
        String strA0k;
        FbUserSession fbUserSession2 = fbUserSession;
        Context context2 = context;
        InterstitialTrigger interstitialTrigger2 = interstitialTrigger;
        Mp4 mp42 = mp4;
        boolean z3 = z;
        boolean z4 = z2;
        if (interfaceC09350Kg instanceof OLW) {
            olw = (OLW) interfaceC09350Kg;
            int i = olw.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                olw.label = i - Integer.MIN_VALUE;
            } else {
                olw = new OLW(this, interfaceC09350Kg);
            }
        }
        Object objA00 = olw.result;
        C0AY c0ay = C0AY.A02;
        int i2 = olw.label;
        if (i2 == 0) {
            C0AX.A01(objA00);
            InterfaceC09530Lf interfaceC09530LfPlus = c4d0.getCoroutineContext().plus(AbstractC22353AkE.A14());
            C22471AmB c22471AmB = new C22471AmB(interstitialTrigger2, fbUserSession2, this, null, 27);
            olw.L$0 = this;
            olw.L$1 = fbUserSession2;
            olw.L$2 = context2;
            olw.L$3 = interstitialTrigger2;
            olw.L$4 = mp42;
            olw.L$5 = null;
            olw.Z$0 = z3;
            olw.Z$1 = z4;
            olw.label = 1;
            objA00 = AbstractC42681u7.A00(olw, interfaceC09530LfPlus, c22471AmB);
            if (objA00 == c0ay) {
                return c0ay;
            }
            qPTooltipImpl = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            z4 = olw.Z$1;
            z3 = olw.Z$0;
            mp42 = (Mp4) olw.L$4;
            interstitialTrigger2 = (InterstitialTrigger) olw.L$3;
            context2 = (Context) olw.L$2;
            fbUserSession2 = (FbUserSession) olw.L$1;
            qPTooltipImpl = (QPTooltipImpl) olw.L$0;
            C0AX.A01(objA00);
        }
        C03R c03r = (C03R) objA00;
        if (c03r == null) {
            strA0k = "No valid QP";
        } else {
            AbstractC120575mF abstractC120575mF = (AbstractC120575mF) c03r.first;
            C03R c03r2 = (C03R) c03r.second;
            String str = (String) c03r2.first;
            C119195jf c119195jf = (C119195jf) c03r2.second;
            C121295nX c121295nXA00 = ((C48283Mya) C273418w.A0D(qPTooltipImpl.A00)).A00();
            QuickPromotionDefinition quickPromotionDefinition = c119195jf.A00;
            String strA1A = AbstractC165607oQ.A1A(quickPromotionDefinition.templateParameters, "tooltip_anchor");
            if (strA1A == null) {
                strA0k = "No tooltip_anchor value in qp setup";
            } else {
                Object value = C39N.A00.getValue();
                C24750yX.A0C(value);
                C39N c39n = (C39N) ((ImmutableMap) value).get(strA1A);
                if (c39n != null) {
                    if (((C48284Myb) C273418w.A0D(qPTooltipImpl.A02)).A00(c121295nXA00, c119195jf, C273418w.A0B(abstractC120575mF.A00.A0G).Ac7(AbstractC121185nL.A00, false))) {
                        C47969MrK c47969MrK = (C47969MrK) C273418w.A0D(qPTooltipImpl.A04);
                        C24750yX.A0G(fbUserSession2, 0);
                        AbstractC93764aE.A0j(1, str, context2, mp42);
                        C24750yX.A0G(interstitialTrigger2, 6);
                        NM5 nm5A1H = AbstractC44812L6r.A0X().A1H(context2, fbUserSession2, interstitialTrigger2, quickPromotionDefinition.A05(), quickPromotionDefinition, str);
                        EnumC39933IxG enumC39933IxG = z3 ? EnumC39933IxG.A03 : EnumC39933IxG.A02;
                        String strA1A2 = AbstractC165607oQ.A1A(quickPromotionDefinition.A05().templateParameters, "tooltip_duration");
                        if (strA1A2 == null) {
                            num = C0RG.A0C;
                        } else {
                            int iHashCode = strA1A2.hashCode();
                            if (iHashCode != 3327612) {
                                if (iHashCode != 109413500) {
                                    if (iHashCode == 1544803905 && strA1A2.equals("default")) {
                                        num = C0RG.A00;
                                    }
                                } else if (strA1A2.equals("short")) {
                                    num = C0RG.A01;
                                }
                                num = C0RG.A0C;
                            } else {
                                if (!strA1A2.equals("long")) {
                                }
                                num = C0RG.A0C;
                            }
                            C273418w.A06(c47969MrK.A00).DBI("QPTooltipSdkProcessor", AbstractC10760Rg.A0x("Invalid tooltip duration ", strA1A2, " received for qp ", quickPromotionDefinition._promotionId));
                            num = C0RG.A0C;
                        }
                        C24750yX.A0G(num, 2);
                        C48075MtC c48075MtC = new C48075MtC();
                        c48075MtC.A00 = fbUserSession2;
                        c48075MtC.A02 = num;
                        c48075MtC.A01 = enumC39933IxG;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        String strA00 = AbstractC157667aQ.A00(interstitialTrigger2.A01, quickPromotionDefinition.A05().title);
                        if (strA00 == null) {
                            strA00 = "";
                        }
                        C08540Fu c08540FuA0E = C05A.A0E();
                        C24750yX.A0G(c08540FuA0E, 4);
                        C46875MTz c46875MTz = new C46875MTz();
                        c46875MTz.A00 = context2;
                        c46875MTz.A01 = mp42;
                        c46875MTz.A02 = c48075MtC;
                        c46875MTz.A03 = c08540FuA0E;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C273418w.A0G(c47969MrK.A01);
                        NCR ncr = new NCR();
                        MRG mrg = new MRG();
                        mrg.A00 = c39n;
                        mrg.A01 = strA00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C22464Am4 c22464Am4 = new C22464Am4(nm5A1H, 39);
                        C22464Am4 c22464Am42 = new C22464Am4(nm5A1H, 40);
                        C47968MrJ c47968MrJ = new C47968MrJ();
                        NCR.A00(c46875MTz, ncr, c47968MrJ, C24750yX.A07(mrg), c22464Am42, 0, z4);
                        if (!c47968MrJ.A01) {
                            return c47968MrJ;
                        }
                        c22464Am4.invoke();
                        return c47968MrJ;
                    }
                    return new C47968MrJ();
                }
                strA0k = AbstractC10760Rg.A0k("Anchor ", strA1A, " not found in QPTooltipAnchor");
            }
            String str2 = quickPromotionDefinition._promotionId;
            C24750yX.A0G(str2, 0);
            C56332fO c56332fO = (C56332fO) c121295nXA00.A01.invoke(c121295nXA00.A00);
            if (C0JZ.A00(c56332fO)) {
                c56332fO.A0B("promotion_id", C18O.A0c(str2));
                c56332fO.A0C("step", "client_tooltip");
                c56332fO.A0C(AbstractC93724aA.A00(1123), "Fail");
                ImmutableMap.Builder builderA0O = C18O.A0O();
                if (strA0k != null) {
                    builderA0O.put("failureReason", strA0k);
                }
                ImmutableMap immutableMapA0R = AbstractC93744aC.A0R(builderA0O);
                if (!immutableMapA0R.isEmpty()) {
                    c56332fO.A0G(immutableMapA0R);
                }
                c56332fO.Beo();
            }
        }
        C18960nH.A0E("QpTooltip", strA0k);
        return new C47968MrJ();
    }

    public void A01(Context context, LifecycleOwner lifecycleOwner, InterstitialTrigger interstitialTrigger, Mp4 mp4) {
        AbstractC93754aD.A1N(context, lifecycleOwner, 1);
        C43081up c43081upA13 = AbstractC22356AkH.A13(lifecycleOwner);
        C50312OLr c50312OLr = new C50312OLr(context, AbstractC93764aE.A08(context), interstitialTrigger, mp4, this, null, c43081upA13, 2, true, true);
        AbstractC42681u7.A01(C0RG.A00, C0AR.A00, c50312OLr, c43081upA13);
    }

    public void A02(Context context, InterstitialTrigger interstitialTrigger, Mp4 mp4, boolean z) {
        AbstractC93754aD.A1K(context, mp4);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        C24750yX.A0G(fbUserSessionA08, 0);
        ComponentCallbacks2 componentCallbacks2A00 = AbstractC460220k.A00(context);
        LifecycleOwner lifecycleOwner = componentCallbacks2A00 instanceof LifecycleOwner ? (LifecycleOwner) componentCallbacks2A00 : null;
        if (lifecycleOwner != null) {
            C43081up c43081upA13 = AbstractC22356AkH.A13(lifecycleOwner);
            AbstractC42681u7.A01(C0RG.A00, C0AR.A00, new C50312OLr(context, fbUserSessionA08, interstitialTrigger, mp4, this, null, c43081upA13, 1, z, true), c43081upA13);
        } else {
            C273418w.A06(this.A01).CqM(EnumC16870jG.LOGGING, "QpTooltip", "Cannot find lifecycle owner from tooltip context");
            Integer num = C0RG.A00;
            C43081up c43081upA06 = AbstractC43031uk.A06(num);
            AbstractC42681u7.A01(num, C0AR.A00, new C50312OLr(context, fbUserSessionA08, interstitialTrigger, mp4, this, null, c43081upA06, 0, z, true), c43081upA06);
        }
    }
}
