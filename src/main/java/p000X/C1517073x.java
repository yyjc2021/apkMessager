package p000X;

import com.facebook.xapp.messaging.composer.perf.event.PerformanceLoggingEvent;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.73x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1517073x extends PerformanceLoggingEvent {
    public final boolean A00;

    @NeverInline
    public C1517073x(C154997Lu c154997Lu) {
        super(c154997Lu);
        this.A00 = c154997Lu.A00;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public String BKa() {
        return "EndExpressionTrayLoadLoggingEvent";
    }
}
