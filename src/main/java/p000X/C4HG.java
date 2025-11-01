package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.4HG, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4HG implements C2YB {
    public C1GB A00(C41681s6 c41681s6, C3d3 c3d3, Object obj) {
        EnumC34131dQ enumC34131dQ;
        C81933r6 c81933r6 = (C81933r6) this;
        C2Z4 c2z4 = (C2Z4) obj;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c2z4, 1);
        C24750yX.A0G(c3d3, 2);
        C53122Yn c53122YnA00 = AbstractC53102Yl.A00((!((C52992Xz) c3d3).A04 || c81933r6.A01) ? C0RG.A01 : C0RG.A0N);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C2ZG c2zgA05 = C2ZF.A05(c41681s6);
        c2zgA05.A2P(fbUserSessionA06);
        c2zgA05.A2T(c2z4.A01);
        C29V c29v = C81933r6.A02;
        c2zgA05.A2Q(c29v);
        c2zgA05.A2R(c53122YnA00.A06);
        MigColorScheme migColorScheme = c81933r6.A00;
        c2zgA05.A2S(migColorScheme);
        int iIntValue = c2z4.A00.intValue();
        if (iIntValue == 1) {
            enumC34131dQ = EnumC34131dQ.A1Y;
        } else {
            if (iIntValue != 0) {
                throw new C0zg();
            }
            enumC34131dQ = EnumC34131dQ.A5b;
        }
        c2zgA05.A01.A00 = ((C45801zo) C272118f.A01(67699)).A02(((C45761zk) C272118f.A01(16710)).A05(enumC34131dQ, EnumC45771zl.SIZE_32), migColorScheme.CsG(c29v));
        return c2zgA05.A2N();
    }

    @Override // p000X.C2YB
    public final C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
        C24750yX.A0G(c41681s6, 0);
        if (obj2 instanceof C3d3) {
            return A00(c41681s6, (C3d3) obj2, obj);
        }
        throw AnonymousClass002.A05(obj2, "Expected ThreadRow auxiliary data, got: ", AnonymousClass001.A0k());
    }
}
