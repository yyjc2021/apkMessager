package p000X;

import android.content.Context;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.96T */
/* loaded from: classes5.dex */
public class C96T implements InterfaceC22290AjA {
    public final int A00;
    public final int A01;
    public final ThreadViewColorScheme A02;

    public C96T(Context context) {
        ThreadViewColorScheme threadViewColorScheme = (ThreadViewColorScheme) AbstractC272018e.A07(context, 66153);
        MigColorScheme migColorScheme = threadViewColorScheme.A0E;
        int iAjM = migColorScheme.AjM();
        this.A02 = threadViewColorScheme;
        this.A01 = iAjM;
        this.A00 = migColorScheme.BHB();
    }

    @Override // p000X.InterfaceC22290AjA
    public int AYB(Context context) {
        return this.A02.A0E.B7S();
    }

    @Override // p000X.InterfaceC22290AjA
    public int Ab8(Context context) {
        ThreadViewColorScheme threadViewColorScheme;
        if (this instanceof C197469Ru) {
            C197469Ru c197469Ru = (C197469Ru) this;
            boolean zAreEqual = C24750yX.areEqual(c197469Ru.A00.BLV(), AnonymousClass856.A00(C0RG.A0C));
            threadViewColorScheme = c197469Ru.A02;
            if (zAreEqual) {
                return AbstractC43351vP.A06(threadViewColorScheme.A05, 153);
            }
        } else {
            threadViewColorScheme = this.A02;
        }
        return threadViewColorScheme.A0E.Ab7();
    }

    @Override // p000X.InterfaceC22290AjA
    public List AqR(Context context) {
        if (this instanceof C197469Ru) {
            C197469Ru c197469Ru = (C197469Ru) this;
            ThreadThemeInfo threadThemeInfo = c197469Ru.A00;
            ImmutableList immutableList = threadThemeInfo.A0b;
            if (!AbstractC165607oQ.A1a(immutableList)) {
                return immutableList;
            }
            if (C18N.A1X(C1CO.A08(), 36315739492067482L) && threadThemeInfo.A0T == -1) {
                MigColorScheme migColorScheme = c197469Ru.A02.A0E;
                return AbstractC16250gj.A1H(Integer.valueOf(migColorScheme.B8D()), Integer.valueOf(migColorScheme.Ac0()));
            }
        }
        return C17700kr.A00;
    }

    @Override // p000X.InterfaceC22290AjA
    public /* synthetic */ C169397vs Az6(Context context, InterfaceC164647mX interfaceC164647mX) {
        return AbstractC204289mn.A00(context);
    }

    @Override // p000X.InterfaceC22290AjA
    public int AzL(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0I(context, interfaceC164647mX);
        return !((AbstractC187088rA) interfaceC164647mX).A0F ? this.A02.A05 : BMQ(context, interfaceC164647mX);
    }

    @Override // p000X.InterfaceC22290AjA
    public /* synthetic */ List AzO(Context context, InterfaceC164647mX interfaceC164647mX) {
        if (!(this instanceof C197469Ru)) {
            C24750yX.A0G(context, 1);
            return AqR(context);
        }
        C197469Ru c197469Ru = (C197469Ru) this;
        C24750yX.A0I(context, interfaceC164647mX);
        if (((AbstractC187088rA) interfaceC164647mX).A0F) {
            return c197469Ru.AqR(context);
        }
        ImmutableList immutableList = c197469Ru.A00.A0d;
        return AbstractC165607oQ.A1a(immutableList) ? C17700kr.A00 : immutableList;
    }

    @Override // p000X.InterfaceC22290AjA
    public int AzQ(Context context, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0I(context, interfaceC164647mX);
        return ((AbstractC187088rA) interfaceC164647mX).A0F ? BIY(context, interfaceC164647mX) : this.A02.A0E.Ask();
    }

    @Override // p000X.InterfaceC22290AjA
    public /* synthetic */ int B2F(Context context) {
        C24750yX.A0G(context, 1);
        return context.getColor(C01872._name_removed__res_0x7f180331);
    }

    @Override // p000X.InterfaceC22290AjA
    public int B5N() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22290AjA
    public int B5R(Context context) {
        return this.A02.A0E.Az7();
    }

    @Override // p000X.InterfaceC22290AjA
    public int BHC(Context context) {
        ThreadViewColorScheme threadViewColorScheme;
        if (this instanceof C197469Ru) {
            C197469Ru c197469Ru = (C197469Ru) this;
            C24750yX.A0G(context, 0);
            int i = c197469Ru.A00.A0O;
            if (i != 0) {
                return i;
            }
            threadViewColorScheme = c197469Ru.A02;
        } else {
            threadViewColorScheme = this.A02;
        }
        return threadViewColorScheme.A0E.BHB();
    }

    @Override // p000X.InterfaceC22290AjA
    public /* synthetic */ int BHJ(Context context) {
        if (!(this instanceof C197469Ru)) {
            C24750yX.A0G(context, 1);
            return this.A02.A0E.BCT();
        }
        C197469Ru c197469Ru = (C197469Ru) this;
        int i = c197469Ru.A00.A08;
        return i == 0 ? c197469Ru.A02.A0E.AjM() : i;
    }

    @Override // p000X.InterfaceC22290AjA
    public int BHM(Context context) {
        return this.A02.A0E.BCT();
    }

    @Override // p000X.InterfaceC22290AjA
    public int BIY(Context context, InterfaceC164647mX interfaceC164647mX) {
        int iAzL;
        C24750yX.A0I(context, interfaceC164647mX);
        C5WK c5wk = C5WK.A00;
        C131036Em c131036Em = (C131036Em) interfaceC164647mX.B09(c5wk);
        if ((c131036Em != null ? c131036Em.A01 : null) != EnumC113145Sj.A0D) {
            C131036Em c131036Em2 = (C131036Em) interfaceC164647mX.B09(c5wk);
            if ((c131036Em2 != null ? c131036Em2.A01 : null) != EnumC113145Sj.A0C && ((iAzL = AzL(context, interfaceC164647mX)) == 0 || !C0BV.A01(iAzL))) {
                return this.A02.A0E.Abh();
            }
        }
        return this.A02.A0E.BOd();
    }

    @Override // p000X.InterfaceC22290AjA
    public int BK4(Context context) {
        if (this instanceof C197469Ru) {
            return ((C197469Ru) this).A00.A0P;
        }
        return 0;
    }

    @Override // p000X.InterfaceC22290AjA
    public int BK9(Context context) {
        return this.A02.A0E.BCO();
    }

    @Override // p000X.InterfaceC22290AjA
    public int BMQ(Context context, InterfaceC164647mX interfaceC164647mX) {
        if (!(this instanceof C197469Ru)) {
            return this.A01;
        }
        C197469Ru c197469Ru = (C197469Ru) this;
        C24750yX.A0I(context, interfaceC164647mX);
        Number number = (Number) AbstractC12100Xa.A0X(c197469Ru.AqR(context));
        return number != null ? number.intValue() : C197469Ru.A00(c197469Ru);
    }

    public /* synthetic */ C96T(ThreadViewColorScheme threadViewColorScheme) {
        MigColorScheme migColorScheme = threadViewColorScheme.A0E;
        int iAjM = migColorScheme.AjM();
        this.A02 = threadViewColorScheme;
        this.A01 = iAjM;
        this.A00 = migColorScheme.BHB();
    }
}
