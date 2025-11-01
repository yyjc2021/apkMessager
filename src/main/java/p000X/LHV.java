package p000X;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class LHV extends ConnectivityManager.NetworkCallback {
    public static NetworkCapabilities A00;
    public static boolean A01;
    public static final LHV A02 = new LHV();
    public static final Object A03 = AnonymousClass001.A0S();
    public static final Map A04 = C18N.A10();

    public static final void A02() {
        A00 = null;
    }

    public static final void A03() {
        A01 = false;
    }

    public final L8D A04(ConnectivityManager connectivityManager, NetworkRequest networkRequest, Function1 function1) {
        NetworkCapabilities networkCapabilities;
        synchronized (A03) {
            Map map = A04;
            boolean zIsEmpty = map.isEmpty();
            map.put(function1, networkRequest);
            if (zIsEmpty) {
                C101804pE.A01();
                connectivityManager.registerDefaultNetworkCallback(this);
            }
            C101804pE.A01();
            if (A01) {
                networkCapabilities = A00;
            } else {
                networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                A00 = networkCapabilities;
                A01 = true;
            }
            function1.invoke(networkRequest.canBeSatisfiedBy(networkCapabilities) ? C111395Kh.A00 : new C45054LMv(7));
        }
        return new L8D(2, connectivityManager, function1, this);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        C24750yX.A0G(networkCapabilities, 1);
        C101804pE.A01();
        synchronized (A03) {
            A00 = networkCapabilities;
            Iterator itA12 = AnonymousClass001.A12(A04);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                ((Function1) entryA13.getKey()).invoke(((NetworkRequest) entryA13.getValue()).canBeSatisfiedBy(networkCapabilities) ? C111395Kh.A00 : new C45054LMv(7));
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        C101804pE.A01();
        synchronized (A03) {
            A00 = null;
            Iterator itA0v = C18O.A0v(A04);
            while (itA0v.hasNext()) {
                ((Function1) itA0v.next()).invoke(new C45054LMv(7));
            }
        }
    }
}
