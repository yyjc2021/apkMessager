package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.Deprecated;
import redex.C$StoreFenceHelper;

@Deprecated(message = "Use to HScrollXmaRenderer instead.")
/* loaded from: classes5.dex */
public final class ANV implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final MigColorScheme A01;
    public final InterfaceC875945w A02;
    public final InterfaceC22078AfE A03;
    public final InterfaceC21913AcX A04;
    public final boolean A05;

    @NeverInline
    public ANV(MigColorScheme migColorScheme, InterfaceC875945w interfaceC875945w, InterfaceC22078AfE interfaceC22078AfE, InterfaceC21913AcX interfaceC21913AcX, boolean z) {
        C18Q.A0J(1, migColorScheme, interfaceC21913AcX, interfaceC22078AfE, interfaceC875945w);
        this.A01 = migColorScheme;
        this.A04 = interfaceC21913AcX;
        this.A03 = interfaceC22078AfE;
        this.A02 = interfaceC875945w;
        this.A05 = z;
        this.A00 = EnumC149266xR.A0R;
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        AbstractC93764aE.A0j(0, c44101wk, c1gb, interfaceC21908AcS);
        if (!new C7sF().BZY(interfaceC21908AcS, i)) {
            return c1gb;
        }
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        C24750yX.A0K(interfaceC164647mX, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.XmaMessage");
        C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
        MigColorScheme migColorScheme = this.A01;
        InterfaceC21913AcX interfaceC21913AcX = this.A04;
        InterfaceC22078AfE interfaceC22078AfE = this.A03;
        InterfaceC875945w interfaceC875945w = this.A02;
        boolean z = this.A05;
        C24750yX.A0G(c113955Wf, 2);
        C9ME c9me = new C9ME();
        c9me.A01 = c44101wk;
        c9me.A04 = c113955Wf;
        c9me.A00 = c1gb;
        c9me.A02 = migColorScheme;
        c9me.A06 = interfaceC21913AcX;
        c9me.A05 = interfaceC22078AfE;
        c9me.A03 = interfaceC875945w;
        c9me.A07 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9me;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
