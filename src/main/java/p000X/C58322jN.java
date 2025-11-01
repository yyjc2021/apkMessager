package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.2jN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C58322jN {
    public int A00 = -1;
    public final Map A01 = new HashMap();

    @NeverInline
    public final synchronized int A00() {
        if (!A01()) {
            throw AnonymousClass001.A0P("Attempted to get unread count when cache is not initialized");
        }
        return this.A00;
    }

    public final synchronized boolean A01() {
        return this.A00 != -1;
    }
}
