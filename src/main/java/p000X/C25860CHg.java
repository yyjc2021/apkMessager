package p000X;

/* renamed from: X.CHg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25860CHg extends JGU {
    public final Object A00;

    public C25860CHg(Object obj) {
        this.A00 = obj;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C25860CHg) && C24750yX.areEqual(this.A00, ((C25860CHg) obj).A00));
    }

    public int hashCode() {
        Object obj = this.A00;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Success(value=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
