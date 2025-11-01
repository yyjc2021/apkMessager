package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes8.dex */
public final class JBB {
    public Map A00;

    public float A00() {
        Float fA0M = AbstractC12100Xa.A0M(this.A00.values());
        if (fA0M != null) {
            return fA0M.floatValue();
        }
        return Float.NaN;
    }

    @NeverInline
    public float A01(Object obj) {
        Number numberA0m = C18N.A0m(obj, this.A00);
        if (numberA0m != null) {
            return numberA0m.floatValue();
        }
        return Float.NaN;
    }

    public Object A02(float f) {
        Object next;
        Iterator itA12 = AnonymousClass001.A12(this.A00);
        if (itA12.hasNext()) {
            next = itA12.next();
            if (itA12.hasNext()) {
                float fA01 = AbstractC165607oQ.A01(f, C18N.A00(((Map.Entry) next).getValue()));
                do {
                    Object next2 = itA12.next();
                    float fA012 = AbstractC165607oQ.A01(f, C18N.A00(((Map.Entry) next2).getValue()));
                    if (Float.compare(fA01, fA012) > 0) {
                        next = next2;
                        fA01 = fA012;
                    }
                } while (itA12.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return entry.getKey();
        }
        return null;
    }

    public Object A03(float f, boolean z) {
        Object next;
        Iterator itA12 = AnonymousClass001.A12(this.A00);
        if (itA12.hasNext()) {
            next = itA12.next();
            if (itA12.hasNext()) {
                float fA00 = C18N.A00(((Map.Entry) next).getValue());
                float f2 = z ? fA00 - f : f - fA00;
                if (f2 < 0.0f) {
                    f2 = Float.POSITIVE_INFINITY;
                }
                do {
                    Object next2 = itA12.next();
                    float fA002 = C18N.A00(((Map.Entry) next2).getValue());
                    float f3 = z ? fA002 - f : f - fA002;
                    if (f3 < 0.0f) {
                        f3 = Float.POSITIVE_INFINITY;
                    }
                    if (Float.compare(f2, f3) > 0) {
                        next = next2;
                        f2 = f3;
                    }
                } while (itA12.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return entry.getKey();
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof JBB) {
            return C24750yX.areEqual(this.A00, ((JBB) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return C18N.A06(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MapDraggableAnchors(");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
