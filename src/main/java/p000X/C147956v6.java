package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import java.util.List;

/* renamed from: X.6v6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147956v6 implements InterfaceC22290AjA, InterfaceC22348Ak9 {
    public final /* synthetic */ InterfaceC22348Ak9 A00;

    public C147956v6(ThreadViewColorScheme threadViewColorScheme, ThreadThemeInfo threadThemeInfo) {
        C24750yX.A0G(threadThemeInfo, 1);
        C24750yX.A0G(threadViewColorScheme, 2);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        this.A00 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342162906233585447L) ? new C147986v9(EnumC84603wV.A02, threadViewColorScheme, threadThemeInfo) : new C197469Ru(C1BN.A06(interfaceC90234Iy), threadViewColorScheme, threadThemeInfo);
    }

    @Override // p000X.InterfaceC22179Ah8
    public int AWu(Context context) {
        return this.A00.AWu(context);
    }

    @Override // p000X.InterfaceC22178Ah7
    public int AX9(Context context) {
        return this.A00.AX9(context);
    }

    @Override // p000X.InterfaceC22178Ah7
    public int AXB(Context context) {
        return this.A00.AXB(context);
    }

    @Override // p000X.InterfaceC22290AjA
    public int AYB(Context context) {
        C24750yX.A0G(context, 0);
        return this.A00.AYB(context);
    }

    @Override // p000X.InterfaceC22290AjA
    public int Ab8(Context context) {
        C24750yX.A0G(context, 0);
        return this.A00.Ab8(context);
    }

    @Override // p000X.InterfaceC22207Ahi
    public int AiL(Context context) {
        return this.A00.AiL(context);
    }

    @Override // p000X.InterfaceC22178Ah7
    public int Aj5(Context context) {
        return this.A00.Aj5(context);
    }

    @Override // p000X.InterfaceC22141AgR
    public int Aku(Context context, boolean z) {
        C24750yX.A0G(context, 0);
        return this.A00.Aku(context, z);
    }

    @Override // p000X.InterfaceC22141AgR
    public int Akv(Context context, boolean z) {
        C24750yX.A0G(context, 0);
        return this.A00.Akv(context, z);
    }

    @Override // p000X.InterfaceC22207Ahi
    public int Ale(Context context) {
        return this.A00.Ale(context);
    }

    @Override // p000X.InterfaceC22179Ah8
    public int Amj(Context context) {
        return this.A00.Amj(context);
    }

    @Override // p000X.InterfaceC22290AjA
    public List AqR(Context context) {
        C24750yX.A0G(context, 0);
        return this.A00.AqR(context);
    }

    @Override // p000X.InterfaceC22150Aga
    public int ArU(Context context) {
        return this.A00.ArU(context);
    }

    @Override // p000X.InterfaceC22150Aga
    public int ArV(Context context) {
        return this.A00.ArV(context);
    }

    @Override // p000X.InterfaceC22153Agd
    public int Axw(Context context, FbUserSession fbUserSession) {
        C24750yX.A0I(context, fbUserSession);
        return this.A00.Axw(context, fbUserSession);
    }

    @Override // p000X.InterfaceC22153Agd
    public int Axx(Context context, FbUserSession fbUserSession) {
        C24750yX.A0I(context, fbUserSession);
        return this.A00.Axx(context, fbUserSession);
    }

    @Override // p000X.InterfaceC22290AjA
    public C169397vs Az6(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(interfaceC164647mX, 1);
        return this.A00.Az6(context, interfaceC164647mX);
    }

    @Override // p000X.InterfaceC22290AjA
    public int AzL(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(interfaceC164647mX, 1);
        return this.A00.AzL(context, interfaceC164647mX);
    }

    @Override // p000X.InterfaceC22290AjA
    public List AzO(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(interfaceC164647mX, 1);
        return this.A00.AzO(context, interfaceC164647mX);
    }

    @Override // p000X.InterfaceC22290AjA
    public int AzQ(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(interfaceC164647mX, 1);
        return this.A00.AzQ(context, interfaceC164647mX);
    }

    @Override // p000X.InterfaceC22183AhC
    public int Azb(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 1);
        return this.A00.Azb(context, interfaceC164647mX);
    }

    @Override // p000X.InterfaceC22183AhC
    public int Azc(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 1);
        return this.A00.Azc(context, interfaceC164647mX);
    }

    @Override // p000X.InterfaceC22183AhC
    public int Aze(Context context, FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(interfaceC164647mX, 2);
        return this.A00.Aze(context, fbUserSession, interfaceC164647mX);
    }

    @Override // p000X.InterfaceC22290AjA
    public int B2F(Context context) {
        C24750yX.A0G(context, 0);
        return this.A00.B2F(context);
    }

    @Override // p000X.InterfaceC22182AhB
    public int B2n(Context context) {
        return this.A00.B2n(context);
    }

    @Override // p000X.InterfaceC22182AhB
    public int B2q(Context context) {
        return this.A00.B2q(context);
    }

    @Override // p000X.InterfaceC22182AhB
    public int B2v(Context context) {
        return this.A00.B2v(context);
    }

    @Override // p000X.InterfaceC22290AjA
    public int B5N() {
        return this.A00.B5N();
    }

    @Override // p000X.InterfaceC22290AjA
    public int B5R(Context context) {
        C24750yX.A0G(context, 0);
        return this.A00.B5R(context);
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8j(Context context) {
        C24750yX.A0G(context, 0);
        return this.A00.B8j(context);
    }

    @Override // p000X.InterfaceC22143AgT
    public int B8l(Context context) {
        return this.A00.B8l(context);
    }

    @Override // p000X.InterfaceC22207Ahi
    public int B8m(Context context) {
        return this.A00.B8m(context);
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8n(Context context, Integer num, boolean z) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(num, 2);
        return this.A00.B8n(context, num, z);
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8o(Context context) {
        C24750yX.A0G(context, 0);
        return this.A00.B8o(context);
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8p(Context context, FbUserSession fbUserSession, Integer num, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(context, 1);
        C24750yX.A0G(num, 3);
        return this.A00.B8p(context, fbUserSession, num, z);
    }

    @Override // p000X.InterfaceC22207Ahi
    public int BCm(Context context) {
        return this.A00.BCm(context);
    }

    @Override // p000X.InterfaceC22143AgT
    public int BCq(Context context) {
        return this.A00.BCq(context);
    }

    @Override // p000X.InterfaceC22179Ah8
    public int BEe(Context context) {
        return this.A00.BEe(context);
    }

    @Override // p000X.InterfaceC22290AjA
    public int BHC(Context context) {
        C24750yX.A0G(context, 0);
        return this.A00.BHC(context);
    }

    @Override // p000X.InterfaceC22290AjA
    public int BHJ(Context context) {
        C24750yX.A0G(context, 0);
        return this.A00.BHJ(context);
    }

    @Override // p000X.InterfaceC22290AjA
    public int BHM(Context context) {
        C24750yX.A0G(context, 0);
        return this.A00.BHM(context);
    }

    @Override // p000X.InterfaceC22290AjA
    public int BIY(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(interfaceC164647mX, 1);
        return this.A00.BIY(context, interfaceC164647mX);
    }

    @Override // p000X.InterfaceC22290AjA
    public int BK4(Context context) {
        C24750yX.A0G(context, 0);
        return this.A00.BK4(context);
    }

    @Override // p000X.InterfaceC22290AjA
    public int BK9(Context context) {
        C24750yX.A0G(context, 0);
        return this.A00.BK9(context);
    }

    @Override // p000X.InterfaceC22290AjA
    public int BMQ(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(interfaceC164647mX, 1);
        return this.A00.BMQ(context, interfaceC164647mX);
    }
}
