package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class KI8 implements InterfaceC22290AjA, InterfaceC22179Ah8, InterfaceC22208Ahj, InterfaceC22183AhC, InterfaceC22153Agd, InterfaceC22348Ak9 {
    @Override // p000X.InterfaceC22179Ah8
    public int AWu(Context context) {
        return AbstractC36437HSs.A0e(context).A00(EnumC41571rt.A01);
    }

    @Override // p000X.InterfaceC22178Ah7
    public int AX9(Context context) {
        return AbstractC22353AkE.A03(context, EnumC41571rt.A0I);
    }

    @Override // p000X.InterfaceC22178Ah7
    public int AXB(Context context) {
        return C41601rw.A02.A02(context);
    }

    @Override // p000X.InterfaceC22178Ah7
    public int Aj5(Context context) {
        return AbstractC22353AkE.A03(context, EnumC41571rt.A01);
    }

    @Override // p000X.InterfaceC22141AgR
    public int Aku(Context context, boolean z) {
        C24750yX.A0G(context, 0);
        return AbstractC22353AkE.A03(context, EnumC41571rt.A1A);
    }

    @Override // p000X.InterfaceC22141AgR
    public int Akv(Context context, boolean z) {
        C24750yX.A0G(context, 0);
        return AbstractC22353AkE.A03(context, EnumC41571rt.A1A);
    }

    @Override // p000X.InterfaceC22179Ah8
    public int Amj(Context context) {
        return AbstractC36437HSs.A0e(context).A00(EnumC41571rt.A2T);
    }

    @Override // p000X.InterfaceC22290AjA
    public List AqR(Context context) {
        return C17700kr.A00;
    }

    @Override // p000X.InterfaceC22150Aga
    public int ArU(Context context) {
        return AbstractC36437HSs.A0e(context).A00(EnumC41571rt.A0O);
    }

    @Override // p000X.InterfaceC22150Aga
    public int ArV(Context context) {
        return AbstractC36437HSs.A0e(context).A00(EnumC41571rt.A0e);
    }

    @Override // p000X.InterfaceC22153Agd
    public int Axw(Context context, FbUserSession fbUserSession) {
        C24750yX.A0G(context, 0);
        return C41601rw.A02.A02(context);
    }

    @Override // p000X.InterfaceC22153Agd
    public int Axx(Context context, FbUserSession fbUserSession) {
        C24750yX.A0G(context, 0);
        return AbstractC36435HSq.A0H(context);
    }

    @Override // p000X.InterfaceC22290AjA
    public C169397vs Az6(Context context, InterfaceC164647mX interfaceC164647mX) {
        boolean zA0V = C24750yX.A0V(context, interfaceC164647mX);
        C6FO c6fo = (C6FO) interfaceC164647mX.B09(C6FN.A00);
        if (c6fo == null || c6fo.A00.intValue() != zA0V) {
            return AbstractC204289mn.A00(context);
        }
        return null;
    }

    @Override // p000X.InterfaceC22290AjA
    public int AzL(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0I(context, interfaceC164647mX);
        return AbstractC36437HSs.A0e(context).A00(((AbstractC187088rA) interfaceC164647mX).A0F ? EnumC41571rt.A01 : EnumC41571rt.A0O);
    }

    @Override // p000X.InterfaceC22290AjA
    public /* synthetic */ List AzO(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(context, 1);
        return C17700kr.A00;
    }

    @Override // p000X.InterfaceC22290AjA
    public int AzQ(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0I(context, interfaceC164647mX);
        return AbstractC36437HSs.A0e(context).A00(((AbstractC187088rA) interfaceC164647mX).A0F ? EnumC41571rt.A29 : EnumC41571rt.A1e);
    }

    @Override // p000X.InterfaceC22183AhC
    public int Azb(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 1);
        return AbstractC36437HSs.A0e(context).A00(((AbstractC187088rA) interfaceC164647mX).A0F ? EnumC41571rt.A02 : EnumC41571rt.A2M);
    }

    @Override // p000X.InterfaceC22183AhC
    public int Azc(Context context, InterfaceC164647mX interfaceC164647mX) {
        return AbstractC36437HSs.A0e(context).A00(EnumC41571rt.A1X);
    }

    @Override // p000X.InterfaceC22183AhC
    public int Aze(Context context, FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 2);
        return 2130706432;
    }

    @Override // p000X.InterfaceC22290AjA
    public /* synthetic */ int B2F(Context context) {
        C24750yX.A0G(context, 1);
        return context.getColor(C01872._name_removed__res_0x7f180331);
    }

    @Override // p000X.InterfaceC22182AhB
    public int B2n(Context context) {
        return AbstractC36437HSs.A0e(context).A00(EnumC41571rt.A01);
    }

    @Override // p000X.InterfaceC22182AhB
    public int B2q(Context context) {
        return AbstractC36437HSs.A0e(context).A00(EnumC41571rt.A2T);
    }

    @Override // p000X.InterfaceC22182AhB
    public int B2v(Context context) {
        return BHM(context);
    }

    @Override // p000X.InterfaceC22290AjA
    public int B5N() {
        return 0;
    }

    @Override // p000X.InterfaceC22290AjA
    public int B5R(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC22353AkE.A03(context, EnumC41571rt.A2W);
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8j(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC22353AkE.A03(context, EnumC41571rt.A1A);
    }

    @Override // p000X.InterfaceC22143AgT
    public int B8l(Context context) {
        return AbstractC22353AkE.A03(context, EnumC41571rt.A1F);
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8o(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC22353AkE.A03(context, EnumC41571rt.A0I);
    }

    @Override // p000X.InterfaceC22143AgT
    public int BCq(Context context) {
        return AbstractC22353AkE.A03(context, EnumC41571rt.A1m);
    }

    @Override // p000X.InterfaceC22179Ah8
    public int BEe(Context context) {
        return BHM(context);
    }

    @Override // p000X.InterfaceC22290AjA
    public int BHC(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC36437HSs.A0e(context).A00(EnumC41571rt.A29);
    }

    @Override // p000X.InterfaceC22290AjA
    public int BHJ(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC36437HSs.A0e(context).A00(EnumC41571rt.A0B);
    }

    @Override // p000X.InterfaceC22290AjA
    public int BHM(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC36437HSs.A0e(context).A00(EnumC41571rt.A20);
    }

    @Override // p000X.InterfaceC22290AjA
    public int BIY(Context context, InterfaceC164647mX interfaceC164647mX) {
        C41601rw c41601rwA0e;
        EnumC41571rt enumC41571rt;
        boolean zA0V = C24750yX.A0V(context, interfaceC164647mX);
        if (((AbstractC187088rA) interfaceC164647mX).A0F) {
            c41601rwA0e = AbstractC36437HSs.A0e(context);
            enumC41571rt = EnumC41571rt.A1Z;
        } else {
            C130736Db c130736Db = (C130736Db) interfaceC164647mX.B09(C1299069p.A00);
            if (c130736Db == null || c130736Db.A04 != zA0V) {
                c41601rwA0e = AbstractC36437HSs.A0e(context);
                enumC41571rt = EnumC41571rt.A1X;
            } else {
                c41601rwA0e = AbstractC36437HSs.A0e(context);
                enumC41571rt = EnumC41571rt.A20;
            }
        }
        return c41601rwA0e.A00(enumC41571rt);
    }

    @Override // p000X.InterfaceC22290AjA
    public int BMQ(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(context, 0);
        return AbstractC36437HSs.A0e(context).A00(EnumC41571rt.A01);
    }
}
