package p000X;

import android.os.Handler;
import com.facebook.cameracore.audiograph.AudioPipelineImpl;

/* loaded from: classes10.dex */
public final class RVX implements Runnable {
    public static final String __redex_internal_original_name = "AudioPipelineController$6";
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ Handler A01;
    public final /* synthetic */ InterfaceC21926Ack A02;
    public final /* synthetic */ A54 A03;
    public final /* synthetic */ C53937QjI A04;
    public final /* synthetic */ InterfaceC55800Rpu A05;

    public RVX(Handler handler, Handler handler2, InterfaceC21926Ack interfaceC21926Ack, A54 a54, C53937QjI c53937QjI, InterfaceC55800Rpu interfaceC55800Rpu) {
        this.A04 = c53937QjI;
        this.A03 = a54;
        this.A02 = interfaceC21926Ack;
        this.A00 = handler;
        this.A05 = interfaceC55800Rpu;
        this.A01 = handler2;
    }

    @Override // java.lang.Runnable
    public void run() {
        C53937QjI c53937QjI = this.A04;
        A54 a54 = this.A03;
        InterfaceC21926Ack interfaceC21926Ack = this.A02;
        Handler handler = this.A00;
        InterfaceC55800Rpu interfaceC55800Rpu = this.A05;
        Handler handler2 = this.A01;
        AbstractC50863Ofy.A1K(c53937QjI.A0G, "prAS");
        AudioPipelineImpl audioPipelineImpl = c53937QjI.A03;
        if (audioPipelineImpl == null || !c53937QjI.A06) {
            C53937QjI.A01(handler2, new C51782P2n("Audio pipeline should not be null or not resumed"), interfaceC55800Rpu, "prepareRecorder");
        } else {
            audioPipelineImpl.prepareRecorder(a54, interfaceC21926Ack, handler, new C54418R5a(0, handler2, c53937QjI, interfaceC55800Rpu), handler2);
        }
    }
}
