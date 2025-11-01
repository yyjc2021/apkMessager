package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import java.util.List;

/* loaded from: classes5.dex */
public final class AMU implements InterfaceC22290AjA, InterfaceC22348Ak9 {
    public ThreadViewColorScheme A00;
    public ThreadThemeInfo A01;
    public /* synthetic */ C147986v9 A02;

    public static C147986v9 A00(AMU amu, Object obj) {
        C24750yX.A0G(obj, 0);
        return amu.A02;
    }

    @Override // p000X.InterfaceC22179Ah8
    public int AWu(Context context) {
        return this.A02.A02.A03;
    }

    @Override // p000X.InterfaceC22178Ah7
    public int AX9(Context context) {
        return this.A02.AX9(context);
    }

    @Override // p000X.InterfaceC22178Ah7
    public int AXB(Context context) {
        return this.A02.AXB(context);
    }

    @Override // p000X.InterfaceC22290AjA
    public int AYB(Context context) {
        return A00(this, context).AYB(context);
    }

    @Override // p000X.InterfaceC22290AjA
    public int Ab8(Context context) {
        return A00(this, context).Ab8(context);
    }

    @Override // p000X.InterfaceC22207Ahi
    public int AiL(Context context) {
        return this.A02.AiL(context);
    }

    @Override // p000X.InterfaceC22178Ah7
    public int Aj5(Context context) {
        return this.A02.Aj5(context);
    }

    @Override // p000X.InterfaceC22141AgR
    public int Aku(Context context, boolean z) {
        return A00(this, context).Aku(context, z);
    }

    @Override // p000X.InterfaceC22141AgR
    public int Akv(Context context, boolean z) {
        return A00(this, context).Akv(context, z);
    }

    @Override // p000X.InterfaceC22207Ahi
    public int Ale(Context context) {
        return this.A02.Ale(context);
    }

    @Override // p000X.InterfaceC22179Ah8
    public int Amj(Context context) {
        return this.A02.Amj(context);
    }

    @Override // p000X.InterfaceC22290AjA
    public List AqR(Context context) {
        return A00(this, context).A02.AqQ();
    }

    @Override // p000X.InterfaceC22150Aga
    public int ArU(Context context) {
        return this.A02.ArU(context);
    }

    @Override // p000X.InterfaceC22150Aga
    public int ArV(Context context) {
        return this.A02.ArV(context);
    }

    @Override // p000X.InterfaceC22153Agd
    public int Axw(Context context, FbUserSession fbUserSession) {
        C24750yX.A0I(context, fbUserSession);
        return this.A02.Axw(context, fbUserSession);
    }

    @Override // p000X.InterfaceC22153Agd
    public int Axx(Context context, FbUserSession fbUserSession) {
        C24750yX.A0I(context, fbUserSession);
        return this.A02.Axx(context, fbUserSession);
    }

    @Override // p000X.InterfaceC22290AjA
    public C169397vs Az6(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0I(context, interfaceC164647mX);
        return this.A02.Az6(context, interfaceC164647mX);
    }

    @Override // p000X.InterfaceC22290AjA
    public int AzL(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0I(context, interfaceC164647mX);
        return this.A02.AzL(context, interfaceC164647mX);
    }

    @Override // p000X.InterfaceC22290AjA
    public List AzO(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0I(context, interfaceC164647mX);
        return this.A02.AzO(context, interfaceC164647mX);
    }

    @Override // p000X.InterfaceC22290AjA
    public int AzQ(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0I(context, interfaceC164647mX);
        return this.A02.AzQ(context, interfaceC164647mX);
    }

    @Override // p000X.InterfaceC22183AhC
    public int Azb(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 1);
        return this.A02.Azb(context, interfaceC164647mX);
    }

    @Override // p000X.InterfaceC22183AhC
    public int Azc(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 1);
        return this.A02.Azc(context, interfaceC164647mX);
    }

    @Override // p000X.InterfaceC22183AhC
    public int Aze(Context context, FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX) {
        AbstractC93754aD.A1K(fbUserSession, interfaceC164647mX);
        MigColorScheme migColorScheme = this.A02.A04.A0E;
        C24750yX.A0C(migColorScheme);
        return migColorScheme.BCT();
    }

    @Override // p000X.InterfaceC22290AjA
    public int B2F(Context context) {
        C24750yX.A0G(context, 0);
        return context.getColor(C01872._name_removed__res_0x7f180331);
    }

    @Override // p000X.InterfaceC22182AhB
    public int B2n(Context context) {
        return this.A02.A02.A03;
    }

    @Override // p000X.InterfaceC22182AhB
    public int B2q(Context context) {
        return this.A02.B2q(context);
    }

    @Override // p000X.InterfaceC22182AhB
    public int B2v(Context context) {
        return this.A02.B2v(context);
    }

    @Override // p000X.InterfaceC22290AjA
    public int B5N() {
        return 0;
    }

    @Override // p000X.InterfaceC22290AjA
    public int B5R(Context context) {
        return A00(this, context).B5R(context);
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8j(Context context) {
        return A00(this, context).B8j(context);
    }

    @Override // p000X.InterfaceC22143AgT
    public int B8l(Context context) {
        return this.A02.B8l(context);
    }

    @Override // p000X.InterfaceC22207Ahi
    public int B8m(Context context) {
        return this.A02.B8m(context);
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8n(Context context, Integer num, boolean z) {
        AbstractC93754aD.A1K(context, num);
        return this.A02.B8n(context, num, z);
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8o(Context context) {
        return A00(this, context).A02.A02;
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8p(Context context, FbUserSession fbUserSession, Integer num, boolean z) {
        C24750yX.A0I(fbUserSession, context);
        C24750yX.A0G(num, 3);
        return this.A02.B8p(context, fbUserSession, num, z);
    }

    @Override // p000X.InterfaceC22207Ahi
    public int BCm(Context context) {
        return this.A02.BCm(context);
    }

    @Override // p000X.InterfaceC22143AgT
    public int BCq(Context context) {
        return this.A02.A04.A07;
    }

    @Override // p000X.InterfaceC22179Ah8
    public int BEe(Context context) {
        return this.A02.BEe(context);
    }

    @Override // p000X.InterfaceC22290AjA
    public int BHC(Context context) {
        return A00(this, context).A02.A02;
    }

    @Override // p000X.InterfaceC22290AjA
    public int BHJ(Context context) {
        return A00(this, context).A02.A03;
    }

    @Override // p000X.InterfaceC22290AjA
    public int BHM(Context context) {
        return A00(this, context).A02.A04;
    }

    @Override // p000X.InterfaceC22290AjA
    public int BIY(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0I(context, interfaceC164647mX);
        return this.A02.BIY(context, interfaceC164647mX);
    }

    @Override // p000X.InterfaceC22290AjA
    public int BK4(Context context) {
        return A00(this, context).A05.A0P;
    }

    @Override // p000X.InterfaceC22290AjA
    public int BK9(Context context) {
        return A00(this, context).BK9(context);
    }

    @Override // p000X.InterfaceC22290AjA
    public int BMQ(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0I(context, interfaceC164647mX);
        return this.A02.BMQ(context, interfaceC164647mX);
    }
}
