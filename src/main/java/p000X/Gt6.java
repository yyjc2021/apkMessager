package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.business.share.model.MessengerPlatformExtensibleShareContentFields;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.PlatformExtensionShareIntentModel;
import java.util.concurrent.ExecutionException;

/* loaded from: classes7.dex */
public final class Gt6 implements HPS {
    public C1Ae A00;
    public C273418w A01;

    @Override // p000X.HPS
    public Class BH7() {
        return PlatformExtensionShareIntentModel.class;
    }

    @Override // p000X.HPS
    public /* bridge */ /* synthetic */ C34320GIa Bdp(BroadcastFlowIntentModel broadcastFlowIntentModel) {
        String str;
        String str2;
        Integer num;
        String str3;
        String str4;
        String str5;
        PlatformExtensionShareIntentModel platformExtensionShareIntentModel = (PlatformExtensionShareIntentModel) broadcastFlowIntentModel;
        C24750yX.A0G(platformExtensionShareIntentModel, 0);
        MessengerPlatformExtensibleShareContentFields messengerPlatformExtensibleShareContentFields = platformExtensionShareIntentModel.A00;
        Throwable e = null;
        if (messengerPlatformExtensibleShareContentFields != null) {
            String str6 = messengerPlatformExtensibleShareContentFields.A08;
            if ((str6 == null || str6.length() == 0) && !(((str = messengerPlatformExtensibleShareContentFields.A03) == null || str.length() == 0) && ((str2 = messengerPlatformExtensibleShareContentFields.A0B) == null || str2.length() == 0))) {
                try {
                    FbUserSession fbUserSessionA0A = ECJ.A0A(this.A00);
                    AbstractC165617oR.A19(this.A01, fbUserSessionA0A, 0);
                    C64352vo c64352voA00 = C64352vo.A00(31);
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, messengerPlatformExtensibleShareContentFields.A03, AbstractC165597oP.A00(148));
                    C06T.A00(c06tA0Q, messengerPlatformExtensibleShareContentFields.A0E, "page_id");
                    C06T.A00(c06tA0Q, messengerPlatformExtensibleShareContentFields.A0B, "url");
                    C06T.A00(c06tA0Q, messengerPlatformExtensibleShareContentFields.A0A, "media_type");
                    GraphQlQueryParamSet.A00(c06tA0Q, c64352voA00.A00, "params");
                    C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
                    AbstractC93754aD.A1B(c84793wtA00, false);
                    C1OB c1obA02 = C1O9.A02(fbUserSessionA0A);
                    AbstractC93734aB.A1N(c84793wtA00, 606440390061697L);
                    MessengerPlatformExtensibleShareContentFields messengerPlatformExtensibleShareContentFields2 = (MessengerPlatformExtensibleShareContentFields) C2AA.A01(ECW.A01(new C29961E3c(messengerPlatformExtensibleShareContentFields, 0), 5), c1obA02.A03(c84793wtA00)).get();
                    if (messengerPlatformExtensibleShareContentFields2 != null) {
                        platformExtensionShareIntentModel.A00 = messengerPlatformExtensibleShareContentFields2;
                        str6 = messengerPlatformExtensibleShareContentFields2.A08;
                        str3 = messengerPlatformExtensibleShareContentFields2.A0I;
                        str4 = messengerPlatformExtensibleShareContentFields2.A0G;
                        str5 = messengerPlatformExtensibleShareContentFields2.A0H;
                    }
                } catch (InterruptedException | ExecutionException e2) {
                    e = e2;
                }
                num = C0RG.A00;
            } else {
                str3 = messengerPlatformExtensibleShareContentFields.A0I;
                str4 = messengerPlatformExtensibleShareContentFields.A0G;
                str5 = messengerPlatformExtensibleShareContentFields.A0H;
            }
            return new C34320GIa(new C35454GsY(str6, str3, str4, str5, null));
        }
        num = C0RG.A01;
        return new C34320GIa(num, e);
    }
}
