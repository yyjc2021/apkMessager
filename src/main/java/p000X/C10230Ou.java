package p000X;

/* renamed from: X.0Ou */
/* loaded from: classes.dex */
public class C10230Ou {
    public final Object A00;
    public final Object A01;

    public boolean equals(Object obj) {
        C10230Ou c10230Ou;
        Object obj2;
        Object obj3;
        if (obj == null || !(obj instanceof C10230Ou) || ((obj2 = this.A00) != (obj3 = (c10230Ou = (C10230Ou) obj).A00) && obj2 != null && !obj2.equals(obj3))) {
            return false;
        }
        Object obj4 = this.A01;
        Object obj5 = c10230Ou.A01;
        return obj4 == obj5 || obj4 == null || obj4.equals(obj5);
    }

    public int hashCode() {
        Object obj = this.A00;
        int iHashCode = obj != null ? 0 ^ obj.hashCode() : 0;
        Object obj2 = this.A01;
        return obj2 != null ? iHashCode ^ obj2.hashCode() : iHashCode;
    }

    public String toString() {
        Object obj = this.A00;
        String strA0Z = AbstractC10760Rg.A0Z(obj != null ? AnonymousClass001.A0Z(obj, "<", AnonymousClass001.A0k()) : "<", ":");
        Object obj2 = this.A01;
        if (obj2 != null) {
            strA0Z = AnonymousClass001.A0Z(obj2, strA0Z, AnonymousClass001.A0k());
        }
        return AbstractC10760Rg.A0Z(strA0Z, ">");
    }

    public C10230Ou(Object obj, Object obj2) {
        this.A00 = obj;
        this.A01 = obj2;
    }
}
