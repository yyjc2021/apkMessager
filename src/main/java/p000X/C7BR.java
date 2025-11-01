package p000X;

import android.content.Context;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.7BR, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7BR {
    public static final C7BR A00 = new C7BR();

    public static final String A00(Context context, int i) {
        if (i == 0) {
            return "";
        }
        return AbstractC10760Rg.A0b(C0RB.A00(C18N.A0F(context), Integer.valueOf(i), Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), true, true, false), context.getResources().getString(i == 1 ? 2132033236 : 2132033237), ' ');
    }

    public final String A01(Context context, int i) {
        if (i == 0) {
            return C18N.A0t(context, 2132031167);
        }
        String strA00 = A00(context, i);
        if (strA00.length() != 0) {
            return AbstractC10760Rg.A0k(context.getString(2132031167), " \u2022 ", strA00);
        }
        String string = context.getString(2132031167);
        C24750yX.A0F(string);
        return string;
    }
}
