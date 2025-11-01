package p000X;

import java.util.Map;

/* loaded from: classes5.dex */
public final class AFN implements InterfaceC55800Rpu {

    /* renamed from: $t */
    public final int f798$t;
    public final Object A00;
    public final Object A01;

    public AFN(Object obj, Object obj2, int i) {
        this.f798$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC55800Rpu
    public void C3H(AbstractC52316PkX abstractC52316PkX) throws InterruptedException {
        switch (this.f798$t) {
            case 0:
                C8EH c8eh = (C8EH) this.A00;
                c8eh.A0C.A01("pAPe");
                C21272AFb c21272AFb = c8eh.A05;
                if (c21272AFb != null) {
                    abstractC52316PkX.A05(c21272AFb.A00());
                }
                c8eh.release();
                try {
                    abstractC52316PkX.A04("supported_configs", A5R.A01(A5R.A02()));
                } catch (Exception unused) {
                }
                c8eh.A0F.Bgm(abstractC52316PkX, "prepare_recording_audio_failed", "AudioRecordingTrack", "", "prepareAudioPipeline", null, AbstractC165607oQ.A06(c8eh));
                ((InterfaceC22086AfT) this.A01).onError(abstractC52316PkX);
                break;
            case 1:
                C8EH c8eh2 = (C8EH) this.A00;
                c8eh2.A0C.A01("roAPe");
                c8eh2.release();
                Map mapAio = c8eh2.A0B.Aio();
                if (mapAio != null) {
                    abstractC52316PkX.A05(mapAio);
                }
                ((InterfaceC55800Rpu) this.A01).C3H(abstractC52316PkX);
                break;
            default:
                C8E4 c8e4 = (C8E4) this.A00;
                c8e4.A06(abstractC52316PkX);
                c8e4.A07((InterfaceC22013AeB) this.A01);
                break;
        }
    }

    @Override // p000X.InterfaceC55800Rpu
    public void onSuccess() {
        C9TU c9tu;
        switch (this.f798$t) {
            case 0:
                ((C8EH) this.A00).A0C.A01("pAPs");
                ((InterfaceC22086AfT) this.A01).onSuccess();
                break;
            case 1:
                C8EH c8eh = (C8EH) this.A00;
                c8eh.A0I = 1;
                C8EJ c8ej = c8eh.A0C;
                c8ej.A01("roAPs");
                if (c8eh.A03 == null) {
                    c8ej.A01("sAEn");
                    if (c8eh.A09) {
                        c9tu = null;
                    } else {
                        c9tu = new C9TU(22000, "mAudioEncoder is null while stopping");
                        c8eh.A0F.Bgm(c9tu, "stop_recording_audio_failed", "AudioRecordingTrack", "", "stop", null, AbstractC165607oQ.A06(c8eh));
                    }
                    c8eh.release();
                    InterfaceC55800Rpu interfaceC55800Rpu = (InterfaceC55800Rpu) this.A01;
                    if (c9tu == null) {
                        interfaceC55800Rpu.onSuccess();
                        break;
                    } else {
                        interfaceC55800Rpu.C3H(c9tu);
                        break;
                    }
                } else {
                    c8ej.A01("sAE");
                    c8eh.A03.DDC(c8eh.A0A, new A9Z(this, 0));
                    break;
                }
            case 2:
                C8E4 c8e4 = (C8E4) this.A00;
                c8e4.A00 = 2;
                c8e4.A04.A05(new R5X(c8e4, this.A01, 6));
                break;
            default:
                C8E4 c8e42 = (C8E4) this.A00;
                C8E4.A03(c8e42, C0RG.A0N);
                c8e42.A09.Bgh("recording_start_finished");
                if (c8e42.A08.BXU(114)) {
                    ((InterfaceC22013AeB) this.A01).C61();
                }
                InterfaceC22228Ai6 interfaceC22228Ai6 = c8e42.A0C;
                if (interfaceC22228Ai6 != null) {
                    c8e42.A07.post(new AU3(interfaceC22228Ai6, c8e42, interfaceC22228Ai6.now()));
                    break;
                }
                break;
        }
    }
}
