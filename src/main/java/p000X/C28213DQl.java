package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* renamed from: X.DQl */
/* loaded from: classes6.dex */
public final class C28213DQl implements InterfaceC36322HNx {
    public final /* synthetic */ C27644CzF A00;
    public final /* synthetic */ CXl A01;
    public final /* synthetic */ ThreadThemeInfo A02;
    public final /* synthetic */ Integer A03;
    public final /* synthetic */ boolean A04;

    public C28213DQl(C27644CzF c27644CzF, CXl cXl, ThreadThemeInfo threadThemeInfo, Integer num, boolean z) {
        this.A00 = c27644CzF;
        this.A02 = threadThemeInfo;
        this.A01 = cXl;
        this.A04 = z;
        this.A03 = num;
    }

    @Override // p000X.InterfaceC36322HNx
    public final void CIh(InterfaceC36411HRl interfaceC36411HRl) {
        ThreadKey threadKey;
        C135276Vx c135276Vx;
        EnumC113335Tj enumC113335Tj;
        C24750yX.A0G(interfaceC36411HRl, 0);
        C27644CzF c27644CzF = this.A00;
        int iAs9 = interfaceC36411HRl.As9();
        ThreadThemeInfo threadThemeInfo = this.A02;
        CXl cXl = this.A01;
        boolean z = this.A04;
        Integer num = this.A03;
        if (iAs9 == R.id._name_removed__res_0x7f0b0950) {
            C27644CzF.A00(c27644CzF);
        } else if (iAs9 == R.id._name_removed__res_0x7f0b094f) {
            cXl.A00(c27644CzF.A02, c27644CzF.A08, threadThemeInfo);
        } else if (iAs9 == R.id._name_removed__res_0x7f0b0951 && (threadKey = c27644CzF.A08) != null) {
            HRJ hrj = (HRJ) C273318u.A05(c27644CzF.A00, 65696);
            Integer num2 = C0RG.A1G;
            String strValueOf = String.valueOf(threadThemeInfo.A0S);
            C0X0 c0x0 = c27644CzF.A01;
            if (num == num2) {
                if (c0x0 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c135276Vx = (C135276Vx) hrj;
                enumC113335Tj = EnumC113335Tj.A0i;
            } else {
                if (c0x0 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c135276Vx = (C135276Vx) hrj;
                enumC113335Tj = EnumC113335Tj.A03;
            }
            C135276Vx.A05(c0x0, enumC113335Tj, c135276Vx, threadKey, strValueOf);
            hrj.A5R(new C28143DNt(1, c27644CzF, z));
        }
        D5Q d5q = c27644CzF.A09;
        if (d5q != null) {
            d5q.A01();
        }
        c27644CzF.A09 = null;
    }
}
