package com.facebook.messaging.publicchats.prompts;

import android.os.Bundle;
import android.view.View;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.C0X0;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.CYZ;

/* loaded from: classes6.dex */
public final class PromptUnsendResponseBottomSheetFragment extends MigBottomSheetDialogFragment {
    public CYZ A00;
    public String A01;
    public final C273418w A02 = AbstractC22354AkF.A0I();

    public static final void A06(C0X0 c0x0, PromptUnsendResponseBottomSheetFragment promptUnsendResponseBottomSheetFragment, String str) {
        super.A0x(c0x0, "PROMPT_UNSEND_RESPONSE_CONFIRMATION_FRAGMENT");
        promptUnsendResponseBottomSheetFragment.A01 = str;
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = (CYZ) AbstractC22356AkH.A0l(this, 82388);
    }
}
