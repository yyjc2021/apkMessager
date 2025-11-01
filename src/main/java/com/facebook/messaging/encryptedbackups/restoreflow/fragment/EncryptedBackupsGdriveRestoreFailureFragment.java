package com.facebook.messaging.encryptedbackups.restoreflow.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.gdrive.flow.GoogleAuthController;
import com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import p000X.AbstractC165617oR;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass189;
import p000X.C06I;
import p000X.C0B1;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18P;
import p000X.C22378Ake;
import p000X.C22438Alc;
import p000X.C24750yX;
import p000X.C26831CkG;
import p000X.C27640CzA;
import p000X.C29690Dwj;
import p000X.C4D0;
import p000X.CTu;
import p000X.DGL;
import p000X.E3Y;
import p000X.EnumC25963CLj;
import p000X.InterfaceC50462OTv;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class EncryptedBackupsGdriveRestoreFailureFragment extends EncryptedBackupsBaseFragment implements InterfaceC50462OTv {
    public C27640CzA A00;
    public GoogleAuthController A01;
    public GoogleDriveViewData A02;
    public CTu A03;
    public C06I A04;
    public C4D0 A05;
    public C4D0 A06;
    public final C0K4 A07 = C29690Dwj.A00(C0RG.A0C, this, 9);

    public static final void A08(EncryptedBackupsGdriveRestoreFailureFragment encryptedBackupsGdriveRestoreFailureFragment, boolean z) {
        C4D0 c4d0 = encryptedBackupsGdriveRestoreFailureFragment.A05;
        if (c4d0 == null) {
            C24750yX.A0O("viewBoundBackgroundScope");
            throw C0RU.createAndThrow();
        }
        C22438Alc.A00(encryptedBackupsGdriveRestoreFailureFragment, null, c4d0, 15, z);
    }

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        C06I c06iA0q = AbstractC22359AkK.A0q();
        C24750yX.A0G(c06iA0q, 0);
        this.A04 = c06iA0q;
        Context contextA02 = AbstractC22354AkF.A02(this, 164182);
        FbUserSession fbUserSessionA1b = A1b();
        CTu cTu = new CTu();
        cTu.A00 = fbUserSessionA1b;
        cTu.A01 = AbstractC22354AkF.A0E();
        cTu.A02 = AbstractC29061Hl.A00(contextA02, fbUserSessionA1b, 82162);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = cTu;
        this.A02 = new GoogleDriveViewData(requireContext(), BaseFragment.A02(this, 147753), EnumC25963CLj.A02, C0RG.A0C);
        this.A01 = (GoogleAuthController) AbstractC272018e.A05(82338);
        this.A00 = (C27640CzA) AbstractC165617oR.A0l(this, 82282);
        AbstractC22353AkE.A0a(this).A08("RESTORE_TROUBLESHOOTING_3P_SCREEN_IMPRESSION");
    }

    @Override // p000X.InterfaceC50462OTv
    public boolean Bqr() {
        AbstractC22353AkE.A0a(this).A08("RESTORE_TROUBLESHOOTING_3P_BACK_BUTTON_CLICK");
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
                    googleAuthController.A07(fragmentActivityRequireActivity, lifecycle, c26831CkG, "EncryptedBackupsGdriveRestoreFailureFragment", c4d0);
                    FbUserSession fbUserSessionA0L = C18P.A0L(this);
                    GoogleDriveViewData googleDriveViewData2 = this.A02;
                    if (googleDriveViewData2 != null) {
                        AnonymousClass189 anonymousClass189A0c = AbstractC22355AkG.A0c(C22378Ake.A0I(fbUserSessionA0L, this, null, 9), googleDriveViewData2.A0Q);
                        C4D0 c4d02 = this.A06;
                        if (c4d02 == null) {
                            str = "viewBoundForegroundScope";
                        } else {
                            C0B1.A03(c4d02, anonymousClass189A0c);
                            GoogleDriveViewData googleDriveViewData3 = this.A02;
                            if (googleDriveViewData3 != null) {
                                DGL.A00(this, googleDriveViewData3.A06, E3Y.A00(this, 39), 76);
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
