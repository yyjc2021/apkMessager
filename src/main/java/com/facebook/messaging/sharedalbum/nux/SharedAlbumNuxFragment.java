package com.facebook.messaging.sharedalbum.nux;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import p000X.A28;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.C0DX;
import p000X.C18P;
import p000X.C22470AmA;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27415Cuf;
import p000X.EnumC26024CNy;

/* loaded from: classes6.dex */
public final class SharedAlbumNuxFragment extends MigBottomSheetDialogFragment {
    public static final C27415Cuf A03 = new C27415Cuf();
    public ThreadKey A00;
    public final C273418w A02 = C273318u.A02(this, 66735);
    public boolean A01 = true;

    public static final void A06(SharedAlbumNuxFragment sharedAlbumNuxFragment) {
        super.A0z();
        FbUserSession fbUserSessionA0L = C18P.A0L(sharedAlbumNuxFragment);
        ThreadKey threadKey = sharedAlbumNuxFragment.A00;
        if (threadKey != null) {
            A28 a28 = (A28) C273418w.A0D(sharedAlbumNuxFragment.A02);
            C24750yX.A0G(fbUserSessionA0L, 0);
            C22470AmA.A04(EnumC26024CNy.BOTTOM_SHEET_NUX, threadKey, AbstractC22357AkI.A0Y(a28.A04), "click", "button_continue", 0L);
        }
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z
    public void A0z() {
        super.A0z();
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        ThreadKey threadKey = this.A00;
        if (threadKey != null) {
            A28 a28 = (A28) C273418w.A0D(this.A02);
            C24750yX.A0G(fbUserSessionA0L, 0);
            C22470AmA.A04(EnumC26024CNy.BOTTOM_SHEET_NUX, threadKey, AbstractC22357AkI.A0Y(a28.A04), "dismiss", "bottom_sheet", 0L);
        }
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-530844639);
        super.onCreate(bundle);
        Bundle bundleRequireArguments = requireArguments();
        this.A01 = bundleRequireArguments.getBoolean("should_count_impression");
        this.A00 = (ThreadKey) AbstractC22359AkK.A0x(bundleRequireArguments.getParcelable("thread_key"));
        C0DX.A08(-888757244, iA02);
    }
}
