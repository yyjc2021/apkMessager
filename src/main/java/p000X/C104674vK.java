package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.payments.dcp.xapp.cache.coro.InAppPurchasesPrefetchCacheCoro;
import com.facebook.payments.dcp.xapp.controller.coro.C0196xf2dc9b7d;
import com.facebook.payments.dcp.xapp.controller.coro.PurchaseHistoryControllerCoro;
import com.facebook.payments.dcp.xapp.controller.coro.QuoteControllerCoro;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.C$StoreFenceHelper;

/* renamed from: X.4vK */
/* loaded from: classes4.dex */
public final class C104674vK extends AbstractC22714AqG implements InterfaceC164927mz {
    public final C104494uz A00;
    public final C104664vI A01;
    public final C104754vS A02;
    public final Context A03;
    public final QuoteControllerCoro A04;
    public final C104774vU A05;
    public final C104784vV A06;
    public final C104694vM A07;
    public final C104654vH A08;
    public final C104684vL A09;
    public final C104704vN A0A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C104674vK(Context context, C104494uz c104494uz, InterfaceC164807mn interfaceC164807mn, C104524v2 c104524v2, C104554v5 c104554v5, C104664vI c104664vI, PurchaseHistoryControllerCoro purchaseHistoryControllerCoro, QuoteControllerCoro quoteControllerCoro, C104654vH c104654vH, C104634vF c104634vF, EAO eao) {
        super(c104634vF);
        C24750yX.A0G(c104554v5, 2);
        C24750yX.A0G(interfaceC164807mn, 5);
        this.A00 = c104494uz;
        this.A08 = c104654vH;
        this.A04 = quoteControllerCoro;
        this.A01 = c104664vI;
        this.A03 = context;
        C104684vL c104684vL = new C104684vL(c104524v2, c104634vF);
        this.A09 = c104684vL;
        C104694vM c104694vM = new C104694vM(c104494uz, c104524v2, purchaseHistoryControllerCoro, c104684vL, c104634vF, eao);
        this.A07 = c104694vM;
        this.A0A = new C104704vN(c104494uz, interfaceC164807mn, c104524v2, purchaseHistoryControllerCoro, quoteControllerCoro, c104694vM, c104684vL, c104634vF, eao);
        C104754vS c104754vS = new C104754vS(context, c104494uz, c104524v2, c104554v5, c104694vM, c104634vF);
        this.A02 = c104754vS;
        C104774vU c104774vU = new C104774vU(c104634vF);
        c104774vU.A00 = c104524v2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = c104774vU;
        C104784vV c104784vV = new C104784vV(c104634vF);
        c104784vV.A01 = c104494uz;
        c104784vV.A02 = c104754vS;
        c104784vV.A04 = c104694vM;
        c104784vV.A03 = c104774vU;
        c104784vV.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A06 = c104784vV;
    }

