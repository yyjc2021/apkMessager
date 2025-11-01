package com.facebook.messaging.familycenter.scheduledbreaks.reminder;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC165597oP;
import p000X.C18N;

/* loaded from: classes6.dex */
public final class ScheduledBreaksReminderBottomSheetActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        overridePendingTransition(0, 0);
        String stringExtra = getIntent().getStringExtra(AbstractC165597oP.A00(343));
        String stringExtra2 = getIntent().getStringExtra(AbstractC165597oP.A00(342));
        String stringExtra3 = getIntent().getStringExtra(AbstractC165597oP.A00(344));
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("START_TIME_KEY", stringExtra);
        bundleA0G.putString("END_TIME_KEY", stringExtra2);
        bundleA0G.putString("TIME_UNTIL_KEY", stringExtra3);
        ScheduledBreaksReminderBottomSheetFragment scheduledBreaksReminderBottomSheetFragment = new ScheduledBreaksReminderBottomSheetFragment();
        scheduledBreaksReminderBottomSheetFragment.setArguments(bundleA0G);
        scheduledBreaksReminderBottomSheetFragment.A0x(BH4(), "ScheduledBreaksReminder");
    }
}
