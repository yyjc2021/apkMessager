package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.push.constants.PushProperty;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class ENN implements HON {
    public final C273418w A00;
    public final C273418w A01;
    public final FbUserSession A02;

    @NeverInline
    public ENN(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        this.A01 = C273318u.A01(contextA0H, 100657);
        this.A00 = C273518x.A00(131140);
    }

    @Override // p000X.HON
    public void CHs(C186418px c186418px, PushProperty pushProperty) {
        AbstractC38141kx abstractC38141kxA0G;
        C273418w.A0G(this.A00);
        String str = pushProperty.A0D;
        if (str == null || !NotificationType.A6O.A00(str) || (abstractC38141kxA0G = ((AbstractC38141kx) c186418px.A01).A0G("params")) == null) {
            return;
        }
        ((ENU) C273418w.A0D(this.A01)).A00(abstractC38141kxA0G);
    }
}
