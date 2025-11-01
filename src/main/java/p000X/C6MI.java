package p000X;

/* renamed from: X.6MI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6MI {
    public C132676Lu A00 = new C132676Lu();
    public boolean A01;
    public boolean A02;
    public final Object A03;

    public C6MI(Object obj) {
        this.A03 = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.A03.equals(((C6MI) obj).A03);
    }

    public int hashCode() {
        return this.A03.hashCode();
    }
}
