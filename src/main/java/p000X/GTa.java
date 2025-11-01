package p000X;

import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.marketplace.meetingplan.deeplink.RemoveMeetingPlanActivity;

/* loaded from: classes7.dex */
public final class GTa implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1759$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public GTa(Object obj, Object obj2, String str, int i) {
        this.f1759$t = i;
        this.A00 = obj2;
        this.A01 = obj;
        this.A02 = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f1759$t) {
            case 0:
                FeedbackReportFragment feedbackReportFragment = (FeedbackReportFragment) this.A01;
                GQK gqk = feedbackReportFragment.A09;
                if (gqk == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                FbUserSession fbUserSession = feedbackReportFragment.A00;
                if (fbUserSession == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                GQK.A00(fbUserSession, gqk, (FLV) this.A00, this.A02);
                return;
            case 1:
                ((C135256Vv) ((C32884Fdy) this.A00).A01.get()).A03(C0RG.A0R, this.A02);
                break;
            case 2:
                C32884Fdy c32884Fdy = (C32884Fdy) this.A00;
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                String str = this.A02;
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "listing_id");
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, "MESSENGER_BANNER", "surface");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                C1O9.A02(fbUserSession2).A04(C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C31078Egh.class, "MarketplaceBannerArchiveMessagesMutation", null, "input", "fbandroid", 432744424, 96, 80573966L, 80573966L, false, true)));
                ((C135256Vv) c32884Fdy.A01.get()).A03(C0RG.A0S, str);
                break;
            default:
                RemoveMeetingPlanActivity removeMeetingPlanActivity = (RemoveMeetingPlanActivity) this.A00;
                String str2 = this.A02;
                FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                ((C32886Fe0) ECG.A0t(removeMeetingPlanActivity.A00)).A00(fbUserSession3, new Gm3(removeMeetingPlanActivity, fbUserSession3, removeMeetingPlanActivity), str2);
                return;
        }
        dialogInterface.dismiss();
    }
}
