package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.familycenter.notifs.notifications.FamilyCenterNotification;
import com.facebook.push.constants.PushProperty;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gp4 implements InterfaceC162447ik {
    public final C273418w A00 = AbstractC93764aE.A0F();

    @Override // p000X.InterfaceC162447ik
    public void CjK(FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        C24750yX.A0I(abstractC38141kx, pushProperty);
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A00);
        String strA0r = AbstractC93754aD.A0r(abstractC38141kx, "title");
        String upperCase = "";
        if (strA0r == null) {
            strA0r = "";
        }
        c0m4A0I.get();
        String strA00 = C126325wx.A00(abstractC38141kx);
        if (strA00 == null) {
            strA00 = "";
        }
        c0m4A0I.get();
        String strA0r2 = AbstractC93754aD.A0r(abstractC38141kx, "href");
        if (strA0r2 == null) {
            strA0r2 = "";
        }
        String str = pushProperty.A0D;
        if (str != null) {
            Locale locale = Locale.US;
            C24750yX.A0D(locale);
            upperCase = str.toUpperCase(locale);
            C24750yX.A0C(upperCase);
        }
        EnumC83273tb enumC83273tbA00 = EnumC83273tb.A00(upperCase);
        FamilyCenterNotification familyCenterNotification = new FamilyCenterNotification(enumC83273tbA00, pushProperty);
        familyCenterNotification.A03 = strA0r;
        familyCenterNotification.A02 = strA00;
        familyCenterNotification.A04 = strA0r2;
        familyCenterNotification.A01 = pushProperty;
        familyCenterNotification.A00 = enumC83273tbA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Context contextA00 = FbInjector.A00();
        C24750yX.A0F(contextA00);
        ECH.A1A(contextA00, familyCenterNotification);
    }
}
