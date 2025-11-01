package com.facebook.messaging.aibot.botpicker.ugcbot.creation.profile;

import android.os.Bundle;
import android.view.View;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22361AkM;
import p000X.C0JZ;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C56332fO;
import p000X.D9Z;

/* loaded from: classes6.dex */
public final class UgcProfileEducationalBottomSheetFragment extends BaseMigBottomSheetDialogFragment {
    public String A00;
    public String A01;
    public final C273418w A02 = C273318u.A00(82351);

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        D9Z d9z = (D9Z) C273418w.A0D(this.A02);
        String str = this.A00;
        C56332fO c56332fOA02 = D9Z.A02(d9z);
        if (C0JZ.A00(c56332fOA02)) {
            AbstractC22356AkH.A18(c56332fOA02, AbstractC22361AkM.A0k(c56332fOA02, "settings_profile_screen_shown", str));
        }
    }
}
