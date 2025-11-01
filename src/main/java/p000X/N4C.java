package p000X;

import android.net.NetworkRequest;

/* loaded from: classes9.dex */
public abstract class N4C {
    public static final int[] A00(NetworkRequest networkRequest) {
        int[] capabilities = networkRequest.getCapabilities();
        C24750yX.A0C(capabilities);
        return capabilities;
    }

    public static final int[] A01(NetworkRequest networkRequest) {
        int[] transportTypes = networkRequest.getTransportTypes();
        C24750yX.A0C(transportTypes);
        return transportTypes;
    }
}
