package com.facebook.delayedworker;

import android.content.Context;
import android.content.Intent;
import p000X.AbstractC193689Ce;
import p000X.AbstractServiceC21140rA;
import p000X.C0NL;

/* loaded from: classes4.dex */
public class DelayedWorkerServiceReceiver extends AbstractC193689Ce {
    public DelayedWorkerServiceReceiver() {
        super("FOR_DELAYED_WORKER_SERVICE");
    }

    @Override // p000X.AbstractC193689Ce
    public void A07(Context context, Intent intent, C0NL c0nl, String str) {
        AbstractServiceC21140rA.A01(context, intent, DelayedWorkerService.class);
    }
}
