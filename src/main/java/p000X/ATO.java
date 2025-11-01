package p000X;

import android.media.AudioRecord;
import android.os.Handler;

/* loaded from: classes5.dex */
public final class ATO implements Runnable {
    public static final String __redex_internal_original_name = "AudioRecorder$stop$1$1";
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ A5g A01;
    public final /* synthetic */ InterfaceC55800Rpu A02;

    public ATO(Handler handler, A5g a5g, InterfaceC55800Rpu interfaceC55800Rpu) {
        this.A01 = a5g;
        this.A02 = interfaceC55800Rpu;
        this.A00 = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        A5g a5g = this.A01;
        InterfaceC55800Rpu interfaceC55800Rpu = this.A02;
        Handler handler = this.A00;
        synchronized (a5g) {
            C8EJ c8ej = a5g.A0B;
            c8ej.A01("sAR");
            a5g.A0F = C0RG.A00;
            AudioRecord audioRecord = a5g.A04;
            if (audioRecord != null) {
                audioRecord.release();
            }
            a5g.A04 = null;
            c8ej.A01("sARs");
            AbstractC53611QSv.A01(interfaceC55800Rpu, handler);
        }
    }
}
