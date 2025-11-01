package com.facebook.messaging.nativepagereply.filters.bottomsheet;

import android.os.Bundle;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import p000X.AbstractC29061Hl;
import p000X.C0DX;
import p000X.C207659tM;
import p000X.C273318u;

/* loaded from: classes6.dex */
public final class BusinessInboxFiltersBottomSheetDialogFragment extends MigBottomSheetDialogFragment {
    public C207659tM A00;

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(154934752);
        super.onCreate(bundle);
        this.A00 = new C207659tM(AbstractC29061Hl.A02(this.fbUserSession, 69567), C273318u.A00(69162), this, ((FbUserSessionImpl) this.fbUserSession).A00);
        C0DX.A08(2070469418, iA02);
    }
}
