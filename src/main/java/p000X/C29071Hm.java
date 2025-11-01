package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.1Hm */
/* loaded from: classes2.dex */
public final class C29071Hm extends C4DT {
    public final FbUserSession A00;

    public C29071Hm(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }

    public C28051Cd A00(String str) {
        C24750yX.A0G(str, 0);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) this.A00;
        String str2 = fbUserSessionImpl.A02;
        if (C24750yX.areEqual(str2, "") || C24750yX.areEqual(str2, ConstantsKt.CAMERA_ID_FRONT)) {
            str2 = "__out_of_scope__";
        }
        String str3 = fbUserSessionImpl.A01;
        if (C24750yX.areEqual(str3, "") || C24750yX.areEqual(str3, ConstantsKt.CAMERA_ID_FRONT)) {
            str3 = "__out_of_scope__";
        }
        C4JC c4jcA06 = new C28051Cd(C4DT.A01, AbstractC10760Rg.A0c(str3, str2, '/', '/')).A06(str);
        C24750yX.A0C(c4jcA06);
        return (C28051Cd) c4jcA06;
    }
}
