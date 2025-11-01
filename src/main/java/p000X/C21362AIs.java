package p000X;

import com.facebook.messaging.composer.mediaclips.recordingcontrols.RecordingControlsDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.xapp.messaging.composer.audio.recordcontrols.fragments.BaseRecordingControlsDialogFragment;

/* renamed from: X.AIs */
/* loaded from: classes5.dex */
public final class C21362AIs implements InterfaceC22236AiG {
    public final /* synthetic */ RecordingControlsDialogFragment A00;

    public C21362AIs(RecordingControlsDialogFragment recordingControlsDialogFragment) {
        this.A00 = recordingControlsDialogFragment;
    }

    @Override // p000X.InterfaceC22236AiG
    public void Bqc() {
        RecordingControlsDialogFragment recordingControlsDialogFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        C139046fF c139046fF = ((BaseRecordingControlsDialogFragment) recordingControlsDialogFragment).A00;
        if (c139046fF != null) {
            ((C209609xw) C273418w.A0D(c139046fF.A0B)).A02(true);
        }
    }

    @Override // p000X.InterfaceC22236AiG
    public void Bzj() {
        RecordingControlsDialogFragment recordingControlsDialogFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        C205609pB c205609pB = recordingControlsDialogFragment.A02;
        if (c205609pB == null) {
            C24750yX.A0O("composerCallback");
            throw C0RU.createAndThrow();
        }
        c205609pB.A00.A08(true);
        A62 a62 = recordingControlsDialogFragment.A03;
        if (a62 != null) {
            A62.A03(a62, true);
        }
        recordingControlsDialogFragment.A10();
    }

    @Override // p000X.InterfaceC22236AiG
    public void CJP() {
        RecordingControlsDialogFragment recordingControlsDialogFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        A62 a62 = recordingControlsDialogFragment.A03;
        if (a62 != null) {
            a62.A05();
        }
    }

    @Override // p000X.InterfaceC22236AiG
    public void CJR() {
        RecordingControlsDialogFragment recordingControlsDialogFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        A62 a62 = recordingControlsDialogFragment.A03;
        if (a62 != null) {
            a62.A06 = C0RG.A0C;
            A62.A01(a62);
        }
    }

    @Override // p000X.InterfaceC22236AiG
    public void CKK() {
        RecordingControlsDialogFragment recordingControlsDialogFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        A62 a62 = recordingControlsDialogFragment.A03;
        if (a62 != null) {
            a62.A06();
        }
        A2I a2iA1f = recordingControlsDialogFragment.A1f();
        A62 a622 = recordingControlsDialogFragment.A03;
        if (a622 != null) {
            C207869ti c207869ti = a622.A00;
            if (c207869ti == null) {
                C24750yX.A0O("audioComposerPreviewer");
                throw C0RU.createAndThrow();
            }
            C54003QlR c54003QlR = c207869ti.A03;
            if (c54003QlR != null) {
                a2iA1f.A01 = c54003QlR;
                C139046fF c139046fF = ((BaseRecordingControlsDialogFragment) recordingControlsDialogFragment).A00;
                if (c139046fF != null) {
                    c139046fF.A00(c54003QlR);
                }
            }
        }
    }

    @Override // p000X.InterfaceC22236AiG
    public void CQ8() {
        RecordingControlsDialogFragment recordingControlsDialogFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        A62 a62 = recordingControlsDialogFragment.A03;
        if (a62 != null) {
            ((C133736Py) C273418w.A0D(a62.A09)).Bgv();
            A62.A03(a62, false);
            a62.A08();
        }
    }

    @Override // p000X.InterfaceC22236AiG
    public void CQg() {
        RecordingControlsDialogFragment recordingControlsDialogFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        A62 a62 = recordingControlsDialogFragment.A03;
        if (a62 != null) {
            a62.A05();
        }
        A62 a622 = recordingControlsDialogFragment.A03;
        if (a622 != null) {
            a622.A07();
        }
    }

    @Override // p000X.InterfaceC22236AiG
    public void CTJ() {
        RecordingControlsDialogFragment recordingControlsDialogFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        C205609pB c205609pB = recordingControlsDialogFragment.A02;
        if (c205609pB == null) {
            C24750yX.A0O("composerCallback");
            throw C0RU.createAndThrow();
        }
        c205609pB.A00.A08(false);
        A62 a62 = recordingControlsDialogFragment.A03;
        if (a62 != null) {
            C209609xw c209609xw = recordingControlsDialogFragment.A04;
            a62.A0A(c209609xw != null ? c209609xw.A00(recordingControlsDialogFragment.fbUserSession) : null);
        }
        recordingControlsDialogFragment.A10();
    }
}
