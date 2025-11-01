package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.1fp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC35351fp {
    public static final InterfaceC875945w A00(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey, EnumC35341fo enumC35341fo) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(enumC35341fo, 2);
        String str = AbstractC35361fq.A00(enumC35341fo).eventsConfigProviderRegistry;
        return str == null ? C96P.A00 : new C35391ft(new C35381fs(context, fbUserSession, abstractC90674Kz, threadKey, str));
    }
}
