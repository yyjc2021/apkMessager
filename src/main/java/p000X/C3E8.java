package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.messages.send.MsgrSearchMetaAiMessageSender$sendMessage$1;
import com.facebook.xapp.messaging.composer.send.metadata.GenAIPromptContextMetadata;

/* renamed from: X.3E8, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3E8 {
    public static final void A00(Context context, FbUserSession fbUserSession, EnumC28021Bz enumC28021Bz, GenAIPromptContextMetadata genAIPromptContextMetadata, String str) {
        C24750yX.A0I(context, fbUserSession);
        C24750yX.A0G(enumC28021Bz, 2);
        C272118f.A01(67762);
        Long lA0g = AbstractC18180ln.A0g(C34781ei.A0E(fbUserSession));
        if (lA0g != null) {
            long jLongValue = lA0g.longValue();
            AbstractC42681u7.A02(null, null, new MsgrSearchMetaAiMessageSender$sendMessage$1(context, fbUserSession, enumC28021Bz, genAIPromptContextMetadata, str, null, jLongValue), AbstractC43031uk.A06(C0RG.A0C), 3);
        }
    }
}
