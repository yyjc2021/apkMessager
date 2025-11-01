package com.facebook.messaging.encryptedbackups.restoreflow.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.gdrive.flow.GoogleAuthController;
import com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import java.util.Set;
import p000X.AbstractC165617oR;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22362AkN;
import p000X.AbstractC272018e;
import p000X.AbstractC62132rj;
import p000X.C02M;
import p000X.C06I;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C21n;
import p000X.C22438Alc;
import p000X.C22458Aly;
import p000X.C22465Am5;
import p000X.C24750yX;
import p000X.C26831CkG;
import p000X.C26852Ckc;
import p000X.C272118f;
import p000X.C27640CzA;
import p000X.C468624h;
import p000X.C469124m;
import p000X.C4D0;
import p000X.C77473il;
import p000X.C93784aG;
import p000X.CLS;
import p000X.DGL;
import p000X.DMR;
import p000X.E3Y;
import p000X.EnumC22467Am7;
import p000X.EnumC25963CLj;
import p000X.EnumC78943li;
import p000X.InterfaceC50462OTv;

/* loaded from: classes6.dex */
public final class HighFrictionRestoreIntroFragment extends EncryptedBackupsBaseFragment implements InterfaceC50462OTv {
    public C27640CzA A00;
    public GoogleAuthController A01;
    public GoogleDriveViewData A02;
    public EnumC22467Am7 A03;
    public C93784aG A04;
    public C06I A05;
    public C4D0 A06;
    public C4D0 A07;
    public C26852Ckc A08;
    public C77473il A09;
    public C22465Am5 A0A;
    public C469124m A0B;
    public C468624h A0C;

