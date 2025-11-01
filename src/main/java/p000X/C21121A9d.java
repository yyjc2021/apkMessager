package p000X;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.A9d */
/* loaded from: classes5.dex */
public final class C21121A9d implements InterfaceC22086AfT {

    /* renamed from: $t */
    public final int f753$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C21121A9d(int i, Object obj, Object obj2, Object obj3) {
        this.f753$t = i;
        this.A00 = obj2;
        this.A01 = obj3;
        this.A02 = obj;
    }

    @Override // p000X.InterfaceC22086AfT
    public void onError(Throwable th) {
        if (this.f753$t == 0) {
            ((InterfaceC22086AfT) this.A02).onError(th);
            return;
        }
        C8EH c8eh = (C8EH) this.A00;
        c8eh.A0C.A01("stAEe");
        c8eh.release();
        c8eh.A0F.Bgm(new C9TU(th), "start_recording_audio_failed", "AudioRecordingTrack", "", "start", null, AbstractC165607oQ.A06(c8eh));
        ((InterfaceC55800Rpu) this.A01).C3H(new C9TU(th));
    }

    @Override // p000X.InterfaceC22086AfT
    public void onSuccess() {
        int i = this.f753$t;
        C8EH c8eh = (C8EH) this.A00;
        if (i == 0) {
            c8eh.A0C.A01("pATs");
            InterfaceC22229Ai7 interfaceC22229Ai7 = c8eh.A0F;
            interfaceC22229Ai7.Bgh("recording_prepare_audio_finished");
            interfaceC22229Ai7.Bgm(null, "prepare_recording_audio_finished", "AudioRecordingTrack", "", null, (HashMap) this.A01, AbstractC165607oQ.A06(c8eh));
            c8eh.A08 = true;
            c8eh.A09 = false;
            ((InterfaceC22086AfT) this.A02).onSuccess();
            return;
        }
        C8EJ c8ej = c8eh.A0C;
        c8ej.A01("stAEs");
        c8eh.A0K = false;
        C8EK c8ek = c8eh.A0E;
        c8ek.A01 = new AtomicBoolean(false);
        c8ej.A01("aoAP");
        c8eh.A0B.A7C(c8eh.A0A, c8eh.A01, c8eh.A02, new AFM(this, 1), c8ek);
    }
}
