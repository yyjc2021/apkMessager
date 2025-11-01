package p000X;

import java.io.Serializable;

/* renamed from: X.36q */
/* loaded from: classes2.dex */
public final class C36q extends AbstractC65042x3 implements Serializable {
    public static final long serialVersionUID = 1;
    public Class _declaringClass;
    public String _name;
    public AbstractC38111ku _type;

    @Override // p000X.C3K1
    public boolean equals(Object obj) {
        if (obj != this) {
            if (C38991mN.A0M(getClass(), obj)) {
                C36q c36q = (C36q) obj;
                if (c36q._declaringClass != this._declaringClass || !c36q._name.equals(this._name)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C3K1
    public int hashCode() {
        return this._name.hashCode();
    }

    @Override // p000X.C3K1
    public String toString() {
        return AbstractC10760Rg.A0k("[virtual ", A0C(), "]");
    }
}
