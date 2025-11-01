package p000X;

import android.net.ConnectivityManager;
import android.net.Network;
import com.meta.common.appcontext.AppContext;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.2yc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C65882yc extends ConnectivityManager.NetworkCallback {
    public static ConnectivityManager A00;
    public static final C65882yc A01;
    public static final Set A02;

    static {
        C65882yc c65882yc = new C65882yc();
        A01 = c65882yc;
        A02 = new CopyOnWriteArraySet();
        try {
            Object systemService = AppContext.A01().getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            A00 = connectivityManager;
            if (connectivityManager != null) {
                connectivityManager.registerDefaultNetworkCallback(c65882yc);
            }
        } catch (SecurityException e) {
            C18960nH.A0H("MDCoreRetryNetworkHandler", "Failed to register network callback", e);
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        C24750yX.A0G(network, 0);
        Iterator it = A02.iterator();
        while (it.hasNext()) {
            ((ConnectivityManager.NetworkCallback) it.next()).onAvailable(network);
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        C24750yX.A0G(network, 0);
        Iterator it = A02.iterator();
        while (it.hasNext()) {
            ((ConnectivityManager.NetworkCallback) it.next()).onLost(network);
        }
    }
}
