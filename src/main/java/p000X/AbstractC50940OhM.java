package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.OhM */
/* loaded from: classes10.dex */
public abstract class AbstractC50940OhM implements InterfaceC56106Rw6 {
    public int A00;
    public C6OB A01;
    public final ArrayList A02 = AnonymousClass001.A0u(1);
    public final boolean A03;

    public AbstractC50940OhM(boolean z) {
        this.A03 = z;
    }

    public final void A02() {
        C6OB c6ob = this.A01;
        for (int i = 0; i < this.A00; i++) {
            ((InterfaceC55897Rrz) this.A02.get(i)).CbD(this, c6ob, this.A03);
        }
        this.A01 = null;
    }

    public final void A03(int i) {
        C6OB c6ob = this.A01;
        for (int i2 = 0; i2 < this.A00; i2++) {
            ((InterfaceC55897Rrz) this.A02.get(i2)).BsL(this, c6ob, i, this.A03);
        }
    }

    public final void A04(C6OB c6ob) {
        for (int i = 0; i < this.A00; i++) {
            ((InterfaceC55897Rrz) this.A02.get(i)).CbI(this, c6ob, this.A03);
        }
    }

    public final void A05(C6OB c6ob) {
        this.A01 = c6ob;
        for (int i = 0; i < this.A00; i++) {
            ((InterfaceC55897Rrz) this.A02.get(i)).CbL(this, c6ob, this.A03);
        }
    }

    @Override // p000X.InterfaceC56106Rw6
    public final void A7p(InterfaceC55897Rrz interfaceC55897Rrz) {
        if (interfaceC55897Rrz == null) {
            AbstractC116205dI.A01(interfaceC55897Rrz);
            throw C0RU.createAndThrow();
        }
        ArrayList arrayList = this.A02;
        if (arrayList.contains(interfaceC55897Rrz)) {
            return;
        }
        arrayList.add(interfaceC55897Rrz);
        this.A00++;
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public /* synthetic */ Map BAo() {
        return Collections.emptyMap();
    }
}
