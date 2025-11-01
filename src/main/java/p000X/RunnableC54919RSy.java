package p000X;

import android.media.MediaFormat;
import android.os.Handler;

/* renamed from: X.RSy */
/* loaded from: classes10.dex */
public final class RunnableC54919RSy implements Runnable {
    public static final String __redex_internal_original_name = "AudioEncoderImpl$1";
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ C54343R1q A01;
    public final /* synthetic */ InterfaceC22086AfT A02;

    public RunnableC54919RSy(Handler handler, C54343R1q c54343R1q, InterfaceC22086AfT interfaceC22086AfT) {
        this.A01 = c54343R1q;
        this.A02 = interfaceC22086AfT;
        this.A00 = handler;
    }

    @Override // java.lang.Runnable
    public void run() {
        C54343R1q c54343R1q = this.A01;
        InterfaceC22086AfT interfaceC22086AfT = this.A02;
        Handler handler = this.A00;
        if (c54343R1q.A0B != C0RG.A00) {
            c54343R1q.A04.A01("pAEe");
            QSe.A01(handler, interfaceC22086AfT, C18O.A0W("Must only call prepare() on a stopped AudioEncoder. Current state is: ", AbstractC52930Pvs.A00(c54343R1q.A0B)));
            return;
        }
        try {
            C201689hd c201689hd = c54343R1q.A06;
            MediaFormat mediaFormatA0N = AbstractC50867Og2.A0N(c201689hd);
            int i = c201689hd.A00;
            if (i > 0) {
                mediaFormatA0N.setInteger("max-input-size", i);
            }
            mediaFormatA0N.setInteger("pcm-encoding", c201689hd.A04);
            c54343R1q.A01 = Q6H.A00(null, mediaFormatA0N, "audio/mp4a-latm");
        } catch (Exception unused) {
            C8EJ c8ej = c54343R1q.A04;
            c8ej.A01("pAEe1");
            try {
                C201689hd c201689hd2 = c54343R1q.A06;
                MediaFormat mediaFormatA0N2 = AbstractC50867Og2.A0N(c201689hd2);
                mediaFormatA0N2.setInteger("max-input-size", 0);
                mediaFormatA0N2.setInteger("pcm-encoding", c201689hd2.A04);
                c54343R1q.A01 = Q6H.A00(null, mediaFormatA0N2, "audio/mp4a-latm");
            } catch (Exception e) {
                c8ej.A01("pAEe2");
                QSe.A01(handler, interfaceC22086AfT, e);
                return;
            }
        }
        c54343R1q.A0B = C0RG.A01;
        c54343R1q.A04.A01("pAEs");
        QSe.A00(handler, interfaceC22086AfT);
    }
}
