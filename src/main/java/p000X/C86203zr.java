package p000X;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.service.notification.StatusBarNotification;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.3zr */
/* loaded from: classes3.dex */
public final class C86203zr {
    public final C273418w A00;
    public final C273418w A01;
    public final Map A02;
    public final Map A03;
    public final Context A04;

    public C86203zr() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A04 = contextA00;
        this.A01 = C27791Ba.A00(contextA00, 131210);
        this.A00 = C273518x.A00(65725);
        Map mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        C24750yX.A0C(mapSynchronizedMap);
        this.A02 = mapSynchronizedMap;
        Map mapSynchronizedMap2 = Collections.synchronizedMap(new HashMap());
        C24750yX.A0C(mapSynchronizedMap2);
        this.A03 = mapSynchronizedMap2;
        try {
            C09U c09uA00 = C09T.A00(((NotificationManager) this.A01.A00.get()).getActiveNotifications());
            while (c09uA00.hasNext()) {
                StatusBarNotification statusBarNotification = (StatusBarNotification) c09uA00.next();
                Map map = this.A02;
                C86213zs c86213zs = new C86213zs(statusBarNotification.getId(), statusBarNotification.getTag());
                int id = statusBarNotification.getId();
                String tag = statusBarNotification.getTag();
                Notification notification = statusBarNotification.getNotification();
                C24750yX.A0C(notification);
                map.put(c86213zs, new C5JY(tag, id, notification));
            }
            this.A03.putAll(this.A02);
        } catch (RuntimeException e) {
            C18960nH.A0H("ActiveNotificationsTracker", AbstractC93724aA.A00(1177), e);
        }
    }

    public static final ArrayList A00(Map map) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        synchronized (map) {
            if (map.values().size() > 0) {
                Iterator itA0u = C18O.A0u(map);
                while (itA0u.hasNext()) {
                    arrayListA0t.add(itA0u.next());
                }
            }
        }
        return arrayListA0t;
    }

    public static final boolean A01(C86203zr c86203zr) {
        C0M4 c0m4 = c86203zr.A00.A00;
        return ((C1GO) c0m4.get()).A0I() || ((C1GO) c0m4.get()).A0E() == TriState.YES;
    }

    public final void A02(String str, int i) {
        this.A02.remove(new C86213zs(i, str));
        if (A01(this)) {
            this.A03.remove(new C86213zs(i, str));
        }
    }
}
