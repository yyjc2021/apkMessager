package p000X;

import android.content.Context;
import android.os.SystemClock;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.QXz */
/* loaded from: classes10.dex */
public final class C53699QXz {
    public static final C53699QXz A00 = new C53699QXz();

    public final C52886Pv8 A00(Context context, QWL qwl, InterfaceC55936Rsn... interfaceC55936RsnArr) {
        C24750yX.A0G(interfaceC55936RsnArr, 2);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        R7K r7k = new R7K(context, qwl, interfaceC55936RsnArr);
        long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos;
        Object obj = qwl.A00.get(QWL.A02);
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        C52870Puq c52870Puq = r7k.A03;
        Map map = c52870Puq.A02;
        map.clear();
        map.put("plugin_list_name", obj);
        ((InterfaceC56158Rwx) c52870Puq.A00(InterfaceC56158Rwx.A00)).C3e(map, jElapsedRealtimeNanos2);
        C52886Pv8 c52886Pv8 = new C52886Pv8();
        c52886Pv8.A00 = r7k;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52886Pv8;
    }
}
