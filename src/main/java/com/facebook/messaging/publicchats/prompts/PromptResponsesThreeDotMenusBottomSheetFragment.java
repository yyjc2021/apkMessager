package com.facebook.messaging.publicchats.prompts;

import android.os.Bundle;
import android.view.View;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.publicchats.prompt.model.PromptArgs;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.CT4;
import p000X.CWI;
import p000X.CYZ;

/* loaded from: classes6.dex */
public final class PromptResponsesThreeDotMenusBottomSheetFragment extends MigBottomSheetDialogFragment {
    public CWI A00;
    public MigColorScheme A01;
    public PromptArgs A02;
    public CYZ A03;
    public CT4 A04;
    public final C273418w A05 = C273518x.A00(68618);

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = (CWI) AbstractC22356AkH.A0l(this, 82390);
        this.A03 = (CYZ) AbstractC22356AkH.A0l(this, 82388);
        this.A04 = (CT4) AbstractC22353AkE.A0r(this, 82389);
    }
}
