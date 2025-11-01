package p000X;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Vv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C72693Vv implements Serializable {
    public static final long serialVersionUID = 1;
    public Class _defaultImpl;
    public PfH _idType;
    public boolean _idVisible;
    public PeW _inclusionType;
    public String _propertyName;
    public Boolean _requireTypeIdForSubtypes;

    public static C72693Vv A00(JsonTypeInfo jsonTypeInfo) {
        PfH pfHUse = jsonTypeInfo.use();
        PeW peWInclude = jsonTypeInfo.include();
        String strProperty = jsonTypeInfo.property();
        Class clsDefaultImpl = jsonTypeInfo.defaultImpl();
        boolean zVisible = jsonTypeInfo.visible();
        Boolean boolA00 = jsonTypeInfo.requireTypeIdForSubtypes().A00();
        if (strProperty == null || strProperty.isEmpty()) {
            strProperty = pfHUse != null ? pfHUse._defaultPropertyName : "";
        }
        if (clsDefaultImpl == null || clsDefaultImpl.isAnnotation()) {
            clsDefaultImpl = null;
        }
        C72693Vv c72693Vv = new C72693Vv();
        c72693Vv._defaultImpl = clsDefaultImpl;
        c72693Vv._idType = pfHUse;
        c72693Vv._inclusionType = peWInclude;
        c72693Vv._propertyName = strProperty;
        c72693Vv._idVisible = zVisible;
        c72693Vv._requireTypeIdForSubtypes = boolA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c72693Vv;
    }

    @NeverInline
    public C72693Vv A01(PeW peW) {
        if (peW == this._inclusionType) {
            return this;
        }
        PfH pfH = this._idType;
        String str = this._propertyName;
        Class cls = this._defaultImpl;
        boolean z = this._idVisible;
        Boolean bool = this._requireTypeIdForSubtypes;
        C72693Vv c72693Vv = new C72693Vv();
        c72693Vv._defaultImpl = cls;
        c72693Vv._idType = pfH;
        c72693Vv._inclusionType = peW;
        c72693Vv._propertyName = str;
        c72693Vv._idVisible = z;
        c72693Vv._requireTypeIdForSubtypes = bool;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c72693Vv;
    }

    @NeverInline
    public C72693Vv A02(Class cls) {
        if (cls == this._defaultImpl) {
            return this;
        }
        PfH pfH = this._idType;
        PeW peW = this._inclusionType;
        String str = this._propertyName;
        boolean z = this._idVisible;
        Boolean bool = this._requireTypeIdForSubtypes;
        C72693Vv c72693Vv = new C72693Vv();
        c72693Vv._defaultImpl = cls;
        c72693Vv._idType = pfH;
        c72693Vv._inclusionType = peW;
        c72693Vv._propertyName = str;
        c72693Vv._idVisible = z;
        c72693Vv._requireTypeIdForSubtypes = bool;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c72693Vv;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && obj.getClass() == getClass()) {
                C72693Vv c72693Vv = (C72693Vv) obj;
                if (this._idType == c72693Vv._idType && this._inclusionType == c72693Vv._inclusionType && this._defaultImpl == c72693Vv._defaultImpl && this._idVisible == c72693Vv._idVisible) {
                    String str = this._propertyName;
                    String str2 = c72693Vv._propertyName;
                    if (str != null ? !(str2 == null || !str.equals(str2)) : str2 == null) {
                        Boolean bool = this._requireTypeIdForSubtypes;
                        Boolean bool2 = c72693Vv._requireTypeIdForSubtypes;
                        if (bool == null) {
                            if (bool2 == null) {
                            }
                        } else if (bool2 != null && bool.equals(bool2)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (((((AnonymousClass001.A03(this._idType) + 31) * 31) + AnonymousClass001.A03(this._inclusionType)) * 31) + C18P.A06(this._propertyName)) * 31;
        Class cls = this._defaultImpl;
        return ((((iA03 + (cls != null ? cls.hashCode() : 0)) * 31) + (this._requireTypeIdForSubtypes.booleanValue() ? 11 : -17)) * 31) + (this._idVisible ? 11 : -17);
    }

    public String toString() {
        PfH pfH = this._idType;
        PeW peW = this._inclusionType;
        String str = this._propertyName;
        Class cls = this._defaultImpl;
        return String.format("JsonTypeInfo.Value(idType=%s,includeAs=%s,propertyName=%s,defaultImpl=%s,idVisible=%s,requireTypeIdForSubtypes=%s)", pfH, peW, str, cls == null ? "NULL" : cls.getName(), Boolean.valueOf(this._idVisible), this._requireTypeIdForSubtypes);
    }
}
