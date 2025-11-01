package com.facebook.messaging.groups.plugins.core.sendername;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.C181488gO;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C29931Lm;
import p000X.C2A7;
import p000X.C8ZE;
import p000X.C8ZM;

/* loaded from: classes5.dex */
public abstract class SenderNameDecoration {
    public static final boolean A00(Context context, FbUserSession fbUserSession, C181488gO c181488gO) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(c181488gO, 1);
        C24750yX.A0G(fbUserSession, 2);
        if (!c181488gO.A04.A02("isUsedInPinnedMessagesV2ListRendering")) {
            Integer num = C1C7.A00;
            C29931Lm c29931Lm = new C29931Lm(context, fbUserSession, 67269);
            if (c181488gO.A0Q == null || c181488gO.A0a) {
                return false;
            }
            c29931Lm.get();
            Message message = c181488gO.A03;
            C24750yX.A0B(message);
            ThreadKey threadKey = message.A0V;
            if (threadKey == null) {
                return false;
            }
            if ((!threadKey.A1L() && !threadKey.A1P() && !ThreadKey.A0a(threadKey) && !ThreadKey.A0b(threadKey)) || C2A7.A0c(message)) {
                return false;
            }
            if (((C8ZM) C272118f.A01(67624)).A00(message) || C2A7.A0j(message) || C2A7.A0u(message) || C2A7.A0N(message) || C8ZE.A01(c181488gO.A0F)) {
                return false;
            }
        } else if (c181488gO.A0Q == null) {
            return false;
        }
        return true;
    }
}
