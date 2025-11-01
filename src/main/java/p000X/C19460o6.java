package p000X;

import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.0o6 */
/* loaded from: classes.dex */
public final class C19460o6 implements C0MR, InterfaceC21110r7 {
    public int A00;
    public C0MR A01;

    @Override // p000X.InterfaceC21110r7
    public C0MR DEa(int i) {
        if (i >= this.A00) {
            return this;
        }
        C0MR c0mr = this.A01;
        C24750yX.A0G(c0mr, 1);
        C19460o6 c19460o6 = new C19460o6();
        c19460o6.A01 = c0mr;
        c19460o6.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c19460o6;
    }

    @Override // p000X.C0MR
    public Iterator iterator() {
        return new C24530xz(this);
    }
}
