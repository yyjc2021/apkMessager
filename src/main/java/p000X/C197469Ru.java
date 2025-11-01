package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$color.C01872;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.9Ru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197469Ru extends C96T implements InterfaceC22290AjA, InterfaceC22348Ak9 {
    public final ThreadThemeInfo A00;
    public final FbUserSession A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C197469Ru(FbUserSession fbUserSession, ThreadViewColorScheme threadViewColorScheme, ThreadThemeInfo threadThemeInfo) {
        super(threadViewColorScheme);
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A00 = threadThemeInfo;
    }

    public static final int A00(C197469Ru c197469Ru) {
        int i;
        ThreadThemeInfo threadThemeInfo = c197469Ru.A00;
        return (threadThemeInfo.A0T == -1 || (i = threadThemeInfo.A08) == 0) ? c197469Ru.A02.A0E.AjM() : i;
    }

    @Override // p000X.InterfaceC22179Ah8
    public int AWu(Context context) {
        return BHJ(context);
    }

    @Override // p000X.InterfaceC22178Ah7
    public int AX9(Context context) {
        return this.A02.A0E.AlR();
    }

    @Override // p000X.InterfaceC22178Ah7
    public int AXB(Context context) {
        return this.A02.A0E.B7S();
    }

    @Override // p000X.InterfaceC22207Ahi
    public int AiL(Context context) {
        return this.A02.A0E.AwF();
    }

    @Override // p000X.InterfaceC22178Ah7
    public int Aj5(Context context) {
        ThreadThemeInfo threadThemeInfo = this.A00;
        ImmutableList immutableList = threadThemeInfo.A0b;
        if (AbstractC165607oQ.A1a(immutableList)) {
            int i = threadThemeInfo.A08;
            return (i == 0 || i == -1) ? C18N.A1X(C1CO.A08(), 36315739492067482L) ? this.A02.A0E.Ac0() : context.getColor(C01872._name_removed__res_0x7f1802b7) : i;
        }
        Object objA0W = AbstractC12100Xa.A0W(immutableList);
        C24750yX.A0C(objA0W);
        return AnonymousClass001.A01(objA0W);
    }

    @Override // p000X.InterfaceC22141AgR
    public int Aku(Context context, boolean z) {
        MigColorScheme migColorScheme = this.A02.A0E;
        return z ? AbstractC43351vP.A06(migColorScheme.BOc(), 179) : migColorScheme.B98();
    }

    @Override // p000X.InterfaceC22141AgR
    public int Akv(Context context, boolean z) {
        MigColorScheme migColorScheme = this.A02.A0E;
        return z ? migColorScheme.Abh() : migColorScheme.BOd();
    }

    @Override // p000X.InterfaceC22207Ahi
    public int Ale(Context context) {
        return this.A02.A0E.BCT();
    }

    @Override // p000X.InterfaceC22179Ah8
    public int Amj(Context context) {
        return this.A02.A0E.B98();
    }

    @Override // p000X.InterfaceC22150Aga
    public int ArU(Context context) {
        return this.A02.A05;
    }

    @Override // p000X.InterfaceC22150Aga
    public int ArV(Context context) {
        return this.A02.A0E.BCT();
    }

    @Override // p000X.InterfaceC22153Agd
    public int Axw(Context context, FbUserSession fbUserSession) {
        return this.A02.A0E.Abh();
    }

    @Override // p000X.InterfaceC22153Agd
    public int Axx(Context context, FbUserSession fbUserSession) {
        return this.A02.A0E.BOd();
    }

    @Override // p000X.C96T, p000X.InterfaceC22290AjA
    public int AzL(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0I(context, interfaceC164647mX);
        if (((interfaceC164647mX instanceof C113935Wc) && C5x9.A03(((C113935Wc) interfaceC164647mX).A03)) || ((AbstractC187088rA) interfaceC164647mX).A0F) {
            Number number = (Number) AbstractC12100Xa.A0X(AqR(context));
            return number != null ? number.intValue() : A00(this);
        }
        ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315739492067482L);
        List list = this.A00.A0d;
        if (AbstractC165607oQ.A1a(list)) {
            list = C17700kr.A00;
        }
        return !list.isEmpty() ? AnonymousClass001.A01(AbstractC12100Xa.A0W(list)) : super.AzL(context, interfaceC164647mX);
    }

    @Override // p000X.InterfaceC22183AhC
    public int Azb(Context context, InterfaceC164647mX interfaceC164647mX) {
        return this.A02.A05;
    }

    @Override // p000X.InterfaceC22183AhC
    public int Azc(Context context, InterfaceC164647mX interfaceC164647mX) {
        return this.A02.A0E.B7S();
    }

    @Override // p000X.InterfaceC22183AhC
    public int Aze(Context context, FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX) {
        return this.A02.A0E.BCT();
    }

    @Override // p000X.InterfaceC22182AhB
    public int B2n(Context context) {
        return BHJ(context);
    }

    @Override // p000X.InterfaceC22182AhB
    public int B2q(Context context) {
        return this.A02.A0E.B98();
    }

    @Override // p000X.InterfaceC22182AhB
    public int B2v(Context context) {
        return this.A02.A0E.BCT();
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8j(Context context) {
        return this.A02.A0E.BCP();
    }

    @Override // p000X.InterfaceC22143AgT
    public int B8l(Context context) {
        return this.A02.A0E.AeB();
    }

    @Override // p000X.InterfaceC22207Ahi
    public int B8m(Context context) {
        return this.A02.A0E.AeB();
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8n(Context context, Integer num, boolean z) {
        Number number;
        int iIntValue;
        AbstractC93754aD.A1K(context, num);
        if (num != C0RG.A01) {
            List list = this.A00.A0d;
            if (AbstractC165607oQ.A1a(list)) {
                list = C17700kr.A00;
            }
            number = (Number) AbstractC12100Xa.A0X(list);
            if (number == null) {
                return this.A02.A05;
            }
        } else {
            if (z) {
                return AbstractC43351vP.A06(A00(this), 77);
            }
            ImmutableList immutableList = this.A00.A0d;
            C24750yX.A0C(immutableList);
            Number number2 = (Number) AbstractC12100Xa.A0V(immutableList);
            if (number2 == null || (iIntValue = number2.intValue()) == 0) {
                iIntValue = this.A02.A05;
            }
            if (BHC(context) != iIntValue) {
                return iIntValue;
            }
            number = (Number) AbstractC12100Xa.A0X(AqR(context));
            if (number == null) {
                return A00(this);
            }
        }
        return number.intValue();
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8o(Context context) {
        C24750yX.A0G(context, 0);
        return BHC(context);
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8p(Context context, FbUserSession fbUserSession, Integer num, boolean z) {
        C18P.A1J(context, num);
        if (num == C0RG.A01) {
            return z ? AbstractC43351vP.A05(1291845632, A00(this)) : this.A02.A0E.BCT();
        }
        MigColorScheme migColorScheme = this.A02.A0E;
        return z ? migColorScheme.B7S() : migColorScheme.BCT();
    }

    @Override // p000X.InterfaceC22207Ahi
    public int BCm(Context context) {
        return this.A02.A0E.BCk();
    }

    @Override // p000X.InterfaceC22143AgT
    public int BCq(Context context) {
        return this.A02.A07;
    }

    @Override // p000X.InterfaceC22179Ah8
    public int BEe(Context context) {
        return this.A02.A0E.BCT();
    }
}
