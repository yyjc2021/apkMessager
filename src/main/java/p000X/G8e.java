package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyShareSheetModel;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyTopicModel;

/* loaded from: classes7.dex */
public final class G8e {
    public final C273418w A00 = AbstractC22354AkF.A0O();

    public final boolean A00(Context context, FbUserSession fbUserSession, G6C g6c, C35465Gsm c35465Gsm) {
        C24750yX.A0G(fbUserSession, 0);
        boolean zA1a = AbstractC22357AkI.A1a(c35465Gsm);
        InterfaceC36310HNl interfaceC36310HNl = g6c.A09;
        if (interfaceC36310HNl instanceof C35449GsT) {
            C24750yX.A0K(interfaceC36310HNl, "null cannot be cast to non-null type com.facebook.messaging.sharing.broadcastflow.model.rooms.BroadcastFlowSpeakeasySharePreviewModel");
            SpeakeasyShareSheetModel speakeasyShareSheetModel = ((C35449GsT) interfaceC36310HNl).A00;
            if (speakeasyShareSheetModel == null) {
                throw AnonymousClass001.A0O();
            }
            Long l = speakeasyShareSheetModel.A09;
            if (l != null && l.longValue() != 0) {
                SpeakeasyTopicModel speakeasyTopicModel = speakeasyShareSheetModel.A03;
                C24750yX.A0C(speakeasyTopicModel);
                GUU guu = new GUU(c35465Gsm, 10);
                C23061AwO c23061AwOA0Q = ECJ.A0Q(context, this.A00);
                c23061AwOA0Q.A0P(AbstractC10760Rg.A0b(speakeasyTopicModel.A01, speakeasyTopicModel.A02, ' '));
                c23061AwOA0Q.A05(2132033320);
                c23061AwOA0Q.A0C(null, 2132033351);
                c23061AwOA0Q.A03().setOnDismissListener(guu);
                return zA1a;
            }
        }
        return false;
    }
}
