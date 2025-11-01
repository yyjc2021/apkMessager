package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.user.model.User;

/* loaded from: classes8.dex */
public final class IKM extends C1H4 {
    public C29X A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA06;
        Object objA0M = AbstractC165617oR.A0I(c479229a).A0M(AnonymousClass473.class);
        if (objA0M == null) {
            throw AnonymousClass001.A0O();
        }
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) objA0M;
        AbstractC480329m.A00(c479229a);
        C24750yX.A0G(anonymousClass473, 1);
        FbUserSession fbUserSession = (FbUserSession) anonymousClass473;
        User userA00 = ((C48332Ba) C1C7.A02(null, fbUserSession, 65744)).A00(C18N.A0a(((FbUserSessionImpl) fbUserSession).A00));
        if (userA00 != null) {
            strA06 = userA00.A1W;
            if (strA06 == null) {
                strA06 = userA00.A06();
            }
        } else {
            strA06 = null;
        }
        return new IPE(C5LL.A02(strA06, null), this.A00, null, null);
    }
}
