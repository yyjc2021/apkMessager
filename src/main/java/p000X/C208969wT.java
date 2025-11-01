package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.InstantGameInfoProperties;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Platform;

/* renamed from: X.9wT */
/* loaded from: classes5.dex */
public final class C208969wT {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    public static final AbstractC62122ri A00(FbUserSession fbUserSession, C208969wT c208969wT, Message message, String str) {
        HT4 ht4A0J;
        String str2 = ((FbUserSessionImpl) fbUserSession).A00;
        AbstractC62122ri abstractC62122riA3q = C9Ad.A00((C35291fi) C273418w.A0D(c208969wT.A02)).A00.A3q(str);
        if (!abstractC62122riA3q.A0C()) {
            return null;
        }
        ThreadKey threadKey = message.A0V;
        abstractC62122riA3q.A05(threadKey != null ? AbstractC165617oR.A0j(threadKey) : null, "thread_id");
        ParticipantInfo participantInfo = message.A0L;
        abstractC62122riA3q.A09("sender_id", participantInfo != null ? participantInfo.A0G.f3830id : null);
        abstractC62122riA3q.A09("pigeon_reserved_keyword_module", "messenger_game");
        abstractC62122riA3q.A09("recipient_id", str2);
        abstractC62122riA3q.A09("message_id", message.A1f);
        String strA00 = AnonymousClass000.A00(233);
        String queryParameter = null;
        if (C2A7.A0W(message)) {
            GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
            if (genericAdminMessageInfo != null) {
                GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
                if (genericAdminMessageExtensibleData == null) {
                    genericAdminMessageExtensibleData = null;
                }
                InstantGameInfoProperties instantGameInfoProperties = (InstantGameInfoProperties) genericAdminMessageExtensibleData;
                if (instantGameInfoProperties != null) {
                    queryParameter = instantGameInfoProperties.A0A;
                }
            }
        } else if ("GAME".equals(C8ZG.A01(message))) {
            C27791Ba.A02((Context) AbstractC93744aC.A0f(c208969wT.A00, 66026), 101015);
            C58462jc c58462jcA00 = C8ZG.A00(message);
            if (c58462jcA00 != null && (ht4A0J = C18N.A0J(c58462jcA00, C121885oW.class, 322316244, 423528630)) != null) {
                String strA0t = ht4A0J.A0t(-1190436537);
                if (!Platform.stringIsNullOrEmpty(strA0t)) {
                    try {
                        Uri uriA04 = C0C4.A04(strA0t);
                        if (uriA04 != null) {
                            queryParameter = uriA04.getQueryParameter(strA00);
                        }
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
            }
        }
        abstractC62122riA3q.A09(strA00, queryParameter);
        return abstractC62122riA3q;
    }

    public final void A01(FbUserSession fbUserSession, Message message) {
        GenericAdminMessageInfo genericAdminMessageInfo;
        String str;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC62122ri abstractC62122riA00 = A00(fbUserSession, this, message, C7U5.A00(message) ? "custom_game_admin_message_tapped" : "game_admin_message_tapped");
        if (abstractC62122riA00 != null) {
            if (C7U5.A00(message) && (genericAdminMessageInfo = message.A0D) != null) {
                GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
                if (genericAdminMessageExtensibleData == null) {
                    genericAdminMessageExtensibleData = null;
                }
                InstantGameInfoProperties instantGameInfoProperties = (InstantGameInfoProperties) genericAdminMessageExtensibleData;
                if (instantGameInfoProperties != null && (str = instantGameInfoProperties.A04) != null) {
                    abstractC62122riA00.A09("cta_text", str);
                }
            }
            abstractC62122riA00.A09("result", "success");
            abstractC62122riA00.A03();
        }
    }
}
