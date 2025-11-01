package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.endtoend.EndToEnd;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.payments.p2p.awareness.PaymentAwarenessActivity;

/* renamed from: X.MXq */
/* loaded from: classes9.dex */
public final class C46949MXq {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;
    public InterfaceC12750aj A04;

    public Intent A00(Context context, Intent intent, FbUserSession fbUserSession, EnumC46592MHa enumC46592MHa) {
        if (!EndToEnd.isRunningEndToEndTest()) {
            C0M4 c0m4 = this.A01;
            if (!C18N.A1V(C1DO.A0A, AbstractC36439HSu.A0X(c0m4), 36312651414115722L)) {
                if (enumC46592MHa == null) {
                    enumC46592MHa = EnumC46592MHa.ORION_SEND;
                }
                if (!C18N.A1X(AbstractC36439HSu.A0X(c0m4), 36312651409397108L) && NOr.A04(this.A02) && ((C58342jQ) this.A00.get()).A0T(fbUserSession, new InterstitialTrigger(253, (String) null), C23874BPb.class) != null) {
                    Intent intentA0E = C18N.A0E(context, PaymentAwarenessActivity.class);
                    intentA0E.putExtra("payment_awareness_mode", enumC46592MHa);
                    intentA0E.putExtra(C18M.A00(36), (Parcelable) null);
                    intentA0E.putExtra("payment_awareness_post_nux_intent", intent);
                    return intentA0E;
                }
            }
        }
        return intent;
    }
}
