package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0cX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C13860cX {
    public static C13860cX A02;
    public C13830cU A00;
    public final ConcurrentHashMap A01 = new ConcurrentHashMap();

    @NeverInline
    public static synchronized C13860cX A00() {
        C13860cX c13860cX;
        c13860cX = A02;
        if (c13860cX == null) {
            c13860cX = new C13860cX();
            A02 = c13860cX;
        }
        return c13860cX;
    }
}
