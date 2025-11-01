package com.facebook.messaging.aibot.botpicker.ugcbot.creation.deletion;

import android.os.Bundle;
import android.view.View;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22361AkM;
import p000X.C0JZ;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29176DoN;
import p000X.C29177DoO;
import p000X.C2ON;
import p000X.C56332fO;
import p000X.DA3;

/* loaded from: classes6.dex */
public final class AiBotDeletionBottomSheetFragment extends BaseMigBottomSheetDialogFragment {
    public C2ON A00;
    public String A01;
    public Function0 A02 = C29176DoN.A00;
    public Function0 A03 = C29177DoO.A00;
    public final C273418w A04 = AbstractC22354AkF.A0R();

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        DA3 da3A0X = AbstractC22358AkJ.A0X(this.A04);
        String str = this.A01;
        C2ON c2on = this.A00;
        C56332fO c56332fOA01 = DA3.A01(da3A0X);
        if (C0JZ.A00(c56332fOA01)) {
            AbstractC22361AkM.A14(c2on, c56332fOA01, AbstractC22361AkM.A0k(c56332fOA01, "settings_main_screen_delete_ai_bottom_sheet_shown", str));
        }
    }
}
