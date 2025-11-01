package p000X;

import com.meta.p132vm.OpusRecorder;
import com.meta.p132vm.VoiceMessageRecorder;
import java.util.HashMap;

/* renamed from: X.Ogh */
/* loaded from: classes10.dex */
public final class C50903Ogh implements InterfaceC55945Rsy {
    public OpusRecorder A00;
    public VoiceMessageRecorder A01;
    public boolean A02;

    @Override // p000X.InterfaceC55945Rsy
    public HashMap Aad() {
        VoiceMessageRecorder voiceMessageRecorder;
        HashMap automosScores;
        return (!this.A02 || (voiceMessageRecorder = this.A01) == null || (automosScores = voiceMessageRecorder.getAutomosScores()) == null) ? AnonymousClass001.A0w() : automosScores;
    }

    @Override // p000X.InterfaceC55945Rsy
    public int Axy() {
        if (this.A02) {
            VoiceMessageRecorder voiceMessageRecorder = this.A01;
            if (voiceMessageRecorder != null) {
                return voiceMessageRecorder.getMaxAmplitude();
            }
            return 0;
        }
        OpusRecorder opusRecorder = this.A00;
        if (opusRecorder != null) {
            return opusRecorder.getMaxAmplitude();
        }
        return 0;
    }

    @Override // p000X.InterfaceC55945Rsy
    public void release() {
        OpusRecorder opusRecorder;
        if (this.A02 || (opusRecorder = this.A00) == null) {
            return;
        }
        opusRecorder.close();
    }

    @Override // p000X.InterfaceC55945Rsy
    public void start() {
        Integer numValueOf;
        if (!this.A02) {
            OpusRecorder opusRecorder = this.A00;
            if (opusRecorder != null) {
                opusRecorder.start();
                return;
            }
            return;
        }
        VoiceMessageRecorder voiceMessageRecorder = this.A01;
        if (voiceMessageRecorder != null) {
            int iStart = voiceMessageRecorder.start();
            numValueOf = Integer.valueOf(iStart);
            if (numValueOf != null && iStart == 0) {
                return;
            }
        } else {
            numValueOf = null;
        }
        throw AnonymousClass001.A0T(AnonymousClass001.A0Z(numValueOf, "Failed to start VoiceMessageRecorder, error code: ", AnonymousClass001.A0k()));
    }

    @Override // p000X.InterfaceC55945Rsy
    public void stop() {
        if (this.A02) {
            VoiceMessageRecorder voiceMessageRecorder = this.A01;
            if (C18O.A1Y(voiceMessageRecorder != null ? Boolean.valueOf(voiceMessageRecorder.pause()) : null, false)) {
                throw AnonymousClass001.A0T("Failed to pause VoiceMessageRecorder");
            }
        } else {
            OpusRecorder opusRecorder = this.A00;
            if (opusRecorder != null) {
                opusRecorder.pause();
            }
        }
    }
}
