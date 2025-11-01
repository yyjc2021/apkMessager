package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.payments.p2p.messenger.core.prefs.PaymentsPreferenceActivity;
import java.util.List;

/* renamed from: X.La9, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45225La9 extends AbstractC30612EWe {
    public final /* synthetic */ long A00;
    public final /* synthetic */ PaymentsPreferenceActivity A01;

    public C45225La9(PaymentsPreferenceActivity paymentsPreferenceActivity, long j) {
        this.A01 = paymentsPreferenceActivity;
        this.A00 = j;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        List list = (List) obj;
        PaymentsPreferenceActivity paymentsPreferenceActivity = this.A01;
        AbstractC44815L6u.A17(C45069LNm.A00(paymentsPreferenceActivity), C45075LNs.A05(C18M.A00(1962), "p2p_settings"), this.A00);
        if (list != null) {
            for (int i = 0; i < paymentsPreferenceActivity.A0F.size(); i++) {
                ((InterfaceC50557OYl) paymentsPreferenceActivity.A0F.get(i)).CCS(list.get(i));
            }
        }
        PaymentsPreferenceActivity.A06(paymentsPreferenceActivity, true);
        paymentsPreferenceActivity.A01.setVisibility(8);
        paymentsPreferenceActivity.A02.setVisibility(8);
        paymentsPreferenceActivity.A00.setVisibility(0);
        paymentsPreferenceActivity.A0B.setVisibility(8);
        if (paymentsPreferenceActivity.A0H) {
            paymentsPreferenceActivity.A0H = false;
            C95914eP.A07().A00().Beu("client_load_fbpayhubhome_success", AbstractC104534v3.A04(paymentsPreferenceActivity.A0E));
        }
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        PaymentsPreferenceActivity paymentsPreferenceActivity = this.A01;
        AbstractC44815L6u.A17(C45069LNm.A00(paymentsPreferenceActivity), C45075LNs.A05("p2p_settings_get_request_fail", "p2p_settings"), this.A00);
        C18960nH.A02(PaymentsPreferenceActivity.class, "Fetch of payment preference data failed.");
        if (C3K8.A01(serviceException) == EnumC37701k2.CONNECTION_FAILURE) {
            paymentsPreferenceActivity.A00.setVisibility(8);
            paymentsPreferenceActivity.A02.setVisibility(8);
            paymentsPreferenceActivity.A01.setVisibility(0);
            paymentsPreferenceActivity.A0B.setVisibility(8);
        } else {
            FbUserSession fbUserSession = paymentsPreferenceActivity.A03;
            AnonymousClass066.A00(fbUserSession);
            AbstractC48732NOf.A03(fbUserSession, paymentsPreferenceActivity);
        }
        for (int i = 0; i < paymentsPreferenceActivity.A0F.size(); i++) {
            ((InterfaceC50557OYl) paymentsPreferenceActivity.A0F.get(i)).CCS(null);
        }
    }
}
