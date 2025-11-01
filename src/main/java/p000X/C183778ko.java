package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.8ko */
/* loaded from: classes5.dex */
public final class C183778ko {
    public final C273418w A00;
    public final Context A01;

    public C183778ko(Context context) {
        C24750yX.A0G(context, 1);
        this.A01 = context;
        this.A00 = C273518x.A00(67757);
    }

    public final boolean A00(FbUserSession fbUserSession, C181488gO c181488gO) {
        Message message = c181488gO.A03;
        String str = message.A1u;
        this.A00.A00.get();
        if (C113005Rn.A00(fbUserSession) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320794665960269L) && C2A7.A0w(message)) {
            return str == null || AbstractC18130li.A0Q(str);
        }
        return false;
    }
}
