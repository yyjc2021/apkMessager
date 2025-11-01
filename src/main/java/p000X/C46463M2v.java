package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.widget.titlebar.TitleBarButtonSpec;

/* renamed from: X.M2v, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46463M2v extends AbstractC40249J6m {

    /* renamed from: $t */
    public final int f2789$t;
    public final Object A00;

    public C46463M2v(Object obj, int i) {
        this.f2789$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC40249J6m
    public void A00(TitleBarButtonSpec titleBarButtonSpec) {
        switch (this.f2789$t) {
            case 0:
                throw AnonymousClass001.A0R("mFbPasswordEditText");
            case 1:
            case 2:
            default:
                LTD.A01((LTD) this.A00);
                return;
            case 3:
                LTA lta = (LTA) this.A00;
                lta.A01.C1P();
                PaymentsLoggingSessionData paymentsLoggingSessionData = lta.A03;
                if (paymentsLoggingSessionData != null) {
                    lta.A01.Bfj(paymentsLoggingSessionData, lta.A04, "save");
                    return;
                }
                return;
            case 4:
                C46908MVv c46908MVv = (C46908MVv) this.A00;
                if (c46908MVv.A09.A00 == 1) {
                    c46908MVv.A04.A07(c46908MVv.A06.AeC().cardFormAnalyticsParams.paymentsLoggingSessionData, "true", "disabled_save_button_clicked");
                }
                C47814Moh c47814Moh = c46908MVv.A05;
                if (c47814Moh != null) {
                    c47814Moh.A00.A02.A1a();
                    return;
                }
                return;
            case 5:
                C47821Moo c47821Moo = ((C48632NDi) this.A00).A00;
                if (c47821Moo != null) {
                    c47821Moo.A00.A02.A1X();
                    return;
                }
                return;
            case 6:
                LT9 lt9 = (LT9) this.A00;
                InterfaceC50556OYi interfaceC50556OYi = lt9.A01;
                FbUserSession fbUserSession = lt9.A00;
                AnonymousClass066.A00(fbUserSession);
                interfaceC50556OYi.CaG(fbUserSession);
                return;
        }
    }
}
