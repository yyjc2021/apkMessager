package com.facebook.messaging.encryptedbackups.nux.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.nux.viewdata.EncryptedBackupsNuxViewData;
import com.facebook.messaging.encryptedbackups.nux.viewdata.NuxLoadingViewData;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.reliability.UserFlowLogger;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC07450Ay;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22361AkM;
import p000X.AbstractC26381CcX;
import p000X.AbstractC26382CcY;
import p000X.AbstractC29061Hl;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC43061un;
import p000X.AbstractC43111us;
import p000X.AbstractC462821t;
import p000X.AbstractC62132rj;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C100544mo;
import p000X.C18960nH;
import p000X.C18A;
import p000X.C18N;
import p000X.C18O;
import p000X.C1DM;
import p000X.C1DO;
import p000X.C22448Alo;
import p000X.C22452Als;
import p000X.C22691Apr;
import p000X.C22F;
import p000X.C22H;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27845D9m;
import p000X.C28061Ce;
import p000X.C29039Dm1;
import p000X.C29966E3h;
import p000X.C29970E3l;
import p000X.C43121ut;
import p000X.C48c;
import p000X.C77473il;
import p000X.D9G;
import p000X.EnumC25999CMt;
import p000X.InterfaceC17500kW;
import p000X.InterfaceC50462OTv;
import p000X.InterfaceC90164Io;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class NuxLoadingFragment extends EncryptedBackupsBaseFragment implements InterfaceC50462OTv {
    public NuxLoadingViewData A00;

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1L(Bundle bundle) {
        C02M.A00(1148587928);
        if (A1n()) {
            EncryptedBackupsNuxViewData encryptedBackupsNuxViewDataA1q = A1q();
            if (AbstractC22357AkI.A0V(encryptedBackupsNuxViewDataA1q.A08).A09()) {
                AbstractC22358AkJ.A0M(encryptedBackupsNuxViewDataA1q.A07).A0J(C0RG.A0N);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0108, code lost:
    
        if (((com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment) r22).A04 != null) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x010a, code lost:
    
        r14 = "squeak";
     */
    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        Integer num;
        super.A1S(bundle);
        Context contextA02 = AbstractC22354AkF.A02(this, 82379);
        FbUserSession fbUserSessionA1b = A1b();
        NuxLoadingViewData nuxLoadingViewData = new NuxLoadingViewData();
        nuxLoadingViewData.A00 = fbUserSessionA1b;
        nuxLoadingViewData.A0H = C273518x.A00(82227);
        nuxLoadingViewData.A0C = C273318u.A01(contextA02, 82228);
        nuxLoadingViewData.A05 = AbstractC29061Hl.A00(contextA02, fbUserSessionA1b, 67396);
        nuxLoadingViewData.A01 = AbstractC29061Hl.A00(contextA02, fbUserSessionA1b, 67395);
        nuxLoadingViewData.A09 = AbstractC29061Hl.A00(contextA02, fbUserSessionA1b, 82199);
        nuxLoadingViewData.A07 = AbstractC29061Hl.A00(contextA02, fbUserSessionA1b, 82198);
        nuxLoadingViewData.A04 = C273518x.A00(82183);
        nuxLoadingViewData.A0F = C273318u.A01(contextA02, 82184);
        nuxLoadingViewData.A0B = C273318u.A01(contextA02, 67914);
        nuxLoadingViewData.A02 = C273518x.A00(67915);
        nuxLoadingViewData.A0G = C273318u.A01(contextA02, 67401);
        nuxLoadingViewData.A0A = C273318u.A01(contextA02, 82218);
        nuxLoadingViewData.A0E = AbstractC29061Hl.A00(contextA02, fbUserSessionA1b, 82229);
        nuxLoadingViewData.A06 = C273518x.A00(67917);
        nuxLoadingViewData.A0D = AbstractC29061Hl.A02(fbUserSessionA1b, 82261);
        nuxLoadingViewData.A08 = AbstractC22354AkF.A0E();
        nuxLoadingViewData.A03 = AbstractC29061Hl.A00(contextA02, fbUserSessionA1b, 82163);
        nuxLoadingViewData.A0I = AbstractC29061Hl.A00(contextA02, fbUserSessionA1b, 82162);
        boolean z = false;
        Integer num2 = C0RG.A00;
        C43121ut c43121utA00 = AbstractC43111us.A00(num2, 0);
        nuxLoadingViewData.A0L = c43121utA00;
        nuxLoadingViewData.A0M = new C18A((InterfaceC17500kW) AbstractC07450Ay.A03(c43121utA00), 3);
        nuxLoadingViewData.A0K = new AtomicBoolean(false);
        nuxLoadingViewData.A0J = new AtomicBoolean(false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = nuxLoadingViewData;
        String string = A1a().getString("nux_start_reason");
        if (string == null) {
            string = "";
        }
        Integer[] numArrA00 = C0RG.A00(11);
        int length = numArrA00.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                num = null;
                break;
            }
            num = numArrA00[i];
            if (C24750yX.areEqual(AbstractC26381CcX.A00(num), string)) {
                if (num == null) {
                    break;
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            i++;
        }
        NuxLoadingViewData nuxLoadingViewData2 = this.A00;
        String str = "viewData";
        if (nuxLoadingViewData2 != null) {
            boolean zA1n = A1n();
            boolean zA1S = AnonymousClass001.A1S(bundle);
            EnumC25999CMt enumC25999CMt = zA1n ? EnumC25999CMt.A0L : EnumC25999CMt.A0Y;
            C27845D9m c27845D9mA01 = NuxLoadingViewData.A01(nuxLoadingViewData2);
            long jA01 = ((C100544mo) C273418w.A0D(nuxLoadingViewData2.A0F)).A01();
            if (num == null) {
                num = C0RG.A02;
            }
            C24750yX.A0G(num, 2);
            if (c27845D9mA01.A05 != null) {
                C18960nH.A0E("InterstitialFlowLogger", AbstractC10760Rg.A0Z("fetch flow started already: ", "startFlow"));
                C273418w.A0G(c27845D9mA01.A04);
            } else {
                long jGenerateNewFlowId = AbstractC93744aC.A0O(c27845D9mA01.A03).generateNewFlowId(231353090);
                c27845D9mA01.A05 = Long.valueOf(jGenerateNewFlowId);
                AbstractC22355AkG.A1T(AbstractC93744aC.A0O(c27845D9mA01.A03), enumC25999CMt.toString(), jGenerateNewFlowId, AbstractC22357AkI.A0V(c27845D9mA01.A02).A0F());
                c27845D9mA01.A00++;
                if (num == C0RG.A02) {
                    C273418w.A0G(c27845D9mA01.A04);
                }
                AbstractC93744aC.A0O(c27845D9mA01.A03).flowAnnotate(jGenerateNewFlowId, "NUX_START_COUNT", c27845D9mA01.A00);
                AbstractC93744aC.A0O(c27845D9mA01.A03).flowAnnotate(jGenerateNewFlowId, "NUX_START_REASON", AbstractC26381CcX.A00(num));
                UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(c27845D9mA01.A03);
                InterfaceC90164Io interfaceC90164IoA0b = AbstractC22361AkM.A0b(c27845D9mA01.A02);
                C1DO c1doA03 = AbstractC62132rj.A03();
                userFlowLoggerA0O.flowAnnotate(jGenerateNewFlowId, "CLEAR_HARDBLOCK_SETUP_ENABLED", C18N.A1V(c1doA03, interfaceC90164IoA0b, 36315726607755255L) ? 1 : 0);
                UserFlowLogger userFlowLoggerA0O2 = AbstractC93744aC.A0O(c27845D9mA01.A03);
                InterfaceC90164Io interfaceC90164IoA0b2 = AbstractC22361AkM.A0b(c27845D9mA01.A02);
                C24750yX.A0D(c1doA03);
                userFlowLoggerA0O2.flowAnnotate(jGenerateNewFlowId, "CLEAR_RESTORE_ENABLED", C18N.A1V(c1doA03, interfaceC90164IoA0b2, 36315726607820792L) ? 1 : 0);
                AbstractC93744aC.A0O(c27845D9mA01.A03).flowAnnotate(jGenerateNewFlowId, "CLEARED_NUX_FLAG_TS", jA01);
            }
            C27845D9m.A02(NuxLoadingViewData.A01(nuxLoadingViewData2), "INTERSTITIAL_SCREEN_IMPRESSION", 17);
            D9G d9g = (D9G) C273418w.A0D(nuxLoadingViewData2.A07);
            if (d9g.A00 == null) {
                long jGenerateNewFlowId2 = AbstractC93744aC.A0O(d9g.A01).generateNewFlowId(231348569);
                Long lValueOf = Long.valueOf(jGenerateNewFlowId2);
                d9g.A00 = lValueOf;
                if (lValueOf != null) {
                    UserFlowLogger userFlowLoggerA0O3 = AbstractC93744aC.A0O(d9g.A01);
                    String string2 = enumC25999CMt.toString();
                    AbstractC22355AkG.A1T(userFlowLoggerA0O3, string2, jGenerateNewFlowId2, false);
                    AbstractC93744aC.A0O(d9g.A01).flowAnnotate(jGenerateNewFlowId2, "ENTRY_POINT", string2);
                }
            }
            C27845D9m c27845D9mA012 = NuxLoadingViewData.A01(nuxLoadingViewData2);
            C27845D9m.A03(c27845D9mA012, new C29970E3l(32, NuxLoadingViewData.A00(nuxLoadingViewData2), c27845D9mA012));
            C27845D9m c27845D9mA013 = NuxLoadingViewData.A01(nuxLoadingViewData2);
            C22F c22fA0U = AbstractC22356AkH.A0U(nuxLoadingViewData2.A0B);
            C27845D9m.A02(c27845D9mA013, String.valueOf(C18O.A06(C22F.A03(c22fA0U), AbstractC462821t.A00(c22fA0U, C1DM.A7N))), 16);
            C27845D9m c27845D9mA014 = NuxLoadingViewData.A01(nuxLoadingViewData2);
            C27845D9m.A03(c27845D9mA014, new C22691Apr(AbstractC22356AkH.A0U(nuxLoadingViewData2.A0B).A08(), 7, c27845D9mA014));
            C22H c22h = (C22H) C273418w.A0D(nuxLoadingViewData2.A0G);
            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c22h.A00);
            C28061Ce c28061Ce = C1DM.A6b;
            if (fbSharedPreferencesA0B.Ac7(AbstractC93754aD.A0a(c22h.A02, c28061Ce), false)) {
                C27845D9m c27845D9mA015 = NuxLoadingViewData.A01(nuxLoadingViewData2);
                C27845D9m.A03(c27845D9mA015, C29966E3h.A00(c27845D9mA015, 17));
                C22H c22h2 = (C22H) C273418w.A0D(nuxLoadingViewData2.A0G);
                C48c c48cA0A = C273418w.A0A(c22h2.A00);
                c48cA0A.Co4(AbstractC93754aD.A0a(c22h2.A02, c28061Ce));
                c48cA0A.commitImmediately();
            }
            C77473il c77473il = (C77473il) C273418w.A0D(nuxLoadingViewData2.A04);
            Long l = c77473il.A00;
            if (l != null) {
                if (C273418w.A00(c77473il.A02) - l.longValue() < 20000) {
                    z = true;
                }
            }
            if (z) {
                C18960nH.A0E("NuxLoadingViewData", "The fragment is in cool down time and we skip the nux flow");
                C27845D9m.A02(NuxLoadingViewData.A01(nuxLoadingViewData2), "STATUS_COOL_DOWN", 17);
                NuxLoadingViewData.A0A(nuxLoadingViewData2);
            } else {
                C77473il c77473il2 = (C77473il) C273418w.A0D(nuxLoadingViewData2.A04);
                c77473il2.A00 = Long.valueOf(C273418w.A00(c77473il2.A02));
            }
            if (zA1S) {
                C27845D9m c27845D9mA016 = NuxLoadingViewData.A01(nuxLoadingViewData2);
                C27845D9m.A03(c27845D9mA016, C29966E3h.A00(c27845D9mA016, 16));
            }
            NuxLoadingViewData nuxLoadingViewData3 = this.A00;
            if (nuxLoadingViewData3 != null) {
                AbstractC42681u7.A02(null, null, new C29039Dm1(this, nuxLoadingViewData3, null, 7, true), AbstractC43061un.A00(this, AbstractC43031uk.A02(num2)), 3);
                return;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC50462OTv
    public boolean Bqr() {
        NuxLoadingViewData nuxLoadingViewData = this.A00;
        if (nuxLoadingViewData == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        C18960nH.A0E("NuxLoadingViewData", "User exit with back btn");
        C27845D9m.A02(NuxLoadingViewData.A01(nuxLoadingViewData), "BACK_BUTTON_PRESSED", 17);
        A1R().moveTaskToBack(true);
        return true;
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C22448Alo.A02(this, AbstractC22356AkH.A13(this), 13);
        A1q().A03(this, C22452Als.A00(this, 12));
        AbstractC26382CcY.A00(this, true);
    }
}
