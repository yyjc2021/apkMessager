package p000X;

import java.io.Serializable;
import java.lang.annotation.Annotation;

/* loaded from: classes10.dex */
public final class RDJ implements C4EZ, Serializable {
    public static final long serialVersionUID = 1;
    public Class _type;
    public Annotation _value;

    @Override // p000X.C4EZ
    public Annotation AWQ(Class cls) {
        if (this._type == cls) {
            return this._value;
        }
        return null;
    }

    @Override // p000X.C4EZ
    public boolean BRe(Class[] clsArr) {
        int i = 0;
        while (clsArr[i] != this._type) {
            i++;
            if (i >= 8) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.C4EZ
    public int size() {
        return 1;
    }
}
