package com.facebook.rtc.activities.integrityprecall;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC165607oQ;
import p000X.AbstractC210089zE;
import p000X.AbstractC76803hP;
import p000X.AbstractC93734aB;
import p000X.C0X0;
import p000X.C24750yX;
import p000X.C34595Gc6;
import p000X.C44827L7j;
import p000X.C46106LqV;
import p000X.N3I;

/* loaded from: classes7.dex */
public final class MinorSafetyNoticeActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A30(Intent intent) {
        C24750yX.A0G(intent, 0);
        super.A30(intent);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        Intent intent = getIntent();
        ThreadKey threadKey = (ThreadKey) intent.getParcelableExtra("thread_key");
        String stringExtra = intent.getStringExtra("trigger");
        if (stringExtra == null) {
            stringExtra = "";
        }
        boolean booleanExtra = intent.getBooleanExtra("has_seen_pw", false);
        if (threadKey != null) {
            C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
            N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.rp_wellbeing.precall_interstitial.onetoone");
            n3iA0D.A02("user_id", AbstractC93734aB.A15(threadKey));
            n3iA0D.A02("entry_point", AbstractC210089zE.A00(stringExtra));
            n3iA0D.A02("location", AbstractC210089zE.A01(stringExtra));
            n3iA0D.A02("thread_type", String.valueOf(ThreadKey.A00(threadKey.A06)));
            n3iA0D.A01(Boolean.valueOf(booleanExtra), "has_seen_pw");
            n3iA0D.A04 = true;
            C0X0 c0x0BH4 = BH4();
            C46106LqV c46106LqVA00 = n3iA0D.A00();
            c44827L7jA06.A0A(this, c0x0BH4, new MSGBloksBottomSheetBehavior(true, true, true), new C34595Gc6(this, 3), c46106LqVA00, 35, 35);
        }
    }
}
