package p000X;

import java.io.Serializable;

/* loaded from: classes9.dex */
public final class LG1 implements OVP, Serializable {
    public Object zza;

    @Override // p000X.OVP
    public final Object DNX() {
        return this.zza;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LG1)) {
            return false;
        }
        Object obj2 = this.zza;
        Object obj3 = ((LG1) obj).zza;
        return obj2 == obj3 || obj2.equals(obj3);
    }

    public final int hashCode() {
        return AbstractC44811L6q.A01(this.zza);
    }

    public final String toString() {
        return AbstractC10760Rg.A0k("Suppliers.ofInstance(", this.zza.toString(), ")");
    }
}
