package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.6v9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147986v9 implements InterfaceC22290AjA, InterfaceC22348Ak9 {
    public final C84613wW A02;
    public final EnumC84603wV A03;
    public final ThreadViewColorScheme A04;
    public final ThreadThemeInfo A05;
    public final C273418w A01 = C273318u.A00(67372);
    public final C273418w A00 = C273318u.A00(69196);

    public C147986v9(EnumC84603wV enumC84603wV, ThreadViewColorScheme threadViewColorScheme, ThreadThemeInfo threadThemeInfo) {
        this.A05 = threadThemeInfo;
        this.A04 = threadViewColorScheme;
        this.A03 = enumC84603wV;
        this.A02 = new C84613wW(enumC84603wV, threadViewColorScheme, threadThemeInfo);
    }

    @NeverInline
    public static MigColorScheme A00(C147986v9 c147986v9) {
        MigColorScheme migColorScheme = c147986v9.A04.A0E;
        C24750yX.A0C(migColorScheme);
        return migColorScheme;
    }

    private final Integer A01(InterfaceC164647mX interfaceC164647mX) {
        if (interfaceC164647mX instanceof C131196Ff) {
            return C0RG.A0Y;
        }
        if (interfaceC164647mX.B09(C1297669b.A00) != null) {
            return C0RG.A01;
        }
        C130736Db c130736Db = (C130736Db) interfaceC164647mX.B09(C1299069p.A00);
        if (c130736Db != null && c130736Db.A04) {
            return C0RG.A0N;
        }
        C6FO c6fo = (C6FO) interfaceC164647mX.B09(C6FN.A00);
        Integer num = c6fo != null ? c6fo.A00 : null;
        Integer num2 = C0RG.A00;
        return num == num2 ? C0RG.A0u : num2;
    }

    @Override // p000X.InterfaceC22179Ah8
    public int AWu(Context context) {
        return this.A02.A03;
    }

    @Override // p000X.InterfaceC22178Ah7
    public int AX9(Context context) {
        return A00(this).AlR();
    }

    @Override // p000X.InterfaceC22178Ah7
    public int AXB(Context context) {
        return A00(this).B7S();
    }

    @Override // p000X.InterfaceC22290AjA
    public int AYB(Context context) {
        MigColorScheme migColorScheme = this.A04.A0E;
        C24750yX.A0C(migColorScheme);
        return migColorScheme.B7S();
    }

    @Override // p000X.InterfaceC22290AjA
    public int Ab8(Context context) {
        if (C24750yX.areEqual(this.A05.BLV(), AnonymousClass856.A00(C0RG.A0C))) {
            return AbstractC43351vP.A06(this.A04.A05, 153);
        }
        C84613wW c84613wW = this.A02;
        C84613wW.A00(c84613wW);
        ThreadThemeInfo threadThemeInfo = c84613wW.A07;
        MigColorScheme migColorScheme = c84613wW.A06.A0E;
        C24750yX.A0C(migColorScheme);
        int i = threadThemeInfo.A0O;
        return i == 0 ? migColorScheme.Ab7() : i;
    }

    @Override // p000X.InterfaceC22207Ahi
    public int AiL(Context context) {
        return A00(this).AwF();
    }

    @Override // p000X.InterfaceC22178Ah7
    public int Aj5(Context context) {
        Integer num = C0RG.A00;
        return this.A02.AcT(this.A03, num, num);
    }

    @Override // p000X.InterfaceC22141AgR
    public int Aku(Context context, boolean z) {
        MigColorScheme migColorSchemeA00 = A00(this);
        return z ? AbstractC43351vP.A06(migColorSchemeA00.BOc(), 179) : migColorSchemeA00.B98();
    }

    @Override // p000X.InterfaceC22141AgR
    public int Akv(Context context, boolean z) {
        MigColorScheme migColorSchemeA00 = A00(this);
        return z ? migColorSchemeA00.Abh() : migColorSchemeA00.BOd();
    }

    @Override // p000X.InterfaceC22207Ahi
    public int Ale(Context context) {
        return A00(this).BCT();
    }

    @Override // p000X.InterfaceC22179Ah8
    public int Amj(Context context) {
        return A00(this).Amk();
    }

    @Override // p000X.InterfaceC22290AjA
    public List AqR(Context context) {
        return this.A02.AqQ();
    }

    @Override // p000X.InterfaceC22150Aga
    public int ArU(Context context) {
        return this.A02.B6y(C0RG.A01);
    }

    @Override // p000X.InterfaceC22150Aga
    public int ArV(Context context) {
        return A00(this).BCT();
    }

    @Override // p000X.InterfaceC22153Agd
    public int Axw(Context context, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        boolean zA00 = ((C33151bO) C1C7.A05(fbUserSession, 68393)).A00();
        MigColorScheme migColorSchemeA00 = A00(this);
        return zA00 ? migColorSchemeA00.BOd() : migColorSchemeA00.Abh();
    }

    @Override // p000X.InterfaceC22153Agd
    public int Axx(Context context, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        boolean zA00 = ((C33151bO) C1C7.A05(fbUserSession, 68393)).A00();
        MigColorScheme migColorSchemeA00 = A00(this);
        return zA00 ? migColorSchemeA00.Abh() : migColorSchemeA00.BOd();
    }

    @Override // p000X.InterfaceC22290AjA
    public C169397vs Az6(Context context, InterfaceC164647mX interfaceC164647mX) {
        EnumC113145Sj enumC113145Sj;
        C24750yX.A0G(context, 0);
        C24750yX.A0G(interfaceC164647mX, 1);
        C131036Em c131036Em = (C131036Em) interfaceC164647mX.B09(C5WK.A00);
        boolean z = false;
        if (c131036Em != null && (enumC113145Sj = c131036Em.A01) != null && (enumC113145Sj.isAvatarType || enumC113145Sj == EnumC113145Sj.A0C || enumC113145Sj == EnumC113145Sj.A0D)) {
            z = true;
        }
        if (!z) {
            Integer numA01 = A01(interfaceC164647mX);
            C84613wW c84613wW = this.A02;
            Integer num = ((AbstractC187088rA) interfaceC164647mX).A0F ? C0RG.A00 : C0RG.A01;
            C24750yX.A0G(num, 0);
            C24750yX.A0G(numA01, 1);
            Integer num2 = C0RG.A01;
            if (numA01 == num2) {
                num = num2;
            }
            int iIntValue = num.intValue();
            C84613wW.A00(c84613wW);
            C169397vs c169397vsA01 = iIntValue != 0 ? C84583wT.A01(c84613wW.A07) : C84583wT.A02(c84613wW.A07);
            if (c169397vsA01 != null) {
                return c169397vsA01;
            }
            int iIntValue2 = numA01.intValue();
            if (iIntValue2 == 4 || iIntValue2 == 2 || iIntValue2 == 6) {
                int iA00 = C173898Aa.A00(context);
                MigColorScheme migColorScheme = this.A04.A0E;
                C24750yX.A0C(migColorScheme);
                return new C169397vs(iA00, migColorScheme.BCk());
            }
        }
        return null;
    }

    @Override // p000X.InterfaceC22290AjA
    public int AzL(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 1);
        if ((interfaceC164647mX instanceof C113935Wc) && C5x9.A03(((C113935Wc) interfaceC164647mX).A03)) {
            return this.A02.Art(this.A03);
        }
        return this.A02.AcT(this.A03, ((AbstractC187088rA) interfaceC164647mX).A0F ? C0RG.A00 : C0RG.A01, A01(interfaceC164647mX));
    }

    @Override // p000X.InterfaceC22290AjA
    public List AzO(Context context, InterfaceC164647mX interfaceC164647mX) {
        ImmutableList immutableListAqQ;
        Number number;
        C24750yX.A0G(interfaceC164647mX, 1);
        if (((AbstractC187088rA) interfaceC164647mX).A0F || ((interfaceC164647mX instanceof C113935Wc) && C5x9.A03(((C113935Wc) interfaceC164647mX).A03))) {
            immutableListAqQ = this.A02.AqQ();
        } else {
            immutableListAqQ = this.A05.A0d;
            C24750yX.A0C(immutableListAqQ);
        }
        return (immutableListAqQ.size() < 2 || ((number = (Number) AbstractC12100Xa.A0U(immutableListAqQ)) != null && number.intValue() == 0)) ? C17700kr.A00 : immutableListAqQ;
    }

    @Override // p000X.InterfaceC22290AjA
    public int AzQ(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(interfaceC164647mX, 1);
        if (((AbstractC187088rA) interfaceC164647mX).A0F) {
            return BIY(context, interfaceC164647mX);
        }
        MigColorScheme migColorScheme = this.A04.A0E;
        C24750yX.A0C(migColorScheme);
        return migColorScheme.BCP();
    }

    @Override // p000X.InterfaceC22183AhC
    public int Azb(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 1);
        return this.A02.AcT(this.A03, ((AbstractC187088rA) interfaceC164647mX).A0F ? C0RG.A00 : C0RG.A01, C0RG.A01);
    }

    @Override // p000X.InterfaceC22183AhC
    public int Azc(Context context, InterfaceC164647mX interfaceC164647mX) {
        return A00(this).B7S();
    }

    @Override // p000X.InterfaceC22183AhC
    public int Aze(Context context, FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX) {
        MigColorScheme migColorScheme = this.A04.A0E;
        C24750yX.A0C(migColorScheme);
        return migColorScheme.BCT();
    }

    @Override // p000X.InterfaceC22290AjA
    public /* synthetic */ int B2F(Context context) {
        C24750yX.A0G(context, 1);
        return context.getColor(C01872._name_removed__res_0x7f180331);
    }

    @Override // p000X.InterfaceC22182AhB
    public int B2n(Context context) {
        return this.A02.A03;
    }

    @Override // p000X.InterfaceC22182AhB
    public int B2q(Context context) {
        return A00(this).Amk();
    }

    @Override // p000X.InterfaceC22182AhB
    public int B2v(Context context) {
        MigColorScheme migColorScheme = this.A04.A0E;
        C24750yX.A0C(migColorScheme);
        return migColorScheme.BCT();
    }

    @Override // p000X.InterfaceC22290AjA
    public /* synthetic */ int B5N() {
        return 0;
    }

    @Override // p000X.InterfaceC22290AjA
    public int B5R(Context context) {
        MigColorScheme migColorScheme = this.A04.A0E;
        C24750yX.A0C(migColorScheme);
        return migColorScheme.Az7();
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8j(Context context) {
        MigColorScheme migColorScheme = this.A04.A0E;
        C24750yX.A0C(migColorScheme);
        return migColorScheme.BCP();
    }

    @Override // p000X.InterfaceC22143AgT
    public int B8l(Context context) {
        return A00(this).AeB();
    }

    @Override // p000X.InterfaceC22207Ahi
    public int B8m(Context context) {
        return A00(this).AeB();
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8n(Context context, Integer num, boolean z) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(num, 2);
        int iIntValue = num.intValue();
        if (iIntValue != 1) {
            if (iIntValue != 0) {
                throw C18N.A16();
            }
            this.A01.A00.get();
            ThreadThemeInfo threadThemeInfo = this.A05;
            int iAcT = this.A02.AcT(this.A03, C0RG.A01, C0RG.A00);
            int i = threadThemeInfo.A0L;
            return i != 0 ? i : iAcT;
        }
        if (z) {
            int iAjM = this.A05.A08;
            if (iAjM == 0) {
                iAjM = A00(this).AjM();
            }
            return AbstractC43351vP.A06(iAjM, 77);
        }
        Integer num2 = C0RG.A01;
        Integer num3 = C0RG.A00;
        C84613wW c84613wW = this.A02;
        EnumC84603wV enumC84603wV = this.A03;
        int iAcT2 = c84613wW.AcT(enumC84603wV, num2, num3);
        return iAcT2 == c84613wW.A02 ? c84613wW.AcT(enumC84603wV, num3, num3) : iAcT2;
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8o(Context context) {
        C24750yX.A0G(context, 0);
        return this.A02.A02;
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8p(Context context, FbUserSession fbUserSession, Integer num, boolean z) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(num, 3);
        int iIntValue = num.intValue();
        if (iIntValue != 1) {
            if (iIntValue != 0) {
                throw C18N.A16();
            }
            MigColorScheme migColorScheme = this.A04.A0E;
            C24750yX.A0C(migColorScheme);
            return z ? migColorScheme.B7S() : migColorScheme.BCT();
        }
        if (!z) {
            return A00(this).BCT();
        }
        int iAjM = this.A05.A08;
        if (iAjM == 0) {
            iAjM = A00(this).AjM();
        }
        return AbstractC43351vP.A05(1291845632, iAjM);
    }

    @Override // p000X.InterfaceC22207Ahi
    public int BCm(Context context) {
        return A00(this).BCk();
    }

    @Override // p000X.InterfaceC22143AgT
    public int BCq(Context context) {
        return this.A04.A07;
    }

    @Override // p000X.InterfaceC22179Ah8
    public int BEe(Context context) {
        MigColorScheme migColorScheme = this.A04.A0E;
        C24750yX.A0C(migColorScheme);
        return migColorScheme.BCT();
    }

    @Override // p000X.InterfaceC22290AjA
    public int BHC(Context context) {
        return this.A02.A02;
    }

    @Override // p000X.InterfaceC22290AjA
    public int BHJ(Context context) {
        return this.A02.A03;
    }

    @Override // p000X.InterfaceC22290AjA
    public int BHM(Context context) {
        return this.A02.A04;
    }

    @Override // p000X.InterfaceC22290AjA
    public int BIY(Context context, InterfaceC164647mX interfaceC164647mX) {
        EnumC113145Sj enumC113145Sj;
        C24750yX.A0G(interfaceC164647mX, 1);
        C131036Em c131036Em = (C131036Em) interfaceC164647mX.B09(C5WK.A00);
        if (c131036Em == null || (enumC113145Sj = c131036Em.A01) == null || !(enumC113145Sj == EnumC113145Sj.A0C || enumC113145Sj == EnumC113145Sj.A0D)) {
            return this.A02.B2J(((AbstractC187088rA) interfaceC164647mX).A0F ? C0RG.A00 : C0RG.A01, A01(interfaceC164647mX));
        }
        return A00(this).BOd();
    }

    @Override // p000X.InterfaceC22290AjA
    public int BK4(Context context) {
        return this.A05.A0P;
    }

    @Override // p000X.InterfaceC22290AjA
    public int BK9(Context context) {
        MigColorScheme migColorScheme = this.A04.A0E;
        C24750yX.A0C(migColorScheme);
        return migColorScheme.BCO();
    }

    @Override // p000X.InterfaceC22290AjA
    public int BMQ(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 1);
        if ((interfaceC164647mX instanceof C113935Wc) && C5x9.A03(((C113935Wc) interfaceC164647mX).A03)) {
            return this.A02.Art(this.A03);
        }
        Integer num = C0RG.A00;
        return this.A02.AcT(this.A03, num, num);
    }
}
