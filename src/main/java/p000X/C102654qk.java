package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.util.Log;

/* renamed from: X.4qk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C102654qk extends AbstractC44830L7m {
    public final ConnectivityManager A00;
    public final C102664ql A01;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.4ql] */
    public C102654qk(Context context, InterfaceC161337gx interfaceC161337gx) {
        super(context, interfaceC161337gx);
        Object systemService = super.A01.getSystemService("connectivity");
        if (systemService == null) {
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            throw C0RU.createAndThrow();
        }
        this.A00 = (ConnectivityManager) systemService;
        this.A01 = new ConnectivityManager.NetworkCallback() { // from class: X.4ql
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                C24750yX.A0G(networkCapabilities, 1);
                C101804pE.A01();
                this.A00.A03(new C111385Kg(networkCapabilities.hasCapability(12), networkCapabilities.hasCapability(16), !networkCapabilities.hasCapability(11), networkCapabilities.hasCapability(18)));
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                C101804pE.A01();
                C102654qk c102654qk = this.A00;
                c102654qk.A03(AbstractC111375Kf.A00(c102654qk.A00));
            }
        };
    }

    @Override // p000X.AbstractC44830L7m
    public /* bridge */ /* synthetic */ Object A00() {
        return AbstractC111375Kf.A00(this.A00);
    }

    @Override // p000X.AbstractC44830L7m
    public void A01() {
        try {
            C101804pE.A01();
            ConnectivityManager connectivityManager = this.A00;
            C102664ql c102664ql = this.A01;
            C24750yX.A0G(connectivityManager, 0);
            C24750yX.A0G(c102664ql, 1);
            connectivityManager.registerDefaultNetworkCallback(c102664ql);
        } catch (IllegalArgumentException | SecurityException e) {
            C101804pE.A01();
            Log.e(AbstractC111375Kf.A00, "Received exception while registering network callback", e);
        }
    }

    @Override // p000X.AbstractC44830L7m
    public void A02() {
        try {
            C101804pE.A01();
            ConnectivityManager connectivityManager = this.A00;
            C102664ql c102664ql = this.A01;
            C24750yX.A0G(connectivityManager, 0);
            C24750yX.A0G(c102664ql, 1);
            connectivityManager.unregisterNetworkCallback(c102664ql);
        } catch (IllegalArgumentException | SecurityException e) {
            C101804pE.A01();
            Log.e(AbstractC111375Kf.A00, "Received exception while unregistering network callback", e);
        }
    }
}
