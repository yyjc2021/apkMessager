package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;

/* renamed from: X.7uI */
/* loaded from: classes5.dex */
public final class C168477uI {
    public static final void A00(View view, FbUserSession fbUserSession, ThreadKey threadKey, C125125um c125125um, ImmutableList immutableList, String str) {
        if (!threadKey.A1F()) {
            if (threadKey.A1C()) {
                c125125um.A04(view.getContext(), fbUserSession, threadKey, immutableList, str, false, false);
                return;
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("No voip call handler defined for ");
            C18960nH.A0G("MessengerVoipCallTitlebarButtonListenerProvider", AnonymousClass001.A0b(threadKey.A06, sbA0k));
            return;
        }
        Context contextA0B = AbstractC93734aB.A0B(view);
        if (AbstractC203349kd.A00(contextA0B, fbUserSession, PfT.A06)) {
            return;
        }
        Object objA0U = AbstractC12100Xa.A0U(immutableList);
        C24750yX.A0C(objA0U);
        Long lA0g = AbstractC18180ln.A0g((String) objA0U);
        if (lA0g != null) {
            c125125um.A05(contextA0B, fbUserSession, threadKey, str, lA0g.longValue(), false);
        }
    }
}
