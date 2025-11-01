package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.Gru, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35430Gru implements E89 {

    /* renamed from: $t */
    public final int f1911$t;
    public final Object A00;
    public final Object A01;

    public C35430Gru(Object obj, Object obj2, int i) {
        this.f1911$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.E89
    public final void CIg(View view, Object obj) {
        if (this.f1911$t != 0) {
            C18O.A1K(view, 0, obj);
            FgJ fgJ = (FgJ) this.A01;
            C32748Fal c32748Fal = fgJ.A01;
            FbUserSession fbUserSession = (FbUserSession) this.A00;
            int iA01 = AnonymousClass001.A01(obj);
            int i = fgJ.A00;
            C24750yX.A0G(fbUserSession, 0);
            G8C g8c = (G8C) C273418w.A0D(c32748Fal.A03);
            GCD gcd = c32748Fal.A04;
            SettableFuture settableFutureA00 = g8c.A00(fbUserSession, gcd.A00(), iA01);
            C1E6.A05(settableFutureA00).A00(new RunnableC36107HEx(fbUserSession, c32748Fal, settableFutureA00, iA01, i), C273418w.A0E(c32748Fal.A02));
            gcd.A01.A1d();
            return;
        }
        C24750yX.A0G(obj, 1);
        C33726Fub c33726Fub = (C33726Fub) this.A01;
        int iA012 = AnonymousClass001.A01(obj);
        int i2 = ((BTF) this.A00).A00;
        EVl eVl = c33726Fub.A00;
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(eVl.A0E);
        Context contextRequireContext = eVl.requireContext();
        String str = eVl.A05;
        if (str == null) {
            throw AnonymousClass001.A0P(C18M.A00(27));
        }
        LithoView lithoViewA0J = ECI.A0J(eVl);
        C2HE c2heA05 = C2H9.A05(lithoViewA0J.A0A, 0);
        c2heA05.A2q(contextRequireContext.getString(2132020461));
        c2heA05.A2D(true);
        c2heA05.A2I(true);
        c2heA05.A2p(migColorSchemeA0o);
        c2heA05.A2U();
        c2heA05.A2X();
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        c2heA05.A0y(AbstractC165607oQ.A02(enumC45451zD) + AbstractC165607oQ.A02(EnumC45451zD.A09));
        AnonymousClass277 anonymousClass277 = AnonymousClass277.LEFT;
        float fA02 = AbstractC165607oQ.A02(enumC45451zD);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A07;
        c2heA05.A1t(anonymousClass277, fA02 + AbstractC165607oQ.A02(enumC45451zD2));
        c2heA05.A1t(AnonymousClass277.RIGHT, AbstractC165607oQ.A02(enumC45451zD) + AbstractC165607oQ.A02(enumC45451zD2));
        lithoViewA0J.A11(c2heA05.A2N());
        Context contextRequireContext2 = eVl.requireContext();
        if (migColorSchemeA0o == null) {
            throw AnonymousClass001.A0O();
        }
        C23061AwO c23061AwOA00 = C23061AwO.A00(contextRequireContext2, migColorSchemeA0o);
        ((HT8) c23061AwOA00).A00.A0E = lithoViewA0J;
        c23061AwOA00.A05(2132020460);
        c23061AwOA00.A0G(new DialogInterfaceOnClickListenerC34449GTd(eVl, str, iA012, i2, 0), contextRequireContext.getString(2132020462));
        c23061AwOA00.A0E(new DialogInterfaceOnClickListenerC34449GTd(eVl, str, i2, iA012, 1), contextRequireContext.getString(2132020459));
        AbstractC22355AkG.A17(c23061AwOA00);
    }
}
