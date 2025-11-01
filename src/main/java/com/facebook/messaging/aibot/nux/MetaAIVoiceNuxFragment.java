package com.facebook.messaging.aibot.nux;

import com.facebook.mig.nux.MigNuxFullScreenSlidingSheet;
import p000X.C0DX;
import p000X.C27344Ct3;

/* loaded from: classes6.dex */
public final class MetaAIVoiceNuxFragment extends MigNuxFullScreenSlidingSheet {
    public C27344Ct3 A00;

    @Override // com.facebook.mig.nux.MigNuxFullScreenSlidingSheet, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1253705647);
        super.onDestroyView();
        C0DX.A08(-1394528492, iA02);
    }
}
