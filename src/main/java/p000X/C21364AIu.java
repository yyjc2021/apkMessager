package p000X;

import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.composer.audio.recordcontrols.fragments.BaseRecordingControlsDialogFragment;
import com.facebook.xapp.messaging.composer.audio.recordcontrols.fragments.XappRecordingControlsDialogFragment;
import java.util.concurrent.TimeUnit;

/* renamed from: X.AIu */
/* loaded from: classes5.dex */
public final class C21364AIu implements InterfaceC22236AiG {
    public final /* synthetic */ XappRecordingControlsDialogFragment A00;

    public C21364AIu(XappRecordingControlsDialogFragment xappRecordingControlsDialogFragment) {
        this.A00 = xappRecordingControlsDialogFragment;
    }

    @Override // p000X.InterfaceC22236AiG
    public void Bqc() {
        C139046fF c139046fF = ((BaseRecordingControlsDialogFragment) this.A00).A00;
        if (c139046fF != null) {
            ((C209609xw) C273418w.A0D(c139046fF.A0B)).A02(true);
        }
    }

    @Override // p000X.InterfaceC22236AiG
    public void Bzj() {
    }

    @Override // p000X.InterfaceC22236AiG
    public void CJP() {
    }

    @Override // p000X.InterfaceC22236AiG
    public void CJR() {
        C139046fF c139046fF;
        InterfaceC22241AiL interfaceC22241AiL;
        XappRecordingControlsDialogFragment xappRecordingControlsDialogFragment = this.A00;
        MediaResource mediaResource = ((BaseRecordingControlsDialogFragment) xappRecordingControlsDialogFragment).A01;
        if (mediaResource == null || (c139046fF = ((BaseRecordingControlsDialogFragment) xappRecordingControlsDialogFragment).A00) == null || (interfaceC22241AiL = c139046fF.A08) == null) {
            return;
        }
        interfaceC22241AiL.D6o(mediaResource.A0a);
    }

    @Override // p000X.InterfaceC22236AiG
    public void CKK() {
        C54003QlR c54003QlR;
        C139046fF c139046fF;
        XappRecordingControlsDialogFragment xappRecordingControlsDialogFragment = this.A00;
        MediaResource mediaResource = ((BaseRecordingControlsDialogFragment) xappRecordingControlsDialogFragment).A01;
        if (mediaResource != null) {
            long j = mediaResource.A08;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long seconds = timeUnit.toSeconds(j);
            long seconds2 = timeUnit.toSeconds(xappRecordingControlsDialogFragment.A00);
            long j2 = xappRecordingControlsDialogFragment.A00;
            if (1 > j2 || j2 >= j) {
                InterfaceC22258Aie interfaceC22258Aie = ((BaseRecordingControlsDialogFragment) xappRecordingControlsDialogFragment).A02;
                if (interfaceC22258Aie != null) {
                    interfaceC22258Aie.Bgt(seconds);
                }
            } else {
                InterfaceC22258Aie interfaceC22258Aie2 = ((BaseRecordingControlsDialogFragment) xappRecordingControlsDialogFragment).A02;
                if (interfaceC22258Aie2 != null) {
                    interfaceC22258Aie2.Bgw(seconds2, seconds);
                }
            }
            C148256vi c148256vi = xappRecordingControlsDialogFragment.A08;
            if (c148256vi == null || (c54003QlR = c148256vi.A03) == null || (c139046fF = ((BaseRecordingControlsDialogFragment) xappRecordingControlsDialogFragment).A00) == null) {
                return;
            }
            c139046fF.A00(c54003QlR);
        }
    }

    @Override // p000X.InterfaceC22236AiG
    public void CQ8() {
        InterfaceC22258Aie interfaceC22258Aie = ((BaseRecordingControlsDialogFragment) this.A00).A02;
        if (interfaceC22258Aie != null) {
            interfaceC22258Aie.Bgv();
        }
    }

    @Override // p000X.InterfaceC22236AiG
    public void CQg() {
        InterfaceC22258Aie interfaceC22258Aie = ((BaseRecordingControlsDialogFragment) this.A00).A02;
        if (interfaceC22258Aie != null) {
            interfaceC22258Aie.Bgu();
        }
    }

    @Override // p000X.InterfaceC22236AiG
    public void CTJ() {
    }
}
