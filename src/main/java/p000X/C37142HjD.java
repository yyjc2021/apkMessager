package p000X;

import android.net.ConnectivityManager;
import android.net.Network;

/* renamed from: X.HjD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37142HjD extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ J77 A00;
    public final /* synthetic */ C4KY A01;

    public C37142HjD(J77 j77, C4KY c4ky) {
        this.A01 = c4ky;
        this.A00 = j77;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        this.A01.DGA(this.A00.A00());
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        this.A01.DGA(EnumC39771Iue.A02);
    }
}
