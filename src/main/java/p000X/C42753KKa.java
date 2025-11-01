package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.KKa */
/* loaded from: classes8.dex */
public final class C42753KKa implements InterfaceC44798L6c {
    public Integer A00;
    public Integer A01;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x008d  */
    @Override // p000X.InterfaceC44386Kvp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object CsN(Context context, InterfaceC44222Kt4 interfaceC44222Kt4) {
        Integer num;
        S2E s2e;
        C42756KKd c42756KKd;
        Integer num2;
        EnumC41571rt enumC41571rt;
        boolean zA0Q = C24750yX.A0Q(0, context, interfaceC44222Kt4);
        if (IFY.A00(zA0Q ? 1 : 0, interfaceC44222Kt4)) {
            Integer num3 = this.A01;
            Integer num4 = this.A00;
            int iIntValue = num3.intValue();
            if (iIntValue == 0) {
                num2 = C0RG.A0C;
            } else if (iIntValue == zA0Q) {
                num2 = C0RG.A0Y;
            } else if (iIntValue == 2) {
                num2 = C0RG.A00;
            } else if (iIntValue == 3) {
                num2 = C0RG.A01;
            } else {
                if (iIntValue != 4) {
                    throw C18N.A16();
                }
                num2 = C0RG.A0j;
            }
            int iIntValue2 = num4.intValue();
            if (iIntValue2 == 0) {
                enumC41571rt = EnumC41571rt.A1X;
            } else if (iIntValue2 == zA0Q) {
                enumC41571rt = EnumC41571rt.A20;
            } else {
                if (iIntValue2 != 2) {
                    throw C18N.A16();
                }
                enumC41571rt = EnumC41571rt.A0B;
            }
            C24750yX.A0G(num2, zA0Q ? 1 : 0);
            C42754KKb c42754KKb = new C42754KKb();
            c42754KKb.A01 = num2;
            c42754KKb.A00 = enumC41571rt;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c42756KKd = c42754KKb;
        } else {
            if (!IFY.A00(0, interfaceC44222Kt4)) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Unrecognized theme config: ");
                throw AnonymousClass001.A0T(AnonymousClass001.A0b(AbstractC93734aB.A1G(interfaceC44222Kt4.getClass()), sbA0k));
            }
            Integer num5 = this.A01;
            Integer num6 = this.A00;
            int iIntValue3 = num5.intValue();
            if (iIntValue3 == 0) {
                num = C0RG.A0C;
            } else if (iIntValue3 == zA0Q) {
                num = C0RG.A0Y;
            } else if (iIntValue3 == 2) {
                num = C0RG.A00;
            } else if (iIntValue3 != 3) {
                if (iIntValue3 != 4) {
                    throw C18N.A16();
                }
                num = C0RG.A0j;
            }
            int iIntValue4 = num6.intValue();
            if (iIntValue4 == 0) {
                s2e = S2E.A2G;
            } else if (iIntValue4 == zA0Q) {
                s2e = S2E.A2o;
            } else {
                if (iIntValue4 != 2) {
                    throw C18N.A16();
                }
                s2e = S2E.A0O;
            }
            c42756KKd = new C42756KKd(s2e, num);
        }
        return c42756KKd.CsN(context, interfaceC44222Kt4);
    }
}
