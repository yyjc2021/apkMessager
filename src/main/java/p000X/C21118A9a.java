package p000X;

import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.A9a, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21118A9a implements InterfaceC22086AfT {

    /* renamed from: $t */
    public final int f752$t;
    public final Object A00;
    public final Object A01;

    public C21118A9a(Object obj, Object obj2, int i) {
        this.f752$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC22086AfT
    public void onError(Throwable th) throws InterruptedException {
        switch (this.f752$t) {
            case 0:
                ((CountDownLatch) this.A01).countDown();
                break;
            case 1:
                C8EH c8eh = (C8EH) this.A00;
                c8eh.A0C.A01("pAEe");
                C9TU c9tu = new C9TU(th);
                C21272AFb c21272AFb = c8eh.A05;
                if (c21272AFb != null) {
                    c9tu.A05(c21272AFb.A00());
                }
                c8eh.release();
                try {
                    c9tu.A04("supported_configs", A5R.A01(A5R.A02()));
                } catch (Exception unused) {
                }
                c8eh.A0F.Bgm(c9tu, "prepare_recording_audio_failed", "AudioRecordingTrack", "", AbstractC50862Ofx.A00(273), null, AbstractC165607oQ.A06(c8eh));
                ((InterfaceC22086AfT) this.A01).onError(th);
                break;
            default:
                ((C8E4) this.A00).A07(new AFZ((InterfaceC22086AfT) this.A01, th, 0));
                break;
        }
    }

    @Override // p000X.InterfaceC22086AfT
    public void onSuccess() {
        switch (this.f752$t) {
            case 0:
                ((CountDownLatch) this.A01).countDown();
                return;
            case 1:
                ((C8EH) this.A00).A0C.A01("pAEs");
                break;
            default:
                C8E4 c8e4 = (C8E4) this.A00;
                InterfaceC22174Ah2 interfaceC22174Ah2 = c8e4.A03;
                Map map = c8e4.A06;
                interfaceC22174Ah2.CiY(c8e4.A0A, c8e4.A04, map);
                C8E4.A03(c8e4, C0RG.A01);
                break;
        }
        ((InterfaceC22086AfT) this.A01).onSuccess();
    }
}
