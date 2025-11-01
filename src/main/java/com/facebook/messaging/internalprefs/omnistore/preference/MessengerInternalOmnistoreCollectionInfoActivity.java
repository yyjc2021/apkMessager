package com.facebook.messaging.internalprefs.omnistore.preference;

import android.os.Bundle;
import android.preference.PreferenceScreen;
import com.facebook.messaging.internalprefs.MessengerInternalBasePreferenceActivity;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC165627oS;
import p000X.AbstractC272018e;
import p000X.C0M4;
import p000X.C133746Pz;
import p000X.C1CI;
import p000X.C273518x;
import p000X.C28231Dh;
import p000X.C59742nS;
import p000X.ECI;
import p000X.O8H;

/* loaded from: classes9.dex */
public final class MessengerInternalOmnistoreCollectionInfoActivity extends MessengerInternalBasePreferenceActivity {
    public PreferenceScreen A00;
    public C1CI A01;
    public C59742nS A02;
    public C133746Pz A03;
    public ExecutorService A04;
    public C0M4 A05;

    @Override // com.facebook.messaging.internalprefs.MessengerInternalBasePreferenceActivity, com.facebook.base.activity.FbPreferenceActivity
    public void A0F(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        ScheduledExecutorService scheduledExecutorService;
        super.A0F(bundle);
        this.A02 = (C59742nS) AbstractC272018e.A05(16874);
        this.A05 = C273518x.A00(16429);
        this.A04 = ECI.A19();
        this.A01 = AbstractC165627oS.A0N();
        this.A03 = (C133746Pz) C28231Dh.A01(this, 49494);
        C0M4 c0m4 = this.A05;
        if (c0m4 == null || (scheduledExecutorService = (ScheduledExecutorService) c0m4.get()) == null) {
            return;
        }
        scheduledExecutorService.scheduleAtFixedRate(new O8H(this), 0L, 1000L, TimeUnit.MILLISECONDS);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "MessengerInternalOmnistoreCollectionInfoActivity";
    }
}
