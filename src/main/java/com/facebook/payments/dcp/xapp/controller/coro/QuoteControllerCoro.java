package com.facebook.payments.dcp.xapp.controller.coro;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.payments.dcp.xapp.cache.InAppPurchasesPrefetchCache;
import com.facebook.payments.dcp.xapp.cache.coro.InAppPurchasesPrefetchCacheCoro;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p000X.AbstractC156287Uo;
import p000X.AbstractC18130li;
import p000X.AbstractC22714AqG;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BRR;
import p000X.C05A;
import p000X.C0AV;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C104494uz;
import p000X.C104524v2;
import p000X.C104634vF;
import p000X.C104664vI;
import p000X.C153017Dm;
import p000X.C153027Dn;
import p000X.C155817Qt;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C194959Hk;
import p000X.C1NF;
import p000X.C1OD;
import p000X.C24750yX;
import p000X.C27597CyI;
import p000X.C28986Dkc;
import p000X.C28995Dkl;
import p000X.C29008Dky;
import p000X.C42811uK;
import p000X.C4D0;
import p000X.C62112rg;
import p000X.C9YU;
import p000X.EAO;
import p000X.EnumC56835SXy;
import p000X.FLK;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC12540aG;
import p000X.InterfaceC164807mn;
import p000X.MJX;
import p000X.NGU;
import p000X.TIA;

/* loaded from: classes4.dex */
public final class QuoteControllerCoro extends AbstractC22714AqG {
    public final InterfaceC164807mn A00;
    public final C104524v2 A01;
    public final C104664vI A02;
    public final PurchaseHistoryControllerCoro A03;
    public final EAO A04;
    public final C4D0 A05;
    public final C104494uz A06;
    public final InAppPurchasesPrefetchCacheCoro A07;
    public final InAppPurchasesPrefetchCacheCoro A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuoteControllerCoro(C104494uz c104494uz, InterfaceC164807mn interfaceC164807mn, C104524v2 c104524v2, InAppPurchasesPrefetchCacheCoro inAppPurchasesPrefetchCacheCoro, InAppPurchasesPrefetchCacheCoro inAppPurchasesPrefetchCacheCoro2, C104664vI c104664vI, PurchaseHistoryControllerCoro purchaseHistoryControllerCoro, C104634vF c104634vF, EAO eao, C4D0 c4d0) {
        super(c104634vF);
        C24750yX.A0G(c4d0, 1);
        this.A05 = c4d0;
        this.A01 = c104524v2;
        this.A04 = eao;
        this.A06 = c104494uz;
        this.A00 = interfaceC164807mn;
        this.A07 = inAppPurchasesPrefetchCacheCoro;
        this.A02 = c104664vI;
        this.A03 = purchaseHistoryControllerCoro;
        this.A08 = inAppPurchasesPrefetchCacheCoro2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:32|34|(2:36|(1:38)(1:45))(0)|39|(1:(1:(2:43|44)(2:46|47))(1:51))(3:48|(0)|50)|52|(1:54)|55|62|56|59|(1:61)(1:50)) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00eb, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ec, code lost:
    
