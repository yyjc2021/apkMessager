package p000X;

import com.facebook.xapp.messaging.composer.perf.event.PerformanceLoggingEvent;
import java.util.List;

/* renamed from: X.72n, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C72n extends PerformanceLoggingEvent {
    public final int A00;
    public final List A01;
    public final String A02;

    public C72n(C169207vY c169207vY) {
        super(c169207vY);
        List list = c169207vY.A01;
        if (list == null) {
            throw AnonymousClass001.A0O();
        }
        this.A01 = list;
        this.A00 = c169207vY.A00;
        this.A02 = "AddMessageRenderStartPointLoggingEvent";
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public String BKa() {
        return this.A02;
    }
}
