package p000X;

/* loaded from: classes10.dex */
public final class P75 extends Pl3 {
    public AbstractC52734PsS A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof P75) && C24750yX.areEqual(this.A00, ((P75) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("OutputSwitched(link=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
