package p000X;

import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* renamed from: X.4XR, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4XR implements Serializable {
    public static final C4XR A00;
    public static final C4XR A01;
    public static final EnumC38711ls A02;
    public static final long serialVersionUID = 1;
    public EnumC38711ls _creatorVisibility;
    public EnumC38711ls _fieldVisibility;
    public EnumC38711ls _getterVisibility;
    public EnumC38711ls _isGetterVisibility;
    public EnumC38711ls _setterVisibility;

    static {
        EnumC38711ls enumC38711ls = EnumC38711ls.PUBLIC_ONLY;
        A02 = enumC38711ls;
        EnumC38711ls enumC38711ls2 = EnumC38711ls.ANY;
        C4XR c4xr = new C4XR();
        c4xr._fieldVisibility = enumC38711ls;
        c4xr._getterVisibility = enumC38711ls;
        c4xr._isGetterVisibility = enumC38711ls;
        c4xr._setterVisibility = enumC38711ls2;
        c4xr._creatorVisibility = enumC38711ls;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c4xr;
        EnumC38711ls enumC38711ls3 = EnumC38711ls.DEFAULT;
        C4XR c4xr2 = new C4XR();
        c4xr2._fieldVisibility = enumC38711ls3;
        c4xr2._getterVisibility = enumC38711ls3;
        c4xr2._isGetterVisibility = enumC38711ls3;
        c4xr2._setterVisibility = enumC38711ls3;
        c4xr2._creatorVisibility = enumC38711ls3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c4xr2;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && obj.getClass() == getClass()) {
                C4XR c4xr = (C4XR) obj;
                if (this._fieldVisibility != c4xr._fieldVisibility || this._getterVisibility != c4xr._getterVisibility || this._isGetterVisibility != c4xr._isGetterVisibility || this._setterVisibility != c4xr._setterVisibility || this._creatorVisibility != c4xr._creatorVisibility) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this._fieldVisibility.ordinal() + 1) ^ (((this._getterVisibility.ordinal() * 3) - (this._isGetterVisibility.ordinal() * 7)) + (this._setterVisibility.ordinal() * 11))) ^ (this._creatorVisibility.ordinal() * 13);
    }

    public Object readResolve() {
        EnumC38711ls enumC38711ls = this._fieldVisibility;
        EnumC38711ls enumC38711ls2 = this._getterVisibility;
        EnumC38711ls enumC38711ls3 = this._isGetterVisibility;
        EnumC38711ls enumC38711ls4 = this._setterVisibility;
        EnumC38711ls enumC38711ls5 = this._creatorVisibility;
        if (enumC38711ls == A02) {
            C4XR c4xr = A00;
            if (enumC38711ls2 == c4xr._getterVisibility && enumC38711ls3 == c4xr._isGetterVisibility && enumC38711ls4 == c4xr._setterVisibility && enumC38711ls5 == c4xr._creatorVisibility) {
                return c4xr;
            }
        } else {
            EnumC38711ls enumC38711ls6 = EnumC38711ls.DEFAULT;
            if (enumC38711ls == enumC38711ls6 && enumC38711ls2 == enumC38711ls6 && enumC38711ls3 == enumC38711ls6 && enumC38711ls4 == enumC38711ls6 && enumC38711ls5 == enumC38711ls6) {
                return A01;
            }
        }
        return this;
    }

    public String toString() {
        return String.format("JsonAutoDetect.Value(fields=%s,getters=%s,isGetters=%s,setters=%s,creators=%s)", this._fieldVisibility, this._getterVisibility, this._isGetterVisibility, this._setterVisibility, this._creatorVisibility);
    }
}
