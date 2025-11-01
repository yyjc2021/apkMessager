package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* loaded from: classes7.dex */
public final class Gw9 implements S2B {

    /* renamed from: $t */
    public final int f1941$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public Gw9(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1941$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = obj4;
        this.A03 = obj3;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        UserKey userKey;
        switch (this.f1941$t) {
            case 0:
                GQK gqk = (GQK) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                String strA1H = ECF.A1H((User) this.A03);
                FLV flv = (FLV) this.A01;
                FeedbackReportFragment feedbackReportFragment = gqk.A07;
                if (feedbackReportFragment == null) {
                    throw AnonymousClass001.A0O();
                }
                GQK.A00(fbUserSession, gqk, flv, strA1H);
                String str = feedbackReportFragment.A0V;
                if (str == null || (userKey = gqk.A0A) == null) {
                    return;
                }
                C135286Vy c135286Vy = gqk.A01;
                ThreadKey threadKey = gqk.A09;
                FRXParams fRXParams = gqk.A03;
                EnumC113335Tj enumC113335Tj = fRXParams.A00;
                C24750yX.A0C(enumC113335Tj);
                String str2 = userKey.f3830id;
                EnumC113315Th enumC113315Th = fRXParams.A09;
                C24750yX.A0C(enumC113315Th);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "frx_messenger_feedback_impersonation_evidence_submitted");
                if (!c62112rgA0A.isSampled() || threadKey == null) {
                    return;
                }
                c62112rgA0A.A7f("evidence_source", str);
                c62112rgA0A.A7f("impersonated_user_id", strA1H);
                AbstractC34432GRn.A03(c62112rgA0A, fbUserSession, enumC113335Tj, threadKey);
                c62112rgA0A.A5N("is_other_user_mo", C135286Vy.A00(fbUserSession, threadKey, str2));
                C135286Vy.A01(c62112rgA0A, fbUserSession, c135286Vy);
                AbstractC93734aB.A1M(c62112rgA0A, enumC113315Th.serverEntryPoint);
                c62112rgA0A.A6X("other_user_id", AbstractC34432GRn.A01(threadKey, str2));
                c62112rgA0A.Beo();
                return;
            case 1:
                ((InterfaceC36383HQi) this.A03).BPt((FbUserSession) this.A00, (BroadcastFlowMnetItem) this.A01);
                return;
            default:
                C24750yX.A0G(view, 0);
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                C35533Gtw c35533Gtw = (C35533Gtw) this.A02;
                AbstractC22355AkG.A0H(634).A12((ThreadKey) this.A03).A01(fbUserSession2, c35533Gtw.A02, "thread_settings_row");
                View.OnClickListener onClickListener = c35533Gtw.A01;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
        }
    }
}
