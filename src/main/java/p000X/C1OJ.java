package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.1OJ */
/* loaded from: classes2.dex */
public final class C1OJ {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C4GU A05;
    public final Set A06;
    public final Context A07;

    public C1OJ(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = C273518x.A00(65663);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A07 = contextA00;
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 100663);
        this.A03 = C273318u.A01(contextA00, 67054);
        this.A02 = C273518x.A00(100661);
        this.A06 = new LinkedHashSet();
        this.A05 = new C63152tP(this, 4);
    }
}
