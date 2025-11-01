package p000X;

import java.io.Serializable;

/* loaded from: classes9.dex */
public final class O3A implements OVQ, Serializable {
    public Object zza;

    @Override // p000X.OVQ
    public final void DNf() {
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof O3A)) {
            return false;
        }
        Object obj2 = this.zza;
        Object obj3 = ((O3A) obj).zza;
        if (obj2 != obj3) {
            return obj2 != null && obj2.equals(obj3);
        }
        return true;
    }

    public final int hashCode() {
        return AbstractC44811L6q.A01(this.zza);
    }

    public final String toString() {
        return AbstractC10760Rg.A0k("Suppliers.ofInstance(", this.zza.toString(), ")");
    }
}
