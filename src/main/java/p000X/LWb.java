package p000X;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class LWb extends AbstractC90684La {
    public final FbUserSession A00;
    public final /* synthetic */ NOm A01;

    public LWb(FbUserSession fbUserSession, NOm nOm) {
        this.A01 = nOm;
        this.A00 = fbUserSession;
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK
    public void Bo3(Intent intent, Fragment fragment, int i, int i2) {
        MV9 mv9;
        String stringExtra;
        MV9 mv92;
        NEb nEb;
        AbstractC47941Mqs c46340Lx1;
        if (i == 131) {
            NOm nOm = this.A01;
            if (i2 != -1) {
                mv9 = nOm.A07;
                mv9.A04.A00();
                return;
            } else if (intent.getStringExtra("user_fingerprint_nonce") != null) {
                String stringExtra2 = intent.getStringExtra("user_fingerprint_nonce");
                nEb = nOm.A07.A04;
                c46340Lx1 = nOm.A0J.A06(stringExtra2) ? new C46340Lx1(MGQ.CLIENT_AUTH_TOKEN, stringExtra2) : new C46341Lx2(MGQ.FINGERPRINT, stringExtra2);
            } else {
                stringExtra = intent.getStringExtra("user_entered_pin");
                Preconditions.checkNotNull(stringExtra);
                mv92 = nOm.A07;
                nEb = mv92.A04;
                c46340Lx1 = new C46342Lx3(MGQ.PIN, stringExtra);
                Preconditions.checkArgument(AnonymousClass001.A1P(stringExtra.length(), 4));
            }
        } else {
            if (i != 5001 && i != 5002) {
                return;
            }
            NOm nOm2 = this.A01;
            FbUserSession fbUserSession = this.A00;
            if (i2 != -1) {
                NOm.A01(nOm2);
                mv9 = nOm2.A07;
                mv9.A04.A00();
                return;
            } else {
                if (intent.getStringExtra("user_fingerprint_nonce") != null) {
                    NOm.A02(nOm2, intent.getStringExtra("user_fingerprint_nonce"));
                    return;
                }
                NOm.A01(nOm2);
                stringExtra = intent.getStringExtra("user_entered_pin");
                Preconditions.checkNotNull(stringExtra);
                if (i == 5002) {
                    PaymentsFlowStep paymentsFlowStep = nOm2.A0J.A05() ? PaymentsFlowStep.A1l : PaymentsFlowStep.A0U;
                    NG5 ng5 = nOm2.A0E;
                    ng5.A00 = NG5.A00(C48074MtB.A03, new C46320Lwg(nOm2, paymentsFlowStep, 1), ng5, new O4L(fbUserSession, ng5, stringExtra), ng5.A00);
                }
                mv92 = nOm2.A07;
                nEb = mv92.A04;
                c46340Lx1 = new C46342Lx3(MGQ.PIN, stringExtra);
                Preconditions.checkArgument(AnonymousClass001.A1P(stringExtra.length(), 4));
            }
        }
        MGQ mgq = c46340Lx1.A00;
        C46349Lxf c46349Lxf = nEb.A00;
        c46349Lxf.A06.A00(mgq, c46340Lx1.A01);
        c46349Lxf.A0A.set(MG4.SUCCESS);
    }

    public boolean equals(Object obj) {
        return obj instanceof LWb;
    }

    public int hashCode() {
        return 0;
    }
}
