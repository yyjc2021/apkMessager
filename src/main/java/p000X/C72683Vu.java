package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.io.Serializable;

/* renamed from: X.3Vu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C72683Vu implements Serializable {
    public static final long serialVersionUID = 1;
    public final Class _class;
    public final int _hashCode;
    public String _name;

    public C72683Vu(Class cls, String str) {
        this._class = cls;
        this._hashCode = cls.getName().hashCode() + C18P.A05(str);
        this._name = (str == null || str.isEmpty()) ? null : str;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && obj.getClass() == getClass()) {
                C72683Vu c72683Vu = (C72683Vu) obj;
                if (this._class != c72683Vu._class || !AbstractC57752iI.A00(this._name, c72683Vu._name)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this._hashCode;
    }

    public String toString() {
        String name = this._class.getName();
        String strA00 = AbstractC76793hO.A00(48);
        String str = this._name;
        return AbstractC10760Rg.A12("[NamedType, class ", name, strA00, str == null ? StrictModeDI.empty : AbstractC10760Rg.A0k("'", str, "'"), "]");
    }
}
