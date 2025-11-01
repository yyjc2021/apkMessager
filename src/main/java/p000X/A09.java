package p000X;

import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.platformmetadata.types.webhook.IgnoreForWebhookPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.webhook.WebhookPlatformPostbackMetadata;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public abstract class A09 {
    public static final C273418w A00 = C273518x.A00(100191);
    public static final C273418w A01 = C273518x.A00(68224);

    public static final Integer A00(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        String str;
        C118825ig c118825ig = c36624HaZ.A03;
        if (c118825ig == null) {
            throw AnonymousClass001.A0O();
        }
        Object objA02 = c44871L9k.A02(1);
        String strA00 = C18M.A00(5);
        C24750yX.A0K(objA02, strA00);
        String str2 = (String) objA02;
        Object objA022 = c44871L9k.A02(2);
        C24750yX.A0K(objA022, strA00);
        String str3 = (String) objA022;
        SparseArray sparseArray = c118825ig.A01;
        Object obj = sparseArray.get(R.id._name_removed__res_0x7f0b026f);
        if (!ThreadKey.class.isInstance(obj)) {
            obj = null;
        }
        ThreadKey threadKey = (ThreadKey) obj;
        if (threadKey != null) {
            Object obj2 = sparseArray.get(R.id._name_removed__res_0x7f0b026e);
            if (!Capabilities.class.isInstance(obj2)) {
                obj2 = null;
            }
            Capabilities capabilities = (Capabilities) obj2;
            if (capabilities != null) {
                if (!capabilities.A00(283)) {
                    return 1;
                }
                String strA002 = C51X.A00(A01);
                C5QF c5qf = new C5QF();
                c5qf.A0V = threadKey;
                c5qf.A1q = strA002;
                c5qf.A1g = strA002;
                C5QF.A00(c5qf, str2);
                c5qf.A05(C2A9.A0M);
                if (str3.length() > 0) {
                    try {
                        String strOptString = C18N.A18(str3).optString("cta_id");
                        C24750yX.A0F(strOptString);
                        str = null;
                        if (strOptString.length() > 0) {
                            str = strOptString;
                        }
                    } catch (JSONException e) {
                        C18960nH.A0H("BKBloksActionXsSendTextMessageCTA", "Parse platform token JSON error", e);
                        str = null;
                    }
                    WebhookPlatformPostbackMetadata webhookPlatformPostbackMetadata = new WebhookPlatformPostbackMetadata(str, null, null, null, null, null, false, true);
                    IgnoreForWebhookPlatformMetadata ignoreForWebhookPlatformMetadata = new IgnoreForWebhookPlatformMetadata();
                    ignoreForWebhookPlatformMetadata.A00 = true;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c5qf.A0L(AbstractC126755xw.A03(webhookPlatformPostbackMetadata, ignoreForWebhookPlatformMetadata));
                    c5qf.A1s = str3;
                }
                FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c118825ig.A00);
                C5QQ c5qq = (C5QQ) AbstractC29061Hl.A06(fbUserSessionA0G, 49653);
                Message messageA0g = AbstractC93734aB.A0g(c5qf);
                NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("BKBloksActionXsSendTextMessageCTA");
                C5QV c5qv = C5QV.A17;
                C273418w.A0G(A00);
                c5qq.A0P(c5qv, messageA0g, navigationTriggerA03, "BKBloksActionXsSendTextMessageCTA", C35571gD.A00(fbUserSessionA0G));
                return 0;
            }
        }
        return 2;
    }
}
