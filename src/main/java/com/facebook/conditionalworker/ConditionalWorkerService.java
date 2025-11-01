package com.facebook.conditionalworker;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Intent;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.orca.R;
import p000X.AbstractServiceC44822L7e;
import p000X.C0M4;
import p000X.C105974yX;
import p000X.C1P4;
import p000X.C271818c;

/* loaded from: classes3.dex */
public class ConditionalWorkerService extends AbstractServiceC44822L7e {
    public final C0M4 A00;
    public final C0M4 A01;

    public ConditionalWorkerService() {
        super(ConditionalWorkerService.class.getSimpleName());
        this.A00 = new C271818c(49209);
        this.A01 = new C271818c(49290);
    }

    @Override // p000X.AbstractServiceC44822L7e
    public void A08() {
    }

    @Override // p000X.AbstractServiceC44822L7e
    public void A09(Intent intent) {
        if (intent != null) {
            String stringExtra = intent.getStringExtra("service_start_reason");
            if (stringExtra == null) {
                stringExtra = XplatRemoteAsset.UNKNOWN;
            }
            ((C105974yX) this.A00.get()).A08(this, stringExtra);
            C0M4 c0m4 = this.A01;
            ConditionalWorkerJobScheduler conditionalWorkerJobScheduler = (ConditionalWorkerJobScheduler) c0m4.get();
            C0M4 c0m42 = conditionalWorkerJobScheduler.A05;
            if (c0m42.get() != null) {
                ((C1P4) c0m42.get()).A02(R.id.jobscheduler_conditionalworker);
            } else {
                PendingIntent pendingIntentA00 = ConditionalWorkerJobScheduler.A00(conditionalWorkerJobScheduler.A01, false);
                if (pendingIntentA00 != null) {
                    ((AlarmManager) conditionalWorkerJobScheduler.A02.get()).cancel(pendingIntentA00);
                }
            }
            ((ConditionalWorkerJobScheduler) c0m4.get()).A01();
        }
    }
}
