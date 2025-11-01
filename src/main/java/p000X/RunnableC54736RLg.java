package p000X;

import java.io.File;

/* renamed from: X.RLg */
/* loaded from: classes10.dex */
public final class RunnableC54736RLg implements Runnable {
    public static final String __redex_internal_original_name = "PostCaptureRecordingController$2$1";
    public final /* synthetic */ R3G A00;

    public RunnableC54736RLg(R3G r3g) {
        this.A00 = r3g;
    }

    @Override // java.lang.Runnable
    public void run() {
        R3G r3g = this.A00;
        C53876Qhn c53876Qhn = r3g.A02;
        C53455QIb c53455QIb = r3g.A01;
        QNZ qnz = c53455QIb.A01;
        File file = c53455QIb.A02;
        Integer num = c53876Qhn.A0G;
        if (num == C0RG.A0Y || num == C0RG.A0N || num == C0RG.A0C) {
            C53876Qhn.A02(c53876Qhn, new RQ9(new R2C(qnz, file, 1), c53876Qhn));
        }
        r3g.A03.A03 = null;
    }
}
