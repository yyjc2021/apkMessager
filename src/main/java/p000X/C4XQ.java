package p000X;

import java.io.Serializable;

/* renamed from: X.4XQ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4XQ implements Serializable {
    public static final long serialVersionUID = 1;
    public final int hashCode;
    public final Object key;
    public final Class scope;
    public final Class type;

    public C4XQ(Class cls, Class cls2, Object obj) {
        this.type = cls;
        this.scope = cls2;
        this.key = obj;
        int iHashCode = obj.hashCode() + cls.getName().hashCode();
        this.hashCode = cls2 != null ? iHashCode ^ cls2.getName().hashCode() : iHashCode;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && obj.getClass() == getClass()) {
                C4XQ c4xq = (C4XQ) obj;
                if (!c4xq.key.equals(this.key) || c4xq.type != this.type || c4xq.scope != this.scope) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.hashCode;
    }

    public String toString() {
        Object obj = this.key;
        Class cls = this.type;
        String name = cls == null ? "NONE" : cls.getName();
        Class cls2 = this.scope;
        return String.format("[ObjectId: key=%s, type=%s, scope=%s]", obj, name, cls2 != null ? cls2.getName() : "NONE");
    }
}
