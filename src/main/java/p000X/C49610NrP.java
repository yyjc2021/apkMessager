package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.phoneconfirmation.protocol.PhoneNumberParam;
import com.facebook.messaging.phoneconfirmation.protocol.RequestConfirmationCodeParams;
import com.facebook.messaging.phoneconfirmation.protocol.ResponseConfirmationCodeParams;
import com.facebook.messaging.zombification.PhoneReconfirmationConfirmNumberFragment;
import com.facebook.messaging.zombification.PhoneReconfirmationRequestCodeFragment;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.NrP */
/* loaded from: classes9.dex */
public final class C49610NrP implements HQ8 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ PhoneReconfirmationRequestCodeFragment A01;

    public C49610NrP(FbUserSession fbUserSession, PhoneReconfirmationRequestCodeFragment phoneReconfirmationRequestCodeFragment) {
        this.A01 = phoneReconfirmationRequestCodeFragment;
        this.A00 = fbUserSession;
    }

    @Override // p000X.HQ8
    public void CJn() {
        this.A01.A07.A03("phone_reconfirmation_request_code_screen", "phone_reconfirmation_invalid_phone_number_event");
    }

    @Override // p000X.HQ8
    public void CPZ(ServiceException serviceException) {
        this.A01.A07.A01(serviceException, "phone_reconfirmation_request_code_screen", "phone_reconfirmation_request_code_result");
    }

    @Override // p000X.HQ8
    public void CPa(ResponseConfirmationCodeParams responseConfirmationCodeParams) {
        PhoneReconfirmationRequestCodeFragment phoneReconfirmationRequestCodeFragment = this.A01;
        RequestConfirmationCodeParams requestConfirmationCodeParams = responseConfirmationCodeParams.A02;
        ImmutableMap.Builder builderA0O = C18O.A0O();
        String str = requestConfirmationCodeParams.A04;
        builderA0O.put("country_code", str);
        String str2 = requestConfirmationCodeParams.A05;
        ImmutableMap immutableMapA16 = ECF.A16(builderA0O, "phone_number", str2);
        C18O.A0C().A05(phoneReconfirmationRequestCodeFragment);
        phoneReconfirmationRequestCodeFragment.A07.A04("phone_reconfirmation_request_code_screen", "phone_reconfirmation_request_code_result", immutableMapA16);
        String str3 = requestConfirmationCodeParams.A03;
        PhoneNumberParam phoneNumberParam = new PhoneNumberParam();
        phoneNumberParam.A02 = str2;
        phoneNumberParam.A00 = str3;
        phoneNumberParam.A01 = str;
        Bundle bundleA07 = ECG.A07();
        bundleA07.putParcelable("phone_number", phoneNumberParam);
        bundleA07.putBoolean("for_login_approvals", false);
        NEZ.A00(bundleA07, phoneReconfirmationRequestCodeFragment, PhoneReconfirmationConfirmNumberFragment.class);
    }
}
