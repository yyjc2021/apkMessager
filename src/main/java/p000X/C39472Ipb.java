package p000X;

/* renamed from: X.Ipb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39472Ipb extends AbstractC40105J0u {
    public C40966JZv A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39472Ipb) && C24750yX.areEqual(this.A00, ((C39472Ipb) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Edit(media=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
