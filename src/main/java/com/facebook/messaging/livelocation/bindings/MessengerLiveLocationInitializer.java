package com.facebook.messaging.livelocation.bindings;

import android.content.Context;
import android.content.Intent;
import com.facebook.inject.FbInjector;
import p000X.AbstractServiceC21140rA;
import p000X.C0DX;
import p000X.C18N;
import p000X.C45X;

/* loaded from: classes4.dex */
public final class MessengerLiveLocationInitializer implements C45X {
    public final Context A00 = FbInjector.A00();

    @Override // p000X.C45X
    public String BEC() {
        return "MessengerLiveLocationInitializer";
    }

    @Override // p000X.C45X
    public void init() {
        int iA03 = C0DX.A03(458481991);
        Context context = this.A00;
        Intent intentA0E = C18N.A0E(context, MessengerLiveLocationInitializer.class);
        intentA0E.setAction("MAYBE_START_LIVE_LOCATION_SHARING_INTENT_ACTION");
        AbstractServiceC21140rA.A01(context, intentA0E, MessengerLiveLocationBooterService.class);
        C0DX.A09(-1241449463, iA03);
    }
}
