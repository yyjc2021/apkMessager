package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.5rB */
/* loaded from: classes4.dex */
public final class C123245rB {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;

    public C123245rB(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A02 = C273518x.A00(284);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 65851);
        this.A04 = C273518x.A00(66086);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
    }
}
