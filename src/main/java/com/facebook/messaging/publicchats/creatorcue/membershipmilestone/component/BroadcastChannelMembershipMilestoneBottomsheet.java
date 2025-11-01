package com.facebook.messaging.publicchats.creatorcue.membershipmilestone.component;

import android.os.Bundle;
import com.facebook.mig.nux.MigNuxBottomSheet;
import p000X.AbstractC22354AkF;
import p000X.C0DX;
import p000X.C273418w;

/* loaded from: classes6.dex */
public final class BroadcastChannelMembershipMilestoneBottomsheet extends MigNuxBottomSheet {
    public int A00;
    public long A01;
    public final C273418w A02 = AbstractC22354AkF.A0I();

    @Override // com.facebook.mig.nux.MigNuxBottomSheet, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1466301975);
        super.onCreate(bundle);
        this.A00 = requireArguments().getInt("milestone_number");
        this.A01 = requireArguments().getLong("thread_fbid");
        C0DX.A08(1173064467, iA02);
    }
}
