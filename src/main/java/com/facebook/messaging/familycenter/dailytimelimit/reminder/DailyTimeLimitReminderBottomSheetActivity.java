package com.facebook.messaging.familycenter.dailytimelimit.reminder;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import p000X.AbstractC272018e;
import p000X.C18N;
import p000X.C24750yX;
import p000X.CHG;
import p000X.CNV;
import p000X.D0W;
import p000X.EnumC26014CNo;
import p000X.FOO;

/* loaded from: classes6.dex */
public final class DailyTimeLimitReminderBottomSheetActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        int intExtra = getIntent().getIntExtra("time_left_key", -1);
        if (intExtra != -1) {
            CHG chg = MigBottomSheetDialogFragment.A00;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putInt("time_left_key", intExtra);
            DailyTimeLimitReminderBottomSheet dailyTimeLimitReminderBottomSheet = new DailyTimeLimitReminderBottomSheet();
            dailyTimeLimitReminderBottomSheet.setArguments(bundleA0G);
            dailyTimeLimitReminderBottomSheet.A0x(BH4(), "DailyTimeLimitReminderBottomSheet");
            AbstractC272018e.A05(82355);
            C24750yX.A0G(A2g(), 0);
            D0W.A00(CNV.IMPRESSION, FOO.A03, EnumC26014CNo.DAILY_TIME_LIMIT_REMINDER);
        }
    }
}
