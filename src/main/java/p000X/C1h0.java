package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionContactLoadEnd;
import com.facebook.messaging.tray.plugins.loader.closeconnections.TrayCloseConnectionsLoaderImpl;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.1h0 */
/* loaded from: classes2.dex */
public final class C1h0 {
    public final /* synthetic */ C35881gm A00;
    public final /* synthetic */ TrayCloseConnectionsLoaderImpl A01;

    public C1h0(C35881gm c35881gm, TrayCloseConnectionsLoaderImpl trayCloseConnectionsLoaderImpl) {
        this.A01 = trayCloseConnectionsLoaderImpl;
        this.A00 = c35881gm;
    }

    public void A00(List list) {
        TrayCloseConnectionsLoaderImpl trayCloseConnectionsLoaderImpl = this.A01;
        ((C56442fb) trayCloseConnectionsLoaderImpl.A03.A00.get()).A01 = true;
        C31941Xh c31941Xh = (C31941Xh) trayCloseConnectionsLoaderImpl.A01.A00.get();
        synchronized (c31941Xh) {
            C31941Xh.A01(c31941Xh, "close_connection_contact_load_end", "close_connection_contact_load_end");
        }
        InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
        int size = list.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap.put("close_connections_size", Integer.valueOf(size));
        interfaceC875945wA00.Cjl(new CloseConnectionContactLoadEnd("inbox_tray/close_connection_contact/load", "_end", linkedHashMap, linkedHashMap2, linkedHashMap3, AwakeTimeSinceBootClock.INSTANCE.now()));
        C1RX c1rx = (C1RX) trayCloseConnectionsLoaderImpl.A02.A00.get();
        int size2 = list.size();
        if (c1rx.A07) {
            c1rx.A0P("close_connections_count", size2);
            User user = (User) C273418w.A0D(c1rx.A0D);
            if (user != null) {
                c1rx.A0P("logged_in_user_friends_count", user.A0H);
            }
            c1rx.A0N("inbox_tray/close_connections/end");
        }
        if (list.isEmpty()) {
            return;
        }
        trayCloseConnectionsLoaderImpl.A05.set(true);
        C35881gm c35881gm = this.A00;
        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            User user2 = (User) it.next();
            C56452fc c56452fc = new C56452fc();
            c56452fc.A00(user2);
            arrayList.add(new C56462fd(c56452fc));
        }
        c35881gm.A00(arrayList, "CLOSECONNECTIONS");
    }
}
