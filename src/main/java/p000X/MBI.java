package p000X;

/* loaded from: classes9.dex */
public final class MBI extends O69 {
    public Object zza;

    public final boolean equals(Object obj) {
        if (obj instanceof MBI) {
            return this.zza.equals(((MBI) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode() + 1502476572;
    }

    public final String toString() {
        return AbstractC10760Rg.A0k(AnonymousClass000.A00(102), this.zza.toString(), ")");
    }
}
