package p000X;

import com.facebook.messaging.attachments.AudioAttachmentData;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;

/* renamed from: X.95e */
/* loaded from: classes5.dex */
public final class C1923995e implements E93 {
    public AudioAttachmentData A00;
    public InterfaceC22241AiL A01;
    public E93 A02;
    public boolean A03;
    public final InterfaceC22241AiL A04 = new InterfaceC22241AiL() { // from class: X.95g
        @Override // p000X.InterfaceC22241AiL
        public void CKV() {
            InterfaceC22241AiL interfaceC22241AiL = this.A00.A01;
            if (interfaceC22241AiL != null) {
                interfaceC22241AiL.CKV();
            }
        }

        @Override // p000X.InterfaceC22241AiL
        public void CKe() {
            InterfaceC22241AiL interfaceC22241AiL = this.A00.A01;
            if (interfaceC22241AiL != null) {
                interfaceC22241AiL.CKe();
            }
        }

        @Override // p000X.InterfaceC22241AiL
        public void CKh() {
        }

        @Override // p000X.InterfaceC22241AiL
        public void CKj() {
            InterfaceC22241AiL interfaceC22241AiL = this.A00.A01;
            if (interfaceC22241AiL != null) {
                interfaceC22241AiL.CKj();
            }
        }

        @Override // p000X.InterfaceC22241AiL
        public void CKo() {
            InterfaceC22241AiL interfaceC22241AiL = this.A00.A01;
            if (interfaceC22241AiL != null) {
                interfaceC22241AiL.CKo();
            }
        }

        @Override // p000X.InterfaceC22241AiL
        public void D2y(long j, long j2) {
            InterfaceC22241AiL interfaceC22241AiL = this.A00.A01;
            if (interfaceC22241AiL != null) {
                interfaceC22241AiL.D2y(j, j2);
            }
        }

        @Override // p000X.InterfaceC22241AiL
        public void D6n(double d) {
        }

        @Override // p000X.InterfaceC22241AiL
        public void D6o(WaveformData waveformData) {
        }

        @Override // p000X.InterfaceC22241AiL
        public void DFx(E93 e93) {
        }
    };

    public C1923995e(AudioAttachmentData audioAttachmentData) {
        this.A00 = audioAttachmentData;
    }

    @Override // p000X.E93
    public void Bqi() {
        this.A03 = true;
        E93 e93 = this.A02;
        if (e93 != null) {
            e93.Bqi();
            this.A02 = null;
        }
    }
}
