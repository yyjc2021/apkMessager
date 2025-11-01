package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.broadcastflow.intent.model.AiActivityShareIntentModel;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G6H {
    public final void A00(Context context, FbUserSession fbUserSession, String str, String str2, String str3, String str4) {
        C18O.A1K(fbUserSession, 0, context);
        NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("ai_activity_share");
        C24750yX.A0G(navigationTriggerA03, 5);
        AiActivityShareIntentModel aiActivityShareIntentModel = new AiActivityShareIntentModel();
        aiActivityShareIntentModel.A01 = str;
        aiActivityShareIntentModel.A03 = str2;
        aiActivityShareIntentModel.A04 = str3;
        aiActivityShareIntentModel.A02 = str4;
        aiActivityShareIntentModel.A00 = navigationTriggerA03;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra("ShareType", "ShareType.aiActivityShareType");
        intentA03.putExtra("extra_share_model", aiActivityShareIntentModel);
        AbstractC10200Or.A09(context, ((C32911Fee) AbstractC272018e.A07(context, 100013)).A00(context, intentA03, fbUserSession, false));
    }
}
