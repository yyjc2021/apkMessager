package p000X;

import java.io.Serializable;

/* renamed from: X.0MK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0MK implements Serializable {
    public final Object first;
    public final Object second;
    public final Object third;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C0MK) {
                C0MK c0mk = (C0MK) obj;
                if (!C24750yX.areEqual(this.first, c0mk.first) || !C24750yX.areEqual(this.second, c0mk.second) || !C24750yX.areEqual(this.third, c0mk.third)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA00 = ((AnonymousClass001.A00(this.first) * 31) + AnonymousClass001.A00(this.second)) * 31;
        Object obj = this.third;
        return iA00 + (obj != null ? obj.hashCode() : 0);
    }

    public C0MK(Object obj, Object obj2, Object obj3) {
        this.first = obj;
        this.second = obj2;
        this.third = obj3;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('(');
        sbA0k.append(this.first);
        sbA0k.append(", ");
        sbA0k.append(this.second);
        sbA0k.append(", ");
        return AnonymousClass001.A0a(this.third, sbA0k);
    }
}
