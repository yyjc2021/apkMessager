package p000X;

import java.io.Serializable;
import java.lang.annotation.Annotation;

/* loaded from: classes10.dex */
public final class RDK implements C4EZ, Serializable {
    public static final long serialVersionUID = 1;
    public Class _type1;
    public Class _type2;
    public Annotation _value1;
    public Annotation _value2;

    @Override // p000X.C4EZ
    public Annotation AWQ(Class cls) {
        if (this._type1 == cls) {
            return this._value1;
        }
        if (this._type2 == cls) {
            return this._value2;
        }
        return null;
    }

    @Override // p000X.C4EZ
    public boolean BRe(Class[] clsArr) {
        int i = 0;
        do {
            Class cls = clsArr[i];
            if (cls == this._type1 || cls == this._type2) {
                return true;
            }
            i++;
        } while (i < 8);
        return false;
    }

    @Override // p000X.C4EZ
    public int size() {
        return 2;
    }
}
