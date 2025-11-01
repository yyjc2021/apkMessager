package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.PageAdminIncomingCallNotification;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.push.constants.PushProperty;
import java.io.IOException;

/* loaded from: classes7.dex */
public final class ENK implements HON {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final FbUserSession A04;

    public ENK(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A04 = fbUserSession;
        this.A03 = C273518x.A00(66068);
        this.A01 = C273318u.A00(98420);
        this.A00 = C273518x.A00(131140);
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        this.A02 = C273318u.A01(contextA0H, 98807);
    }

    @Override // p000X.HON
    public void CHs(C186418px c186418px, PushProperty pushProperty) {
        String str;
        AbstractC38141kx abstractC38141kxA0G;
        AbstractC38141kx abstractC38141kxA0G2;
        C273418w.A0G(this.A00);
        if (!C18N.A1X(C273418w.A09(this.A03), 36310787395224966L) || !C18P.A1O() || (str = pushProperty.A0D) == null || !NotificationType.A6O.A00(str) || (abstractC38141kxA0G = ((AbstractC38141kx) c186418px.A01).A0G("params")) == null || (abstractC38141kxA0G2 = abstractC38141kxA0G.A0G("call_metadata")) == null) {
            return;
        }
        try {
            String strA0r = AbstractC93754aD.A0r(((C47P) C273418w.A0D(this.A01)).A0F(abstractC38141kxA0G2.A0L()), "caller_name");
            if (strA0r != null) {
                ((C45E) AbstractC93744aC.A0f(((FXN) C273418w.A0D(this.A02)).A00, 66317)).Bma(new PageAdminIncomingCallNotification(strA0r));
            }
        } catch (IOException unused) {
        }
    }
}
