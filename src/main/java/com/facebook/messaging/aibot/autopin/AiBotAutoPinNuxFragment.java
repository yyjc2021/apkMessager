package com.facebook.messaging.aibot.autopin;

import android.os.Bundle;
import android.view.View;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22357AkI;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C2J8;

/* loaded from: classes6.dex */
public final class AiBotAutoPinNuxFragment extends MigBottomSheetDialogFragment {
    public final C273418w A02 = AbstractC22354AkF.A0H();
    public final C273418w A00 = AbstractC22354AkF.A0G();
    public final C273418w A01 = AbstractC22354AkF.A0Q();

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C2J8 c2j8A0d = AbstractC22357AkI.A0d(this.A01);
        C24750yX.A0G(this.fbUserSession, 0);
        C2J8.A0C(null, null, c2j8A0d, "meta_ai_pinned_thread_nux", 1, 49);
    }
}
