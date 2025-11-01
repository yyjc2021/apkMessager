package p000X;

import android.app.NotificationChannel;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.chatheads.plugins.core.mesetting.ChatHeadsMeSetting;
import com.facebook.user.model.User;
import org.json.JSONException;

/* renamed from: X.Gum */
/* loaded from: classes7.dex */
public final class C35585Gum implements UBW {

    /* renamed from: $t */
    public final int f1922$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    public C35585Gum(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.f1922$t = i;
        this.A03 = z;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = obj3;
    }

    @Override // p000X.UBW
    public final void onClick(View view) throws JSONException, NumberFormatException {
        C40341pU c40341pU;
        String strA00;
        NotificationChannel notificationChannelA0E;
        if (this.f1922$t != 0) {
            FvL fvL = ((C32880Fdu) this.A00).A02;
            User user = (User) this.A01;
            boolean z = this.A03;
            C33764FvK c33764FvK = fvL.A00.A06;
            if (c33764FvK != null) {
                EVq.A08(c33764FvK.A00, user, z);
                return;
            }
            return;
        }
        boolean z2 = this.A03;
        if (!z2) {
            AbstractC272018e.A05(98311);
        }
        boolean z3 = !z2;
        FbUserSession fbUserSession = (FbUserSession) this.A01;
        ChatHeadsMeSetting.A00(z2, z3, ECI.A1W());
        C18N.A1I(C18P.A0W().edit(), C24N.A09, z3);
        ((InterfaceC36308HNj) this.A02).DJE();
        if (!z2 || !C18N.A1X(ECF.A0w(68117), 72343467061684192L) || (notificationChannelA0E = (c40341pU = (C40341pU) C272118f.A01(66069)).A0E((strA00 = AbstractC76793hO.A00(37)))) == null || notificationChannelA0E.getImportance() == 4 || notificationChannelA0E.getImportance() < 3) {
            return;
        }
        if (C18N.A1X(AbstractC165617oR.A0Q(c40341pU.A07), 72343467061618655L)) {
            AbstractC22359AkK.A1Q(C40341pU.A05(c40341pU).edit(), C1DM.A34);
        }
        NotificationChannel notificationChannelA04 = C40341pU.A04(c40341pU).A04(strA00);
        if (notificationChannelA04 != null) {
            C3E4.A00(notificationChannelA04, notificationChannelA0E);
            notificationChannelA04.setImportance(4);
            C40341pU.A08(notificationChannelA04, fbUserSession, c40341pU, AbstractC93724aA.A00(1535));
        }
    }
}
