package com.facebook.messaging.encryptedbackups.restoreflow.fragment;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22363AkO;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29690Dwj;
import p000X.C77473il;
import p000X.CV2;
import p000X.DDF;
import p000X.EnumC22467Am7;
import p000X.InterfaceC50462OTv;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class EncryptedBackupsOtcFirstGreetingFragment extends EncryptedBackupsBaseFragment implements InterfaceC50462OTv {
    public CV2 A00;
    public final C0K4 A01 = C29690Dwj.A00(C0RG.A0C, this, 14);

    public static final void A08(EncryptedBackupsOtcFirstGreetingFragment encryptedBackupsOtcFirstGreetingFragment) {
        CV2 cv2 = encryptedBackupsOtcFirstGreetingFragment.A00;
        if (cv2 == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        AbstractC22356AkH.A0T(cv2.A03).A08("RESTORE_SKIP_CONFIRMATION_ALERT_SHOW");
        encryptedBackupsOtcFirstGreetingFragment.A1h();
        C23061AwO c23061AwOA0U = AbstractC22363AkO.A0U(encryptedBackupsOtcFirstGreetingFragment);
        DDF.A04(c23061AwOA0U, encryptedBackupsOtcFirstGreetingFragment, 89, 2132022134);
        DDF.A02(c23061AwOA0U, encryptedBackupsOtcFirstGreetingFragment, 90, 2132031742);
    }

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        FbUserSession fbUserSessionA02 = BaseFragment.A02(this, 164183);
        CV2 cv2 = new CV2();
        cv2.A00 = fbUserSessionA02;
        cv2.A01 = C273518x.A00(82183);
        cv2.A03 = AbstractC22354AkF.A0L();
        cv2.A04 = C273518x.A00(82226);
        cv2.A02 = C273318u.A00(67914);
        cv2.A05 = C29690Dwj.A00(C0RG.A0C, cv2, 38);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = cv2;
        boolean zA1n = A1n();
        AbstractC22356AkH.A0T(cv2.A03).A08("OTC_RESTORE_INTRO_SCREEN");
        if (((EnumC22467Am7) cv2.A05.getValue()).isHighFrictionRestore && zA1n) {
            AbstractC22356AkH.A0U(cv2.A02).A0J();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // p000X.InterfaceC50462OTv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bqr() {
        CV2 cv2 = this.A00;
        if (cv2 != null) {
            AbstractC22356AkH.A0T(cv2.A03).A08("OTC_RESTORE_INTRO_SCREEN_BACK_BUTTON_CLICK");
            if (this.mFragmentManager.A0T() <= 0) {
                boolean z = A1n() ? false : true;
                if (!z) {
                    CV2 cv22 = this.A00;
                    if (cv22 != null) {
                        if (((EnumC22467Am7) cv22.A05.getValue()).canShowSkip) {
                            A08(this);
                            return true;
                        }
                        CV2 cv23 = this.A00;
                        if (cv23 != null) {
                            ((C77473il) C273418w.A0D(cv23.A01)).A00();
                        }
                    }
                }
                return false;
            }
        }
        C24750yX.A0O("viewData");
        throw C0RU.createAndThrow();
    }
}
