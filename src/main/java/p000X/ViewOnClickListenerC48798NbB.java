package p000X;

import android.content.Intent;
import android.net.Uri;
import android.preference.EditTextPreference;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.chrome.container.defaultchrome.DefaultBrowserLiteChrome;
import com.facebook.messaging.phoneconfirmation.protocol.PhoneNumberParam;
import com.facebook.messaging.phoneconfirmation.protocol.RequestConfirmationCodeParams;
import com.facebook.messaging.publicchats.plugins.threaddetails.fubssubscribesettingsrow.FubsSubscribeSettingsRow;
import com.facebook.messaging.zombification.PhoneReconfirmationConfirmNumberFragment;
import com.facebook.quicksilver.views.loading.QuicksilverCardlessLoadingView;
import java.util.HashMap;

/* renamed from: X.NbB */
/* loaded from: classes9.dex */
public final class ViewOnClickListenerC48798NbB implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2825$t;
    public final Object A00;
    public final String A01;

    public ViewOnClickListenerC48798NbB(String str, Object obj, int i) {
        this.f2825$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05;
        int i;
        switch (this.f2825$t) {
            case 0:
                iA05 = C0DX.A05(254952334);
                DefaultBrowserLiteChrome defaultBrowserLiteChrome = (DefaultBrowserLiteChrome) this.A00;
                if (defaultBrowserLiteChrome.A0H != null) {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("action", this.A01);
                    mapA0w.put("url", defaultBrowserLiteChrome.A0H.A0H());
                    defaultBrowserLiteChrome.A0C.A07(defaultBrowserLiteChrome.A03, mapA0w);
                    i = -1395848720;
                    break;
                } else {
                    i = 1607316613;
                    break;
                }
            case 1:
                iA05 = C0DX.A05(1963745022);
                if (view != null) {
                    C3Iq c3Iq = (C3Iq) this.A00;
                    AbstractC22357AkI.A0Q(c3Iq.A06).A0G(this.A01, false);
                    ((C53898QiE) c3Iq.A0C.getValue()).A02(false);
                }
                i = 1010498118;
                break;
            case 2:
                iA05 = C0DX.A05(1184339696);
                FubsSubscribeSettingsRow fubsSubscribeSettingsRow = (FubsSubscribeSettingsRow) this.A00;
                String str = this.A01;
                EnumC52255PjA enumC52255PjA = FubsSubscribeSettingsRow.A04;
                C24750yX.A0G(enumC52255PjA, 1);
                Uri.Builder builderBuildUpon = AbstractC93734aB.A0H(AbstractC10760Rg.A0k(C33651cP.A1C, "fubs_subscribe/", str)).buildUpon();
                String strA00 = AbstractC93724aA.A00(147);
                Uri uriA0A = AbstractC22356AkH.A0A(builderBuildUpon, strA00, enumC52255PjA.mValue);
                C24750yX.A0C(uriA0A);
                Uri uriA0A2 = AbstractC22356AkH.A0A(Uri.parse(AbstractC10760Rg.A0k("https://www.facebook.com/", str, AnonymousClass000.A00(164))).buildUpon(), strA00, enumC52255PjA.mValue);
                C24750yX.A0C(uriA0A2);
                FubsSubscribeSettingsRow.A00(EnumC46660MKm.A01, str);
                ((C45611zV) C273418w.A0D(fubsSubscribeSettingsRow.A02)).A0C(fubsSubscribeSettingsRow.A00, uriA0A, uriA0A2, fubsSubscribeSettingsRow.A01, C0RG.A0Z);
                i = -444053215;
                break;
            case 3:
                iA05 = C0DX.A05(-1198239912);
                PhoneReconfirmationConfirmNumberFragment phoneReconfirmationConfirmNumberFragment = (PhoneReconfirmationConfirmNumberFragment) this.A00;
                phoneReconfirmationConfirmNumberFragment.A09.A03(phoneReconfirmationConfirmNumberFragment.AYw(), "phone_reconfirmation_resend_code_submit");
                PhoneNumberParam phoneNumberParam = phoneReconfirmationConfirmNumberFragment.A07;
                RequestConfirmationCodeParams requestConfirmationCodeParamsA00 = RequestConfirmationCodeParams.A00(phoneNumberParam.A01, phoneNumberParam.A02, phoneNumberParam.A00, this.A01);
                GD0 gd0 = phoneReconfirmationConfirmNumberFragment.A06;
                FbUserSession fbUserSession = phoneReconfirmationConfirmNumberFragment.A03;
                C0CO.A02(fbUserSession);
                gd0.A02(fbUserSession, requestConfirmationCodeParamsA00);
                i = -1613676372;
                break;
            case 4:
                iA05 = C0DX.A05(1823271295);
                Intent intentA0D = AbstractC93734aB.A0D(C0C4.A04(this.A01));
                intentA0D.putExtra("fb_iab_click_source_intent_key", AbstractC27654CzP.A01(C0RG.A0B));
                intentA0D.setFlags(268435456);
                QuicksilverCardlessLoadingView quicksilverCardlessLoadingView = (QuicksilverCardlessLoadingView) this.A00;
                AbstractC36435HSq.A10(quicksilverCardlessLoadingView.A0D).A05().A0B(quicksilverCardlessLoadingView.getContext(), intentA0D);
                i = -1274605858;
                break;
            default:
                iA05 = C0DX.A05(1209206681);
                ((EditTextPreference) this.A00).getEditText().setText(this.A01);
                i = -1532447198;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
