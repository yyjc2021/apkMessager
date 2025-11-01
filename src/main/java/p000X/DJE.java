package p000X;

import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.viewdata.viewstate.ViewState;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel;

/* loaded from: classes6.dex */
public final class DJE implements InterfaceC75733dX {

    /* renamed from: $t */
    public final int f1233$t;
    public final Object A00;

    public DJE(Object obj, int i) {
        this.f1233$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC75733dX
    public final void CLO() {
        switch (this.f1233$t) {
            case 0:
                HsmPinCodeRestoreFragment hsmPinCodeRestoreFragment = (HsmPinCodeRestoreFragment) this.A00;
                if (!hsmPinCodeRestoreFragment.A07) {
                    C25487BxP.A06(hsmPinCodeRestoreFragment.A1c().A0A, hsmPinCodeRestoreFragment.A0C, hsmPinCodeRestoreFragment.A1o().A0I);
                    hsmPinCodeRestoreFragment.A07 = true;
                }
                if (C24750yX.areEqual(hsmPinCodeRestoreFragment.A1o().A05.getValue(), ViewState.Loading.A00)) {
                    return;
                }
                HsmPinCodeRestoreFragment.A07(hsmPinCodeRestoreFragment);
                return;
            case 1:
                HsmPinCodeRestoreFragment hsmPinCodeRestoreFragment2 = (HsmPinCodeRestoreFragment) this.A00;
                C41681s6 c41681s6 = hsmPinCodeRestoreFragment2.A1c().A0A;
                C57162hE c57162hE = hsmPinCodeRestoreFragment2.A0C;
                C25487BxP.A06(c41681s6, c57162hE, hsmPinCodeRestoreFragment2.A1o().A0I);
                C52052Sj eventTrigger = C1GB.getEventTrigger(hsmPinCodeRestoreFragment2.A1c().A0A, -1401700402, c57162hE);
                if (eventTrigger != null) {
                    AbstractC165617oR.A1N(eventTrigger, new Ca5());
                }
                hsmPinCodeRestoreFragment2.A1c().A03 = null;
                return;
            case 2:
                HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment = (HsmPinCodeSetupBaseFragment) this.A00;
                if (!hsmPinCodeSetupBaseFragment.A0A) {
                    hsmPinCodeSetupBaseFragment.A0A = true;
                    C25487BxP.A06(hsmPinCodeSetupBaseFragment.A1c().A0A, hsmPinCodeSetupBaseFragment.A0B, hsmPinCodeSetupBaseFragment.A1p().A0G);
                }
                if (C27856DAm.A05(hsmPinCodeSetupBaseFragment)) {
                    return;
                }
                hsmPinCodeSetupBaseFragment.A21();
                return;
            default:
                EbOneTimeCodeRestoreFragment ebOneTimeCodeRestoreFragment = (EbOneTimeCodeRestoreFragment) this.A00;
                C41681s6 c41681s62 = ebOneTimeCodeRestoreFragment.A1c().A0A;
                C57162hE c57162hE2 = ebOneTimeCodeRestoreFragment.A07;
                EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel = ebOneTimeCodeRestoreFragment.A04;
                if (ebOneTimeCodeRestoreViewModel == null) {
                    AbstractC22352AkD.A14();
                    throw C0RU.createAndThrow();
                }
                C25487BxP.A06(c41681s62, c57162hE2, (CharSequence) ebOneTimeCodeRestoreViewModel.A0N.getValue());
                ebOneTimeCodeRestoreFragment.A1c().A03 = null;
                return;
        }
    }
}
