package p000X;

import com.facebook.xapp.messaging.composer.perf.event.PerformanceLoggingEvent;

/* renamed from: X.72k, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C72k extends PerformanceLoggingEvent {
    public final String A00;
    public final String A01;
    public final boolean A02;

    public C72k(C170907yP c170907yP) {
        super(c170907yP);
        this.A01 = c170907yP.A01;
        this.A02 = c170907yP.A02;
        this.A00 = c170907yP.A00;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public String BKa() {
        return "EndSendMessageWithRenderedMediaLoggingEvent";
    }
}
