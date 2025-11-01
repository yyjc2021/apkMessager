package p000X;

import com.facebook.xapp.messaging.composer.perf.event.PerformanceLoggingEvent;

/* renamed from: X.72m */
/* loaded from: classes4.dex */
public final class C1513872m extends PerformanceLoggingEvent {
    public boolean A00;
    public final int A01;
    public final long A02;
    public final Boolean A03;
    public final Long A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final boolean A08;
    public final String A09;

    public C1513872m(AnonymousClass813 anonymousClass813) {
        super(anonymousClass813);
        String str = anonymousClass813.A05;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A07 = str;
        String str2 = anonymousClass813.A04;
        if (str2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A06 = str2;
        this.A00 = anonymousClass813.A07;
        this.A01 = anonymousClass813.A00;
        this.A02 = anonymousClass813.A01;
        this.A08 = anonymousClass813.A06;
        this.A04 = anonymousClass813.A02;
        this.A05 = anonymousClass813.A03;
        this.A03 = Boolean.valueOf(anonymousClass813.A08);
        this.A09 = "StartSendMessageLoggingEvent";
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public String BKa() {
        return this.A09;
    }
}
