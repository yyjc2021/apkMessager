package com.facebook.messaging.encryptedbackups.nux.fragment;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.prefs.shared.FbSharedPreferences;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC462821t;
import p000X.AnonymousClass016;
import p000X.C02M;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C1DM;
import p000X.C1GO;
import p000X.C22452Als;
import p000X.C22A;
import p000X.C22F;
import p000X.C24750yX;
import p000X.C26149CUe;
import p000X.C26380CcW;
import p000X.C26401Ccs;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27546Cx8;
import p000X.C27548CxF;
import p000X.C28061Ce;
import p000X.C48c;
import p000X.C77473il;
import p000X.CLT;
import p000X.DMU;
import p000X.EnumC25916CJo;
import p000X.EnumC26000CMu;
import p000X.InterfaceC50462OTv;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public class EncryptedBackupsSetupFragment extends EncryptedBackupsBaseFragment implements InterfaceC50462OTv {
    public C26380CcW A00;
    public C22F A01;
    public C27546Cx8 A02;
    public CLT A03;
    public C77473il A04;
    public C26149CUe A05;
    public C27548CxF A06;
    public final C0K4 A07 = AnonymousClass016.A01(C22452Als.A00(this, 8));

    public static Bundle A08(BaseFragment baseFragment, DMU dmu, String str) {
        dmu.A09(str);
        Bundle bundle = new Bundle();
        bundle.putAll(baseFragment.A1a());
        bundle.putBoolean("is_nux_flow", baseFragment.A1n());
        return bundle;
    }

    public static final void A09(EncryptedBackupsSetupFragment encryptedBackupsSetupFragment) {
        encryptedBackupsSetupFragment.A1d().A09("SETUP_CANCEL_CONFIRMATION_DIALOG_IMPRESSION");
        encryptedBackupsSetupFragment.A1l(AbstractC22354AkF.A0x(encryptedBackupsSetupFragment, 2132017718), AbstractC22354AkF.A0x(encryptedBackupsSetupFragment, 2132017716), AbstractC22354AkF.A0x(encryptedBackupsSetupFragment, 2132017715), AbstractC22354AkF.A0x(encryptedBackupsSetupFragment, 2132017717), C22452Als.A00(encryptedBackupsSetupFragment, 9), C22452Als.A00(encryptedBackupsSetupFragment, 10));
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1L(Bundle bundle) {
        DMU dmuA0T;
        String strValueOf;
        String str;
        C22A c22aA0M;
        Integer num;
        C02M.A00(1148587928);
        CLT clt = this.A03;
        String str2 = "touchPoint";
        if (clt == null) {
            C24750yX.A0O(str2);
        } else if (clt == CLT.A03) {
            C26149CUe c26149CUe = this.A05;
            if (c26149CUe != null) {
                C22F c22fA0U = AbstractC22356AkH.A0U(c26149CUe.A03);
                String str3 = ((C1GO) C273418w.A0D(c22fA0U.A00)).A01;
                FbSharedPreferences fbSharedPreferencesA03 = C22F.A03(c22fA0U);
                C28061Ce c28061Ce = C1DM.A5I;
                String strBGH = fbSharedPreferencesA03.BGH(AbstractC462821t.A00(c22fA0U, c28061Ce));
                if (str3 == null || strBGH == null || !strBGH.equals(str3)) {
                    FbSharedPreferences fbSharedPreferencesA032 = C22F.A03(c22fA0U);
                    C28061Ce c28061Ce2 = C1DM.A5J;
                    int iA05 = C18N.A05(fbSharedPreferencesA032, AbstractC462821t.A00(c22fA0U, c28061Ce2));
                    C48c c48cA02 = C22F.A02(c22fA0U);
                    c48cA02.Ck8(AbstractC462821t.A00(c22fA0U, c28061Ce2), iA05 + 1);
                    c48cA02.commitImmediately();
                    C48c c48cA022 = C22F.A02(c22fA0U);
                    c48cA022.CkF(AbstractC462821t.A00(c22fA0U, c28061Ce), str3);
                    c48cA022.commitImmediately();
                }
                AbstractC22358AkJ.A0M(c26149CUe.A01).A0J(C0RG.A1O);
                dmuA0T = AbstractC22357AkI.A0T(c26149CUe.A04);
                C22F c22fA0U2 = AbstractC22356AkH.A0U(c26149CUe.A03);
                strValueOf = String.valueOf(C18N.A05(C22F.A03(c22fA0U2), AbstractC462821t.A00(c22fA0U2, C1DM.A5J)));
                str = "IMPRESSION_COUNT";
                dmuA0T.A0C(str, strValueOf);
                return;
            }
            C24750yX.A0O("hsmHardNuxViewData");
        } else if (clt == CLT.A02) {
            C26149CUe c26149CUe2 = this.A05;
            if (c26149CUe2 != null) {
                c22aA0M = AbstractC22358AkJ.A0M(c26149CUe2.A01);
                num = C0RG.A15;
                c22aA0M.A0J(num);
                return;
            }
            C24750yX.A0O("hsmHardNuxViewData");
        } else {
            if (clt == CLT.A05) {
                C26149CUe c26149CUe3 = this.A05;
                if (c26149CUe3 != null) {
                    c22aA0M = AbstractC22358AkJ.A0M(c26149CUe3.A01);
                    num = C0RG.A1G;
                    c22aA0M.A0J(num);
                    return;
                }
            } else if (clt == CLT.A0C) {
                C27548CxF c27548CxF = this.A06;
                if (c27548CxF != null) {
                    c27548CxF.A00();
                    return;
                } else {
                    str2 = "leakageHardNuxViewData";
                    C24750yX.A0O(str2);
                }
            } else {
                EnumC25916CJo enumC25916CJo = clt.type;
                if (enumC25916CJo != EnumC25916CJo.A02 && enumC25916CJo != EnumC25916CJo.A04) {
                    return;
                }
                C26149CUe c26149CUe4 = this.A05;
                if (c26149CUe4 != null) {
                    AbstractC22356AkH.A0U(c26149CUe4.A03).A0I();
                    if (AbstractC22357AkI.A0V(c26149CUe4.A02).A09()) {
                        AbstractC22358AkJ.A0M(c26149CUe4.A01).A0J(C0RG.A0j);
                    }
                    dmuA0T = AbstractC22357AkI.A0T(c26149CUe4.A04);
                    strValueOf = String.valueOf(AbstractC22356AkH.A0U(c26149CUe4.A03).A0C());
                    str = "HARD_NUX_FIRST_SEEN_TIMESTAMP";
                    dmuA0T.A0C(str, strValueOf);
                    return;
                }
            }
            C24750yX.A0O("hsmHardNuxViewData");
        }
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        CLT cltA00;
        String str;
        super.A1S(bundle);
        this.A00 = (C26380CcW) AbstractC272018e.A05(82132);
        this.A02 = (C27546Cx8) C272118f.A01(82227);
        this.A04 = AbstractC22358AkJ.A0d();
        C26401Ccs c26401Ccs = (C26401Ccs) AbstractC272018e.A05(82133);
        C24750yX.A0G(c26401Ccs, 0);
        ((EncryptedBackupsBaseFragment) this).A04 = c26401Ccs;
        this.A01 = (C22F) AbstractC272018e.A05(67914);
        this.A06 = new C27548CxF(BaseFragment.A02(this, 82370), requireContext());
        FbUserSession fbUserSessionA02 = BaseFragment.A02(this, 82378);
        Context contextRequireContext = requireContext();
        C26149CUe c26149CUe = new C26149CUe();
        c26149CUe.A00 = fbUserSessionA02;
        c26149CUe.A01 = AbstractC29061Hl.A00(contextRequireContext, fbUserSessionA02, 66213);
        c26149CUe.A03 = C273318u.A01(contextRequireContext, 67914);
        c26149CUe.A04 = AbstractC22354AkF.A0K();
        c26149CUe.A02 = AbstractC22354AkF.A0E();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = c26149CUe;
        boolean z = this instanceof AutoEbSecondNoticeSetupBackupFragment;
        if (z) {
            cltA00 = CLT.A05;
        } else if (this instanceof AutoEbNoticeSetupBackupFragment) {
            cltA00 = CLT.A02;
        } else if (this instanceof AutoEbHardNuxSetupBackupFragment) {
            cltA00 = CLT.A03;
        } else {
            C27546Cx8 c27546Cx8 = this.A02;
            if (c27546Cx8 == null) {
                str = "touchPointProvider";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            cltA00 = c27546Cx8.A00(A1b());
        }
        this.A03 = cltA00;
        DMU dmuA1d = A1d();
        FbUserSession fbUserSessionA1b = A1b();
        C22F c22f = this.A01;
        if (c22f == null) {
            str = "nuxFlagManager";
        } else {
            Integer numValueOf = Integer.valueOf(c22f.A08());
            CLT clt = this.A03;
            if (clt != null) {
                dmuA1d.A04(fbUserSessionA1b, clt, numValueOf);
                A1d().A0A("EncryptedBackupsSetupFragment");
                A1d().A09((z || (this instanceof AutoEbNoticeSetupBackupFragment)) ? "AUTO_EB_NOTICE_SCREEN_IMPRESSION" : this instanceof AutoEbHardNuxSetupBackupFragment ? "AUTO_EB_HB_NUX_SCREEN_IMPRESSION" : "SETUP_INTRO_SCREEN_IMPRESSION");
                return;
            }
            str = "touchPoint";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public void A1v() {
        Bundle bundleA0G;
        if ((this instanceof AutoEbSecondNoticeSetupBackupFragment) || (this instanceof AutoEbNoticeSetupBackupFragment)) {
            bundleA0G = A08(this, A1d(), "AUTO_EB_NOTICE_CREATE_PIN_CLICK");
        } else {
            boolean z = this instanceof AutoEbHardNuxSetupBackupFragment;
            DMU dmuA1d = A1d();
            if (z) {
                bundleA0G = A08(this, dmuA1d, "AUTO_EB_HB_NUX_CREATE_PIN_CLICK");
                bundleA0G.putBoolean("SHOULD_SHOW_MORE_OPTIONS", true);
            } else {
                dmuA1d.A09("SETUP_INTRO_SCREEN_CREATE_PIN_TAP");
                bundleA0G = C18N.A0G();
                bundleA0G.putBoolean("is_nux_flow", A1n());
            }
        }
        A1u(EnumC26000CMu.A0s.key, bundleA0G);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0029  */
    @Override // p000X.InterfaceC50462OTv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bqr() {
        boolean z;
        boolean zA0O = A1e().A0O(A1b());
        CLT clt = this.A03;
        if (clt == null) {
            C24750yX.A0O("touchPoint");
            throw C0RU.createAndThrow();
        }
        EnumC25916CJo enumC25916CJo = clt.type;
        if (enumC25916CJo == EnumC25916CJo.A02 || enumC25916CJo == EnumC25916CJo.A03) {
            z = true;
        } else {
            z = false;
            if (enumC25916CJo == EnumC25916CJo.A04) {
            }
        }
        if (zA0O) {
            if (!z) {
                A1d().A07("SETUP_INTRO_SCREEN_BACK_BUTTON_CLICK");
                AbstractC22352AkD.A1M(EnumC26000CMu.A06, this);
                return true;
            }
        } else if (!z) {
            A09(this);
            return true;
        }
        A1d().A09("SETUP_INTRO_SCREEN_BACK_BUTTON_CLICK");
        A1d().A03();
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        String str;
        int iA02 = C0DX.A02(-830529489);
        CLT clt = this.A03;
        if (clt != null) {
            EnumC25916CJo enumC25916CJo = clt.type;
            if (enumC25916CJo == EnumC25916CJo.A02 || enumC25916CJo == EnumC25916CJo.A03 || enumC25916CJo == EnumC25916CJo.A04) {
                C77473il c77473il = this.A04;
                if (c77473il == null) {
                    str = "coolDownFlagHelper";
                } else {
                    c77473il.A00();
                }
            }
            super.onDestroy();
            C0DX.A08(791123023, iA02);
            return;
        }
        str = "touchPoint";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
