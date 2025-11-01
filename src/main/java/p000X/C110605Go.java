package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;

/* renamed from: X.5Go, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110605Go {
    public final C0Js A00;
    public final HashMap A01;

    @NeverInline
    public C110605Go() {
        C0Js c0Js = (C0Js) C272118f.A01(65750);
        this.A01 = new HashMap();
        this.A00 = c0Js;
    }

    public synchronized boolean A00(String str) {
        long jNow = this.A00.now();
        HashMap map = this.A01;
        Long l = (Long) map.get(str);
        if (l != null && jNow - l.longValue() <= 3600000) {
            return true;
        }
        map.put(str, Long.valueOf(jNow));
        return false;
    }
}
