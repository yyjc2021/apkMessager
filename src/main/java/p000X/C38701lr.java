package p000X;

import java.io.Serializable;

/* renamed from: X.1lr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C38701lr implements C4BI, Serializable {
    public static final C38701lr A00;
    public static final C38701lr A01;
    public static final long serialVersionUID = 1;
    public final EnumC38711ls _creatorMinLevel;
    public final EnumC38711ls _fieldMinLevel;
    public final EnumC38711ls _getterMinLevel;
    public final EnumC38711ls _isGetterMinLevel;
    public final EnumC38711ls _setterMinLevel;

    static {
        EnumC38711ls enumC38711ls = EnumC38711ls.PUBLIC_ONLY;
        EnumC38711ls enumC38711ls2 = EnumC38711ls.ANY;
        A01 = new C38701lr(enumC38711ls, enumC38711ls, enumC38711ls2, enumC38711ls2, enumC38711ls);
        A00 = new C38701lr(enumC38711ls, enumC38711ls, enumC38711ls, enumC38711ls, enumC38711ls);
    }

    public C38701lr(EnumC38711ls enumC38711ls) {
        if (enumC38711ls == EnumC38711ls.DEFAULT) {
            C38701lr c38701lr = A01;
            this._getterMinLevel = c38701lr._getterMinLevel;
            this._isGetterMinLevel = c38701lr._isGetterMinLevel;
            this._setterMinLevel = c38701lr._setterMinLevel;
            this._creatorMinLevel = c38701lr._creatorMinLevel;
            enumC38711ls = c38701lr._fieldMinLevel;
        } else {
            this._getterMinLevel = enumC38711ls;
            this._isGetterMinLevel = enumC38711ls;
            this._setterMinLevel = enumC38711ls;
            this._creatorMinLevel = enumC38711ls;
        }
        this._fieldMinLevel = enumC38711ls;
    }

    public String toString() {
        return String.format("[Visibility: getter=%s,isGetter=%s,setter=%s,creator=%s,field=%s]", this._getterMinLevel, this._isGetterMinLevel, this._setterMinLevel, this._creatorMinLevel, this._fieldMinLevel);
    }

    public C38701lr(EnumC38711ls enumC38711ls, EnumC38711ls enumC38711ls2, EnumC38711ls enumC38711ls3, EnumC38711ls enumC38711ls4, EnumC38711ls enumC38711ls5) {
        this._getterMinLevel = enumC38711ls;
        this._isGetterMinLevel = enumC38711ls2;
        this._setterMinLevel = enumC38711ls3;
        this._creatorMinLevel = enumC38711ls4;
        this._fieldMinLevel = enumC38711ls5;
    }
}
