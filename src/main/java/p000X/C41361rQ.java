package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;

/* renamed from: X.1rQ */
/* loaded from: classes2.dex */
public final class C41361rQ implements CallerContextable {
    public static final String __redex_internal_original_name = "MessengerLauncherBadgesController";
    public Context A00;
    public final FbUserSession A01;
    public final C02P A02;
    public final C0M4 A03;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A07 = new C271818c(65663);
    public final C0M4 A04 = new C271818c(67752);

    public C41361rQ(FbUserSession fbUserSession) {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = contextA00;
        this.A06 = new C27801Bb(contextA00, 65619);
        this.A09 = new C271818c(99666);
        this.A02 = (C02P) C272118f.A01(131141);
        this.A08 = new C271818c(98504);
        this.A03 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 99712);
        this.A0A = C273518x.A00(131091);
        this.A05 = new C271818c(65725);
        this.A01 = fbUserSession;
        Integer num = C1C7.A00;
        this.A0B = new C29931Lm(fbUserSession, 98567);
    }

    public int A00() {
        C41371rR c41371rR = (C41371rR) this.A04.get();
        int iAtr = C41371rR.A00(c41371rR).Atr(AbstractC41381rS.A00, -1);
        C41371rR.A00(c41371rR).Atr(AbstractC41381rS.A02, -1);
        C41371rR.A00(c41371rR).Atr(AbstractC41381rS.A01, -1);
        return iAtr;
    }
}
