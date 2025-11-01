package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.messaging.neue.nux.phoneconfirmation.ConfirmPhoneFragment;
import com.facebook.messaging.neue.nux.phoneconfirmation.RequestCodeFragment;
import com.facebook.messaging.phoneconfirmation.protocol.RequestConfirmationCodeParams;
import com.facebook.messaging.phoneconfirmation.protocol.ResponseConfirmationCodeParams;
import com.facebook.messaging.zombification.PhoneReconfirmationConfirmNumberFragment;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.HashMap;

/* renamed from: X.NrQ */
/* loaded from: classes9.dex */
public final class C49611NrQ implements HQ8 {

    /* renamed from: $t */
    public final int f2898$t;
    public final Object A00;

    public C49611NrQ(Object obj, int i) {
        this.f2898$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HQ8
    public void CJn() {
    }

    @Override // p000X.HQ8
    public void CPZ(ServiceException serviceException) {
        NMC nmc;
        FbUserSession fbUserSession;
        String str;
        String str2;
        HashMap mapA0n;
        ApiErrorResult apiErrorResultA0A;
        switch (this.f2898$t) {
            case 0:
                ConfirmPhoneFragment confirmPhoneFragment = (ConfirmPhoneFragment) this.A00;
                N3U n3u = confirmPhoneFragment.A07;
                AbstractC44814L6t.A1G(confirmPhoneFragment, n3u);
                n3u.A02(serviceException, "confirm_phone_request_code_result", RegularImmutableMap.A03);
                nmc = confirmPhoneFragment.A0O;
                fbUserSession = confirmPhoneFragment.A03;
                AnonymousClass066.A00(fbUserSession);
                str = "confirm_phone";
                str2 = "phone_confirmation_confirm_code_send_again_failure";
                mapA0n = AbstractC44815L6u.A0n(fbUserSession);
                break;
            case 1:
                MW0 mw0 = (MW0) this.A00;
                if (serviceException.errorCode == EnumC37701k2.API_ERROR) {
                    apiErrorResultA0A = AbstractC44811L6q.A0A(serviceException);
                    if (apiErrorResultA0A != null && apiErrorResultA0A.A00() == 3309) {
                        RequestCodeFragment requestCodeFragment = mw0.A08.A00;
                        RequestConfirmationCodeParams requestConfirmationCodeParams = requestCodeFragment.A04;
                        if (requestConfirmationCodeParams != null) {
                            RequestCodeFragment.A01(requestCodeFragment, requestConfirmationCodeParams);
                        }
                        requestCodeFragment.A1e("RequestCodeFragment.action_skip", "nux_phone_confirmation_auto_skip");
                    }
                } else {
                    apiErrorResultA0A = null;
                }
                RequestCodeFragment requestCodeFragment2 = mw0.A08.A00;
                MXK mxk = (MXK) requestCodeFragment2.A08.get();
                fbUserSession = requestCodeFragment2.A00;
                AnonymousClass066.A00(fbUserSession);
                RequestConfirmationCodeParams requestConfirmationCodeParams2 = requestCodeFragment2.A04;
                ImmutableMap.Builder builderA0O = C18O.A0O();
                mapA0n = AnonymousClass001.A0w();
                if (apiErrorResultA0A != null && apiErrorResultA0A.A00() == 3309) {
                    String string = Boolean.toString(true);
                    builderA0O.put("success", string);
                    builderA0O.put("request_code_already_verified", string);
                    String strValueOf = String.valueOf(true);
                    mapA0n.put("success", strValueOf);
                    mapA0n.put("already_verified", strValueOf);
                }
                if (requestConfirmationCodeParams2 != null && apiErrorResultA0A != null && apiErrorResultA0A.A00() == 3304) {
                    String str3 = requestConfirmationCodeParams2.A03;
                    String str4 = requestConfirmationCodeParams2.A04;
                    builderA0O.put("request_code_phone_number_used", str3);
                    builderA0O.put("request_code_country_code_used", str4);
                    mapA0n.put("phone_number", str3);
                    mapA0n.put("country_code", str4);
                }
                mxk.A01.A02(serviceException, "request_code_result", builderA0O.build());
                nmc = mxk.A02;
                str = "request_code";
                str2 = "phone_confirmation_request_code_failure";
                break;
            default:
                PhoneReconfirmationConfirmNumberFragment phoneReconfirmationConfirmNumberFragment = (PhoneReconfirmationConfirmNumberFragment) this.A00;
                NGg nGg = phoneReconfirmationConfirmNumberFragment.A09;
                C0CO.A02(phoneReconfirmationConfirmNumberFragment.A03);
                nGg.A01(serviceException, phoneReconfirmationConfirmNumberFragment.AYw(), "phone_reconfirmation_resend_code_result");
                return;
        }
        nmc.A01(fbUserSession, serviceException, str, str2, mapA0n);
    }

    @Override // p000X.HQ8
    public void CPa(ResponseConfirmationCodeParams responseConfirmationCodeParams) {
        switch (this.f2898$t) {
            case 0:
                ConfirmPhoneFragment confirmPhoneFragment = (ConfirmPhoneFragment) this.A00;
                N3U n3u = confirmPhoneFragment.A07;
                AbstractC44814L6t.A1G(confirmPhoneFragment, n3u);
                n3u.A04("confirm_phone_request_code_result", RegularImmutableMap.A03);
                confirmPhoneFragment.A0O.A04("confirm_phone", "phone_confirmation_confirm_code_send_again_success");
                confirmPhoneFragment.A01 = C18P.A0D(confirmPhoneFragment.A0J);
                break;
            case 1:
                MW0 mw0 = (MW0) this.A00;
                MXK mxk = mw0.A07;
                mxk.A01.A04("request_code_result", RegularImmutableMap.A03);
                mxk.A02.A04("request_code", "phone_confirmation_request_code_success");
                C0M4 c0m4 = mw0.A04;
                FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
                C28061Ce c28061Ce = C1DM.A5Q;
                if (!fbSharedPreferencesA0Q.BRj(c28061Ce)) {
                    AbstractC93754aD.A1A((InterfaceC17960lN) mw0.A03.get(), C18P.A0V(c0m4), c28061Ce);
                }
                RequestCodeFragment requestCodeFragment = mw0.A08.A00;
                RequestConfirmationCodeParams requestConfirmationCodeParams = requestCodeFragment.A04;
                if (requestConfirmationCodeParams != null) {
                    RequestCodeFragment.A01(requestCodeFragment, requestConfirmationCodeParams);
                }
                requestCodeFragment.A1e("RequestCodeFragment.phone_confirm", "nux_phone_confirmation_request_code");
                break;
            default:
                PhoneReconfirmationConfirmNumberFragment phoneReconfirmationConfirmNumberFragment = (PhoneReconfirmationConfirmNumberFragment) this.A00;
                phoneReconfirmationConfirmNumberFragment.A0B.A02();
                NGg nGg = phoneReconfirmationConfirmNumberFragment.A09;
                C0CO.A02(phoneReconfirmationConfirmNumberFragment.A03);
                nGg.A04(phoneReconfirmationConfirmNumberFragment.AYw(), "phone_reconfirmation_resend_code_result", null);
                break;
        }
    }
}
