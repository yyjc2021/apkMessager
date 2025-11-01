package p000X;

import com.facebook.react.bridge.ReactMarker;

/* loaded from: classes9.dex */
public final class N99 {
    public static volatile boolean A00;

    public static final synchronized void A00() {
        if (!A00) {
            ReactMarker.logMarker(MJY.A14);
            C20050pB.loadLibrary("reactnativejni_common");
            ReactMarker.logMarker(MJY.A13);
            A00 = true;
        }
    }
}
