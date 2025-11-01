package com.facebook.distribgw.client.tigon;

import com.facebook.distribgw.client.DGWNetworkStackWrapperHolder;
import com.facebook.distribgw.client.DGWZeroRatingManager;
import com.facebook.jni.HybridData;
import com.facebook.tigon.iface.TigonServiceHolder;
import p000X.C20050pB;
import p000X.C3DK;

/* loaded from: classes2.dex */
public final class TigonDGWNetworkStackWrapperHolder extends DGWNetworkStackWrapperHolder {
    public static final C3DK Companion = new C3DK();

    static {
        C20050pB.loadLibrary("distribgw-tigon-jni");
    }

    public static final native HybridData initHybrid(TigonServiceHolder tigonServiceHolder, DGWZeroRatingManager dGWZeroRatingManager);
}
