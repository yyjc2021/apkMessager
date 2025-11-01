package p000X;

/* loaded from: classes6.dex */
public final class CID extends CQG {
    public CQB A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof CID) && C24750yX.areEqual(this.A00, ((CID) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ConnectionState(connectionState=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
