package p000X;

import android.net.ConnectivityManager;
import android.net.Network;

/* renamed from: X.HjC, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37141HjC extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ JQx A00;

    public C37141HjC(JQx jQx) {
        this.A00 = jQx;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        JQx jQx = this.A00;
        C0LZ c0lz = jQx.A01;
        if (c0lz != null) {
            ((AbstractC879847y) c0lz).A0U(C0Es.A00);
        }
        jQx.A01 = null;
    }
}
