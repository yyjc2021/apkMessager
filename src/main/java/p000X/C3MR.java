package p000X;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.3MR, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3MR {
    public static final C3MR A00 = new C3MR();

    public static final List A00() {
        ArrayList arrayListA0u;
        C30951Qo c30951Qo = C30951Qo.A01;
        if (!C30951Qo.A00) {
            return C17700kr.A00;
        }
        synchronized (c30951Qo) {
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            LinkedHashMap linkedHashMapA05 = C05A.A05(C30951Qo.A02, C30951Qo.A03);
            arrayListA0u = AnonymousClass001.A0u(linkedHashMapA05.size());
            Iterator itA10 = AnonymousClass001.A10(linkedHashMapA05);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                arrayListA0u.add(new C32r(AnonymousClass001.A01(((C03R) entryA13.getKey()).first), AnonymousClass001.A01(((C03R) entryA13.getKey()).second), jElapsedRealtimeNanos - AnonymousClass001.A07(entryA13.getValue()), 0));
            }
        }
        return arrayListA0u;
    }

    public static final void A01() {
        C30951Qo.A00 = true;
    }
}
