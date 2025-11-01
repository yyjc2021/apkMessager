package p000X;

/* renamed from: X.Ipl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39482Ipl extends AbstractC40108J0x {
    public String A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39482Ipl) && C24750yX.areEqual(this.A00, ((C39482Ipl) obj).A00));
    }

    public int hashCode() {
        String str = this.A00;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("CanvasEdit(imageUrl=", this.A00);
    }
}
