package p000X;

import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5iv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC118975iv {
    public static final C28061Ce A00 = C1DM.A6u.A06("thread_limits/");

    @NeverInline
    public static final C28051Cd A00(String str, long j) {
        C4JC c4jcA06 = A00.A06(str).A06("/armadillo").A06(AbstractC10760Rg.A0N(Uri.encode(String.valueOf(j)), '/'));
        C24750yX.A0C(c4jcA06);
        return (C28051Cd) c4jcA06;
    }

    public static final C28051Cd A01(String str, long j) {
        C4JC c4jcA06 = A00.A06(str).A06("/open_threads").A06(AbstractC10760Rg.A0N(Uri.encode(String.valueOf(j)), '/'));
        C24750yX.A0C(c4jcA06);
        return (C28051Cd) c4jcA06;
    }
}
