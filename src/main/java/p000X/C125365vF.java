package p000X;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.5vF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C125365vF {
    public final ConcurrentHashMap A01 = new ConcurrentHashMap();
    public final ConcurrentHashMap A00 = new ConcurrentHashMap();

    public final int A00(Context context, int i) {
        int i2 = context.getResources().getConfiguration().uiMode & 48;
        ConcurrentHashMap concurrentHashMap = (i2 == 16 || i2 != 32) ? this.A01 : this.A00;
        Integer numValueOf = Integer.valueOf(i);
        Number number = (Number) concurrentHashMap.get(numValueOf);
        if (number != null) {
            return number.intValue();
        }
        int color = context.getColor(i);
        concurrentHashMap.put(numValueOf, Integer.valueOf(color));
        return color;
    }
}
