package p000X;

import android.os.Handler;

/* loaded from: classes10.dex */
public final class RUY implements Runnable {
    public static final String __redex_internal_original_name = "AudioPipelineController$10";
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ C53937QjI A01;
    public final /* synthetic */ QEB A02;
    public final /* synthetic */ InterfaceC55800Rpu A03;

    public RUY(Handler handler, C53937QjI c53937QjI, QEB qeb, InterfaceC55800Rpu interfaceC55800Rpu) {
        this.A01 = c53937QjI;
        this.A02 = qeb;
        this.A03 = interfaceC55800Rpu;
        this.A00 = handler;
    }

    @Override // java.lang.Runnable
    public void run() {
        C53937QjI c53937QjI = this.A01;
        QEB qeb = this.A02;
        InterfaceC55800Rpu interfaceC55800Rpu = this.A03;
        Handler handler = this.A00;
        AbstractC50863Ofy.A1K(c53937QjI.A0G, "aAS");
        if (c53937QjI.A03 == null) {
            C53937QjI.A01(handler, new C51782P2n("Audio pipeline should not be null"), interfaceC55800Rpu, "addOutput");
            return;
        }
        c53937QjI.A0J.BfD("audio_pipeline_adding_output", "AudioPipelineController", null, AbstractC165607oQ.A06(c53937QjI));
        c53937QjI.A0E.A00 = qeb;
        c53937QjI.A03.startInput(new C54418R5a(1, handler, c53937QjI, interfaceC55800Rpu), c53937QjI.A09);
    }
}
