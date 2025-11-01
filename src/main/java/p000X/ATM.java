package p000X;

import android.media.AudioRecord;
import android.os.Handler;

/* loaded from: classes5.dex */
public final class ATM implements Runnable {
    public static final String __redex_internal_original_name = "AudioRecorder$prepare$1";
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ A5g A01;
    public final /* synthetic */ InterfaceC55800Rpu A02;

    public ATM(Handler handler, A5g a5g, InterfaceC55800Rpu interfaceC55800Rpu) {
        this.A01 = a5g;
        this.A02 = interfaceC55800Rpu;
        this.A00 = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        A5g a5g = this.A01;
        InterfaceC55800Rpu interfaceC55800Rpu = this.A02;
        Handler handler = this.A00;
        if (a5g.A0F != C0RG.A00) {
            C51782P2n c51782P2n = new C51782P2n(22002, "Must only call prepare() on a stopped AudioRecorder.");
            A5g.A02(c51782P2n, a5g);
            AbstractC53611QSv.A00(handler, c51782P2n, interfaceC55800Rpu);
            return;
        }
        try {
            C8EJ c8ej = a5g.A0B;
            c8ej.A01("pAR");
            A54 a54 = a5g.A0A;
            AudioRecord audioRecord = new AudioRecord(5, a54.A05, a54.A01, a54.A02, a5g.A00);
            a5g.A04 = audioRecord;
            if (audioRecord.getState() == 0) {
                throw AnonymousClass001.A0P("Could not prepare audio recording");
            }
            c8ej.A01("pARs");
            a5g.A0F = C0RG.A01;
            AbstractC53611QSv.A01(interfaceC55800Rpu, handler);
        } catch (Exception e) {
            a5g.A0B.A01("pARe");
            C51782P2n c51782P2n2 = new C51782P2n(22002, e);
            A5g.A02(c51782P2n2, a5g);
            AbstractC53611QSv.A00(handler, c51782P2n2, interfaceC55800Rpu);
        }
    }
}
