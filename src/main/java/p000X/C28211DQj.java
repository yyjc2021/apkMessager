package p000X;

import android.content.Context;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.DQj */
/* loaded from: classes6.dex */
public final class C28211DQj implements InterfaceC36322HNx {

    /* renamed from: $t */
    public final int f1275$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    public C28211DQj(int i, Object obj, Object obj2, boolean z) {
        this.f1275$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = z;
    }

    @Override // p000X.InterfaceC36322HNx
    public final void CIh(InterfaceC36411HRl interfaceC36411HRl) {
        int i;
        AbstractC198779aH abstractC198779aH;
        if (this.f1275$t == 0) {
            C24750yX.A0G(interfaceC36411HRl, 0);
            CxO cxO = (CxO) this.A01;
            int iAs9 = interfaceC36411HRl.As9();
            boolean z = this.A02;
            if (iAs9 == R.id._name_removed__res_0x7f0b0950) {
                CxO.A00(cxO);
            } else if (iAs9 == R.id._name_removed__res_0x7f0b094f) {
                C27596CyH c27596CyH = cxO.A05;
                if (c27596CyH != null) {
                    c27596CyH.A01(cxO.A07, "chat_theme_picker", cxO.A09, cxO.A08);
                }
            } else if (iAs9 == R.id._name_removed__res_0x7f0b0951) {
                HRJ hrj = (HRJ) C273318u.A05(cxO.A00, 65696);
                String strValueOf = String.valueOf(cxO.A07.A0S);
                ThreadKey threadKey = cxO.A03;
                if (threadKey == null) {
                    throw AnonymousClass001.A0O();
                }
                C0X0 c0x0 = cxO.A01;
                C24750yX.A0G(c0x0, 2);
                C135276Vx.A05(c0x0, EnumC113335Tj.A03, (C135276Vx) hrj, threadKey, strValueOf);
                hrj.A5R(new C28143DNt(0, cxO, z));
            }
            D5Q d5q = cxO.A04;
            if (d5q != null) {
                d5q.A01();
            }
            cxO.A04 = null;
            return;
        }
        C24750yX.A0G(interfaceC36411HRl, 0);
        int iAs92 = interfaceC36411HRl.As9();
        Function1 function1 = (Function1) this.A00;
        if (iAs92 == 92) {
            AbstractC165617oR.A1Z(function1, true);
            abstractC198779aH = C25820CEi.A00;
        } else {
            AbstractC165617oR.A1Z(function1, false);
            Context context = ((D4Y) this.A01).A00;
            switch (iAs92) {
                case 85:
                    i = 2132019654;
                    break;
                case 86:
                    i = 2132019655;
                    break;
                case 87:
                    i = 2132019656;
                    break;
                case 88:
                    i = 2132019657;
                    break;
                case 89:
                    i = 2132019659;
                    break;
                case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                    i = 2132019660;
                    break;
                case 91:
                    i = 2132019661;
                    break;
                default:
                    throw AbstractC10760Rg.A03("Invalid menu item id: ", iAs92);
            }
            String strA0t = C18N.A0t(context, i);
            boolean z2 = this.A02;
            C9UV c9uv = new C9UV();
            c9uv.A00 = strA0t;
            c9uv.A01 = z2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            abstractC198779aH = c9uv;
        }
        D4Y d4y = (D4Y) this.A01;
        ((C201479hG) C273318u.A05(d4y.A00, 69531)).A01(d4y.A01, d4y.A02, abstractC198779aH);
    }
}
