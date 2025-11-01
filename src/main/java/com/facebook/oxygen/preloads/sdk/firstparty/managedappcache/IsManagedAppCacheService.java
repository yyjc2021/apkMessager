package com.facebook.oxygen.preloads.sdk.firstparty.managedappcache;

import android.app.IntentService;
import android.content.Intent;
import p000X.AbstractC47264MfD;

/* loaded from: classes9.dex */
public class IsManagedAppCacheService extends IntentService {
    public IsManagedAppCacheService() {
        super("IsManagedAppCacheService");
    }

    @Override // android.app.IntentService
    public void onHandleIntent(Intent intent) {
        AbstractC47264MfD.A00(intent, this);
    }
}
