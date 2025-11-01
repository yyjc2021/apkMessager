package p000X;

import android.content.Context;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QY0 {
    public static final QY0 A00 = new QY0();

    public final R5T A00(Context context, QWL qwl, InterfaceC55936Rsn... interfaceC55936RsnArr) {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        QSt qSt = InterfaceC56153Rws.A00;
        Map map = qwl.A00;
        Boolean bool = (Boolean) map.get(qSt);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.putAll(map);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC93734aB.A1U(qSt, mapA0w, bool != null ? bool.booleanValue() : true);
        QWL qwl2 = new QWL();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        qwl2.A00 = mapA0w2;
        mapA0w2.putAll(mapA0w);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        R7K r7k = new R7K(context, qwl2, interfaceC55936RsnArr);
        R5T r5t = new R5T();
        r5t.A01 = r7k;
        r5t.A00 = new C53660QVo();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos;
        Object obj = map.get(QWL.A02);
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        C52870Puq c52870Puq = r7k.A03;
        Map map2 = c52870Puq.A02;
        map2.clear();
        map2.put("plugin_list_name", obj);
        ((InterfaceC56158Rwx) c52870Puq.A00(InterfaceC56158Rwx.A00)).C3e(map2, jElapsedRealtimeNanos2);
        return r5t;
    }
}
