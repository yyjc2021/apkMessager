package p000X;

import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.composer.audio.recordcontrols.fragments.BaseRecordingControlsDialogFragment;
import com.facebook.xapp.messaging.composer.audio.recordcontrols.fragments.XappRecordingControlsDialogFragment;
import java.util.concurrent.TimeUnit;

/* loaded from: classes5.dex */
public final class AMK implements InterfaceC22246AiQ {
    public final /* synthetic */ XappRecordingControlsDialogFragment A00;

    public AMK(XappRecordingControlsDialogFragment xappRecordingControlsDialogFragment) {
        this.A00 = xappRecordingControlsDialogFragment;
    }

    @Override // p000X.InterfaceC22246AiQ
    public void C8e() {
    }

    @Override // p000X.InterfaceC22246AiQ
    public void CD1() {
    }

    @Override // p000X.InterfaceC22246AiQ
    public void CJT(long j) {
        InterfaceC22241AiL interfaceC22241AiL;
        InterfaceC22258Aie interfaceC22258Aie;
        XappRecordingControlsDialogFragment xappRecordingControlsDialogFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        xappRecordingControlsDialogFragment.A00 = j;
        MediaResource mediaResource = ((BaseRecordingControlsDialogFragment) xappRecordingControlsDialogFragment).A01;
        if (mediaResource != null) {
            long j2 = mediaResource.A08;
            long seconds = TimeUnit.MILLISECONDS.toSeconds(j2);
            long seconds2 = TimeUnit.MILLISECONDS.toSeconds(xappRecordingControlsDialogFragment.A00);
            long j3 = xappRecordingControlsDialogFragment.A00;
            if (1 <= j3 && j3 < j2 && (interfaceC22258Aie = ((BaseRecordingControlsDialogFragment) xappRecordingControlsDialogFragment).A02) != null) {
                interfaceC22258Aie.Bgs(seconds2, seconds);
            }
            C139046fF c139046fF = ((BaseRecordingControlsDialogFragment) xappRecordingControlsDialogFragment).A00;
            if (c139046fF == null || (interfaceC22241AiL = c139046fF.A08) == null) {
                return;
            }
            interfaceC22241AiL.CKe();
        }
    }

    @Override // p000X.InterfaceC22246AiQ
    public void CKW() {
        InterfaceC22241AiL interfaceC22241AiL;
        C139046fF c139046fF = ((BaseRecordingControlsDialogFragment) this.A00).A00;
        if (c139046fF == null || (interfaceC22241AiL = c139046fF.A08) == null) {
            return;
        }
        interfaceC22241AiL.CKV();
    }

    @Override // p000X.InterfaceC22246AiQ
    public void CKX() {
        XappRecordingControlsDialogFragment xappRecordingControlsDialogFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        MediaResource mediaResource = ((BaseRecordingControlsDialogFragment) xappRecordingControlsDialogFragment).A01;
        if (mediaResource != null) {
            long j = mediaResource.A08;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            Long lValueOf = Long.valueOf(timeUnit.toSeconds(j));
            if (lValueOf != null) {
                long jLongValue = lValueOf.longValue();
                long seconds = timeUnit.toSeconds(xappRecordingControlsDialogFragment.A00);
                InterfaceC22258Aie interfaceC22258Aie = ((BaseRecordingControlsDialogFragment) xappRecordingControlsDialogFragment).A02;
                if (interfaceC22258Aie != null) {
                    MediaResource mediaResource2 = ((BaseRecordingControlsDialogFragment) xappRecordingControlsDialogFragment).A01;
                    interfaceC22258Aie.BgS(mediaResource2 != null ? mediaResource2.A0G : null, null, seconds, jLongValue);
                }
            }
        }
    }

    @Override // p000X.InterfaceC22246AiQ
    public void CKk() {
        InterfaceC22241AiL interfaceC22241AiL;
        C139046fF c139046fF = ((BaseRecordingControlsDialogFragment) this.A00).A00;
        if (c139046fF == null || (interfaceC22241AiL = c139046fF.A08) == null) {
            return;
        }
        interfaceC22241AiL.CKh();
    }

    @Override // p000X.InterfaceC22246AiQ
    public void CQi() {
        InterfaceC22241AiL interfaceC22241AiL;
        C54003QlR c54003QlR;
        XappRecordingControlsDialogFragment xappRecordingControlsDialogFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        C148256vi c148256vi = xappRecordingControlsDialogFragment.A08;
        if (c148256vi != null && (c54003QlR = c148256vi.A03) != null) {
            xappRecordingControlsDialogFragment.A1f().A01 = c54003QlR;
        }
        C139046fF c139046fF = ((BaseRecordingControlsDialogFragment) xappRecordingControlsDialogFragment).A00;
        if (c139046fF == null || (interfaceC22241AiL = c139046fF.A08) == null) {
            return;
        }
        interfaceC22241AiL.CKj();
    }

    @Override // p000X.InterfaceC22246AiQ
    public void CWC() {
        InterfaceC22241AiL interfaceC22241AiL;
        C54003QlR c54003QlR;
        XappRecordingControlsDialogFragment xappRecordingControlsDialogFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        C148256vi c148256vi = xappRecordingControlsDialogFragment.A08;
        if (c148256vi != null && (c54003QlR = c148256vi.A03) != null) {
            xappRecordingControlsDialogFragment.A1f().A01 = c54003QlR;
        }
        C139046fF c139046fF = ((BaseRecordingControlsDialogFragment) xappRecordingControlsDialogFragment).A00;
        if (c139046fF == null || (interfaceC22241AiL = c139046fF.A08) == null) {
            return;
        }
        interfaceC22241AiL.CKo();
    }

    @Override // p000X.InterfaceC22246AiQ
    public void CX6() {
    }

    @Override // p000X.InterfaceC22246AiQ
    public void CcM(long j, float f) {
        XappRecordingControlsDialogFragment xappRecordingControlsDialogFragment = this.A00;
        MediaResource mediaResource = ((BaseRecordingControlsDialogFragment) xappRecordingControlsDialogFragment).A01;
        Long lValueOf = mediaResource != null ? Long.valueOf(mediaResource.A08) : null;
        if (Float.valueOf(f).equals(Float.valueOf(100.0f))) {
            xappRecordingControlsDialogFragment.A1e().A02(EnumC139026fD.A02);
            xappRecordingControlsDialogFragment.A00 = 0L;
            if (lValueOf == null) {
                return;
            }
        } else {
            if (lValueOf == null) {
                return;
            }
            long jLongValue = lValueOf.longValue();
            xappRecordingControlsDialogFragment.A1f().A01(jLongValue - j, jLongValue);
        }
        long jLongValue2 = lValueOf.longValue();
        C139046fF c139046fF = ((BaseRecordingControlsDialogFragment) xappRecordingControlsDialogFragment).A00;
        if (c139046fF != null) {
            long j2 = xappRecordingControlsDialogFragment.A00;
            c139046fF.A01 = j2;
            c139046fF.A00 = jLongValue2;
            InterfaceC22241AiL interfaceC22241AiL = c139046fF.A08;
            if (interfaceC22241AiL != null) {
                interfaceC22241AiL.D2y(j2, jLongValue2);
            }
        }
    }

    @Override // p000X.InterfaceC22246AiQ
    public void CcP(double d) {
        InterfaceC22241AiL interfaceC22241AiL;
        C139046fF c139046fF = ((BaseRecordingControlsDialogFragment) this.A00).A00;
        if (c139046fF == null || (interfaceC22241AiL = c139046fF.A08) == null) {
            return;
        }
        interfaceC22241AiL.D6n(d);
    }
}
