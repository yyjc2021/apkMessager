package p000X;

import com.facebook.messaging.audio.playback.view.AudioPlayerWaveformBubbleView;
import com.facebook.messaging.composer.mediaclips.recordingcontrols.RecordingControlsDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.audio.waveforms.VoiceVisualizer;
import com.facebook.xapp.messaging.composer.audio.recordcontrols.fragments.BaseRecordingControlsDialogFragment;

/* renamed from: X.ABc */
/* loaded from: classes5.dex */
public final class C21172ABc implements InterfaceC22247AiR {
    public final /* synthetic */ RecordingControlsDialogFragment A00;

    public C21172ABc(RecordingControlsDialogFragment recordingControlsDialogFragment) {
        this.A00 = recordingControlsDialogFragment;
    }

    @Override // p000X.InterfaceC22247AiR
    public MediaResource Bpg(ThreadKey threadKey, MediaResource mediaResource) {
        return null;
    }

    @Override // p000X.InterfaceC22247AiR
    public void CKV() {
        InterfaceC22241AiL interfaceC22241AiL;
        RecordingControlsDialogFragment recordingControlsDialogFragment = this.A00;
        recordingControlsDialogFragment.A1e().A02(EnumC139026fD.A02);
        C139046fF c139046fF = ((BaseRecordingControlsDialogFragment) recordingControlsDialogFragment).A00;
        if (c139046fF == null || (interfaceC22241AiL = c139046fF.A08) == null) {
            return;
        }
        interfaceC22241AiL.CKV();
    }

    @Override // p000X.InterfaceC22247AiR
    public void CKe() {
        InterfaceC22241AiL interfaceC22241AiL;
        RecordingControlsDialogFragment recordingControlsDialogFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        C139046fF c139046fF = ((BaseRecordingControlsDialogFragment) recordingControlsDialogFragment).A00;
        if (c139046fF == null || (interfaceC22241AiL = c139046fF.A08) == null) {
            return;
        }
        interfaceC22241AiL.CKe();
    }

    @Override // p000X.InterfaceC22247AiR
    public void CKh() {
        InterfaceC22241AiL interfaceC22241AiL;
        RecordingControlsDialogFragment recordingControlsDialogFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        C139046fF c139046fF = ((BaseRecordingControlsDialogFragment) recordingControlsDialogFragment).A00;
        if (c139046fF == null || (interfaceC22241AiL = c139046fF.A08) == null) {
            return;
        }
        interfaceC22241AiL.CKh();
    }

    @Override // p000X.InterfaceC22247AiR
    public void CKi(long j, long j2) {
        RecordingControlsDialogFragment recordingControlsDialogFragment = this.A00;
        recordingControlsDialogFragment.A1f().A01(j, j2);
        C139046fF c139046fF = ((BaseRecordingControlsDialogFragment) recordingControlsDialogFragment).A00;
        if (c139046fF != null) {
            c139046fF.A01 = j;
            c139046fF.A00 = j2;
            InterfaceC22241AiL interfaceC22241AiL = c139046fF.A08;
            if (interfaceC22241AiL != null) {
                interfaceC22241AiL.D2y(j, j2);
            }
        }
    }

    @Override // p000X.InterfaceC22247AiR
    public void CKj() {
        InterfaceC22241AiL interfaceC22241AiL;
        RecordingControlsDialogFragment recordingControlsDialogFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        C139046fF c139046fF = ((BaseRecordingControlsDialogFragment) recordingControlsDialogFragment).A00;
        if (c139046fF == null || (interfaceC22241AiL = c139046fF.A08) == null) {
            return;
        }
        interfaceC22241AiL.CKj();
    }

    @Override // p000X.InterfaceC22247AiR
    public void CKo() {
        InterfaceC22241AiL interfaceC22241AiL;
        RecordingControlsDialogFragment recordingControlsDialogFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        C139046fF c139046fF = ((BaseRecordingControlsDialogFragment) recordingControlsDialogFragment).A00;
        if (c139046fF == null || (interfaceC22241AiL = c139046fF.A08) == null) {
            return;
        }
        interfaceC22241AiL.CKo();
    }

    @Override // p000X.InterfaceC22247AiR
    public void COP() {
        RecordingControlsDialogFragment recordingControlsDialogFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        A62 a62 = recordingControlsDialogFragment.A03;
        if (a62 != null) {
            a62.A06 = C0RG.A0C;
            A62.A01(a62);
        }
    }

    @Override // p000X.InterfaceC22247AiR
    public void COQ(MediaResource mediaResource) {
        InterfaceC22241AiL interfaceC22241AiL;
        RecordingControlsDialogFragment recordingControlsDialogFragment = this.A00;
        recordingControlsDialogFragment.A1f().A03(mediaResource, null);
        C139046fF c139046fF = ((BaseRecordingControlsDialogFragment) recordingControlsDialogFragment).A00;
        if (c139046fF != null && (interfaceC22241AiL = c139046fF.A08) != null) {
            interfaceC22241AiL.D6o(mediaResource.A0a);
        }
        if (recordingControlsDialogFragment.A1h(mediaResource)) {
            recordingControlsDialogFragment.A1e().A00();
        }
        ((BaseRecordingControlsDialogFragment) recordingControlsDialogFragment).A01 = mediaResource;
    }

    @Override // p000X.InterfaceC22247AiR
    public void D6n(double d) {
        InterfaceC22241AiL interfaceC22241AiL;
        RecordingControlsDialogFragment recordingControlsDialogFragment = this.A00;
        AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView = recordingControlsDialogFragment.A1f().A02;
        if (audioPlayerWaveformBubbleView != null) {
            VoiceVisualizer voiceVisualizer = audioPlayerWaveformBubbleView.A0F;
            voiceVisualizer.A0D.clear();
            voiceVisualizer.A02((float) AbstractC1520579m.A00(d));
        }
        C139046fF c139046fF = ((BaseRecordingControlsDialogFragment) recordingControlsDialogFragment).A00;
        if (c139046fF == null || (interfaceC22241AiL = c139046fF.A08) == null) {
            return;
        }
        interfaceC22241AiL.D6n(d);
    }

    @Override // p000X.InterfaceC22247AiR
    public void D9k(Throwable th) {
    }

    @Override // p000X.InterfaceC22247AiR
    public void DIs(long j) {
        A2I a2iA1f = this.A00.A1f();
        Long lValueOf = Long.valueOf(j);
        AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView = a2iA1f.A02;
        if (audioPlayerWaveformBubbleView != null) {
            audioPlayerWaveformBubbleView.A0F(AbstractC93754aD.A0A(lValueOf));
        }
    }
}
