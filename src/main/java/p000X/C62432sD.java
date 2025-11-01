package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.2sD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62432sD implements C46Z {

    /* renamed from: $t */
    public final int f163$t;
    public final Object A00;

    public C62432sD(Object obj, int i) {
        this.f163$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C46Z
    public void BxR() {
        if (this.f163$t != 0) {
            C1SL c1sl = (C1SL) this.A00;
            int i = c1sl.A01;
            if (i <= 5) {
                C1SL.A00(c1sl, "dgw_connected_", i);
                return;
            }
            return;
        }
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A08(contextA0H, null, 65552));
        C1T5 c1t5 = (C1T5) this.A00;
        C1T5.A02(fbUserSessionA08, c1t5.A0B, c1t5, null, null, 3, -1, -1, -1);
    }

    @Override // p000X.C46Z
    public void BxU() {
        if (this.f163$t != 0) {
            C1SL c1sl = (C1SL) this.A00;
            int i = c1sl.A01;
            if (i <= 5) {
                C1SL.A00(c1sl, "dgw_connecting_", i);
                return;
            }
            return;
        }
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A08(contextA0H, null, 65552));
        C1T5 c1t5 = (C1T5) this.A00;
        C1T5.A03(fbUserSessionA08, c1t5.A0B, c1t5, null, null, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 3);
    }

    @Override // p000X.C46Z
    public void C0r(Integer num, String str) {
        if (this.f163$t != 0) {
            C1SL c1sl = (C1SL) this.A00;
            int i = c1sl.A01;
            if (i <= 5) {
                C1SL.A00(c1sl, "dgw_disconnected_", i);
            }
            c1sl.A01++;
            return;
        }
        C24750yX.A0G(num, 1);
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A08(contextA0H, null, 65552));
        C1T5 c1t5 = (C1T5) this.A00;
        C1T5.A04(fbUserSessionA08, c1t5.A0B, c1t5, str, null, null, AbstractC41881sS.A00(num), null, null, 3, -1);
    }
}
