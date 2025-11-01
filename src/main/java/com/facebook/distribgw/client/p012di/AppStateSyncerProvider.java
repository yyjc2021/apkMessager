package com.facebook.distribgw.client.p012di;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.realtime.common.appstate.AppStateGetter;
import com.facebook.realtime.common.appstate.AppStateSyncer;
import p000X.C07750Cc;
import p000X.C09a;
import p000X.C0M4;
import p000X.C1XB;
import p000X.C23940wd;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C78013jq;
import p000X.InterfaceC88924Cq;

/* loaded from: classes2.dex */
public class AppStateSyncerProvider {
    public final C0M4 A01;
    public final AppStateGetter A05;
    public final AppStateSyncer A06;
    public final Context A07;
    public boolean A00 = false;
    public final C0M4 A02 = new C271818c(65939);
    public final C0M4 A03 = new C271818c(65824);
    public final C0M4 A04 = new C271818c(16494);

    public AppStateSyncerProvider() {
        C273418w c273418wA00 = C273518x.A00(131091);
        Context contextA00 = FbInjector.A00();
        this.A07 = contextA00;
        this.A01 = new C271818c(16679);
        AppStateGetter appStateGetter = ((C1XB) C272118f.A01(16635)).A04;
        this.A05 = appStateGetter;
        this.A06 = new AppStateSyncer(appStateGetter);
        if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c273418wA00.A00.get())).Ac4(36322628618177724L)) {
            C07750Cc c07750Cc = new C07750Cc(new C78013jq(this));
            C09a.A00();
            C23940wd.A04(contextA00, c07750Cc);
        }
    }
}
