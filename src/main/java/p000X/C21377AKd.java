package p000X;

import android.content.Context;
import android.view.View;
import java.util.Set;

/* renamed from: X.AKd, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21377AKd implements InterfaceC22181AhA {
    public final C5O2 A00;

    public C21377AKd(C5O2 c5o2) {
        this.A00 = c5o2;
    }

    @Override // p000X.InterfaceC22181AhA
    public int AX0(InterfaceC21908AcS interfaceC21908AcS) {
        return 2132023499;
    }

    @Override // p000X.InterfaceC22181AhA
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        return AbstractC165627oS.A11(interfaceC21908AcS).A00 instanceof C142646ln;
    }

    @Override // p000X.InterfaceC22181AhA
    public void Bud(Context context, View view, InterfaceC21908AcS interfaceC21908AcS) {
        InterfaceC164647mX interfaceC164647mXA0f = AbstractC165617oR.A0f(interfaceC21908AcS, 2);
        if (interfaceC164647mXA0f instanceof C142646ln) {
            C5O2 c5o2 = this.A00;
            C130486Cc c130486Cc = (C130486Cc) c5o2.A02.get();
            if (c130486Cc == null) {
                c130486Cc = C130486Cc.A01;
            }
            String str = ((AbstractC187088rA) interfaceC164647mXA0f).A08;
            C24750yX.A0G(str, 0);
            Set set = c130486Cc.A00;
            if (!set.contains(str)) {
                Set setA0w = AbstractC12100Xa.A0w(set);
                setA0w.add(str);
                c130486Cc = new C130486Cc(AbstractC12100Xa.A0x(setA0w));
            }
            c5o2.A01.A00(c130486Cc);
        }
    }
}
