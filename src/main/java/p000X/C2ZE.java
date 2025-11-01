package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.2ZE, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2ZE extends C4HG {
    public final C29V A00;
    public final MigColorScheme A01;
    public final boolean A02;

    public C2ZE(C29V c29v, MigColorScheme migColorScheme, boolean z) {
        C24750yX.A0G(migColorScheme, 1);
        this.A01 = migColorScheme;
        this.A00 = c29v;
        this.A02 = z;
    }

    @Override // p000X.C4HG
    public /* bridge */ /* synthetic */ C1GB A00(C41681s6 c41681s6, C3d3 c3d3, Object obj) {
        Integer num;
        InterfaceC89574Fu interfaceC89574Fu = (InterfaceC89574Fu) obj;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(interfaceC89574Fu, 1);
        C24750yX.A0G(c3d3, 2);
        C52992Xz c52992Xz = (C52992Xz) c3d3;
        C53092Yk c53092Yk = (C53092Yk) c52992Xz.A01.A00(C53092Yk.A01);
        if (c53092Yk == null || (num = c53092Yk.A00) == null) {
            num = (!c52992Xz.A04 || this.A02) ? C0RG.A01 : C0RG.A0N;
        }
        C53122Yn c53122YnA00 = AbstractC53102Yl.A00(num);
        C29V c29v = this.A00;
        if (c29v == null) {
            c29v = c53122YnA00.A02;
        }
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C2ZG c2zgA05 = C2ZF.A05(c41681s6);
        c2zgA05.A2P(fbUserSessionA06);
        c2zgA05.A2T(interfaceC89574Fu.getText());
        c2zgA05.A2Q(c29v);
        c2zgA05.A2R(c53122YnA00.A06);
        c2zgA05.A2S(this.A01);
        return c2zgA05.A2N();
    }
}
