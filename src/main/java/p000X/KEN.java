package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KEN implements InterfaceC44454Kww {

    /* renamed from: $t */
    public final int f2407$t;
    public final Object A00;
    public final Object A01;

    public KEN(Object obj, Object obj2, int i) {
        this.f2407$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.InterfaceC44454Kww
    public void CjA(KEM kem) {
        C187058r7 c187058r7;
        Object objA00;
        switch (this.f2407$t) {
            case 0:
                ((C38300IGb) this.A01).A00.A04 = kem.A00();
                return;
            case 1:
                ((C38300IGb) this.A01).A00.A03 = kem.A00();
                return;
            case 2:
                c187058r7 = (C187058r7) this.A01;
                objA00 = kem.A00();
                break;
            case 3:
                c187058r7 = (C187058r7) this.A01;
                Drawable drawableA00 = kem.A00();
                C24750yX.A0C(drawableA00);
                objA00 = C37910I0c.A00(drawableA00);
                break;
            case 4:
                ((AbstractC88894Cm) this.A00).A1Q(kem.A00());
                return;
            default:
                ((MenuItemC42184Jz3) this.A01).A03(kem.A00());
                return;
        }
        c187058r7.A00 = objA00;
    }

    @Override // p000X.InterfaceC44454Kww
    public void CjQ(KEL kel) {
        switch (this.f2407$t) {
            case 0:
                String str = ((C38915IcL) kel).A05;
                if (str != null) {
                    ((C38300IGb) this.A01).A00.A06 = C0C4.A04(str);
                    break;
                }
                break;
            case 1:
                String str2 = ((C38915IcL) kel).A05;
                if (str2 != null) {
                    ((C38300IGb) this.A01).A00.A05 = C0C4.A04(str2);
                    break;
                }
                break;
            case 2:
                break;
            case 3:
                C187058r7 c187058r7 = (C187058r7) this.A01;
                String str3 = ((C38915IcL) kel).A05;
                Uri uriA04 = str3 == null ? null : C0C4.A04(str3);
                C40605JKw c40605JKw = new C40605JKw();
                c40605JKw.A00 = uriA04;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                I0b i0b = new I0b();
                i0b.A00 = c40605JKw;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c187058r7.A00 = i0b;
                break;
            case 4:
                AbstractC88894Cm abstractC88894Cm = (AbstractC88894Cm) this.A00;
                C41681s6 c41681s6 = (C41681s6) this.A01;
                Context context = c41681s6.A0C;
                C38915IcL c38915IcL = (C38915IcL) kel;
                C40789JSj c40789JSj = (C40789JSj) AbstractC42032JuC.A07(c38915IcL.A02, c38915IcL.A03);
                Hz6 hz6 = c40789JSj.A02;
                if (hz6 == null) {
                    HWS hwsA01 = new HWR(context.getResources()).A01();
                    hz6 = new Hz6(null);
                    C36473HUo c36473HUo = new C36473HUo();
                    hz6.A00 = c36473HUo;
                    hz6.A03(c36473HUo);
                    C37872HzM c37872HzM = new C37872HzM(hwsA01);
                    hz6.A01 = c37872HzM;
                    c37872HzM.A02 = true;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c40789JSj.A02 = hz6;
                }
                abstractC88894Cm.A1Q(hz6);
                abstractC88894Cm.A1l(c41681s6.A0G(C38616ISi.class, "NTButtonImplComponent", new Object[]{kel}, 964652487));
                abstractC88894Cm.A1f(c41681s6.A0G(C38616ISi.class, "NTButtonImplComponent", new Object[]{kel}, -152552510));
                break;
            default:
                AbstractC37944I1o abstractC37944I1o = (AbstractC37944I1o) this.A01;
                C38915IcL c38915IcL2 = (C38915IcL) kel;
                String str4 = c38915IcL2.A05;
                C64U c64u = abstractC37944I1o.A01;
                Hz4 hz4 = new Hz4((Drawable) c64u.A05, abstractC37944I1o);
                abstractC37944I1o.A03(hz4);
                c64u.A00(C5LL.A02(str4, null));
                c64u.A00 = new AnonymousClass547(new C37868HzG(hz4, abstractC37944I1o, 0));
                C64W.A00(c64u);
                C127185yz c127185yzA01 = C38915IcL.A01(c38915IcL2.A02, c38915IcL2.A03);
                C53G c53g = abstractC37944I1o.A01.A01;
                ((HTF) c53g).A05 = AbstractC1282962h.A01(c127185yzA01, false);
                ((HTF) c53g).A04 = AbstractC1282962h.A00(c127185yzA01);
                break;
        }
    }
}
