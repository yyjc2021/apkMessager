package p000X;

/* renamed from: X.6kT */
/* loaded from: classes4.dex */
public final class C141926kT {
    public final C132016Je A00;
    public final EnumC141916kS A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;

    public C141926kT(C132016Je c132016Je, EnumC141916kS enumC141916kS, boolean z, boolean z2, boolean z3) {
        this.A00 = c132016Je;
        this.A04 = z;
        this.A02 = z2;
        this.A01 = enumC141916kS;
        this.A03 = z3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.A00.equals(((C141926kT) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
