package p000X;

import com.facebook.xapp.messaging.composer.perf.event.PerformanceLoggingEvent;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.81c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1720281c extends PerformanceLoggingEvent {
    public final InterfaceC164647mX A00;

    @NeverInline
    public C1720281c(C1720181b c1720181b) {
        super(c1720181b);
        this.A00 = c1720181b.A00;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public String BKa() {
        return "MessageSentLoggingEvent";
    }
}
