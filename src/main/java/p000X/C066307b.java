package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.07b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C066307b extends C09710Mg implements InterfaceC09590Lo {
    public static final C066307b A00 = new C066307b(1, 0);

    public C066307b(int i, int i2) {
        super(i, i2, 1);
    }

    public boolean A00(int i) {
        return this.A00 <= i && i <= this.A01;
    }

    @Override // p000X.InterfaceC09590Lo
    public /* bridge */ /* synthetic */ Comparable AmC() {
        return Integer.valueOf(this.A01);
    }

    @Override // p000X.InterfaceC09590Lo
    public /* bridge */ /* synthetic */ Comparable BF9() {
        return Integer.valueOf(this.A00);
    }

    @Override // p000X.C09710Mg
    public boolean equals(Object obj) {
        if (!(obj instanceof C066307b)) {
            return false;
        }
        if (isEmpty() && ((C09710Mg) obj).isEmpty()) {
            return true;
        }
        C09710Mg c09710Mg = (C09710Mg) obj;
        return this.A00 == c09710Mg.A00 && this.A01 == c09710Mg.A01;
    }

    @Override // p000X.C09710Mg, p000X.InterfaceC09590Lo
    @NeverInline
    public boolean isEmpty() {
        return this.A00 > this.A01;
    }

    @Override // p000X.C09710Mg
    public String toString() {
        return AbstractC10760Rg.A0B(this.A00, this.A01, "..");
    }

    @Override // p000X.C09710Mg
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.A00 * 31) + this.A01;
    }
}
