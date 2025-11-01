package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1Xq */
/* loaded from: classes2.dex */
public final class C32011Xq {
    public final C16390h0 A00;
    public final C4A5 A02 = C1CO.A03();
    public final C273418w A01 = C273518x.A00(131141);

    public C32011Xq() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = C16320gt.A01(contextA00);
    }

    public final boolean A00() {
        String str;
        int iOrdinal = ((C02P) this.A01.A00.get()).ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal != 0) {
                return false;
            }
            str = this.A00.A2P;
            if (str == null) {
            }
            return C24750yX.areEqual(str, "DGW");
        }
        str = this.A00.A2R;
        C16390h0.A00(str);
        return C24750yX.areEqual(str, "DGW");
    }

    public final boolean A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return !((MobileConfigUnsafeContext) this.A02).Ac4(72341195023456888L) && C18N.A1X(C1CO.A08(), 36315262747813475L);
    }
}
