package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.FqY, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33495FqY {
    public static final FGQ A00(C36881iW c36881iW, String str) {
        C24750yX.A0G(c36881iW, 1);
        FGQ fgq = new FGQ();
        fgq.A01();
        fgq.A02(c36881iW, str);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0F(contextA00);
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(contextA00);
        C2mC c2mC = AbstractC59312mB.A04;
        fgq.A03("is_easy_dogfooding_enabled", c2mC.A03(fbUserSessionA0M));
        fgq.A03("is_simulating_zero_balance", c2mC.A04(fbUserSessionA0M));
        fgq.A03("is_auto_config_enabled", c2mC.A02(fbUserSessionA0M));
        return fgq;
    }
}
