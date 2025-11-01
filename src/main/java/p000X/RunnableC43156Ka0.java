package p000X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Ka0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43156Ka0 implements Runnable {
    public static final String __redex_internal_original_name = "FDSSubNavigationBarKComponent$render$lambda$25$$inlined$tracePoint$2";
    public final /* synthetic */ C41922Jrn A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C38569IQk A03;
    public final /* synthetic */ C479229a A04;
    public final /* synthetic */ Function2 A05;
    public final /* synthetic */ C03G A06;
    public final /* synthetic */ boolean A07;

    public RunnableC43156Ka0(C41922Jrn c41922Jrn, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, C38569IQk c38569IQk, C479229a c479229a, Function2 function2, C03G c03g, boolean z) {
        this.A02 = c41797Jnk;
        this.A06 = c03g;
        this.A03 = c38569IQk;
        this.A04 = c479229a;
        this.A00 = c41922Jrn;
        this.A01 = c41797Jnk2;
        this.A07 = z;
        this.A05 = function2;
    }

    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0075: IGET (r1 I:X.Jnk) = (r12 I:X.Ka0) X.Ka0.A02 X.Jnk, block:B:15:0x0075 */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.Ka0] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r12;
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "sub_navigation_bar_create_link_items_mapIndexed");
            C03G c03g = this.A06;
            C38569IQk c38569IQk = this.A03;
            List list = ((C37932I1c) c38569IQk.A00).A00;
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                C23956BSt c23956BSt = (C23956BSt) obj;
                C479229a c479229a = this.A04;
                C41922Jrn c41922Jrn = this.A00;
                C41797Jnk c41797Jnk2 = this.A01;
                boolean z = this.A07;
                Function2 function2 = this.A05;
                boolean zA1T = C18O.A1T(i);
                int size = list.size();
                C03G c03gA0x = AbstractC22352AkD.A0x();
                arrayListA1R.add(AbstractC36439HSu.A0S(new RunnableC43181KaP(c41922Jrn, c41797Jnk2, c41797Jnk2, c38569IQk, c23956BSt, c479229a, function2, c03gA0x, i, size, z, zA1T), "sub_navigation_bar_create_link_item", c03gA0x));
                i = i2;
            }
            AbstractC36438HSt.A1K(c41797Jnk, arrayListA1R, "sub_navigation_bar_create_link_items_mapIndexed", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(r12.A02, "sub_navigation_bar_create_link_items_mapIndexed");
            throw th;
        }
    }
}
