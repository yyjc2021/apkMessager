package p000X;

import com.facebook.xapp.messaging.xma.event.OnXmaRendered;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.AMx, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21443AMx implements InterfaceC22152Agc {
    public final InterfaceC21903AcN A00;
    public final InterfaceC875945w A01;
    public final C2YN A02;
    public final InterfaceC22078AfE A03;
    public final C168037tZ A04;

    @NeverInline
    public C21443AMx(InterfaceC875945w interfaceC875945w, C2YN c2yn, InterfaceC22078AfE interfaceC22078AfE) {
        C18Q.A0W(interfaceC22078AfE, interfaceC875945w, c2yn);
        this.A03 = interfaceC22078AfE;
        this.A01 = interfaceC875945w;
        this.A02 = c2yn;
        this.A00 = AnonymousClass709.A0G;
        this.A04 = new C168037tZ();
    }

    @Override // p000X.InterfaceC22152Agc
    public InterfaceC21903AcN B9o() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        AbstractC165637oT.A1P(c6ba, interfaceC21908AcS, list);
        if (!this.A04.BZY(interfaceC21908AcS, i)) {
            return null;
        }
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        C113955Wf c113955Wf = (C113955Wf) c131016Ek.A00;
        InterfaceC118405he interfaceC118405heB09 = c113955Wf.B09(C69U.A00);
        if (interfaceC118405heB09 == null) {
            throw AnonymousClass001.A0O();
        }
        InterfaceC875945w interfaceC875945w = this.A01;
        OnXmaRendered.A00(interfaceC875945w, c113955Wf);
        InterfaceC22078AfE interfaceC22078AfE = this.A03;
        List list2 = (List) ((C186288pk) interfaceC118405heB09).A00;
        C2YN c2yn = this.A02;
        C131006Ej c131006Ej = c131016Ek.A01;
        return new C25123Bqq(c44101wk, c131006Ej.A00, interfaceC875945w, c131006Ej.A02, c2yn, c113955Wf, interfaceC22078AfE, null, null, list2, false, false);
    }
}
