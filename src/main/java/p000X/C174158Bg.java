package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.8Bg */
/* loaded from: classes5.dex */
public final class C174158Bg {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final boolean A06;

    public C174158Bg(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A02 = C273318u.A00(68448);
        this.A03 = C273318u.A00(66461);
        this.A05 = C273518x.A00(3);
        this.A04 = C273318u.A01(contextA00, 66826);
        this.A06 = ((C174168Bh) this.A02.A00.get()).A00();
    }
}
