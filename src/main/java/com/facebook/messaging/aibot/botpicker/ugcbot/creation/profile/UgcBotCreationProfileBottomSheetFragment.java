package com.facebook.messaging.aibot.botpicker.ugcbot.creation.profile;

import android.os.Bundle;
import android.view.View;
import com.facebook.litho.LithoView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22361AkM;
import p000X.C0DX;
import p000X.C0JZ;
import p000X.C0K4;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C29037Dlz;
import p000X.C29682Dwb;
import p000X.C29692Dwl;
import p000X.C56332fO;
import p000X.D9Z;

/* loaded from: classes6.dex */
public final class UgcBotCreationProfileBottomSheetFragment extends BaseMigBottomSheetDialogFragment {
    public LithoView A00;
    public String A01;
    public final C0K4 A03 = AbstractC22352AkD.A0C(C29682Dwb.A01(this, 23), C29682Dwb.A01(this, 25), C29692Dwl.A00(this, null, 12), AbstractC22355AkG.A10());
    public final C273418w A02 = C273318u.A00(82351);

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1373981683);
        super.onDestroyView();
        this.A00 = null;
        C0DX.A08(1509514420, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C29037Dlz.A01(this, AbstractC22355AkG.A0E(this), 7);
        D9Z d9z = (D9Z) C273418w.A0D(this.A02);
        String str = this.A01;
        C56332fO c56332fOA02 = D9Z.A02(d9z);
        if (C0JZ.A00(c56332fOA02)) {
            AbstractC22356AkH.A18(c56332fOA02, AbstractC22361AkM.A0k(c56332fOA02, "creation_profile_eligible_bottomsheet_impression", str));
        }
    }
}
