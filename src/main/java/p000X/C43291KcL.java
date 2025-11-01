package p000X;

import java.util.TimerTask;

/* renamed from: X.KcL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43291KcL extends TimerTask {
    public static final String __redex_internal_original_name = "MultimediaEditorLooperImpl$LooperTask";
    public final /* synthetic */ J56 A00;

    public C43291KcL(J56 j56) {
        this.A00 = j56;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        J56 j56 = this.A00;
        j56.A02.Csy(j56.A00, j56.A01);
    }
}
