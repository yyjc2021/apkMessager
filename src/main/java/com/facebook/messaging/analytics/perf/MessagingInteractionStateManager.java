package com.facebook.messaging.analytics.perf;

import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import p000X.AnonymousClass033;
import p000X.C272118f;

/* loaded from: classes4.dex */
public final class MessagingInteractionStateManager {
    public final AnonymousClass033 A00 = new AnonymousClass033(10);
    public final QuickPerformanceLogger A01 = (QuickPerformanceLogger) C272118f.A01(16494);

    @NeverInline
    public static final void A00(MessagingInteractionStateManager messagingInteractionStateManager, int i, int i2) {
        long j = (i2 & KeyPairVersion.UINT32MAX) | (i << 32);
        AnonymousClass033 anonymousClass033 = messagingInteractionStateManager.A00;
        synchronized (anonymousClass033) {
            anonymousClass033.A0D(j, true);
        }
    }

    public final void A01(int i, int i2, short s) {
        AnonymousClass033 anonymousClass033 = this.A00;
        synchronized (anonymousClass033) {
            anonymousClass033.A0B((i2 & KeyPairVersion.UINT32MAX) | (i << 32));
        }
        this.A01.markerEnd(i, i2, s);
    }
}
