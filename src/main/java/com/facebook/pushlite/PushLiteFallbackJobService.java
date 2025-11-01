package com.facebook.pushlite;

import android.app.IntentService;
import android.content.Intent;
import com.facebook.orca.R;
import p000X.C49200Nje;
import p000X.SAI;

/* loaded from: classes9.dex */
public final class PushLiteFallbackJobService extends IntentService {
    public PushLiteFallbackJobService() {
        super("PushLiteFallbackJobService");
    }

    @Override // android.app.IntentService
    public void onHandleIntent(Intent intent) {
        SAI.A03.A02(null, C49200Nje.A00, R.id.jobscheduler_pushlist_refresh_token_job);
    }
}
