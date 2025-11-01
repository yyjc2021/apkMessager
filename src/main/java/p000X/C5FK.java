package p000X;

import com.facebook.graphql.rtgql.sdk.RealtimeGraphQLSDKProvider;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.5FK */
/* loaded from: classes4.dex */
public final class C5FK {
    public final RealtimeGraphQLSDKProvider A00;
    public final ScheduledExecutorService A01;

    public C5FK() {
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) AbstractC272018e.A05(16417);
        this.A01 = scheduledExecutorService;
        this.A00 = new RealtimeGraphQLSDKProvider(scheduledExecutorService, null);
    }
}
