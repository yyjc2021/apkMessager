package p000X;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;

/* renamed from: X.5Zj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C114415Zj implements InterfaceC75293co {
    public final int A00;
    public final C114425Zk A01;
    public final boolean A02;

    public C114415Zj(ConnectivityManager connectivityManager, NetworkInfo networkInfo, int i) {
        SystemClock.uptimeMillis();
        this.A00 = i;
        this.A01 = networkInfo != null ? new C114425Zk(networkInfo) : null;
        this.A02 = connectivityManager.isActiveNetworkMetered();
    }
}
