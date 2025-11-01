package com.facebook.advancedcryptotransport.plugins.connectioncontext.msgr;

import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C54432bj;

/* loaded from: classes2.dex */
public final class ConnectionContextProviderPluginSessionless extends Sessionless {
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    @Override // com.facebook.advancedcryptotransport.plugins.connectioncontext.msgr.Sessionless
    /* renamed from: MEMConnectionContextProviderImpl_MEMConnectionContextProviderIsPushTriggered */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo45xb61ba014() {
        boolean z;
        C54432bj c54432bj = (C54432bj) C272118f.A01(68566);
        synchronized (c54432bj) {
            if (c54432bj.A01) {
                z = C273418w.A01(c54432bj.A02) - c54432bj.A00 < LocationComponentOptions.STALE_STATE_DELAY_MS;
                c54432bj.A01 = false;
            }
        }
        return z;
    }
}
