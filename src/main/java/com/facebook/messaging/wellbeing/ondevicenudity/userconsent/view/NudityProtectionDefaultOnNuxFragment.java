package com.facebook.messaging.wellbeing.ondevicenudity.userconsent.view;

import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.nux.MigNuxFullScreenSlidingSheet;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C165727oc;
import p000X.C18P;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C27024Cna;
import p000X.DFH;

/* loaded from: classes6.dex */
public final class NudityProtectionDefaultOnNuxFragment extends MigNuxFullScreenSlidingSheet {
    public FbUserSession A00;
    public C27024Cna A01;
    public C165727oc A02;
    public final View.OnClickListener A03 = DFH.A01(this, 151);

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment, com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-612462660);
        super.onCreate(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        if (fbUserSessionA0L != null) {
            this.A02 = new C165727oc(fbUserSessionA0L);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                this.A01 = (C27024Cna) C1C7.A05(fbUserSession, 82357);
                C0DX.A08(-1750303466, iA02);
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }
}
