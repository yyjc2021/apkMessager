package p000X;

import android.os.Looper;

/* loaded from: classes10.dex */
public final class RT9 implements Runnable {
    public static final String __redex_internal_original_name = "PhotoPostCaptureControllerImpl$onPreviewOutputListener$1$onPreviewOutputSizeChanged$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ OxR A02;

    public RT9(OxR oxR, int i, int i2) {
        this.A02 = oxR;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OxR oxR = this.A02;
        C53874Qhl c53874Qhl = oxR.A03;
        if (c53874Qhl.A09.isEmpty() && c53874Qhl.A0A.isEmpty()) {
            int i = this.A01;
            int i2 = this.A00;
            C53874Qhl c53874Qhl2 = oxR.A03;
            if (c53874Qhl2.A02.getLooper() == Looper.myLooper()) {
                c53874Qhl2.A01 = i;
                c53874Qhl2.A00 = i2;
            } else {
                c53874Qhl2.A02.post(new RTA(c53874Qhl2, i, i2));
            }
        }
        int i3 = this.A01;
        int i4 = this.A00;
        QEK qek = oxR.A02;
        if (c53874Qhl.A02.getLooper() == Looper.myLooper()) {
            C53874Qhl.A01(qek, c53874Qhl, i3, i4);
        } else {
            c53874Qhl.A02.post(new RUZ(qek, c53874Qhl, i3, i4));
        }
    }
}
