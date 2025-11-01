package com.facebook.messaging.nativepagereply.plugins.autoreply.nux;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.nux.MigNuxFullScreenSlidingSheet;
import kotlin.jvm.functions.Function0;
import p000X.C0DX;
import p000X.C18P;
import p000X.C26463Cdx;
import p000X.C272118f;

/* loaded from: classes6.dex */
public final class AutoReplyNuxFragment extends MigNuxFullScreenSlidingSheet {
    public FbUserSession A00;
    public Function0 A01;
    public final C26463Cdx A02 = (C26463Cdx) C272118f.A01(82394);

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment, com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-85444836);
        super.onCreate(bundle);
        this.A00 = C18P.A0L(this);
        C0DX.A08(585333649, iA02);
    }
}
