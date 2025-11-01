package p000X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.common.collect.ImmutableSet;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1si */
/* loaded from: classes2.dex */
public final class C42011si {
    public final Map A01 = new HashMap();
    public final C1EU A00 = (C1EU) AbstractC272018e.A05(65692);

    public static final void A00(ComponentName componentName, IBinder iBinder, C42011si c42011si) {
        C42021sj c42021sj;
        ImmutableSet<ServiceConnection> immutableSetA08;
        boolean zContains;
        synchronized (c42011si) {
            c42021sj = (C42021sj) c42011si.A01.get(componentName);
            if (c42021sj != null) {
                c42021sj.A00 = iBinder;
                immutableSetA08 = ImmutableSet.A08(c42021sj.A03);
            } else {
                immutableSetA08 = null;
            }
        }
        if (immutableSetA08 != null) {
            for (ServiceConnection serviceConnection : immutableSetA08) {
                if (c42021sj == null) {
                    throw AnonymousClass001.A0O();
                }
                synchronized (c42011si) {
                    zContains = c42021sj.A03.contains(serviceConnection);
                }
                if (zContains) {
                    if (iBinder != null) {
                        serviceConnection.onServiceConnected(componentName, iBinder);
                    } else {
                        serviceConnection.onServiceDisconnected(componentName);
                    }
                }
            }
        }
    }
}
