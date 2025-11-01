package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* loaded from: classes6.dex */
public abstract class D9N {
    public static final void A00(Context context, FbUserSession fbUserSession, User user, int i) {
        A02(fbUserSession, C1CQ.CAN_REQUEST, user);
        AbstractC272018e.A05(82507);
        DAB.A01(fbUserSession, new C22570Anp(42, context, user, fbUserSession), i, AbstractC22358AkJ.A0B(user));
    }

    public static final void A01(Context context, FbUserSession fbUserSession, User user, int i) {
        A02(fbUserSession, C1CQ.OUTGOING_REQUEST, user);
        AbstractC272018e.A05(82507);
        DAB.A03(fbUserSession, new C22570Anp(43, context, user, fbUserSession), i, AbstractC22358AkJ.A0B(user));
    }

    public static final void A02(FbUserSession fbUserSession, C1CQ c1cq, User user) {
        ((C30276EGe) AbstractC29061Hl.A06(fbUserSession, 100916)).A01(AbstractC22358AkJ.A0B(user), c1cq.ordinal() != 4 ? 4 : 3);
    }

    public static final void A03(FbUserSession fbUserSession, C1CQ c1cq, User user) {
        C48332Ba c48332Ba = (C48332Ba) AbstractC29061Hl.A06(fbUserSession, 65744);
        C1CP c1cpA0g = AbstractC22352AkD.A0g();
        c1cpA0g.A02(user);
        c1cpA0g.A0X = c1cq;
        c48332Ba.A03(C18N.A13(new User(c1cpA0g)));
    }
}
