package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;

/* renamed from: X.DBb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class DialogInterfaceOnClickListenerC27864DBb implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1157$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public DialogInterfaceOnClickListenerC27864DBb(int i, long j, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1157$t = i;
        this.A03 = obj3;
        this.A00 = j;
        this.A01 = obj;
        this.A04 = obj2;
        this.A02 = obj4;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws NumberFormatException {
        switch (this.f1157$t) {
            case 0:
                GDW gdw = (GDW) AbstractC165617oR.A0o(this.A01);
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                Context contextA0C = AbstractC22353AkE.A0C(this.A04);
                long j = this.A00;
                gdw.A01(contextA0C, fbUserSession, j);
                ((C52742Wq) AbstractC165617oR.A0o(this.A03)).A0O(C24750yX.A07(AbstractC93754aD.A0y("is_hidden", false, C18N.A17("community_id", Long.valueOf(j)))));
                break;
            case 1:
                C27744D2f c27744D2f = (C27744D2f) AbstractC165617oR.A0o(this.A03);
                FbUserSession fbUserSession2 = (FbUserSession) this.A04;
                long j2 = this.A00;
                AbstractC22357AkI.A0S(c27744D2f.A00).A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(j2), null, null, null, "leave", "leave_community_dialog", "leave_community", "direct_add_disclosure_bottom_sheet", null, null));
                ((C48253My5) AbstractC272018e.A05(82422)).A00((Context) this.A02, fbUserSession2, (OWU) this.A01, 2132024664, j2);
                break;
            default:
                C27744D2f c27744D2f2 = (C27744D2f) AbstractC165617oR.A0o(this.A02);
                long j3 = this.A00;
                String strValueOf = String.valueOf(j3);
                AbstractC22357AkI.A0S(c27744D2f2.A00).A03(new CommunityMessagingLoggerModel(null, null, strValueOf, null, null, null, "report_and_leave", "leave_community_dialog", "report_and_leave_community", "direct_add_disclosure_bottom_sheet", null, null));
                Context context = (Context) this.A01;
                HRJ hrj = (HRJ) C273318u.A05(context, 65696);
                ViewerContext viewerContext = (ViewerContext) C273318u.A05(context, 66264);
                C0X0 c0x0 = (C0X0) this.A04;
                ThreadSummary threadSummaryA0S = AbstractC22364AkP.A0S(j3);
                String str = viewerContext.mUserId;
                C24750yX.A0C(str);
                hrj.D9r(c0x0, EnumC113335Tj.A07, threadSummaryA0S, UserKey.A00(C18O.A0c(str)), EnumC113315Th.A0M, strValueOf);
                break;
        }
    }
}
