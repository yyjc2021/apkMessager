package p000X;

/* loaded from: classes5.dex */
public final class A9Z implements InterfaceC22086AfT {

    /* renamed from: $t */
    public final int f751$t;
    public final Object A00;

    public A9Z(Object obj, int i) {
        this.f751$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC22086AfT
    public void onError(Throwable th) {
        if (this.f751$t == 0) {
            AFN afn = (AFN) this.A00;
            C8EH c8eh = (C8EH) afn.A00;
            c8eh.A0C.A01("sAEe");
            c8eh.release();
            ((InterfaceC55800Rpu) afn.A01).C3H(new C9TU(th));
            return;
        }
        C21122A9e c21122A9e = ((AFW) this.A00).A00;
        QSe.A01(c21122A9e.A00, c21122A9e.A01, th);
        InterfaceC22013AeB interfaceC22013AeB = c21122A9e.A03;
        if (interfaceC22013AeB != null) {
            interfaceC22013AeB.C61();
        }
    }

    @Override // p000X.InterfaceC22086AfT
    public void onSuccess() {
        if (this.f751$t != 0) {
            C21122A9e c21122A9e = ((AFW) this.A00).A00;
            QSe.A00(c21122A9e.A00, c21122A9e.A01);
            InterfaceC22013AeB interfaceC22013AeB = c21122A9e.A03;
            if (interfaceC22013AeB != null) {
                interfaceC22013AeB.C61();
                return;
            }
            return;
        }
        AFN afn = (AFN) this.A00;
        C8EH c8eh = (C8EH) afn.A00;
        c8eh.A0I = 2;
        c8eh.A0C.A01("sAEs");
        c8eh.release();
        InterfaceC22229Ai7 interfaceC22229Ai7 = c8eh.A0F;
        interfaceC22229Ai7.Bgh("recording_stop_audio_finished");
        interfaceC22229Ai7.Bgm(null, "stop_recording_audio_finished", "AudioRecordingTrack", "", null, null, AbstractC165607oQ.A06(c8eh));
        ((InterfaceC55800Rpu) afn.A01).onSuccess();
    }
}
