package com.facebook.messaging.encryptedbackups.web2mobile.p047ui.bottomsheet;

import android.os.Bundle;
import android.view.View;
import com.facebook.mig.nux.MigNuxBottomSheet;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC93734aB;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C22832AsQ;
import p000X.C23091Awx;
import p000X.C29678DwX;
import p000X.DFH;

/* loaded from: classes6.dex */
public final class Web2MobileResetSuccessBottomSheetFragment extends MigNuxBottomSheet {
    public C23091Awx A00;
    public final View.OnClickListener A01 = DFH.A01(this, 4);

    @NeverInline
    public Web2MobileResetSuccessBottomSheetFragment() {
    }

    @Override // com.facebook.mig.nux.MigNuxBottomSheet, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1352194344);
        super.onCreate(bundle);
        C22832AsQ c22832AsQ = new C22832AsQ(this, 5);
        C0K4 c0k4A00 = C22832AsQ.A00(C0RG.A0C, new C22832AsQ(this, 2), 3);
        this.A00 = (C23091Awx) AbstractC22358AkJ.A0w(new C22832AsQ(c0k4A00, 4), c22832AsQ, new C29678DwX(0, c0k4A00, null), AbstractC93734aB.A1G(C23091Awx.class));
        C0DX.A08(-582121097, iA02);
    }
}
