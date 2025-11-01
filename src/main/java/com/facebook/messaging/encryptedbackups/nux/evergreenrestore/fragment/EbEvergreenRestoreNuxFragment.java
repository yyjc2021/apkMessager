package com.facebook.messaging.encryptedbackups.nux.evergreenrestore.fragment;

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
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC272018e;
import p000X.AnonymousClass189;
import p000X.C06I;
import p000X.C0B1;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18P;
import p000X.C22378Ake;
import p000X.C22438Alc;
import p000X.C24750yX;
import p000X.C26831CkG;
import p000X.C27640CzA;
import p000X.C29966E3h;
import p000X.C469124m;
import p000X.C4D0;
import p000X.C77473il;
import p000X.C93784aG;
import p000X.CLS;
import p000X.DGL;
import p000X.DMR;
import p000X.EnumC25963CLj;
import p000X.InterfaceC50462OTv;

/* loaded from: classes6.dex */
public final class EbEvergreenRestoreNuxFragment extends EncryptedBackupsBaseFragment implements InterfaceC50462OTv {
    public C27640CzA A00;
    public GoogleAuthController A01;
    public GoogleDriveViewData A02;
    public C93784aG A03;
    public C06I A04;
    public C4D0 A05;
    public C4D0 A06;
    public C77473il A07;
    public C469124m A08;

    public static final void A08(EbEvergreenRestoreNuxFragment ebEvergreenRestoreNuxFragment, boolean z) {
        C4D0 c4d0 = ebEvergreenRestoreNuxFragment.A05;
        if (c4d0 == null) {
            C24750yX.A0O("viewBoundBackgroundScope");
            throw C0RU.createAndThrow();
        }
        C22438Alc.A00(ebEvergreenRestoreNuxFragment, null, c4d0, 12, z);
    }

    public static final boolean A09(EbEvergreenRestoreNuxFragment ebEvergreenRestoreNuxFragment) {
        C469124m c469124m = ebEvergreenRestoreNuxFragment.A08;
        if (c469124m == null) {
            C24750yX.A0O("vdRepo");
            throw C0RU.createAndThrow();
        }
        Set setA01 = c469124m.A01();
        return (setA01 == null || !setA01.contains(CLS.A06) || ebEvergreenRestoreNuxFragment.A1e().A0D()) ? false : true;
    }

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A03 = AbstractC22358AkJ.A0l();
        this.A07 = AbstractC22358AkJ.A0d();
        this.A08 = (C469124m) BaseFragment.A03(this, 82162);
        this.A04 = AbstractC22359AkK.A0q();
        this.A02 = new GoogleDriveViewData(requireContext(), BaseFragment.A02(this, 147753), EnumC25963CLj.A02, C0RG.A0C);
        if (A09(this)) {
            GoogleDriveViewData googleDriveViewData = this.A02;
            if (googleDriveViewData == null) {
                C24750yX.A0O("googleDriveViewData");
                throw C0RU.createAndThrow();
            }
            googleDriveViewData.A0H();
        }
        this.A01 = (GoogleAuthController) AbstractC272018e.A05(82338);
        this.A00 = (C27640CzA) AbstractC165617oR.A0l(this, 82282);
        AbstractC22353AkE.A0a(this).A08("EVERGREEN_RESTORE_UPSELL_NUX_SCREEN_IMPRESSION");
        A1o().A03(A1b(), "RESTORE_INTRO_SCREEN_VARIANT", "encrypted_backups_evergreen_restore_nux_intro");
    }

    @Override // p000X.InterfaceC50462OTv
    public boolean Bqr() {
        AbstractC22353AkE.A0a(this).A08("RESTORE_INTRO_SCREEN_BACK_BUTTON_EXIT");
        DMR dmrA1o = A1o();
        FbUserSession fbUserSessionA1b = A1b();
        if (dmrA1o.A01) {
            dmrA1o.A01(fbUserSessionA1b, "EXIT_WITH_BACK_BUTTON");
        }
        C77473il c77473il = this.A07;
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
        this.A06 = AbstractC22356AkH.A13(getViewLifecycleOwner());
        this.A05 = AbstractC22358AkJ.A11(getViewLifecycleOwner());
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
                C4D0 c4d0 = this.A05;
                if (c4d0 == null) {
                    str = "viewBoundBackgroundScope";
                } else {
                    googleAuthController.A07(fragmentActivityRequireActivity, lifecycle, c26831CkG, "EbEvergreenRestoreNuxFragment", c4d0);
                    FbUserSession fbUserSessionA0L = C18P.A0L(this);
                    GoogleDriveViewData googleDriveViewData2 = this.A02;
                    if (googleDriveViewData2 != null) {
                        AnonymousClass189 anonymousClass189A0c = AbstractC22355AkG.A0c(C22378Ake.A0I(fbUserSessionA0L, this, null, 1), googleDriveViewData2.A0Q);
                        C4D0 c4d02 = this.A06;
                        if (c4d02 == null) {
                            str = "viewBoundForegroundScope";
                        } else {
                            C0B1.A03(c4d02, anonymousClass189A0c);
                            GoogleDriveViewData googleDriveViewData3 = this.A02;
                            if (googleDriveViewData3 != null) {
                                DGL.A00(this, googleDriveViewData3.A06, C29966E3h.A00(this, 28), 62);
                                return;
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
