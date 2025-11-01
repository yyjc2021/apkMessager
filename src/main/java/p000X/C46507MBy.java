package p000X;

import java.io.Serializable;

/* renamed from: X.MBy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46507MBy extends OGU implements Serializable {
    public OGU zza;

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C46507MBy) {
            return this.zza.equals(((C46507MBy) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return -this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString().concat(".reverse()");
    }
}
