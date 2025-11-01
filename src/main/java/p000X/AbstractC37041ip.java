package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1ip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC37041ip {
    public static final boolean A00(FbUserSession fbUserSession, C35641gK c35641gK) {
        C24750yX.A0G(c35641gK, 0);
        C24750yX.A0G(fbUserSession, 1);
        C272118f.A01(67424);
        C35701gQ c35701gQ = (C35701gQ) C272118f.A01(163937);
        EnumC28011By enumC28011ByA00 = c35641gK.A00();
        if (enumC28011ByA00 != EnumC28011By.A09 && enumC28011ByA00 != EnumC28011By.A0V && !c35701gQ.A06(fbUserSession, c35641gK) && !((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343059039397337L)) {
            EnumC28201Db enumC28201DbA01 = c35641gK.A01();
            C24750yX.A0C(enumC28201DbA01);
            if (!C35331fn.A05.contains(enumC28201DbA01)) {
                return true;
            }
        }
        return false;
    }
}
