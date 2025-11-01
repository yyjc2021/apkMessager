package p000X;

import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KXf */
/* loaded from: classes8.dex */
public final class RunnableC43083KXf implements Runnable {
    public static final String __redex_internal_original_name = "FDSSubNavigationBarKComponent$render$$inlined$traceRender$1";
    public final /* synthetic */ C41797Jnk A00;
    public final /* synthetic */ C38569IQk A01;
    public final /* synthetic */ C479229a A02;
    public final /* synthetic */ C03G A03;

    public RunnableC43083KXf(C41797Jnk c41797Jnk, C38569IQk c38569IQk, C479229a c479229a, C03G c03g) {
        this.A00 = c41797Jnk;
        this.A03 = c03g;
        this.A02 = c479229a;
        this.A01 = c38569IQk;
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0110: IGET (r0 I:X.Jnk) = (r5 I:X.KXf) X.KXf.A00 X.Jnk, block:B:51:0x0110 */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.KXf] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r5;
        List list;
        AnonymousClass271 anonymousClass271;
        try {
            C41797Jnk c41797Jnk = this.A00;
            int i = c41797Jnk.A00;
            c41797Jnk.A03(i);
            c41797Jnk.A05("component", "FDSSubNavigationBarKComponent");
            c41797Jnk.A00();
            C03G c03g = this.A03;
            C41966Jsb c41966Jsb = C41922Jrn.A05;
            C479229a c479229a = this.A02;
            C41681s6 c41681s6 = c479229a.A06;
            C41922Jrn c41922JrnA03 = c41966Jsb.A03(c41681s6);
            float fA01 = c41922JrnA03.A01(EnumC40027Iyr.A03);
            C2JG c2jgA00 = C2JB.A00(c479229a, C43434KfP.A00);
            C38569IQk c38569IQk = this.A01;
            boolean zA1N = AnonymousClass001.A1N(C18N.A1X(C41868Jqo.A01(), 72339167814287623L) ? 1 : 0);
            boolean zA1X = C18N.A1X(C41868Jqo.A01(), 72339167814484233L);
            Function2 function2 = (Function2) C2J4.A00(c479229a, new C36642Har(0, c41922JrnA03, c41797Jnk, c479229a, zA1X), new Object[]{Boolean.valueOf(zA1X), c41922JrnA03});
            J0I j0i = c38569IQk.A00;
            if (j0i instanceof C37933I1d) {
                C03G c03gA0x = AbstractC22352AkD.A0x();
                list = (List) AbstractC36435HSq.A1H(new RunnableC43168KaC(c41922JrnA03, c41797Jnk, c41797Jnk, c38569IQk, c479229a, c2jgA00, function2, c03gA0x, zA1X), "sub_navigation_bar_create_tab_items_mapIndexed", c03gA0x);
            } else {
                if (!(j0i instanceof C37932I1c)) {
                    throw C18N.A16();
                }
                C03G c03gA0x2 = AbstractC22352AkD.A0x();
                list = (List) AbstractC36435HSq.A1H(new RunnableC43156Ka0(c41922JrnA03, c41797Jnk, c41797Jnk, c38569IQk, c479229a, function2, c03gA0x2, zA1X), "sub_navigation_bar_create_link_items_mapIndexed", c03gA0x2);
            }
            EnumC41571rt enumC41571rt = c38569IQk.A01.intValue() == 0 ? EnumC41571rt.A29 : EnumC41571rt.A2S;
            C62O c62oA0j = AbstractC36438HSt.A0j();
            AbstractC36436HSr.A0x(c41681s6.A0C, c62oA0j, enumC41571rt, C41601rw.A02);
            if (zA1N) {
                C03G c03gA0x3 = AbstractC22352AkD.A0x();
                anonymousClass271 = (AnonymousClass271) AbstractC36435HSq.A1H(new RunnableC43157Ka1(c41922JrnA03, c41797Jnk, c38569IQk, c479229a, c62oA0j, list, c03gA0x3, fA01), "sub_navigation_bar_create_horizontal_scroll", c03gA0x3);
            } else {
                C03G c03gA0x4 = AbstractC22352AkD.A0x();
                anonymousClass271 = (AnonymousClass271) AbstractC36435HSq.A1H(new RunnableC43158Ka2(c41922JrnA03, c41797Jnk, c38569IQk, c479229a, c62oA0j, list, c03gA0x4, fA01), "sub_navigation_bar_create_lazy_list", c03gA0x4);
            }
            c03g.element = anonymousClass271;
            c41797Jnk.A02(i);
        } catch (Throwable th) {
            AbstractC36435HSq.A1U(r5.A00);
            throw th;
        }
    }
}
