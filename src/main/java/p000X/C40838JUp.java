package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.aibot.feedback.model.AiBotFeedbackParams;
import com.meta.foa.cds.CdsOpenScreenCallerDismissCallback;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.JUp */
/* loaded from: classes8.dex */
public final class C40838JUp {
    public void A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, AiBotFeedbackParams aiBotFeedbackParams, boolean z, boolean z2) {
        C24750yX.A0G(fbUserSession, 5);
        String str = aiBotFeedbackParams.A02;
        C24750yX.A0G(str, 2);
        Map mapA0x = C18O.A0x("on_complete", new C36871Heg(new C29730DxN(context, threadKey, str, 1, z2)));
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("bot_response_id", str);
        String str2 = aiBotFeedbackParams.A01;
        if (str2 != null) {
            mapA0w.put(AbstractC76793hO.A00(57), str2);
        }
        Integer num = aiBotFeedbackParams.A00;
        if (num != null) {
            AnonymousClass001.A1E("entry_point", mapA0w, AbstractC40476JFv.A00(num));
        }
        HashMap mapA01 = C3K5.A01(mapA0w);
        MJA mja = LG4.A0Y;
        MJ6 mj6 = LG4.A0a;
        Integer num2 = C0RG.A0C;
        EnumC44982LFw enumC44982LFw = EnumC44982LFw.A09;
        LFq lFq = LFq.A04;
        CdsOpenScreenCallerDismissCallback cdsOpenScreenCallerDismissCallback = z ? new CdsOpenScreenCallerDismissCallback(new KKF(context, 1)) : null;
        C48198Mvn c48198Mvn = new C48198Mvn();
        c48198Mvn.A07 = L7U.A02(mja, mj6, enumC44982LFw, cdsOpenScreenCallerDismissCallback, num2);
        L7Y.A03(context, new C49946O5f(c48198Mvn), "com.bloks.www.messenger.aibot.feedback_controller", AnonymousClass001.A0t(), AnonymousClass001.A0w(), mapA0x, mapA01);
    }
}
