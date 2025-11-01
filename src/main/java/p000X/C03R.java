package p000X;

import java.io.Serializable;

/* renamed from: X.03R, reason: invalid class name */
/* loaded from: classes.dex */
public final class C03R implements Serializable {
    public final Object first;
    public final Object second;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C03R) {
                C03R c03r = (C03R) obj;
                if (!C24750yX.areEqual(this.first, c03r.first) || !C24750yX.areEqual(this.second, c03r.second)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Object obj = this.first;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.second;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public C03R(Object obj, Object obj2) {
        this.first = obj;
        this.second = obj2;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('(');
        sbA0k.append(this.first);
        AnonymousClass001.A1G(sbA0k);
        return AnonymousClass001.A0a(this.second, sbA0k);
    }
}
