package com.facebook.messaging.encryptedbackups.hsm.reminderv2.activity;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment.PinReminderConfirmFragment;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment.PinResetEducationFragment;
import p000X.AbstractC165627oS;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22364AkP;
import p000X.C18N;
import p000X.C18P;
import p000X.C273418w;

/* loaded from: classes6.dex */
public final class PinReminderV2Activity extends FbFragmentActivity {
    public final C273418w A00 = AbstractC22354AkF.A0U(this);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        C18P.A11(AbstractC22364AkP.A0C(this), AbstractC165627oS.A0o(this.A00));
        boolean booleanExtra = getIntent().getBooleanExtra("is_forgot_pin", false);
        String stringExtra = getIntent().getStringExtra("pr_entrypoint");
        String stringExtra2 = getIntent().getStringExtra("RESET_ENTRY_POINT");
        if (bundle == null) {
            Fragment pinResetEducationFragment = booleanExtra ? new PinResetEducationFragment() : new PinReminderConfirmFragment();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putBoolean("is_forgot_pin", booleanExtra);
            bundleA0G.putString("pr_entrypoint", stringExtra);
            bundleA0G.putString("RESET_ENTRY_POINT", stringExtra2);
            pinResetEducationFragment.setArguments(bundleA0G);
            AbstractC22364AkP.A0s(pinResetEducationFragment, this);
        }
    }
}
