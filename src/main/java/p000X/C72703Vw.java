package p000X;

import com.fasterxml.jackson.annotation.JacksonInject;
import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Vw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C72703Vw implements Serializable {
    public static final C72703Vw A00;
    public static final long serialVersionUID = 1;
    public Object _id;
    public Boolean _useInput;

    static {
        C72703Vw c72703Vw = new C72703Vw();
        c72703Vw._id = null;
        c72703Vw._useInput = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c72703Vw;
    }

    public static C72703Vw A00(JacksonInject jacksonInject) {
        String strValue = jacksonInject.value();
        Boolean boolA00 = jacksonInject.useInput().A00();
        if (!"".equals(strValue)) {
            if (strValue == null) {
            }
            C72703Vw c72703Vw = new C72703Vw();
            c72703Vw._id = strValue;
            c72703Vw._useInput = boolA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c72703Vw;
        }
        strValue = null;
        if (boolA00 == null) {
            return A00;
        }
        C72703Vw c72703Vw2 = new C72703Vw();
        c72703Vw2._id = strValue;
        c72703Vw2._useInput = boolA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c72703Vw2;
    }

    public C72703Vw A01(Object obj) {
        Object obj2 = this._id;
        if (obj == null) {
            if (obj2 == null) {
                return this;
            }
        } else if (obj.equals(obj2)) {
            return this;
        }
        Boolean bool = this._useInput;
        C72703Vw c72703Vw = new C72703Vw();
        c72703Vw._id = obj;
        c72703Vw._useInput = bool;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c72703Vw;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            C72703Vw c72703Vw = (C72703Vw) obj;
            Boolean bool = this._useInput;
            Boolean bool2 = c72703Vw._useInput;
            if (bool == null) {
                if (bool2 != null) {
                    return false;
                }
            } else if (!bool.equals(bool2)) {
                return false;
            }
            Object obj2 = this._id;
            Object obj3 = c72703Vw._id;
            if (obj2 != null) {
                return obj2.equals(obj3);
            }
            if (obj3 != null) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        Object obj = this._id;
        int iA07 = obj != null ? C18N.A07(obj, 1) : 1;
        Boolean bool = this._useInput;
        return bool != null ? C18N.A07(bool, iA07) : iA07;
    }

    public String toString() {
        return String.format("JacksonInject.Value(id=%s,useInput=%s)", this._id, this._useInput);
    }
}
