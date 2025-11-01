package p000X;

/* renamed from: X.C4i, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25688C4i extends AbstractC26042CPl {
    public String A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C25688C4i) && C24750yX.areEqual(this.A00, ((C25688C4i) obj).A00));
    }

    public int hashCode() {
        String str = this.A00;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }
}
