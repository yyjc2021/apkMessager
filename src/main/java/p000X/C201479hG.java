package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.state.gen.State;
import com.facebook.rtc.interfaces.RtcCallStartParams;

/* renamed from: X.9hG */
/* loaded from: classes5.dex */
public final class C201479hG {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    public final void A00() {
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC93744aC.A0f(this.A00, 65552));
        C206989rq c206989rq = (C206989rq) C273418w.A0D(this.A03);
        C24750yX.A0G(fbUserSessionA08, 0);
        Intent intentA03 = ((C122035or) C273418w.A0D(c206989rq.A01)).A03();
        intentA03.setFlags(268435456);
        intentA03.putExtra("trigger", "voip_incall");
        intentA03.putExtra(C18M.A00(12), EnumC28021Bz.A24.toString());
        RtcCallStartParams rtcCallStartParams = ((C40531pn) ((C49W) C1C7.A05(fbUserSessionA08, 65713))).A08;
        if (!AbstractC29281Ij.A0C(rtcCallStartParams != null ? rtcCallStartParams.A0H : "", "chat_head_button", "chat_video_button", "outgoing_missed_admin_message_chat_heads", "page_outgoing_missed_admin_message_chat_heads")) {
            intentA03.putExtra(AbstractC76793hO.A00(40), false);
        }
        AbstractC10200Or.A09(c206989rq.A00, intentA03);
    }

    public final void A01(FbUserSession fbUserSession, C80113nm c80113nm, AbstractC198779aH abstractC198779aH) {
        ThreadKey threadKey;
        C24750yX.A0I(fbUserSession, c80113nm);
        CallModel callModelA0i = AbstractC165637oT.A0i(c80113nm);
        Integer numValueOf = callModelA0i != null ? Integer.valueOf(callModelA0i.inCallState) : null;
        State stateA0j = AbstractC165637oT.A0j(c80113nm);
        Integer numValueOf2 = stateA0j != null ? Integer.valueOf(stateA0j.callState) : null;
        AbstractC191478zr abstractC191478zr = (AbstractC191478zr) AbstractC165607oQ.A0u(c80113nm).A00(AbstractC191478zr.class);
        if (abstractC191478zr == null || (threadKey = abstractC191478zr.A00) == null) {
            A00();
            C273418w.A06(this.A02).DBI("NavigationAction_navigateToThread", "No thread key for call");
        } else {
            C273418w.A0G(this.A03);
            C21071A1d.A02.A00(fbUserSession, threadKey, abstractC198779aH, numValueOf != null ? numValueOf.intValue() : 0, numValueOf2 != null ? numValueOf2.intValue() : -1);
        }
    }
}
