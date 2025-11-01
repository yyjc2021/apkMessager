package p000X;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class LHT extends ConnectivityManager.NetworkCallback {
    public Function1 A00;

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        C101804pE.A01();
        this.A00.invoke(C111395Kh.A00);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        C101804pE.A01();
        this.A00.invoke(new C45054LMv(7));
    }
}
