package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.1Uu */
/* loaded from: classes2.dex */
public final class C1Uu {
    public static final C1Uv A06 = new C1Uv();
    public static volatile C1Uu A07;
    public ConnectivityManager.NetworkCallback A00;
    public final ConnectivityManager A01;
    public final Context A03;
    public volatile Integer A05;
    public volatile C61642qt A04 = new C61642qt();
    public final CopyOnWriteArraySet A02 = new CopyOnWriteArraySet();

    public C1Uu(Context context) {
        this.A03 = context;
        Object systemService = context.getSystemService("connectivity");
        if (systemService == null) {
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            throw C0RU.createAndThrow();
        }
        this.A01 = (ConnectivityManager) systemService;
    }

    public static final void A00(NetworkCapabilities networkCapabilities, C1Uu c1Uu) {
        if (networkCapabilities != null) {
            c1Uu.A04.A06 = Boolean.valueOf(networkCapabilities.hasTransport(4));
            c1Uu.A04.A07 = Boolean.valueOf(networkCapabilities.hasTransport(1));
            c1Uu.A04.A00 = Boolean.valueOf(networkCapabilities.hasTransport(0));
            c1Uu.A04.A03 = Boolean.valueOf(!networkCapabilities.hasCapability(11));
            c1Uu.A04.A04 = Boolean.valueOf(networkCapabilities.hasCapability(16));
            c1Uu.A04.A02 = Boolean.valueOf(networkCapabilities.hasCapability(17));
            c1Uu.A04.A05 = Boolean.valueOf(!networkCapabilities.hasCapability(18));
            if (Build.VERSION.SDK_INT >= 31) {
                c1Uu.A04.A01 = Boolean.valueOf(networkCapabilities.hasCapability(29));
            }
            Integer num = c1Uu.A05;
            int iHashCode = c1Uu.A04.hashCode();
            if (num == null || num.intValue() != iHashCode) {
                c1Uu.A04.toString();
                Iterator it = c1Uu.A02.iterator();
                C24750yX.A0C(it);
                while (it.hasNext()) {
                    ((InterfaceC88434Ac) it.next()).CH6(c1Uu.A04);
                }
                c1Uu.A05 = Integer.valueOf(c1Uu.A04.hashCode());
            }
        }
    }
}
