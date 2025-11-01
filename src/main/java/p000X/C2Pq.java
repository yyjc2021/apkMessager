package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.user.model.User;
import com.facebook.user.model.WorkUserForeignEntityInfo;

/* renamed from: X.2Pq */
/* loaded from: classes2.dex */
public final class C2Pq {
    public final C273418w A00 = C273318u.A00(67750);
    public final C273418w A01 = C273518x.A00(66011);

    public final boolean A00(User user) {
        if (C24750yX.areEqual(((FbUserSessionImpl) ((C19p) this.A01.A00.get()).A02()).A00, user.A17) || !user.A1l) {
            return false;
        }
        WorkUserForeignEntityInfo workUserForeignEntityInfo = user.A0p;
        if ((workUserForeignEntityInfo != null ? workUserForeignEntityInfo.A00 : null) != EnumC28091Ch.FOREIGN) {
            return false;
        }
        C273418w.A0G(this.A00);
        return true;
    }

    public final boolean A01(User user) {
        if (C24750yX.areEqual(((FbUserSessionImpl) ((C19p) this.A01.A00.get()).A02()).A00, user.A17) || !user.A1l) {
            return false;
        }
        WorkUserForeignEntityInfo workUserForeignEntityInfo = user.A0p;
        if ((workUserForeignEntityInfo != null ? workUserForeignEntityInfo.A00 : null) != EnumC28091Ch.LIMITED) {
            return false;
        }
        C273418w.A0G(this.A00);
        return true;
    }
}
