package p000X;

import com.facebook.xapp.messaging.composer.perf.event.PerformanceLoggingEvent;
import java.util.List;

/* renamed from: X.72j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1513672j extends PerformanceLoggingEvent {
    public final List A00;
    public final String A01;

    public C1513672j(C171247z0 c171247z0) {
        super(c171247z0);
        List list = c171247z0.A00;
        if (list == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = list;
        this.A01 = "EndSendMessageLoggingEvent";
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public String BKa() {
        return this.A01;
    }
}
