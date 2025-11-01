package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.xapp.messaging.reactions.model.Reaction;

/* renamed from: X.8lM */
/* loaded from: classes5.dex */
public final class C184108lM {
    public final Context A00;
    public final C273418w A01 = C273518x.A00(66287);

    public C184108lM() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
    }

    public final Drawable A00(FbUserSession fbUserSession, String str) {
        C24750yX.A0I(fbUserSession, str);
        Drawable drawableB8a = ((InterfaceC22346Ak7) C1C7.A05(fbUserSession, 66588)).B8a(this.A00, new Reaction(str, C0RG.A00));
        return drawableB8a == null ? ((C2IP) AbstractC165627oS.A0y(this.A01)).Alc(str, AbstractC143086mX.A00) : drawableB8a;
    }
}
