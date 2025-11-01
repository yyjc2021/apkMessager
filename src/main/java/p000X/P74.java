package p000X;

/* loaded from: classes10.dex */
public final class P74 extends Pl3 {
    public AbstractC52734PsS A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof P74) && C24750yX.areEqual(this.A00, ((P74) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("InputSwitched(link=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
