package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: X.0wn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C24040wn {
    public static C24040wn A02;
    public final Map A00 = new WeakHashMap();
    public volatile InterfaceC24020wl A01 = new InterfaceC24020wl() { // from class: X.0wm
    };

    @NeverInline
    public static synchronized C24040wn A00() {
        C24040wn c24040wn;
        c24040wn = A02;
        if (c24040wn == null) {
            c24040wn = new C24040wn();
            A02 = c24040wn;
        }
        return c24040wn;
    }
}
