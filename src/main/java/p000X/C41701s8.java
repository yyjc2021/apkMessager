package p000X;

import android.content.res.Configuration;

/* renamed from: X.1s8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C41701s8 {
    public final synchronized AbstractC41691s7 A00(Configuration configuration) {
        AbstractC41691s7 c41711s9;
        C24750yX.A0G(configuration, 0);
        c41711s9 = AbstractC41691s7.latest;
        if (c41711s9 == null || !C24750yX.areEqual(c41711s9.A00, configuration)) {
            c41711s9 = new C41711s9(new Configuration(configuration));
            AbstractC41691s7.latest = c41711s9;
        }
        return c41711s9;
    }
}
