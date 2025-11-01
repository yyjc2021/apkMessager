package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableCollection;
import java.util.function.Function;

/* loaded from: classes7.dex */
public final class HGU implements Function {

    /* renamed from: $t */
    public final int f2066$t;

    public HGU(int i) {
        this.f2066$t = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f2066$t) {
            case 0:
                CallerContext callerContext = F4u.A06;
                return ((ImmutableCollection) obj).stream();
            case 1:
                return ((ThreadSummary) obj).A0i;
            case 2:
                return obj;
            default:
                return null;
        }
    }
}
