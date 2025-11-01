package p000X;

import android.content.Context;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.9vN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C208459vN {
    public final String A00(Context context, C6CQ c6cq) {
        String strA0f;
        Long l = c6cq.A01;
        if (l == null) {
            strA0f = context.getString(2132024796);
        } else {
            strA0f = C18O.A0f(context, C0RB.A00(C18N.A0F(context), Integer.valueOf((int) l.longValue()), Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), true, true, false), 2132032757);
        }
        C24750yX.A0F(strA0f);
        return strA0f;
    }
}
