package com.facebook.messaging.encryptedbackups.nux.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.reliability.CancelReason;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22361AkM;
import p000X.AbstractC29061Hl;
import p000X.AbstractC462821t;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass016;
import p000X.C066807l;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C1DM;
import p000X.C1DO;
import p000X.C21n;
import p000X.C22F;
import p000X.C24750yX;
import p000X.C26200CYh;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27634Cz1;
import p000X.C28061Ce;
import p000X.C29671DwQ;
import p000X.C29966E3h;
import p000X.C2y;
import p000X.C77473il;
import p000X.DGL;
import p000X.EnumC25999CMt;
import p000X.EnumC26000CMu;
import p000X.InterfaceC50462OTv;
import p000X.InterfaceC90164Io;
import p000X.THD;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class EbInvalidPinResetInterstitialFragment extends EncryptedBackupsBaseFragment implements InterfaceC50462OTv {
    public C27634Cz1 A00;
    public C26200CYh A01;
    public C77473il A02;
    public final C0K4 A03 = AnonymousClass016.A00(C0RG.A0C, C29671DwQ.A00(this, 30));

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        C27634Cz1 c27634Cz1;
        long jA0A;
        String str;
        super.A1S(bundle);
        this.A02 = AbstractC22358AkJ.A0d();
        this.A00 = (C27634Cz1) C272118f.A01(82194);
        FbUserSession fbUserSessionA02 = BaseFragment.A02(this, 82371);
        Context contextRequireContext = requireContext();
        C26200CYh c26200CYh = new C26200CYh();
        c26200CYh.A01 = fbUserSessionA02;
        c26200CYh.A08 = AbstractC22354AkF.A0F();
        c26200CYh.A06 = AbstractC29061Hl.A00(contextRequireContext, fbUserSessionA02, 66213);
        c26200CYh.A04 = C273318u.A01(contextRequireContext, 163843);
        c26200CYh.A03 = AbstractC29061Hl.A00(contextRequireContext, fbUserSessionA02, 82163);
        c26200CYh.A0B = C273318u.A01(contextRequireContext, 82230);
        c26200CYh.A0A = C273518x.A00(82194);
        c26200CYh.A09 = C273318u.A01(contextRequireContext, 67914);
        c26200CYh.A07 = AbstractC22354AkF.A0E();
        c26200CYh.A05 = AbstractC93734aB.A0d();
        c26200CYh.A02 = AbstractC22352AkD.A0D(C2y.A00);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c26200CYh;
        Context contextRequireContext2 = requireContext();
        if (((C066807l) C273418w.A0D(c26200CYh.A04)).A00(contextRequireContext2) && c26200CYh.A00 == null) {
            c26200CYh.A00 = (THD) AbstractC29061Hl.A04(contextRequireContext2, c26200CYh.A01, 163940);
        }
        C26200CYh c26200CYh2 = this.A01;
        if (c26200CYh2 == null) {
            C24750yX.A0O("viewData");
            throw C0RU.createAndThrow();
        }
        ((C27634Cz1) C273418w.A0D(c26200CYh2.A0A)).A00(c26200CYh2.A01() ? EnumC25999CMt.A0B : EnumC25999CMt.A0L, true);
        ((C27634Cz1) C273418w.A0D(c26200CYh2.A0A)).A01("PIN_CREATION_ERROR_SCREEN_IMPRESSION");
        C22F c22fA0U = AbstractC22356AkH.A0U(c26200CYh2.A09);
        FbSharedPreferences fbSharedPreferencesA03 = C22F.A03(c22fA0U);
        C28061Ce c28061Ce = C1DM.A61;
        long jAxM = 0;
        if (fbSharedPreferencesA03.AxM(AbstractC462821t.A00(c22fA0U, c28061Ce), 0L) != 0) {
            long jA00 = C273418w.A00(c26200CYh2.A05);
            C22F c22fA0U2 = AbstractC22356AkH.A0U(c26200CYh2.A09);
            jAxM = (jA00 - C22F.A03(c22fA0U2).AxM(AbstractC462821t.A00(c22fA0U2, c28061Ce), 0L)) / 3600000;
        }
        ((C27634Cz1) C273418w.A0D(c26200CYh2.A0A)).A02("PIN_CREATION_ERROR_HOURS_SINCE_LAST_NUX", jAxM);
        boolean z = ((C21n) AbstractC22358AkJ.A0x(AbstractC22361AkM.A0v(c26200CYh2.A03))) == C21n.A04;
        C27634Cz1 c27634Cz12 = (C27634Cz1) C273418w.A0D(c26200CYh2.A0A);
        String strValueOf = String.valueOf(z);
        Long l = c27634Cz12.A00;
        if (l != null) {
            AbstractC93744aC.A0O(c27634Cz12.A01).flowAnnotate(l.longValue(), "PIN_CREATION_ERROR_IS_EB_ON", strValueOf);
        }
        C27634Cz1 c27634Cz13 = (C27634Cz1) C273418w.A0D(c26200CYh2.A0A);
        C22F c22fA0U3 = AbstractC22356AkH.A0U(c26200CYh2.A09);
        c27634Cz13.A02("PIN_CREATION_ERROR_COMPLETION_COUNT", C18O.A06(C22F.A03(c22fA0U3), AbstractC462821t.A00(c22fA0U3, C1DM.A60)));
        C27634Cz1 c27634Cz14 = (C27634Cz1) C273418w.A0D(c26200CYh2.A0A);
        InterfaceC90164Io interfaceC90164IoA0b = AbstractC22361AkM.A0b(c26200CYh2.A07);
        C1DO c1do = C1DO.A07;
        if (z) {
            C24750yX.A0D(c1do);
            c27634Cz14.A02("PIN_CREATION_ERROR_EB_ON_IMPRESSION_LIMIT", C18N.A0A(c1do, interfaceC90164IoA0b, 36597201588588232L));
            ((C27634Cz1) C273418w.A0D(c26200CYh2.A0A)).A02("PIN_CREATION_ERROR_EB_ON_SOFT_COOLDOWN_MIN", C18N.A0A(c1do, AbstractC22361AkM.A0b(c26200CYh2.A07), 36597201588457159L));
            c27634Cz1 = (C27634Cz1) C273418w.A0D(c26200CYh2.A0A);
            jA0A = C18N.A0A(c1do, AbstractC22361AkM.A0b(c26200CYh2.A07), 36597201588326086L);
            str = "PIN_CREATION_ERROR_EB_ON_SOFT_TO_HARD_COOLDOWN_MIN";
        } else {
            C24750yX.A0D(c1do);
            c27634Cz14.A02("PIN_CREATION_ERROR_EB_OFF_IMPRESSION_LIMIT", C18N.A0A(c1do, interfaceC90164IoA0b, 36597201589964492L));
            c27634Cz1 = (C27634Cz1) C273418w.A0D(c26200CYh2.A0A);
            jA0A = C18N.A0A(c1do, AbstractC22361AkM.A0b(c26200CYh2.A07), 36597201589112522L);
            str = "PIN_CREATION_ERROR_EB_OFF_SOFT_COOLDOWN_MIN";
        }
        c27634Cz1.A02(str, jA0A);
        C27634Cz1 c27634Cz15 = (C27634Cz1) C273418w.A0D(c26200CYh2.A0A);
        Long l2 = c27634Cz15.A00;
        if (l2 != null) {
            AbstractC93744aC.A0O(c27634Cz15.A01).flowAnnotateWithCrucialData(l2.longValue(), "LAST_SCREEN", "EncryptedBackupsSettingFragmentViewData");
        }
    }

    @Override // p000X.InterfaceC50462OTv
    public boolean Bqr() {
        String str;
        C26200CYh c26200CYh = this.A01;
        if (c26200CYh == null) {
            str = "viewData";
        } else {
            if (c26200CYh.A01()) {
                AbstractC22352AkD.A1M(EnumC26000CMu.A0L, this);
                return false;
            }
            C27634Cz1 c27634Cz1 = this.A00;
            if (c27634Cz1 != null) {
                Long l = c27634Cz1.A00;
                if (l != null) {
                    long jLongValue = l.longValue();
                    AbstractC93744aC.A0O(c27634Cz1.A01).flowMarkPoint(jLongValue, "PIN_CREATION_ERROR_SCREEN_CANCEL_CLICK");
                    AbstractC93744aC.A0O(c27634Cz1.A01).flowEndCancel(jLongValue, CancelReason.USER_CANCELLED);
                }
                AbstractC22352AkD.A1M(EnumC26000CMu.A0X, this);
                return true;
            }
            str = "settingPinSetupFlowLogger";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        String str;
        int iA02 = C0DX.A02(604439417);
        C26200CYh c26200CYh = this.A01;
        if (c26200CYh != null) {
            if (c26200CYh.A01()) {
                C77473il c77473il = this.A02;
                if (c77473il == null) {
                    str = "coolDownFlagHelper";
                } else {
                    c77473il.A00();
                }
            }
            super.onDestroy();
            C0DX.A08(445849963, iA02);
            return;
        }
        str = "viewData";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C26200CYh c26200CYh = this.A01;
        if (c26200CYh == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        DGL.A00(this, c26200CYh.A02, C29966E3h.A00(this, 29), 63);
    }
}
