package p000X;

import android.media.AudioRecord;
import android.os.Handler;

/* loaded from: classes5.dex */
public final class ATN implements Runnable {
    public static final String __redex_internal_original_name = "AudioRecorder$start$1";
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ A5g A01;
    public final /* synthetic */ InterfaceC55800Rpu A02;

    public ATN(Handler handler, A5g a5g, InterfaceC55800Rpu interfaceC55800Rpu) {
        this.A01 = a5g;
        this.A02 = interfaceC55800Rpu;
        this.A00 = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C51782P2n c51782P2n;
        C8EJ c8ej;
        AudioRecord audioRecord;
        A5g a5g = this.A01;
        InterfaceC55800Rpu interfaceC55800Rpu = this.A02;
        Handler handler = this.A00;
        synchronized (a5g) {
            if (a5g.A0F != C0RG.A01) {
                c51782P2n = new C51782P2n(22002, "prepare() must be called before starting audio recording.");
            } else {
                try {
                    c8ej = a5g.A0B;
                    c8ej.A01("stAR");
                    C209519xh c209519xhAW4 = a5g.A09.AW4();
                    if (c209519xhAW4 != null) {
                        long j = a5g.A00;
                        int i = a5g.A0A.A02;
                        c209519xhAW4.A0C = AbstractC93734aB.A07((((j / A5R.A00(i)) / Integer.bitCount(r11.A01)) * 1000000) / r11.A05);
                    }
                    a5g.A05 = false;
                    a5g.A02 = 0L;
                    a5g.A03 = 0L;
                    a5g.A01 = 0L;
                    a5g.A06 = false;
                    audioRecord = a5g.A04;
                } catch (Exception e) {
                    a5g.A0B.A01("stARe");
                    c51782P2n = new C51782P2n(22002, e);
                }
                if (audioRecord == null) {
                    throw AnonymousClass001.A0O();
                }
                audioRecord.startRecording();
                AudioRecord audioRecord2 = a5g.A04;
                C24750yX.A0F(audioRecord2);
                if (audioRecord2.getRecordingState() != 3) {
                    throw AnonymousClass001.A0P("Could not start audio recording");
                }
                c8ej.A01("stARs");
                a5g.A0F = C0RG.A0C;
                if (!a5g.A0E) {
                    a5g.A08.post(a5g.A0D);
                }
                AbstractC53611QSv.A01(interfaceC55800Rpu, handler);
            }
            A5g.A02(c51782P2n, a5g);
            AbstractC53611QSv.A00(handler, c51782P2n, interfaceC55800Rpu);
        }
    }
}
