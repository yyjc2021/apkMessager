package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.push.constants.PushProperty;
import java.util.Set;

/* renamed from: X.5xV */
/* loaded from: classes4.dex */
public final class C126505xV {
    public final C273418w A01 = C273318u.A00(100470);
    public final C273418w A02 = C273518x.A00(66066);
    public final C273418w A00 = C273518x.A00(67365);
    public final C273418w A03 = AbstractC93734aB.A0c();
    public final Set A04 = AbstractC061004r.A0G(new EnumC83273tb[]{EnumC83273tb.A3T, EnumC83273tb.A1n});

    public static final boolean A00(C126505xV c126505xV, MessagingNotification messagingNotification) {
        PushProperty pushProperty;
        EnumC89274Ei enumC89274EiA00;
        return messagingNotification == null || !(!c126505xV.A04.contains(messagingNotification.A02) || (pushProperty = messagingNotification.A03) == null || (enumC89274EiA00 = ((C126395xB) C273418w.A0D(c126505xV.A01)).A00((C1GO) C272118f.A01(65725), (C40351pV) C272118f.A01(68117), pushProperty)) == EnumC89274Ei.A05 || enumC89274EiA00 == EnumC89274Ei.A06);
    }

    public final boolean A01(Context context, FbUserSession fbUserSession, MessagingNotification messagingNotification) {
        boolean zA0Q = C24750yX.A0Q(0, context, fbUserSession);
        if (C273418w.A0D(this.A03) != C02P.A0Q || AbstractC31971Xk.A00(context) || ((C34331dm) C273418w.A0D(this.A00)).A02() == 1 || !A00(this, messagingNotification) || ((InterfaceC879447u) C273418w.A0D(this.A02)).BZb() || !C18N.A1X(C1CO.A03(), 72343162118678143L)) {
            return false;
        }
        return zA0Q;
    }
}
