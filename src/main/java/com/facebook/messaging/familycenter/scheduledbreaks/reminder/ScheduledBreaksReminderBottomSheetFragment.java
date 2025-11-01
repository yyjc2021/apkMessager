package com.facebook.messaging.familycenter.scheduledbreaks.reminder;

import android.content.DialogInterface;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22364AkP;
import p000X.AbstractC272018e;
import p000X.C0DX;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C62112rg;
import p000X.CNV;
import p000X.D0W;
import p000X.EnumC26014CNo;
import p000X.FOO;

/* loaded from: classes6.dex */
public final class ScheduledBreaksReminderBottomSheetFragment extends MigBottomSheetDialogFragment {
    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        A0z();
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1676643103);
        super.onDestroy();
        AbstractC22353AkE.A1B(this);
        C0DX.A08(-769094893, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(733653881);
        super.onResume();
        AbstractC272018e.A05(147790);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC22354AkF.A04(this.fbUserSession, 0), "yp_messenger_family_center_core_client_event");
        if (c62112rgA0A.isSampled()) {
            AbstractC22364AkP.A0t(FOO.A02, c62112rgA0A);
        }
        AbstractC272018e.A05(82355);
        C24750yX.A0G(this.fbUserSession, 0);
        D0W.A00(CNV.IMPRESSION, FOO.A02, EnumC26014CNo.SCHEDULED_BREAKS_REMINDER);
        C0DX.A08(-638863461, iA02);
    }
}
