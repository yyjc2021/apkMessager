package p000X;

import java.io.Serializable;

/* renamed from: X.57z, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C57z implements Serializable {
    public static final long serialVersionUID = -1;
    public final transient C53856QhQ A00;
    public EnumC38691lq _contentNulls;
    public final String _defaultValue;
    public final String _description;
    public final Integer _index;
    public final Boolean _required;
    public EnumC38691lq _valueNulls;
    public static final C57z A02 = new C57z(null, null, null, Boolean.TRUE, null, null, null);
    public static final C57z A01 = new C57z(null, null, null, Boolean.FALSE, null, null, null);
    public static final C57z A03 = new C57z(null, null, null, null, null, null, null);

    public C57z(EnumC38691lq enumC38691lq, EnumC38691lq enumC38691lq2, C53856QhQ c53856QhQ, Boolean bool, Integer num, String str, String str2) {
        this._required = bool;
        this._description = str;
        this._index = num;
        this._defaultValue = (str2 == null || str2.isEmpty()) ? null : str2;
        this.A00 = c53856QhQ;
        this._valueNulls = enumC38691lq;
        this._contentNulls = enumC38691lq2;
    }

    public static C57z A00(Boolean bool, Integer num, String str, String str2) {
        return (str == null && num == null && str2 == null) ? bool == null ? A03 : bool.booleanValue() ? A02 : A01 : new C57z(null, null, null, bool, num, str, str2);
    }

    public C57z A01(EnumC38691lq enumC38691lq, EnumC38691lq enumC38691lq2) {
        Boolean bool = this._required;
        String str = this._description;
        return new C57z(enumC38691lq, enumC38691lq2, this.A00, bool, this._index, str, this._defaultValue);
    }

    public C57z A02(C53856QhQ c53856QhQ) {
        Boolean bool = this._required;
        String str = this._description;
        return new C57z(this._valueNulls, this._contentNulls, c53856QhQ, bool, this._index, str, this._defaultValue);
    }

    public Object readResolve() {
        if (this._description != null || this._index != null || this._defaultValue != null || this.A00 != null || this._valueNulls != null || this._contentNulls != null) {
            return this;
        }
        Boolean bool = this._required;
        return bool == null ? A03 : bool.booleanValue() ? A02 : A01;
    }
}