    public static final Integer A08(HighFrictionRestoreIntroFragment highFrictionRestoreIntroFragment) {
        String str;
        C26852Ckc c26852Ckc = highFrictionRestoreIntroFragment.A08;
        if (c26852Ckc == null) {
            str = "componentVariantProvider";
        } else {
            EnumC22467Am7 enumC22467Am7 = highFrictionRestoreIntroFragment.A03;
            if (enumC22467Am7 != null) {
                if (AbstractC22357AkI.A0V(c26852Ckc.A00).A05() == EnumC78943li.A02) {
                    return C0RG.A0Y;
                }
                int iOrdinal = enumC22467Am7.ordinal();
                if (iOrdinal == 4 || iOrdinal == 5) {
                    return C0RG.A0j;
                }
                if (iOrdinal == 6 || iOrdinal == 7) {
                    return C0RG.A0u;
                }
                C18960nH.A0E("HfRestoreComponentVariantProvider", "[Invalid restore content] user see nux flow when it's not eligible for any restore touch point");
                return C0RG.A0Y;
            }
            str = "restoreTouchPoint";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A09(HighFrictionRestoreIntroFragment highFrictionRestoreIntroFragment, boolean z) {
        C4D0 c4d0 = highFrictionRestoreIntroFragment.A06;
        if (c4d0 == null) {
            C24750yX.A0O("viewBoundBackgroundScope");
            throw C0RU.createAndThrow();
        }
        C22438Alc.A00(highFrictionRestoreIntroFragment, null, c4d0, 16, z);
    }

    public static final boolean A0A(HighFrictionRestoreIntroFragment highFrictionRestoreIntroFragment) {
        C469124m c469124m = highFrictionRestoreIntroFragment.A0B;
        if (c469124m == null) {
            C24750yX.A0O("vdRepo");
            throw C0RU.createAndThrow();
        }
        Set setA01 = c469124m.A01();
        if (setA01 == null || !setA01.contains(CLS.A06) || highFrictionRestoreIntroFragment.A1e().A0D()) {
            return false;
        }
        return !C18N.A1V(AbstractC62132rj.A03(), highFrictionRestoreIntroFragment.A1e().A06(), 36315726626695303L);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1L(Bundle bundle) {
        C02M.A00(1148587928);
        A1q().A02();
    }

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String str;
        String str2;
        super.A1S(bundle);
        this.A0A = (C22465Am5) C272118f.A01(82226);
        this.A04 = AbstractC22358AkJ.A0l();
        this.A09 = AbstractC22358AkJ.A0d();
        C22465Am5 c22465Am5 = this.A0A;
        if (c22465Am5 != null) {
            this.A03 = c22465Am5.A01(C21n.A03);
            this.A0B = (C469124m) BaseFragment.A03(this, 82162);
            this.A05 = AbstractC22359AkK.A0q();
            this.A0C = (C468624h) C272118f.A01(67917);
            this.A08 = (C26852Ckc) AbstractC272018e.A05(82168);
            this.A02 = new GoogleDriveViewData(requireContext(), BaseFragment.A02(this, 147753), EnumC25963CLj.A02, C0RG.A0C);
            if (A0A(this)) {
                GoogleDriveViewData googleDriveViewData = this.A02;
                if (googleDriveViewData == null) {
                    str2 = "googleDriveViewData";
                } else {
                    googleDriveViewData.A0H();
                }
            }
            this.A01 = (GoogleAuthController) AbstractC272018e.A05(82338);
            this.A00 = (C27640CzA) AbstractC165617oR.A0l(this, 82282);
            AbstractC22353AkE.A0a(this).A08("RESTORE_INTRO_SCREEN_IMPRESSION");
            DMR dmrA1o = A1o();
            FbUserSession fbUserSessionA1b = A1b();
            switch (A08(this).intValue()) {
                case 4:
                    str = "COMPREHENSION_PHASE_2";
                    break;
                case 5:
                    str = "FBPVariantBase";
                    break;
                default:
                    str = "FBPVariantWithFbContent";
                    break;
            }
            dmrA1o.A03(fbUserSessionA1b, "RESTORE_INTRO_SCREEN_VARIANT", str);
            return;
        }
        str2 = "touchPointProvider";
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC50462OTv
    public boolean Bqr() {
        AbstractC22353AkE.A0a(this).A08("RESTORE_INTRO_SCREEN_BACK_BUTTON_EXIT");
        DMR dmrA1o = A1o();
        A1b();
        if (dmrA1o.A01) {
            dmrA1o.A08("EXIT_WITH_BACK_BUTTON");
        }
        C77473il c77473il = this.A09;
        if (c77473il == null) {
            C24750yX.A0O("cooldownHelper");
            throw C0RU.createAndThrow();
        }
        c77473il.A00();
        return false;
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A07 = AbstractC22356AkH.A13(getViewLifecycleOwner());
        this.A06 = AbstractC22358AkJ.A11(getViewLifecycleOwner());
        GoogleAuthController googleAuthController = this.A01;
        if (googleAuthController == null) {
            str = "googleAuthController";
        } else {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Lifecycle lifecycle = getViewLifecycleOwner().getLifecycle();
            GoogleDriveViewData googleDriveViewData = this.A02;
            str = "googleDriveViewData";
            if (googleDriveViewData != null) {
                C26831CkG c26831CkG = (C26831CkG) googleDriveViewData.A0O.getValue();
                C4D0 c4d0 = this.A06;
                if (c4d0 == null) {
                    str = "viewBoundBackgroundScope";
                } else {
                    googleAuthController.A07(fragmentActivityRequireActivity, lifecycle, c26831CkG, "HighFrictionRestoreIntroFragment", c4d0);
                    GoogleDriveViewData googleDriveViewData2 = this.A02;
                    if (googleDriveViewData2 != null) {
                        AbstractC22362AkN.A1C(this, new C22458Aly(this, null, 36), googleDriveViewData2.A0Q);
                        GoogleDriveViewData googleDriveViewData3 = this.A02;
                        if (googleDriveViewData3 != null) {
                            DGL.A00(this, googleDriveViewData3.A06, E3Y.A00(this, 42), 78);
                            C468624h c468624h = this.A0C;
                            if (c468624h != null) {
                                if (c468624h.A00) {
                                    return;
                                }
                                c468624h.A00 = true;
                                AbstractC22356AkH.A0U(c468624h.A04).A0J();
                                return;
                            }
                            str = "ebNuxStateManager";
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
