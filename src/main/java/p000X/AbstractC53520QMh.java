package p000X;

import android.media.MediaCodec;

/* renamed from: X.QMh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53520QMh {
    public final /* synthetic */ QZR A00;

    public AbstractC53520QMh(QZR qzr) {
        this.A00 = qzr;
    }

    public final void A00() {
        try {
            if (!(this instanceof P65)) {
                P64 p64 = (P64) this;
                MediaCodec mediaCodec = p64.A01;
                try {
                    mediaCodec.release();
                    return;
                } catch (Exception unused) {
                    Thread.sleep(p64.A00);
                    mediaCodec.release();
                    return;
                }
            }
            P65 p65 = (P65) this;
            switch (p65.f3119$t) {
                case 0:
                    InterfaceC56028RuZ interfaceC56028RuZ = (InterfaceC56028RuZ) p65.A00;
                    if (interfaceC56028RuZ != null) {
                        interfaceC56028RuZ.release();
                        break;
                    }
                    break;
                case 1:
                    InterfaceC56022RuS interfaceC56022RuS = (InterfaceC56022RuS) p65.A00;
                    if (interfaceC56022RuS != null) {
                        interfaceC56022RuS.release();
                        break;
                    }
                    break;
                default:
                    MediaCodec mediaCodec2 = (MediaCodec) p65.A00;
                    if (mediaCodec2 != null) {
                        mediaCodec2.release();
                        break;
                    }
                    break;
            }
        } catch (Throwable th) {
            QZR.A00(this.A00, th);
        }
    }
}