    public final void A06(MHC mhc, OUE oue, List list, List list2) {
        int iA00;
        C29110DnJ c29110DnJ;
        int iA002;
        List list3 = list2;
        Nv8 nv8 = new Nv8(this, mhc, oue, list, list3);
        C104654vH c104654vH = this.A08;
        ArrayList arrayListA0e = AbstractC12100Xa.A0e(list2 == null ? C17700kr.A00 : list3, list);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C104524v2 c104524v2 = c104654vH.A01;
        String strA05 = c104654vH.A05();
        InterfaceC12540aG interfaceC12540aG = c104524v2.A03;
        String strA00 = C18M.A00(1106);
        C1NF c1nf = (C1NF) interfaceC12540aG;
        C1OD c1od = C1OD.A02;
        C62112rg c62112rgA00 = C1NF.A00(c1nf, c1od, strA00);
        C152957Dg c152957DgA0A = c104524v2.A0A(arrayListA0e, 0L);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Context context = c104524v2.A02;
        try {
            iA00 = AbstractC93744aC.A00(context);
        } catch (Throwable unused) {
            iA00 = 8;
        }
        MJX mjx = MJX.A0E;
        AbstractC93754aD.A1F(mjx, linkedHashMapA10, iA00);
        if (c62112rgA00.isSampled()) {
            AbstractC93734aB.A1L(c62112rgA00, C104524v2.A01(c104524v2));
            C104524v2.A06(TIA.A00(strA05), c152957DgA0A, c62112rgA00, c104524v2, linkedHashMapA10);
        }
        if (!((AbstractC22714AqG) c104654vH).A00.A06) {
            try {
                if (c104654vH.A03() == null) {
                    c29110DnJ = new C29110DnJ(3, jCurrentTimeMillis, c104654vH, arrayListA0e);
                    if (C18N.A1X(C104494uz.A00(), 36314262024560866L)) {
                        c29110DnJ.invoke();
                        nv8.CQ2(new Nv0(2), MI9.A0D, C05A.A0E());
                        return;
                    }
                } else {
                    if (!arrayListA0e.isEmpty()) {
                        new C22428AlS(10, mhc, list, list3, c104654vH).invoke(new OP3(c104654vH, nv8, arrayListA0e, jCurrentTimeMillis));
                        return;
                    }
                    c29110DnJ = new C29110DnJ(5, jCurrentTimeMillis, c104654vH, arrayListA0e);
                    if (C18N.A1X(C104494uz.A00(), 36314262024560866L)) {
                        c29110DnJ.invoke();
                        nv8.CQ2(new Nv0(3), MI9.A0E, C05A.A0E());
                        return;
                    }
                }
                c29110DnJ.invoke();
                return;
            } catch (Throwable th) {
                C104654vH.A00(c104654vH, nv8, c104654vH.A05(), th, arrayListA0e, jCurrentTimeMillis);
                return;
            }
        }
        String strA052 = c104654vH.A05();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C56332fO c56332fO = new C56332fO(C1NF.A00(c1nf, c1od, C18M.A00(349)), 30);
        C152957Dg c152957DgA0A2 = c104524v2.A0A(arrayListA0e, jCurrentTimeMillis2);
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC93734aB.A1S(false, MJX.A0I.value, linkedHashMapA102);
        try {
            iA002 = AbstractC93744aC.A00(context);
        } catch (Throwable unused2) {
            iA002 = 8;
        }
        AbstractC93754aD.A1F(mjx, linkedHashMapA102, iA002);
        if (C0JZ.A00(c56332fO)) {
            c56332fO.A0C("session_id", C104524v2.A01(c104524v2));
            C104524v2.A05(TIA.A00(strA052), c152957DgA0A2, c56332fO, c104524v2, linkedHashMapA102);
            c56332fO.Beo();
        }
        if (list2 == null) {
            list3 = C17700kr.A00;
        }
        ArrayList arrayListA0e2 = AbstractC12100Xa.A0e(list3, list);
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC93764aE.A03(arrayListA0e2));
        Iterator it = arrayListA0e2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String str = (String) next;
            C24750yX.A0G(str, 1);
            C159107d5 c159107d5 = new C159107d5();
            c159107d5.A02 = str;
            c159107d5.A05 = "mock title";
            c159107d5.A03 = "$0.99";
            c159107d5.A00 = 990000L;
            c159107d5.A04 = "USD";
            c159107d5.A01 = new C23941BRs(99, "USD", 4);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            linkedHashMap.put(next, c159107d5);
        }
        Nv0 nv0 = new Nv0(0);
        C18P.A1I(nv0, linkedHashMap);
        nv8.CQ2(nv0, null, linkedHashMap);
    }

    @Override // p000X.InterfaceC164927mz
    public void BTY(C194959Hk c194959Hk, InterfaceC162697jC interfaceC162697jC) {
        this.A02.A06(this.A03, c194959Hk, interfaceC162697jC, false);
    }

    @Override // p000X.InterfaceC164927mz
    public void BTt(Context context, C194959Hk c194959Hk, C47797MoQ c47797MoQ) {
        NGU nguA03 = A03();
        C104494uz c104494uz = this.A00;
        FLK flk = FLK.A02;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (!C18N.A1X(C104494uz.A00(), 36314262020563132L)) {
            flk = FLK.A03;
            arrayListA0t.add(C9YU.A05);
        }
        if (!c104494uz.A02()) {
            flk = FLK.A03;
            arrayListA0t.add(C9YU.A03);
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C104494uz.A00();
        if (mobileConfigUnsafeContext.Ac4(36314262020432059L)) {
            flk = FLK.A03;
            arrayListA0t.add(C9YU.A04);
        } else {
            mobileConfigUnsafeContext.Ac4(36314262024429792L);
        }
        if (nguA03 != null && !nguA03.A01.A08()) {
            flk = FLK.A03;
            arrayListA0t.add(C9YU.A02);
        }
        if (flk.ordinal() == 1) {
            BTY(c194959Hk, new NvE(0, c47797MoQ, this, c194959Hk));
        } else {
            c47797MoQ.A00.resumeWith(new BTR(MG3.A04, ""));
        }
    }

    @Override // p000X.InterfaceC164927mz
    public boolean BVb() {
        return this.A02.A08();
    }

    @Override // p000X.InterfaceC164927mz
    public void BdP(Activity activity, BRR brr, InterfaceC30130E9q interfaceC30130E9q) {
        int iA00;
        C104704vN c104704vN = this.A0A;
        if (c104704vN.A03() != null) {
            brr.A04 = "7";
        }
        C104524v2 c104524v2 = c104704vN.A02;
        String strA05 = c104704vN.A05();
        C152987Dj c152987DjA0D = c104524v2.A0D(brr, null);
        C62112rg c62112rgA0A = C18O.A0A(c104524v2.A03, C18M.A00(1102));
        Map mapA0E = brr.A0C;
        Map mapA0E2 = mapA0E;
        if (mapA0E == null) {
            mapA0E = C05A.A0E();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(mapA0E);
        try {
            iA00 = AbstractC93744aC.A00(c104524v2.A02);
        } catch (Throwable unused) {
            iA00 = 8;
        }
        AbstractC93754aD.A1F(MJX.A0E, linkedHashMap, iA00);
        if (c62112rgA0A.isSampled()) {
            AbstractC93734aB.A1L(c62112rgA0A, C104524v2.A01(c104524v2));
            c62112rgA0A.A6Z("extra_data", C05A.A05(C104524v2.A02(TIA.A01(strA05, brr.A07), c152987DjA0D, c62112rgA0A, c104524v2, linkedHashMap), C18O.A0x(MJX.A0D.value, brr.A04)));
            AbstractC93764aE.A0t(c62112rgA0A);
        }
        InterfaceC164807mn interfaceC164807mn = c104704vN.A01;
        interfaceC164807mn.DC9();
        String str = brr.A07;
        String str2 = brr.A0B;
        interfaceC164807mn.Bfn(str, str2, c104704vN.A05());
        interfaceC164807mn.BiQ("payment_native_init");
        String str3 = brr.A04;
        String str4 = brr.A07;
        String strA052 = c104704vN.A05();
        if (mapA0E2 == null) {
            mapA0E2 = C05A.A0E();
        }
        C18P.A1I(str4, strA052);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(mapA0E2);
        linkedHashMap2.put(MJX.A09.value, str4);
        linkedHashMap2.put(MJX.A0U.value, strA052);
        if (str2 != null) {
            linkedHashMap2.put(MJX.A0R.value, str2);
        }
        AbstractC93744aC.A1P(MJX.A0K.value, false, linkedHashMap2);
        if (str3 != null) {
            linkedHashMap2.put(MJX.A0D.value, str3);
        }
        C104634vF c104634vF = ((AbstractC22714AqG) c104704vN).A00;
        C7RR c7rr = new C7RR();
        c7rr.A00 = brr;
        c7rr.A03 = linkedHashMap2;
        c7rr.A01 = interfaceC30130E9q;
        c7rr.A02 = AbstractC93734aB.A1C(activity);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c104634vF.A04 = c7rr;
        if (AbstractC156307Uq.A00(brr.A07)) {
            c104704vN.A05.A06(brr, linkedHashMap2);
            return;
        }
        QuoteControllerCoro quoteControllerCoro = c104704vN.A03;
        C22446Alm c22446Alm = new C22446Alm(c104704vN, 40);
        AbstractC42681u7.A02(null, new C0196xf2dc9b7d(CoroutineExceptionHandler.Key, quoteControllerCoro, interfaceC30130E9q), new C22684Apk(brr, quoteControllerCoro, linkedHashMap2, interfaceC30130E9q, c22446Alm, (InterfaceC09350Kg) null, 34), quoteControllerCoro.A05, 2);
    }

    @Override // p000X.InterfaceC164927mz
    public void Ci3(EnumC46557MFk enumC46557MFk, BRR brr, String str) {
        InAppPurchasesPrefetchCacheCoro inAppPurchasesPrefetchCacheCoro;
        C4D0 c4d0;
        Function2 c29049DmB;
        C104664vI c104664vI = this.A01;
        if (brr != null) {
            inAppPurchasesPrefetchCacheCoro = c104664vI.A00;
            c4d0 = c104664vI.A04;
            c29049DmB = new C29052DmE(brr, c104664vI, enumC46557MFk, str, null, 3);
        } else {
            PurchaseHistoryControllerCoro purchaseHistoryControllerCoro = c104664vI.A01;
            NGU nguA03 = c104664vI.A03();
            inAppPurchasesPrefetchCacheCoro = purchaseHistoryControllerCoro.A03;
            c4d0 = purchaseHistoryControllerCoro.A04;
            c29049DmB = new C29049DmB(enumC46557MFk, (InterfaceC09350Kg) null, purchaseHistoryControllerCoro, nguA03, 23);
        }
        inAppPurchasesPrefetchCacheCoro.A03(str, c29049DmB, c4d0);
    }

    @Override // p000X.InterfaceC164927mz
    public void CkM(MHC mhc, OUE oue, List list, List list2) {
        if (!C18N.A1X(C104494uz.A00(), 36314262024167645L)) {
            A06(mhc, oue, list, list2);
            return;
        }
        C194959Hk c194959Hk = new C194959Hk("ALL_PRODUCTS", null, false);
        C104754vS c104754vS = this.A02;
        c104754vS.A06(c104754vS.A04, c194959Hk, new NvG(this, mhc, oue, list, list2), false);
    }

    @Override // p000X.InterfaceC164927mz
    public void D2g(C194959Hk c194959Hk) {
        super.A00.A00 = c194959Hk;
    }

    @Override // p000X.InterfaceC164927mz
    public void DD3(Activity activity, C194959Hk c194959Hk, InterfaceC162697jC interfaceC162697jC) {
        C104784vV c104784vV = this.A06;
        C1BN.A0A();
        if (!C18N.A1X(C1CO.A08(), 36314262024626403L)) {
            OZP ozp = ((AbstractC22714AqG) c104784vV).A00.A08;
            if (!ozp.AW6().A02() && (!C18N.A1X(C104494uz.A00(), 36314262024233182L) || !ozp.AW6().A01())) {
                interfaceC162697jC.CU3(MI9.A0F);
                return;
            }
        }
        c104784vV.A02.A06(c104784vV.A00, c194959Hk, new NvE(1, activity, c104784vV, interfaceC162697jC), true);
    }

    @Override // p000X.InterfaceC164927mz
    public void onDestroy() {
        C104754vS c104754vS = this.A02;
        C104634vF c104634vF = ((AbstractC22714AqG) c104754vS).A00;
        c104634vF.A04 = null;
        C194959Hk c194959Hk = c104634vF.A00;
        if (c194959Hk != null && c194959Hk.A00) {
            c104754vS.A01 = null;
            c104754vS.A07.A00 = null;
        }
        NGU nguA03 = A03();
        if (nguA03 != null) {
            C48736NPk c48736NPk = nguA03.A01;
            String strA00 = AbstractC44809L6o.A00(191);
            C48736NPk.A07(c48736NPk, NH8.A01(12));
            try {
                try {
                    if (c48736NPk.A0L != null) {
                        MUj mUj = c48736NPk.A0L;
                        LHI lhi = mUj.A03;
                        Context context = mUj.A00;
                        lhi.A01(context);
                        mUj.A04.A01(context);
                    }
                    if (c48736NPk.A0K != null) {
                        NRC nrc = c48736NPk.A0K;
                        synchronized (nrc.A02) {
                            nrc.A00 = null;
                            nrc.A01 = true;
                        }
                    }
                    if (c48736NPk.A0K != null && c48736NPk.A0M != null) {
                        NQ8.A09(strA00, "Unbinding from service.");
                        c48736NPk.A01.unbindService(c48736NPk.A0K);
                        c48736NPk.A0K = null;
                    }
                    c48736NPk.A0M = null;
                    ExecutorService executorService = c48736NPk.A06;
                    if (executorService != null) {
                        executorService.shutdownNow();
                        c48736NPk.A06 = null;
                    }
                } catch (Exception e) {
                    NQ8.A0B(strA00, "There was an exception while ending connection!", e);
                }
            } finally {
                c48736NPk.A0J = 3;
            }
        }
    }
}
