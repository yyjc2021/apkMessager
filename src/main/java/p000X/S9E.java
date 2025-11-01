package p000X;

/* loaded from: classes11.dex */
public final class S9E extends SZB {
    public C56848SYn A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof S9E) && C24750yX.areEqual(this.A00, ((S9E) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Error(error=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
