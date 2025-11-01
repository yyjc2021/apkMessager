package p000X;

import java.io.Serializable;
import java.util.Comparator;

/* renamed from: X.MBx */
/* loaded from: classes9.dex */
public final class C46506MBx extends OGU implements Serializable {
    public Comparator zza;

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C46506MBx) {
            return this.zza.equals(((C46506MBx) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }
}
