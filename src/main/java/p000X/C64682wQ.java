package p000X;

import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* renamed from: X.2wQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C64682wQ implements InterfaceC75533dD {

    /* renamed from: $t */
    public final int f279$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C64682wQ(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f279$t = i;
        this.A00 = obj3;
        this.A04 = obj4;
        this.A01 = obj2;
        this.A03 = obj5;
        this.A02 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC75533dD
    public /* bridge */ /* synthetic */ Object DEs(C53032Yd c53032Yd) {
        C64752wX c64752wX;
        if (this.f279$t == 0) {
            C54082b7 c54082b7 = (C54082b7) this.A04;
            InterfaceC75533dD interfaceC75533dD = (InterfaceC75533dD) this.A01;
            Executor executor = (Executor) this.A03;
            C64752wX c64752wX2 = (C64752wX) this.A02;
            ExecutorService executorService = C53032Yd.A0C;
            try {
                executor.execute(new RunnableC36495HVo(c64752wX2, interfaceC75533dD, c53032Yd, c54082b7));
                return null;
            } catch (Exception e) {
                c54082b7.A01(new C74383b4("An exception was thrown by an Executor", e));
                return null;
            }
        }
        if (!c53032Yd.A08() && !c53032Yd.A09() && AnonymousClass001.A1U(c53032Yd.A07())) {
            return C53032Yd.A02(AnonymousClass001.A0K());
        }
        C2DT c2dt = (C2DT) this.A04;
        C2CD c2cd = (C2CD) this.A02;
        InterfaceC90034Hy interfaceC90034Hy = (InterfaceC90034Hy) this.A00;
        C24750yX.A0F(interfaceC90034Hy);
        Object obj = this.A03;
        C64742wW c64742wW = (C64742wW) this.A01;
        CancellationException cancellationException = C2DT.A0G;
        Object obj2 = c2dt.A00.get();
        C24750yX.A0C(obj2);
        C4K8 c4k8 = (C4K8) obj2;
        String str = c2cd.A0J;
        C52792Wy c52792WyAkw = c4k8.Akw();
        if (str != null) {
            C52292Tj c52292Tj = (C52292Tj) c52792WyAkw.get(str);
            if (c52292Tj != null) {
                return c52292Tj.A04(interfaceC90034Hy);
            }
        } else if (c52792WyAkw.size() != 0) {
            Iterator itA12 = AnonymousClass001.A12(c4k8.Akw());
            C53032Yd c53032YdA02 = C53032Yd.A02(false);
            C24750yX.A0C(c53032YdA02);
            C03G c03g = new C03G();
            c03g.element = c53032YdA02;
            while (itA12.hasNext()) {
                c03g.element = ((C52292Tj) C18P.A0g(itA12)).A04(interfaceC90034Hy);
                C3NS c3ns = new C3NS(1, c64742wW, obj, c03g);
                synchronized (c64742wW.A02) {
                    if (c64742wW.A01) {
                        throw AnonymousClass001.A0P("Object already closed");
                    }
                    c64752wX = new C64752wX(c64742wW);
                }
                C53032Yd.A00(c64752wX, c3ns, c53032YdA02, C53032Yd.A0A);
                c53032YdA02 = (C53032Yd) c03g.element;
            }
            return c53032YdA02;
        }
        C53032Yd c53032YdA022 = C53032Yd.A02(false);
        C24750yX.A0C(c53032YdA022);
        return c53032YdA022;
    }
}
