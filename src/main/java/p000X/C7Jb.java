package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.7Jb, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7Jb extends C0JW implements InterfaceC21900AcK {
    public boolean A01 = false;
    public boolean A00 = false;

    @NeverInline
    public C7Jb(boolean z, boolean z2) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7Jb) {
                C7Jb c7Jb = (C7Jb) obj;
                if (this.A01 != c7Jb.A01 || this.A00 != c7Jb.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC93734aB.A06(this.A01), this.A00);
    }

    public C7Jb() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
