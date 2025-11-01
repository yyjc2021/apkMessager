package p000X;

/* loaded from: classes10.dex */
public final class PbY extends J1K {
    public final Throwable A00;

    public PbY(Throwable th) {
        this.A00 = th;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof PbY) && C24750yX.areEqual(this.A00, ((PbY) obj).A00));
    }

    public int hashCode() {
        Throwable th = this.A00;
        if (th == null) {
            return 0;
        }
        return th.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Disconnected(exception=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public PbY() {
        this(null);
    }
}
