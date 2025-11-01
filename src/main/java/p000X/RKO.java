package p000X;

import java.io.Serializable;

/* loaded from: classes10.dex */
public final class RKO implements Comparable, Serializable {
    public static final long serialVersionUID = 1;
    public Class _class;
    public String _className;
    public int _hashCode;

    public RKO(Class cls) {
        A00(this, cls);
    }

    public static void A00(RKO rko, Class cls) {
        rko._class = cls;
        String name = cls.getName();
        rko._className = name;
        rko._hashCode = name.hashCode();
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this._className.compareTo(((RKO) obj)._className);
    }

    public boolean equals(Object obj) {
        return obj == this || (obj != null && obj.getClass() == getClass() && ((RKO) obj)._class == this._class);
    }

    public int hashCode() {
        return this._hashCode;
    }

    public String toString() {
        return this._className;
    }

    public RKO() {
        this._class = null;
        this._className = null;
        this._hashCode = 0;
    }
}
