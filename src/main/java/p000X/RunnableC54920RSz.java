package p000X;

import android.media.MediaCodec;
import android.os.Handler;
import com.google.common.base.Preconditions;

/* renamed from: X.RSz */
/* loaded from: classes10.dex */
public final class RunnableC54920RSz implements Runnable {
    public static final String __redex_internal_original_name = "AudioEncoderImpl$2";
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ C54343R1q A01;
    public final /* synthetic */ InterfaceC22086AfT A02;

    public RunnableC54920RSz(Handler handler, C54343R1q c54343R1q, InterfaceC22086AfT interfaceC22086AfT) {
        this.A01 = c54343R1q;
        this.A02 = interfaceC22086AfT;
        this.A00 = handler;
    }

    @Override // java.lang.Runnable
    public void run() {
        C54343R1q c54343R1q = this.A01;
        InterfaceC22086AfT interfaceC22086AfT = this.A02;
        Handler handler = this.A00;
        if (c54343R1q.A0B != C0RG.A01) {
            c54343R1q.A04.A01("stAEe");
            QSe.A01(handler, interfaceC22086AfT, C18O.A0W("prepare() must be called before starting audio encoding. Current state is: ", AbstractC52930Pvs.A00(c54343R1q.A0B)));
            return;
        }
        try {
            MediaCodec mediaCodec = c54343R1q.A01;
            Preconditions.checkNotNull(mediaCodec);
            mediaCodec.start();
            c54343R1q.A0B = C0RG.A0C;
            c54343R1q.A04.A01("stAEs");
            QSe.A00(handler, interfaceC22086AfT);
        } catch (Exception e) {
            c54343R1q.A04.A01("stAEe1");
            QSe.A01(handler, interfaceC22086AfT, e);
        }
    }
}
