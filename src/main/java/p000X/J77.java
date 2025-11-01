package p000X;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;

/* loaded from: classes8.dex */
public final class J77 {
    public ConnectivityManager A00;
    public InterfaceC17500kW A01;

    public final EnumC39771Iue A00() {
        ConnectivityManager connectivityManager = this.A00;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        return (networkCapabilities != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16)) ? networkCapabilities.hasTransport(1) ? EnumC39771Iue.A04 : EnumC39771Iue.A03 : EnumC39771Iue.A02;
    }
}
