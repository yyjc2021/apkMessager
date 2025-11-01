package p000X;

import android.os.Handler;

/* renamed from: X.RPw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54845RPw implements Runnable {
    public static final String __redex_internal_original_name = "AudioPipelineController$9";
    public final /* synthetic */ C53937QjI A00;
    public final /* synthetic */ InterfaceC55800Rpu A01;

    public RunnableC54845RPw(C53937QjI c53937QjI, InterfaceC55800Rpu interfaceC55800Rpu) {
        this.A00 = c53937QjI;
        this.A01 = interfaceC55800Rpu;
    }

    @Override // java.lang.Runnable
    public void run() {
        RT2 rt2;
        C53937QjI c53937QjI = this.A00;
        InterfaceC55800Rpu interfaceC55800Rpu = this.A01;
        Handler handler = c53937QjI.A0A;
        C8EJ c8ej = c53937QjI.A0G.A05;
        c8ej.A01("pAS");
        if (c53937QjI.A04 == null || c53937QjI.A03 == null || !c53937QjI.A06) {
            rt2 = new RT2(0, "", interfaceC55800Rpu);
        } else {
            c53937QjI.A0J.BfD("audio_pipeline_pausing", "AudioPipelineController", null, AbstractC165607oQ.A06(c53937QjI));
            int iPause = c53937QjI.A03.pause();
            c53937QjI.A06 = false;
            c53937QjI.A04.A00();
            C125335vC c125335vC = c53937QjI.A00;
            if (c125335vC != null) {
                c53937QjI.A0H.A00(c125335vC);
                c53937QjI.A00 = null;
            }
            c8ej.A01("pAE");
            rt2 = new RT2(iPause, "Failed to pause audio pipeline.", interfaceC55800Rpu);
        }
        handler.post(rt2);
    }
}
