package p000X;

import com.facebook.common.perftest.DrawFrameLogger;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.Ics, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38948Ics extends C6ZA {
    public final /* synthetic */ C6SR A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C38948Ics(C6SR c6sr) {
        super(c6sr);
        this.A00 = c6sr;
    }

    @Override // p000X.C6ZA
    public void A00(int i) {
        super.A00(i);
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C40695JOm c40695JOm = (C40695JOm) c6sr.A35.get();
        if (i == 0) {
            DrawFrameLogger drawFrameLogger = c40695JOm.A00;
            if (AbstractC28351Dx.A01) {
                drawFrameLogger.A03 = false;
                drawFrameLogger.A01.Cok(drawFrameLogger.A02);
                return;
            }
            return;
        }
        if (i == 1 || i == 2) {
            DrawFrameLogger drawFrameLogger2 = c40695JOm.A00;
            if (drawFrameLogger2.A03 || !AbstractC28351Dx.A01) {
                return;
            }
            drawFrameLogger2.A00 = -1L;
            drawFrameLogger2.A03 = true;
            drawFrameLogger2.A01.Chx(drawFrameLogger2.A02);
        }
    }
}
