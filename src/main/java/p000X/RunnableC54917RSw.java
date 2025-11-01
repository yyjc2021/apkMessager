package p000X;

import android.media.MediaCodec;
import android.os.Handler;

/* renamed from: X.RSw */
/* loaded from: classes10.dex */
public final class RunnableC54917RSw implements Runnable {
    public static final String __redex_internal_original_name = "AbstractAudioEncoder$2";
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ AbstractC54342R1p A01;
    public final /* synthetic */ InterfaceC22086AfT A02;

    public RunnableC54917RSw(Handler handler, AbstractC54342R1p abstractC54342R1p, InterfaceC22086AfT interfaceC22086AfT) {
        this.A01 = abstractC54342R1p;
        this.A02 = interfaceC22086AfT;
        this.A00 = handler;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC54342R1p abstractC54342R1p = this.A01;
        InterfaceC22086AfT interfaceC22086AfT = this.A02;
        Handler handler = this.A00;
        if (abstractC54342R1p.A08 != C0RG.A01) {
            QSe.A01(handler, interfaceC22086AfT, C18O.A0W("prepare() must be called before starting audio encoding. Current state is: ", AbstractC52930Pvs.A00(abstractC54342R1p.A08)));
            return;
        }
        try {
            MediaCodec mediaCodec = abstractC54342R1p.A01;
            if (mediaCodec == null) {
                QSe.A01(handler, interfaceC22086AfT, AnonymousClass001.A0P("Unexpected null MediaCodec during start"));
                return;
            }
            mediaCodec.start();
            abstractC54342R1p.A08 = C0RG.A0C;
            if (abstractC54342R1p instanceof C51653Ox4) {
                C51653Ox4 c51653Ox4 = (C51653Ox4) abstractC54342R1p;
                c51653Ox4.A03.post(c51653Ox4.A01);
            }
            QSe.A00(handler, interfaceC22086AfT);
        } catch (Exception e) {
            QSe.A01(handler, interfaceC22086AfT, e);
        }
    }
}
