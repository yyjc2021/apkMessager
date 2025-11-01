package p000X;

/* loaded from: classes11.dex */
public final class Sl0 {
    public Object A00;
    public Object A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Sl0) {
                Sl0 sl0 = (Sl0) obj;
                if (!C24750yX.areEqual(this.A00, sl0.A00) || !C24750yX.areEqual(this.A01, sl0.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Object obj = this.A00;
        int iOrdinal = (obj instanceof Enum ? ((Enum) obj).ordinal() : AnonymousClass001.A03(obj)) * 31;
        Object obj2 = this.A01;
        return iOrdinal + (obj2 instanceof Enum ? ((Enum) obj2).ordinal() : obj2.hashCode());
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("JoinedKey(left=");
        sbA0k.append(this.A00);
        sbA0k.append(", right=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
