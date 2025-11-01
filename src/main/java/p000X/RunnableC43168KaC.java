package p000X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KaC, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43168KaC implements Runnable {
    public static final String __redex_internal_original_name = "FDSSubNavigationBarKComponent$render$lambda$25$$inlined$tracePoint$1";
    public final /* synthetic */ C41922Jrn A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C38569IQk A03;
    public final /* synthetic */ C479229a A04;
    public final /* synthetic */ C2JG A05;
    public final /* synthetic */ Function2 A06;
    public final /* synthetic */ C03G A07;
    public final /* synthetic */ boolean A08;

    public RunnableC43168KaC(C41922Jrn c41922Jrn, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, C38569IQk c38569IQk, C479229a c479229a, C2JG c2jg, Function2 function2, C03G c03g, boolean z) {
        this.A02 = c41797Jnk;
        this.A07 = c03g;
        this.A03 = c38569IQk;
        this.A04 = c479229a;
        this.A05 = c2jg;
        this.A00 = c41922Jrn;
        this.A01 = c41797Jnk2;
        this.A08 = z;
        this.A06 = function2;
    }

    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0084: IGET (r1 I:X.Jnk) = (r12 I:X.KaC) X.KaC.A02 X.Jnk, block:B:17:0x0084 */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.KaC] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r12;
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "sub_navigation_bar_create_tab_items_mapIndexed");
            C03G c03g = this.A07;
            C38569IQk c38569IQk = this.A03;
            C37933I1d c37933I1d = (C37933I1d) c38569IQk.A00;
            List list = c37933I1d.A01;
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                C38283IEs c38283IEs = (C38283IEs) obj;
                C479229a c479229a = this.A04;
                boolean zA1P = AnonymousClass001.A1P(i, c37933I1d.A00);
                int size = list.size();
                C2JG c2jg = this.A05;
                C41922Jrn c41922Jrn = this.A00;
                C41797Jnk c41797Jnk2 = this.A01;
                boolean z = this.A08;
                Function2 function2 = this.A06;
                boolean zA1T = C18O.A1T(i);
                C03G c03gA0x = AbstractC22352AkD.A0x();
                arrayListA1R.add(AbstractC36439HSu.A0S(new RunnableC43184KaS(c41922Jrn, c41797Jnk2, c41797Jnk2, c38283IEs, c38569IQk, c479229a, c2jg, function2, c03gA0x, i, size, zA1P, z, zA1T), "sub_navigation_bar_create_tab_item", c03gA0x));
                i = i2;
            }
            AbstractC36438HSt.A1K(c41797Jnk, arrayListA1R, "sub_navigation_bar_create_tab_items_mapIndexed", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(r12.A02, "sub_navigation_bar_create_tab_items_mapIndexed");
            throw th;
        }
    }
}
