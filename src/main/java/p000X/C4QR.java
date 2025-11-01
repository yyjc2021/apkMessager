package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;

/* renamed from: X.4QR, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4QR extends AbstractC77993jo {
    public String A00;

    public C4QR() {
        super.A00 = C271818c.A00(131128);
    }

    @Override // p000X.AbstractC77993jo
    public C92124Sk A01() {
        C92124Sk c92124SkA01 = super.A01();
        if (c92124SkA01 != null && this.A00 != null) {
            ((LightweightQuickPerformanceLogger) super.A00.get()).markerAnnotate(c92124SkA01.A01, c92124SkA01.A00, "logging_id", this.A00);
        }
        return c92124SkA01;
    }
}