        r12.A01(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(QuoteControllerCoro quoteControllerCoro, BRR brr, Map map, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C29008Dky c29008Dky;
        BRR brr2 = brr;
        Map map2 = map;
        if (C29008Dky.A02(23, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(quoteControllerCoro, interfaceC09350Kg, 23);
            }
        }
        Object objA01 = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            c29008Dky.A01 = quoteControllerCoro;
            c29008Dky.A02 = brr;
            c29008Dky.A03 = map2;
            c29008Dky.A00 = 1;
            objA01 = A01(quoteControllerCoro, brr, c29008Dky);
            if (objA01 != c0ay) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA01);
            return objA01;
        }
        map2 = (Map) c29008Dky.A03;
        brr2 = (BRR) c29008Dky.A02;
        quoteControllerCoro = (QuoteControllerCoro) c29008Dky.A01;
        C0AX.A01(objA01);
        C155817Qt c155817Qt = (C155817Qt) objA01;
        C104524v2 c104524v2 = quoteControllerCoro.A01;
        C24750yX.A0G(map2, 0);
        LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
        String str = (String) linkedHashMap.remove(MJX.A09.value);
        EnumC56835SXy enumC56835SXyA01 = TIA.A01(AbstractC93764aE.A0d(linkedHashMap), str);
        C153027Dn c153027DnA0G = c104524v2.A0G(str, (String) linkedHashMap.remove(MJX.A0N.value), (String) linkedHashMap.remove(MJX.A0R.value), (String) linkedHashMap.remove(MJX.A0W.value));
        C62112rg c62112rgA0A = C18O.A0A(c104524v2.A03, C18M.A00(1095));
        if (c62112rgA0A.isSampled()) {
            AbstractC93734aB.A1L(c62112rgA0A, C104524v2.A01(c104524v2));
            C104524v2.A06(enumC56835SXyA01, c153027DnA0G, c62112rgA0A, c104524v2, linkedHashMap);
        }
        quoteControllerCoro.A00.BiQ("fetch_quote_start");
        c29008Dky.A01 = quoteControllerCoro;
        c29008Dky.A02 = brr2;
        c29008Dky.A03 = map2;
        c29008Dky.A04 = c155817Qt;
        c29008Dky.A00 = 2;
        String str2 = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(c29008Dky));
        c42811uK.A0G();
        C27597CyI c27597CyI = new C27597CyI(quoteControllerCoro, brr2, map2, c42811uK);
        quoteControllerCoro.A04.B8C(c27597CyI, brr2, C104524v2.A01(c104524v2), c155817Qt.A02, c155817Qt.A01);
        Object objA0F = c42811uK.A0F();
        return objA0F != c0ay ? objA0F : c0ay;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b8 A[PHI: r2
      0x01b8: PHI (r2v6 int) = (r2v16 int), (r2v19 int) binds: [B:154:0x01e0, B:142:0x01b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e3 A[PHI: r2
      0x01e3: PHI (r2v4 int) = (r2v3 int), (r2v22 int) binds: [B:154:0x01e0, B:149:0x01cc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(QuoteControllerCoro quoteControllerCoro, BRR brr, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C28986Dkc c28986Dkc;
        int i;
        int i2;
        int i3;
        QuoteControllerCoro quoteControllerCoro2 = quoteControllerCoro;
        BRR brr2 = brr;
        if (interfaceC09350Kg instanceof C28986Dkc) {
            c28986Dkc = (C28986Dkc) interfaceC09350Kg;
            int i4 = c28986Dkc.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c28986Dkc.label = i4 - Integer.MIN_VALUE;
            } else {
                c28986Dkc = new C28986Dkc(quoteControllerCoro, interfaceC09350Kg);
            }
        }
        Object objA02 = c28986Dkc.result;
        C0AY c0ay = C0AY.A02;
        int i5 = c28986Dkc.label;
        if (i5 == 0) {
            C0AX.A01(objA02);
            C104524v2 c104524v2 = quoteControllerCoro.A01;
            String strA05 = quoteControllerCoro.A05();
            C24750yX.A0G(brr2, 0);
            InterfaceC12540aG interfaceC12540aG = c104524v2.A03;
            String strA00 = C18M.A00(1093);
            C1NF c1nf = (C1NF) interfaceC12540aG;
            C1OD c1od = C1OD.A02;
            C62112rg c62112rgA00 = C1NF.A00(c1nf, c1od, strA00);
            C153017Dm c153017DmA0F = c104524v2.A0F(brr2);
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            if (c62112rgA00.isSampled()) {
                AbstractC93734aB.A1L(c62112rgA00, C104524v2.A01(c104524v2));
                C104524v2.A06(TIA.A00(strA05), c153017DmA0F, c62112rgA00, c104524v2, linkedHashMapA10);
            }
            quoteControllerCoro2.A00.BiQ("prequote_start");
            NGU nguA03 = quoteControllerCoro2.A03();
            C104494uz c104494uz = quoteControllerCoro2.A06;
            C104634vF c104634vF = ((AbstractC22714AqG) quoteControllerCoro2).A00;
            C194959Hk c194959Hk = c104634vF.A00;
            boolean z = c194959Hk != null ? c194959Hk.A03 : false;
            String str = c104634vF.A05;
            FLK flk = FLK.A02;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if (!z && !C18N.A1X(C104494uz.A00(), 36314262020563132L)) {
                flk = FLK.A03;
                arrayListA0t.add(C9YU.A05);
            }
            if (!c104494uz.A02()) {
                flk = FLK.A03;
                arrayListA0t.add(C9YU.A03);
            }
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C104494uz.A00();
            if (!mobileConfigUnsafeContext.Ac4(36314262020432059L)) {
                boolean zAc4 = mobileConfigUnsafeContext.Ac4(36314262024429792L);
                if (str != null && zAc4) {
                    String strBGD = mobileConfigUnsafeContext.BGD(36877211977712420L);
                    C24750yX.A0C(strBGD);
                    if (strBGD.length() > 0) {
                        List listA0w = C18O.A0w(strBGD, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                        ArrayList arrayListA1R = AnonymousClass177.A1R(listA0w);
                        Iterator it = listA0w.iterator();
                        while (it.hasNext()) {
                            C18N.A1L(AbstractC18130li.A0A(AnonymousClass001.A0h(it)), arrayListA1R);
                        }
                        if (arrayListA1R.contains(str)) {
                            flk = FLK.A03;
                            arrayListA0t.add(C9YU.A04);
                        }
                    }
                }
                if (nguA03 != null && !nguA03.A01.A08()) {
                    flk = FLK.A03;
                    arrayListA0t.add(C9YU.A02);
                }
                if (flk == FLK.A03) {
                    String strA052 = quoteControllerCoro2.A05();
                    C62112rg c62112rgA002 = C1NF.A00(c1nf, c1od, "client_create_dcpprequote_fail");
                    C153017Dm c153017DmA0F2 = c104524v2.A0F(brr2);
                    String strA0j = C18O.A0j(", ", arrayListA0t, null);
                    LinkedHashMap linkedHashMapA102 = C18N.A10();
                    if (c62112rgA002.isSampled()) {
                        AbstractC93734aB.A1L(c62112rgA002, C104524v2.A01(c104524v2));
                        c62112rgA002.A5q(TIA.A00(strA052), "product_type");
                        c62112rgA002.A7h(c153017DmA0F2, "event_payload");
                        c62112rgA002.A7f(TraceFieldType.ErrorCode, "META_IN_APP_PURCHASE__USER_PAYMENT_NOT_ALLOWED");
                        c62112rgA002.A7f("error_message", strA0j);
                        c62112rgA002.A6Z("extra_data", C05A.A05(linkedHashMapA102, c104524v2.A0H()));
                        AbstractC93764aE.A0t(c62112rgA002);
                    }
                    throw new Exception() { // from class: X.7Ms
                    };
                }
                String str2 = brr2.A0B;
                if (str2 != null) {
                    InAppPurchasesPrefetchCacheCoro inAppPurchasesPrefetchCacheCoro = quoteControllerCoro2.A07;
                    if (str2.equals(inAppPurchasesPrefetchCacheCoro.A02)) {
                        boolean z2 = inAppPurchasesPrefetchCacheCoro.A00 == null ? 0 : 1;
                        Boolean boolValueOf = Boolean.valueOf(z2);
                        int i6 = z2;
                        if (boolValueOf != null) {
                            InAppPurchasesPrefetchCacheCoro inAppPurchasesPrefetchCacheCoro2 = quoteControllerCoro2.A08;
                            if (str2.equals(inAppPurchasesPrefetchCacheCoro2.A02)) {
                                boolean z3 = inAppPurchasesPrefetchCacheCoro2.A00 == null ? 0 : 1;
                                Boolean boolValueOf2 = Boolean.valueOf(z3);
                                int i7 = z3;
                                int i8 = i6;
                                i = i6;
                                if (boolValueOf2 == null) {
                                    i7 = 0;
                                    i8 = i;
                                }
                                c28986Dkc.L$0 = quoteControllerCoro2;
                                c28986Dkc.L$1 = brr2;
                                c28986Dkc.I$0 = i8;
                                c28986Dkc.I$1 = i7;
                                c28986Dkc.label = 1;
                                objA02 = A02(quoteControllerCoro2, brr2, c28986Dkc);
                                i3 = i7;
                                i2 = i8;
                                if (objA02 == c0ay) {
                                    return c0ay;
                                }
                            }
                        } else {
                            i = 0;
                            i6 = 0;
                            if (str2 != null) {
                            }
                        }
                    }
                }
            }
        } else {
            if (i5 != 1) {
                throw AnonymousClass001.A0N();
            }
            int i9 = c28986Dkc.I$1;
            int i10 = c28986Dkc.I$0;
            brr2 = (BRR) c28986Dkc.L$1;
            quoteControllerCoro2 = (QuoteControllerCoro) c28986Dkc.L$0;
            C0AX.A01(objA02);
            i3 = i9;
            i2 = i10;
        }
        C155817Qt c155817Qt = (C155817Qt) objA02;
        C104524v2 c104524v22 = quoteControllerCoro2.A01;
        String strA053 = quoteControllerCoro2.A05();
        boolean zA1N = AnonymousClass001.A1N(i2);
        boolean zA1N2 = AnonymousClass001.A1N(i3);
        C24750yX.A0G(brr2, 0);
        C18O.A1M(strA053, 1, c155817Qt);
        C62112rg c62112rgA0A = C18O.A0A(c104524v22.A03, C18M.A00(1094));
        C153017Dm c153017DmA0F3 = c104524v22.A0F(brr2);
        LinkedHashMap linkedHashMapA103 = C18N.A10();
        AbstractC93744aC.A1P(AbstractC156287Uo.A00(C0RG.A0Y), zA1N, linkedHashMapA103);
        AbstractC93744aC.A1P(AbstractC156287Uo.A00(C0RG.A0j), zA1N2, linkedHashMapA103);
        AbstractC93734aB.A1S(c155817Qt.A02, AbstractC156287Uo.A00(C0RG.A0u), linkedHashMapA103);
        AbstractC93734aB.A1S(c155817Qt.A01, AbstractC156287Uo.A00(C0RG.A15), linkedHashMapA103);
        AbstractC93734aB.A1S(c155817Qt.A00, AbstractC156287Uo.A00(C0RG.A1G), linkedHashMapA103);
        if (c62112rgA0A.isSampled()) {
            AbstractC93734aB.A1L(c62112rgA0A, C104524v2.A01(c104524v22));
            C104524v2.A06(TIA.A00(strA053), c153017DmA0F3, c62112rgA0A, c104524v22, linkedHashMapA103);
        }
        quoteControllerCoro2.A00.BiQ("prequote_end");
        return c155817Qt;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(QuoteControllerCoro quoteControllerCoro, BRR brr, InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        if (C28995Dkl.A00(26, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(quoteControllerCoro, interfaceC09350Kg, 26);
            }
        }
        Object objA00 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            quoteControllerCoro.A00.BiQ("fetch_trans_history_start");
            String str = brr.A0B;
            InAppPurchasesPrefetchCache.Companion companion = InAppPurchasesPrefetchCache.A04;
            InAppPurchasesPrefetchCacheCoro inAppPurchasesPrefetchCacheCoro = quoteControllerCoro.A07;
            QuoteControllerCoro$queryTransactionHistory$transactionHistory$1 quoteControllerCoro$queryTransactionHistory$transactionHistory$1 = new QuoteControllerCoro$queryTransactionHistory$transactionHistory$1(quoteControllerCoro, brr);
            c28995Dkl.A01 = quoteControllerCoro;
            c28995Dkl.A00 = 1;
            objA00 = companion.A00(inAppPurchasesPrefetchCacheCoro, quoteControllerCoro$queryTransactionHistory$transactionHistory$1, str, c28995Dkl);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            quoteControllerCoro = (QuoteControllerCoro) c28995Dkl.A01;
            C0AX.A01(objA00);
        }
        quoteControllerCoro.A00.BiQ("fetch_trans_history_end");
        return objA00;
    }
}
