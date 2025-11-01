package p000X;

import com.facebook.messaging.encryptedbackups.nux.fragment.EbIntroFragment;

/* loaded from: classes6.dex */
public final class DMZ implements E9Q {
    public final /* synthetic */ EbIntroFragment A00;

    public DMZ(EbIntroFragment ebIntroFragment) {
        this.A00 = ebIntroFragment;
    }

    @Override // p000X.E9Q
    public void CG2() {
        EbIntroFragment ebIntroFragment = this.A00;
        AbstractC22357AkI.A0T(ebIntroFragment.A1q().A0B).A09("SETUP_EDUCATIONAL_SCREEN_GO_TO_PIN_SETUP_TAP");
        AbstractC22352AkD.A1M(EnumC26000CMu.A0s, ebIntroFragment);
    }

    @Override // p000X.E9Q
    public void CUl() {
        EbIntroFragment ebIntroFragment = this.A00;
        AbstractC22357AkI.A0T(ebIntroFragment.A1q().A0B).A07("SETUP_EDUCATIONAL_SCREEN_CANCEL_TAP");
        AbstractC22352AkD.A1M(EnumC26000CMu.A0X, ebIntroFragment);
    }
}
