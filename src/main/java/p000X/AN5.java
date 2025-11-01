package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.xma.event.OnXmaRendered;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes5.dex */
public final class AN5 implements InterfaceC22152Agc {
    public final MigColorScheme A00;
    public final InterfaceC21903AcN A01;
    public final InterfaceC875945w A02;
    public final C2YN A03;
    public final InterfaceC22078AfE A04;
    public final C168027tY A05;
    public final InterfaceC22193AhM A06;

    @NeverInline
    public AN5(MigColorScheme migColorScheme, InterfaceC875945w interfaceC875945w, C2YN c2yn, InterfaceC22078AfE interfaceC22078AfE, InterfaceC22193AhM interfaceC22193AhM) {
        C18Q.A0J(1, migColorScheme, interfaceC22078AfE, interfaceC875945w, c2yn);
        C24750yX.A0G(interfaceC22193AhM, 5);
        this.A00 = migColorScheme;
        this.A04 = interfaceC22078AfE;
        this.A02 = interfaceC875945w;
        this.A03 = c2yn;
        this.A06 = interfaceC22193AhM;
        this.A01 = AnonymousClass709.A0p;
        this.A05 = new C168027tY();
    }

    @Override // p000X.InterfaceC22152Agc
    public InterfaceC21903AcN B9o() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        AbstractC165637oT.A1P(c6ba, interfaceC21908AcS, list);
        if (!this.A05.BZY(interfaceC21908AcS, i)) {
            return null;
        }
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        C113955Wf c113955Wf = (C113955Wf) c131016Ek.A00;
        C9IL c9il = (C9IL) c113955Wf.B09(C6AX.A00);
        InterfaceC118405he interfaceC118405heB09 = c113955Wf.B09(C69U.A00);
        if (interfaceC118405heB09 == null) {
            throw AnonymousClass001.A0O();
        }
        InterfaceC875945w interfaceC875945w = this.A02;
        OnXmaRendered.A00(interfaceC875945w, c113955Wf);
        MigColorScheme migColorScheme = this.A00;
        InterfaceC22193AhM interfaceC22193AhM = this.A06;
        InterfaceC22078AfE interfaceC22078AfE = this.A04;
        List list2 = (List) ((C186288pk) interfaceC118405heB09).A00;
        return new C9OQ(c9il, c44101wk, migColorScheme, c131016Ek.A01.A00, interfaceC875945w, this.A03, c113955Wf, interfaceC22078AfE, interfaceC22193AhM, null, list2, false, false);
    }
}
