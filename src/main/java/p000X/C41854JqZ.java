package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.quicklog.reliability.UserFlowLoggerImpl;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;

/* renamed from: X.JqZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41854JqZ {
    public long A00;
    public final UserFlowLogger A01;
    public final ImagineCreateParams A02;
    public final C0K4 A03;

    public C41854JqZ(ImagineCreateParams imagineCreateParams) {
        C24750yX.A0G(imagineCreateParams, 1);
        this.A02 = imagineCreateParams;
        C03b c03bA01 = AnonymousClass016.A01(C43572Khd.A00);
        this.A03 = c03bA01;
        this.A01 = new UserFlowLoggerImpl((QuickPerformanceLogger) c03bA01.getValue());
    }

    public static final void A00(C41854JqZ c41854JqZ, String str) {
        c41854JqZ.A01.flowMarkPoint(c41854JqZ.A00, str);
    }

    public static final void A01(C41854JqZ c41854JqZ, String str) {
        c41854JqZ.A01.flowEndCancel(c41854JqZ.A00, str);
        c41854JqZ.A00 = 0L;
    }
}
