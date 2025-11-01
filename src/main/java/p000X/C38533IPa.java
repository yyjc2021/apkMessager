package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.IPa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38533IPa extends C1H4 {
    public final JPD A00;
    public final C41766JnB A01;
    public final List A02;
    public final Function1 A03;
    public final C29X A04;

    @NeverInline
    public C38533IPa(C29X c29x, JPD jpd, C41766JnB c41766JnB, List list, Function1 function1) {
        AbstractC22363AkO.A1U(list, function1, c29x, c41766JnB);
        this.A02 = list;
        this.A03 = function1;
        this.A04 = c29x;
        this.A01 = c41766JnB;
        this.A00 = jpd;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6A0N);
        c22826AsKA05.A01.A06 = true;
        C29X c29x = this.A04;
        C29Y c29y = C29X.A02;
        C43994Kop c43994Kop = new C43994Kop(6, c479229a, this);
        Integer num = C0RG.A00;
        C29X c29xA00 = c29x.A00(AbstractC165627oS.A0Y(null, num, c43994Kop));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C29X c29xA0L = AbstractC22362AkN.A0L(null, AbstractC42038JuL.A02(c2h4A0V, EnumC40030Iyu.A1S), 0);
        Integer num2 = C0RG.A01;
        C29X c29xA0U = AbstractC22360AkL.A0U(c29xA0L, num2, 1);
        Integer num3 = C0RG.A0C;
        C29X c29xA002 = C61672qw.A00(c29xA0U, num3, 1.0f, 1);
        C41766JnB c41766JnB = this.A01;
        C41681s6 c41681s6 = c2h4A0V.A00;
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s6, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        c1287564uA0K.A07(anonymousClass277, 1.0f);
        c1287564uA0K.A02(16.0f);
        AbstractC42038JuL.A0D(c1287564uA0K, c2h4A0V, anonymousClass277, c41766JnB.A05 ? EnumC40033Iyx.A3f : EnumC40033Iyx.A0A, null);
        C29X c29xA003 = c29xA002.A00(C61692qy.A01(null, num2, c1287564uA0K.A01(), 1));
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        List list = this.A02;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            boolean zA1O = AnonymousClass001.A1O(i);
            boolean zA1P = AnonymousClass001.A1P(i, AnonymousClass001.A05(list));
            C43756Kke c43756Kke = new C43756Kke(i, 8, obj, this, c2h4A0V2);
            C43763Kkl c43763KklA00 = C43763Kkl.A00(obj, this, 8);
            C43756Kke c43756Kke2 = new C43756Kke(i, 9, obj, this, c2h4A0V2);
            KKY kky = new KKY(num3, null, 0.8f, 0.98f, false);
            int iA03 = AbstractC42038JuL.A03(c2h4A0V2, EnumC40033Iyx.A3A, null);
            long jA04 = AbstractC42038JuL.A04(c2h4A0V2, EnumC40024Iyo.A0M);
            long jA042 = AbstractC165617oR.A04();
            boolean z = !zA1O;
            boolean z2 = !zA1P;
            C41681s6 c41681s62 = c2h4A0V2.A00;
            C6G4 c6g4A0O = AbstractC22355AkG.A0O(c41681s62, true);
            AbstractC22361AkM.A1L(c2h4A0V2, c6g4A0O, iA03, jA04);
            AbstractC22360AkL.A1H(c2h4A0V2, c6g4A0O, jA042);
            c6g4A0O.A2P();
            c6g4A0O.A2R();
            c6g4A0O.A2Q();
            c6g4A0O.A2a(-1);
            c6g4A0O.A2g(z);
            c6g4A0O.A2h(z);
            c6g4A0O.A2e(z2);
            c6g4A0O.A2f(z2);
            c6g4A0O.A2d((C1GB) c43756Kke2.invoke());
            c2h4A0V2.A00(AbstractC36435HSq.A16(c6g4A0O.A2N(), AbstractC165627oS.A0Y(C61692qy.A01(null, num2, "android.widget.Button", 0), num, C43984Kob.A00(c43763KklA00, 41)), kky, c43756Kke, null));
            if (c41766JnB.A03 && i != AnonymousClass001.A05(list)) {
                AbstractC22355AkG.A1K(c41681s62, c2h4A0V2, AbstractC22362AkN.A0f(AbstractC22362AkN.A0Q(AbstractC165637oT.A0O(null, num3, 1.0d, 0), 12.0d, 0), num, AbstractC42038JuL.A03(c2h4A0V2, EnumC40033Iyx.A3B, null)));
            }
            i = i2;
        }
        AbstractC22354AkF.A1J(c41681s6, c2h4A0V2, c2h4A0V, c29xA003);
        c22826AsKA05.A2R(C2H5.A0F(c41681s6A0N, c2h4A0V, c29xA00));
        return c22826AsKA05.A2N();
    }
}
