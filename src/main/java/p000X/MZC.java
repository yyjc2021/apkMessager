package p000X;

/* loaded from: classes9.dex */
public final class MZC {
    public Boolean A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof MZC) && C24750yX.areEqual(this.A00, ((MZC) obj).A00));
    }

    public int hashCode() {
        Boolean bool = this.A00;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EdgeToEdgeUpdate(edgeToEdgeEnabled=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
