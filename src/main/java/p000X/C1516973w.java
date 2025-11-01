package p000X;

import com.facebook.xapp.messaging.composer.perf.event.PerformanceLoggingEvent;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.73w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1516973w extends PerformanceLoggingEvent {
    public final Integer A00;

    @NeverInline
    public C1516973w(C155007Lv c155007Lv) {
        super(c155007Lv);
        this.A00 = c155007Lv.A00;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public String BKa() {
        return "StartExpressionTrayLoadLoggingEvent";
    }
}
