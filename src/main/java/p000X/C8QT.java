package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8QT */
/* loaded from: classes5.dex */
public final class C8QT {
    public InterfaceC22092Afa A00;
    public InterfaceC22250AiV A01;
    public C201209gf A02;
    public C8BY A03;
    public final Context A04;
    public final FbUserSession A05;
    public final C273418w A06;
    public final C273418w A07;

    public C8QT(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A05 = fbUserSession;
        this.A04 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A06 = C273318u.A01(contextA00, 66397);
        this.A07 = C273318u.A00(147614);
    }

    @NeverInline
    public static InterfaceC22260Aig A00(C273418w c273418w) {
        return ((C8QT) c273418w.A00.get()).A01();
    }

    public InterfaceC22260Aig A01() {
        InterfaceC22250AiV interfaceC22250AiV;
        C273418w.A0G(this.A06);
        AbstractC272018e.A05(66454);
        if (!C123995sc.A00() || (interfaceC22250AiV = this.A01) == null) {
            return null;
        }
        return interfaceC22250AiV.Al9();
    }
}
