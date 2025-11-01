package p000X;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;

/* renamed from: X.RSv */
/* loaded from: classes10.dex */
public final class RunnableC54916RSv implements Runnable {
    public static final String __redex_internal_original_name = "AbstractAudioEncoder$1";
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ AbstractC54342R1p A01;
    public final /* synthetic */ InterfaceC22086AfT A02;

    public RunnableC54916RSv(Handler handler, AbstractC54342R1p abstractC54342R1p, InterfaceC22086AfT interfaceC22086AfT) {
        this.A01 = abstractC54342R1p;
        this.A02 = interfaceC22086AfT;
        this.A00 = handler;
    }

    @Override // java.lang.Runnable
    public void run() {
        C51652Ox3 c51652Ox3;
        MediaCodec mediaCodec;
        AbstractC54342R1p abstractC54342R1p = this.A01;
        InterfaceC22086AfT interfaceC22086AfT = this.A02;
        Handler handler = this.A00;
        if (abstractC54342R1p.A08 != C0RG.A00) {
            QSe.A01(handler, interfaceC22086AfT, C18O.A0W("Must only call prepare() on a stopped AudioEncoder. Current state is: ", AbstractC52930Pvs.A00(abstractC54342R1p.A08)));
            return;
        }
        try {
            try {
                C201689hd c201689hd = abstractC54342R1p.A05;
                MediaFormat mediaFormatA0N = AbstractC50867Og2.A0N(c201689hd);
                int i = c201689hd.A00;
                if (i > 0) {
                    mediaFormatA0N.setInteger("max-input-size", i);
                }
                mediaFormatA0N.setInteger("pcm-encoding", c201689hd.A04);
                abstractC54342R1p.A01 = Q6H.A00(null, mediaFormatA0N, "audio/mp4a-latm");
            } catch (Exception e) {
                QSe.A01(handler, interfaceC22086AfT, e);
                return;
            }
        } catch (Exception unused) {
            C201689hd c201689hd2 = abstractC54342R1p.A05;
            MediaFormat mediaFormatA0N2 = AbstractC50867Og2.A0N(c201689hd2);
            mediaFormatA0N2.setInteger("max-input-size", 0);
            mediaFormatA0N2.setInteger("pcm-encoding", c201689hd2.A04);
            abstractC54342R1p.A01 = Q6H.A00(null, mediaFormatA0N2, "audio/mp4a-latm");
        }
        if (!(abstractC54342R1p instanceof C51653Ox4) && (mediaCodec = (c51652Ox3 = (C51652Ox3) abstractC54342R1p).A01) != null) {
            mediaCodec.setCallback(new C51343Or7(c51652Ox3), c51652Ox3.A03);
        }
        abstractC54342R1p.A08 = C0RG.A01;
        QSe.A00(handler, interfaceC22086AfT);
    }
}
