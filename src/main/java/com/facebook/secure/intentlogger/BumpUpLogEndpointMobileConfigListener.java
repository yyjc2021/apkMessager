package com.facebook.secure.intentlogger;

import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Set;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C19p;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C46a;
import p000X.InterfaceC90234Iy;

/* loaded from: classes.dex */
public final class BumpUpLogEndpointMobileConfigListener implements C46a {
    public Set A00 = null;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 com.facebook.secure.intentlogger.BumpUpLogEndpointMobileConfigListener) */
    public static synchronized void A01(BumpUpLogEndpointMobileConfigListener bumpUpLogEndpointMobileConfigListener, String str) {
        synchronized (bumpUpLogEndpointMobileConfigListener) {
            bumpUpLogEndpointMobileConfigListener.A00 = AnonymousClass001.A0y(str.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1));
        }
    }

    public synchronized Set A02() {
        return this.A00;
    }

    public static final BumpUpLogEndpointMobileConfigListener A00() {
        return new BumpUpLogEndpointMobileConfigListener();
    }

    @Override // p000X.C46a
    public int Afn() {
        return 15679;
    }

    @Override // p000X.C46a
    public void Bwy(int i) {
        C19p.A00((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552));
        A01(this, ((MobileConfigUnsafeContext) C1CO.A07()).BGU(C1DO.A07, 36875077375099359L));
    }
}
