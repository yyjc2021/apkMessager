package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.UserKey;

/* renamed from: X.7or, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC165877or {
    public static final void A00(Context context, FbUserSession fbUserSession, C125125um c125125um, InterfaceC22349AkA interfaceC22349AkA, long j, boolean z) {
        C273418w c273418wA01 = C273318u.A01(context, 82912);
        Context contextAZ5 = interfaceC22349AkA.AZ5();
        C2BR c2br = (C2BR) C273318u.A05(contextAZ5, 66826);
        UserKey userKeyA0P = AbstractC93744aC.A0P(j);
        C24750yX.A0F(userKeyA0P);
        c2br.A00(contextAZ5, fbUserSession, userKeyA0P).A02(new GkM(context, fbUserSession, c273418wA01, c125125um, j, z));
    }

    public static final void A01(C140626hx c140626hx) {
        C149336xY c149336xYA01 = C186848qi.A01(EnumC149266xR.A0y, C149366xb.A00, new C187258rT(c140626hx, 27));
        c140626hx.A09(new C187258rT(c149336xYA01, 25));
        c140626hx.A0A(new C187258rT(c149336xYA01, 26));
    }

    public static final void A02(C140626hx c140626hx) {
        FbUserSession fbUserSessionAo4 = ((C149256xQ) c140626hx.A07).A0W.Ao4();
        C149336xY c149336xYA01 = C186848qi.A01(EnumC149266xR.A0y, C149366xb.A00, new C186698qT(8, fbUserSessionAo4, c140626hx));
        c140626hx.A09(new C186578qG(c149336xYA01, 27));
        c140626hx.A0A(new C186578qG(c149336xYA01, 28));
    }
}
