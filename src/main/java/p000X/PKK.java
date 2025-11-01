package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.std.NullifyingDeserializer;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public abstract class PKK extends AbstractC83623uT implements Serializable {
    public static final long serialVersionUID = 1;
    public final AbstractC38111ku _baseType;
    public final AbstractC38111ku _defaultImpl;
    public JsonDeserializer _defaultImplDeserializer;
    public final Map _deserializers;
    public final InterfaceC55923RsT _idResolver;
    public final InterfaceC56093Rvi _property;
    public final boolean _typeIdVisible;
    public final String _typePropertyName;

    public PKK(InterfaceC56093Rvi interfaceC56093Rvi, PKK pkk) {
        this._baseType = pkk._baseType;
        this._idResolver = pkk._idResolver;
        this._typePropertyName = pkk._typePropertyName;
        this._typeIdVisible = pkk._typeIdVisible;
        this._deserializers = pkk._deserializers;
        this._defaultImpl = pkk._defaultImpl;
        this._defaultImplDeserializer = pkk._defaultImplDeserializer;
        this._property = interfaceC56093Rvi;
    }

    public static AbstractC78133k5 A01(AbstractC78133k5 abstractC78133k5, EnumC39391nP enumC39391nP, PKK pkk, String str) {
        if (!abstractC78133k5.A1b(enumC39391nP)) {
            return abstractC78133k5;
        }
        C39121mv c39121mv = new C39121mv(abstractC78133k5);
        c39121mv.A0m();
        c39121mv.A16(pkk._typePropertyName);
        c39121mv.A1A(str);
        abstractC78133k5.A1J();
        C4R1 c4r1A00 = C4R1.A00(c39121mv.A1K(abstractC78133k5), abstractC78133k5);
        c4r1A00.A22();
        return c4r1A00;
    }

    public final JsonDeserializer A09(C4MV c4mv) {
        AbstractC38111ku abstractC38111ku = this._defaultImpl;
        if (abstractC38111ku == null) {
            if (c4mv.A0r(EnumC38931mE.A07)) {
                return null;
            }
        } else if (!C38991mN.A0K(abstractC38111ku._class)) {
            if (this._defaultImplDeserializer == null) {
                synchronized (abstractC38111ku) {
                    if (this._defaultImplDeserializer == null) {
                        this._defaultImplDeserializer = c4mv.A0F(this._property, this._defaultImpl);
                    }
                }
            }
            return this._defaultImplDeserializer;
        }
        return NullifyingDeserializer.A00;
    }

    public final JsonDeserializer A0A(C4MV c4mv, String str) throws PK8 {
        JsonDeserializer jsonDeserializerA0F;
        JsonDeserializer jsonDeserializer = (JsonDeserializer) this._deserializers.get(str);
        if (jsonDeserializer != null) {
            return jsonDeserializer;
        }
        AbstractC38111ku abstractC38111kuDGD = this._idResolver.DGD(c4mv, str);
        if (abstractC38111kuDGD == null) {
            jsonDeserializerA0F = A09(c4mv);
            if (jsonDeserializerA0F == null) {
                String strAjZ = this._idResolver.AjZ();
                String strA0Z = strAjZ == null ? "type ids are not statically known" : AbstractC10760Rg.A0Z("known type ids = ", strAjZ);
                InterfaceC56093Rvi interfaceC56093Rvi = this._property;
                if (interfaceC56093Rvi != null) {
                    strA0Z = String.format("%s (for POJO property '%s')", strA0Z, interfaceC56093Rvi.getName());
                }
                AbstractC38111ku abstractC38111ku = this._baseType;
                if (c4mv._config._problemHandlers != null) {
                    throw AnonymousClass001.A0R("handleUnknownTypeId");
                }
                if (c4mv.A0r(EnumC38931mE.A07)) {
                    throw c4mv.A08(abstractC38111ku, str, strA0Z);
                }
                return NullifyingDeserializer.A00;
            }
        } else {
            AbstractC38111ku abstractC38111kuA07 = this._baseType;
            if (abstractC38111kuA07 != null && abstractC38111kuA07.getClass() == abstractC38111kuDGD.getClass() && !abstractC38111kuDGD.A0T()) {
                try {
                    Class cls = abstractC38111kuDGD._class;
                    if (abstractC38111kuA07._class != cls) {
                        abstractC38111kuA07 = c4mv._config._base._typeFactory.A07(abstractC38111kuA07, cls, false);
                    }
                    abstractC38111kuDGD = abstractC38111kuA07;
                } catch (IllegalArgumentException e) {
                    throw c4mv.A08(this._baseType, str, e.getMessage());
                }
            }
            jsonDeserializerA0F = c4mv.A0F(this._property, abstractC38111kuDGD);
        }
        this._deserializers.put(str, jsonDeserializerA0F);
        return jsonDeserializerA0F;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('[');
        sbA0k.append(AnonymousClass001.A0Y(this));
        sbA0k.append("; base-type:");
        sbA0k.append(this._baseType);
        sbA0k.append("; id-resolver: ");
        sbA0k.append(this._idResolver);
        return C18P.A0p(sbA0k);
    }

    public PKK(AbstractC38111ku abstractC38111ku, AbstractC38111ku abstractC38111ku2, InterfaceC55923RsT interfaceC55923RsT, String str, boolean z) {
        this._baseType = abstractC38111ku;
        this._idResolver = interfaceC55923RsT;
        C39001mO[] c39001mOArr = C38991mN.A01;
        this._typePropertyName = str == null ? "" : str;
        this._typeIdVisible = z;
        this._deserializers = new ConcurrentHashMap(16, 0.75f, 2);
        this._defaultImpl = abstractC38111ku2;
        this._property = null;
    }
}
