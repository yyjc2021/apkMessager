package p000X;

import android.os.Bundle;
import android.view.View;
import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.auth.protocol.InstagramUserInfo;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.phoneconfirmation.protocol.CheckConfirmationCodeParams;
import com.facebook.messaging.zombification.PhoneReconfirmationConfirmNumberFragment;
import com.facebook.widget.splitinput.SplitFieldCodeInputView;
import redex.C$StoreFenceHelper;

/* renamed from: X.O0w, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49844O0w implements InterfaceC44349KvC {
    public final /* synthetic */ PhoneReconfirmationConfirmNumberFragment A00;

    public C49844O0w(PhoneReconfirmationConfirmNumberFragment phoneReconfirmationConfirmNumberFragment) {
        this.A00 = phoneReconfirmationConfirmNumberFragment;
    }

    @Override // p000X.InterfaceC44349KvC
    public void Bov(String str) {
        PhoneReconfirmationConfirmNumberFragment phoneReconfirmationConfirmNumberFragment = this.A00;
        SplitFieldCodeInputView splitFieldCodeInputView = phoneReconfirmationConfirmNumberFragment.A0B;
        for (int i = 0; i < splitFieldCodeInputView.A02; i++) {
            ((View) splitFieldCodeInputView.A0A.get(i)).setEnabled(false);
        }
        if (phoneReconfirmationConfirmNumberFragment.A0D) {
            if (phoneReconfirmationConfirmNumberFragment.A04.A1T()) {
                return;
            }
            phoneReconfirmationConfirmNumberFragment.A09.A03(phoneReconfirmationConfirmNumberFragment.AYw(), "phone_reconfirmation_fb_auth_submit");
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("passwordCredentials", new PasswordCredentials(phoneReconfirmationConfirmNumberFragment.A0C, C0RG.A0P, str));
            LL8 ll8 = phoneReconfirmationConfirmNumberFragment.A04;
            FbUserSession fbUserSession = phoneReconfirmationConfirmNumberFragment.A03;
            C0CO.A02(fbUserSession);
            ll8.A1R(bundleA0G, fbUserSession, C18M.A00(163));
            return;
        }
        MSW msw = phoneReconfirmationConfirmNumberFragment.A05;
        FbUserSession fbUserSession2 = phoneReconfirmationConfirmNumberFragment.A03;
        C0CO.A02(fbUserSession2);
        String str2 = phoneReconfirmationConfirmNumberFragment.A07.A02;
        CheckConfirmationCodeParams checkConfirmationCodeParams = new CheckConfirmationCodeParams();
        checkConfirmationCodeParams.A02 = str;
        checkConfirmationCodeParams.A03 = str2;
        checkConfirmationCodeParams.A01 = null;
        checkConfirmationCodeParams.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (msw.A00.A1T()) {
            return;
        }
        Bundle bundleA0G2 = C18N.A0G();
        bundleA0G2.putParcelable(ECE.A00(451), checkConfirmationCodeParams);
        InstagramUserInfo instagramUserInfo = checkConfirmationCodeParams.A00;
        if (instagramUserInfo != null) {
            bundleA0G2.putParcelable("ig_user_info", instagramUserInfo);
        }
        msw.A00.A1R(bundleA0G2, fbUserSession2, C18M.A00(486));
        C47784MoC c47784MoC = msw.A01;
        if (c47784MoC != null) {
            PhoneReconfirmationConfirmNumberFragment phoneReconfirmationConfirmNumberFragment2 = c47784MoC.A00;
            phoneReconfirmationConfirmNumberFragment2.A09.A03(phoneReconfirmationConfirmNumberFragment2.AYw(), "phone_reconfirmation_send_code_submit");
        }
    }
}
