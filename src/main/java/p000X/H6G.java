package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.events.common.lifecycle.OnActivityResult;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class H6G implements InterfaceC30531Og {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;

    @NeverInline
    public H6G(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = C273318u.A00(99864);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0I(interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnActivityResult")) {
            throw C18P.A0c(str);
        }
        OnActivityResult onActivityResult = (OnActivityResult) interfaceC872644c;
        C24750yX.A0G(onActivityResult, 0);
        ((G7v) C273418w.A0D(this.A02)).A00(this.A00, onActivityResult.A00.A01, this.A01);
    }
}
