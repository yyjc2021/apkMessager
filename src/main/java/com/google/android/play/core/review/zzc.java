package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import p000X.AnonymousClass415;

/* loaded from: classes9.dex */
public final class zzc extends ResultReceiver {
    public final /* synthetic */ AnonymousClass415 A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzc(Handler handler, AnonymousClass415 anonymousClass415) {
        super(handler);
        this.A00 = anonymousClass415;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        this.A00.A03(null);
    }
}
