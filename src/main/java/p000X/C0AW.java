package p000X;

import java.io.Serializable;

/* renamed from: X.0AW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0AW implements Serializable {
    public final Object value;

    public static final Throwable A00(Object obj) {
        if (obj instanceof C0AK) {
            return ((C0AK) obj).exception;
        }
        return null;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C0AW) && C24750yX.areEqual(this.value, ((C0AW) obj).value);
    }

    public int hashCode() {
        Object obj = this.value;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        Object obj;
        Object obj2 = this.value;
        if (obj2 instanceof C0AK) {
            obj = obj2;
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Success(");
            sbA0k.append(obj2);
            sbA0k.append(')');
            obj = sbA0k;
        }
        return obj.toString();
    }
}
