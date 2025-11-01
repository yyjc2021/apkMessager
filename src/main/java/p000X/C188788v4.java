package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.8v4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188788v4 {
    public final C17340kF A00 = new C17340kF(100);

    public final synchronized ImmutableMap A00(String str) {
        HashMap map;
        map = (HashMap) this.A00.A03(str);
        return map == null ? null : ImmutableMap.copyOf((Map) map);
    }
}
