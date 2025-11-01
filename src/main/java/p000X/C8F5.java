package p000X;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.8F5, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8F5 implements C8DH {
    public static final Set A04 = new HashSet<C8F7>() { // from class: X.8F6
        {
            add(C8F7.A04);
            add(C8F7.A02);
        }
    };
    public boolean A01;
    public C8F4 A02;
    public final Map A03 = new HashMap();
    public C8F7 A00 = C8F7.A03;

    public C8F5(C8F4 c8f4) {
        this.A02 = c8f4;
    }

    @Override // p000X.C8DH
    public boolean AVN() {
        return this.A01;
    }

    @Override // p000X.C8DH
    public boolean BXF(C8F7 c8f7) {
        return this.A02.A00.A0l && this.A00 == c8f7;
    }

    @Override // p000X.C8DH
    public boolean BXm(C8F7 c8f7) {
        return A04.contains(c8f7);
    }

    @Override // p000X.C8DH
    public void ClF(C21139A9v c21139A9v) {
        C174978Eu c174978Eu = this.A02.A00;
        if (c174978Eu.A0J) {
            c174978Eu.A07 = new C21139A9v(c21139A9v.A00());
            c174978Eu.A0E = true;
        } else {
            QXQ qxq = (QXQ) c21139A9v.get();
            c174978Eu.A0O(new AHR(qxq.A04, qxq.A02));
            c174978Eu.A0W.A00(c21139A9v);
        }
        this.A01 = false;
    }

    @Override // p000X.C8DH
    public void CzN(InterfaceC22239AiJ interfaceC22239AiJ) {
        this.A03.put(interfaceC22239AiJ.ApW(), interfaceC22239AiJ);
    }
}
