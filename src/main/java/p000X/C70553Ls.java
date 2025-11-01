package p000X;

import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3Ls */
/* loaded from: classes2.dex */
public final class C70553Ls {
    public static C28051Cd A00 = C18N.A0S(AbstractC28041Cc.A04, "analytics_counters/");

    @NeverInline
    public static C28051Cd A00(String str, String str2) {
        Preconditions.checkArgument(!AbstractC29281Ij.A0A(str2), "Should specify counters name");
        Preconditions.checkArgument(!AbstractC29281Ij.A0A(str), "Cannot handle null process name");
        return (C28051Cd) C18P.A0Q(A00, str, str2);
    }
}
