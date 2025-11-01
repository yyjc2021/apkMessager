package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.3t6 */
/* loaded from: classes3.dex */
public final class C83013t6 extends AbstractC91914Qt implements Serializable {
    public static final long serialVersionUID = 2;
    public transient AbstractC38111ku A00;
    public final C38921mD _config;
    public final C4F6 _context;
    public final AbstractC111165Je _dataFormatReaders;
    public final C111175Jf _filter;
    public final AbstractC78123k3 _injectableValues;
    public final C38441lR _parserFactory;
    public final JsonDeserializer _rootDeserializer;
    public final ConcurrentHashMap _rootDeserializers;
    public final InterfaceC111155Jd _schema;
    public final boolean _unwrapRoot;
    public final Object _valueToUpdate;
    public final AbstractC38111ku _valueType;

    public C83013t6(C38921mD c38921mD, AbstractC38111ku abstractC38111ku, C47P c47p) {
        this._config = c38921mD;
        this._context = c47p._deserializationContext;
        this._rootDeserializers = c47p._rootDeserializers;
        this._parserFactory = c47p._jsonFactory;
        this._valueType = abstractC38111ku;
        this._valueToUpdate = null;
        this._schema = null;
        this._injectableValues = null;
        this._unwrapRoot = c38921mD._rootName != null ? !r0.A02() : c38921mD.A0G(EnumC38931mE.A0L);
        this._rootDeserializer = A05(abstractC38111ku);
        this._dataFormatReaders = null;
        this._filter = null;
    }

    public static AbstractC78133k5 A00(AbstractC78133k5 abstractC78133k5, C83013t6 c83013t6) {
        if (c83013t6._filter == null || C871743r.class.isInstance(abstractC78133k5)) {
            return abstractC78133k5;
        }
        C111175Jf c111175Jf = c83013t6._filter;
        Integer num = C0RG.A00;
        C871743r c871743r = new C871743r();
        ((AbstractC91864Qo) c871743r).A00 = abstractC78133k5;
        c871743r.A03 = c111175Jf;
        c871743r.A02 = c111175Jf;
        c871743r.A05 = new C91904Qs(c111175Jf, null, 0, true);
        c871743r.A06 = num;
        return c871743r;
    }

    public static EnumC39391nP A01(AbstractC78133k5 abstractC78133k5, C4MV c4mv, C83013t6 c83013t6) throws C4R4 {
        C38921mD c38921mD = c83013t6._config;
        int i = c38921mD._parserFeaturesToChange;
        if (i != 0) {
            abstractC78133k5.A1M(c38921mD._parserFeatures, i);
        }
        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
        if (enumC39391nPA2C == null && (enumC39391nPA2C = abstractC78133k5.A22()) == null) {
            throw C4R4.A00(c4mv.A00, c83013t6._valueType, "No content to map due to end-of-input");
        }
        return enumC39391nPA2C;
    }

    public static final AbstractC38111ku A02(C83013t6 c83013t6) {
        AbstractC38111ku abstractC38111ku = c83013t6.A00;
        if (abstractC38111ku != null) {
            return abstractC38111ku;
        }
        AbstractC38111ku abstractC38111kuA0A = c83013t6._config._base._typeFactory.A0A(AbstractC38141kx.class);
        c83013t6.A00 = abstractC38111kuA0A;
        return abstractC38111kuA0A;
    }

    public static JsonDeserializer A03(C4MV c4mv, C83013t6 c83013t6) {
        String strA0Z;
        JsonDeserializer jsonDeserializer = c83013t6._rootDeserializer;
        if (jsonDeserializer == null) {
            AbstractC38111ku abstractC38111ku = c83013t6._valueType;
            if (abstractC38111ku == null) {
                abstractC38111ku = null;
                strA0Z = "No value type configured for ObjectReader";
            } else {
                jsonDeserializer = (JsonDeserializer) c83013t6._rootDeserializers.get(abstractC38111ku);
                if (jsonDeserializer == null) {
                    JsonDeserializer jsonDeserializerA0J = c4mv.A0J(abstractC38111ku);
                    if (jsonDeserializerA0J != null) {
                        c83013t6._rootDeserializers.put(abstractC38111ku, jsonDeserializerA0J);
                        return jsonDeserializerA0J;
                    }
                    strA0Z = AnonymousClass001.A0Z(abstractC38111ku, "Cannot find a deserializer for type ", AnonymousClass001.A0k());
                }
            }
            c4mv.A0C(abstractC38111ku, strA0Z);
            throw C0RU.createAndThrow();
        }
        return jsonDeserializer;
    }

    public static JsonDeserializer A04(C4MV c4mv, C83013t6 c83013t6) {
        AbstractC38111ku abstractC38111kuA02 = A02(c83013t6);
        JsonDeserializer jsonDeserializer = (JsonDeserializer) c83013t6._rootDeserializers.get(abstractC38111kuA02);
        if (jsonDeserializer != null) {
            return jsonDeserializer;
        }
        JsonDeserializer jsonDeserializerA0J = c4mv.A0J(abstractC38111kuA02);
        if (jsonDeserializerA0J == null) {
            c4mv.A0C(abstractC38111kuA02, AnonymousClass001.A0Z(abstractC38111kuA02, "Cannot find a deserializer for type ", AnonymousClass001.A0k()));
            throw C0RU.createAndThrow();
        }
        c83013t6._rootDeserializers.put(abstractC38111kuA02, jsonDeserializerA0J);
        return jsonDeserializerA0J;
    }

    private JsonDeserializer A05(AbstractC38111ku abstractC38111ku) {
        if (abstractC38111ku == null || !this._config.A0G(EnumC38931mE.A05)) {
            return null;
        }
        JsonDeserializer jsonDeserializerA0J = (JsonDeserializer) this._rootDeserializers.get(abstractC38111ku);
        if (jsonDeserializerA0J == null) {
            try {
                jsonDeserializerA0J = new C39081mW(this._config, this._context).A0J(abstractC38111ku);
                if (jsonDeserializerA0J != null) {
                    this._rootDeserializers.put(abstractC38111ku, jsonDeserializerA0J);
                }
            } catch (C4S8 unused) {
            }
        }
        return jsonDeserializerA0J;
    }

    public static C83013t6 A06(AbstractC38111ku abstractC38111ku, C83013t6 c83013t6) {
        if (abstractC38111ku != null && abstractC38111ku.equals(c83013t6._valueType)) {
            return c83013t6;
        }
        return new C83013t6(c83013t6._config, abstractC38111ku, c83013t6.A05(abstractC38111ku), c83013t6, c83013t6._valueToUpdate);
    }

    public static Object A07(AbstractC78133k5 abstractC78133k5, C83013t6 c83013t6, Object obj) throws C4R4 {
        C39081mW c39081mW = new C39081mW(abstractC78133k5, c83013t6._config, c83013t6._context);
        EnumC39391nP enumC39391nPA01 = A01(abstractC78133k5, c39081mW, c83013t6);
        if (enumC39391nPA01 == EnumC39391nP.A09) {
            if (obj == null) {
                obj = A03(c39081mW, c83013t6).B2d(c39081mW);
            }
        } else if (enumC39391nPA01 != EnumC39391nP.A01 && enumC39391nPA01 != EnumC39391nP.A02) {
            obj = c39081mW.A0s(abstractC78133k5, c83013t6._valueType, A03(c39081mW, c83013t6), c83013t6._valueToUpdate);
        }
        abstractC78133k5.A1J();
        if (c83013t6._config.A0G(EnumC38931mE.A0E)) {
            A08(abstractC78133k5, c83013t6._valueType, c83013t6);
        }
        return obj;
    }

    public static final void A08(AbstractC78133k5 abstractC78133k5, AbstractC38111ku abstractC38111ku, C83013t6 c83013t6) {
        Object obj;
        EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
        if (enumC39391nPA22 != null) {
            C39001mO[] c39001mOArr = C38991mN.A01;
            Class<?> cls = abstractC38111ku == null ? null : abstractC38111ku._class;
            if (cls == null && (obj = c83013t6._valueToUpdate) != null) {
                cls = obj.getClass();
            }
            C4R4 c4r4 = new C4R4(abstractC78133k5, String.format("Trailing token (of type %s) found after value (bound as %s): not allowed as per `DeserializationFeature.FAIL_ON_TRAILING_TOKENS`", enumC39391nPA22, C38991mN.A06(cls)));
            c4r4._targetType = cls;
            throw c4r4;
        }
    }

    public C83013t6(C38921mD c38921mD, AbstractC38111ku abstractC38111ku, JsonDeserializer jsonDeserializer, C83013t6 c83013t6, Object obj) {
        boolean zA0G;
        this._config = c38921mD;
        this._context = c83013t6._context;
        this._rootDeserializers = c83013t6._rootDeserializers;
        this._parserFactory = c83013t6._parserFactory;
        this._valueType = abstractC38111ku;
        this._rootDeserializer = jsonDeserializer;
        this._valueToUpdate = obj;
        this._schema = null;
        this._injectableValues = null;
        C38981mM c38981mM = c38921mD._rootName;
        if (c38981mM != null) {
            zA0G = !c38981mM.A02();
        } else {
            zA0G = c38921mD.A0G(EnumC38931mE.A0L);
        }
        this._unwrapRoot = zA0G;
        this._dataFormatReaders = null;
        this._filter = c83013t6._filter;
    }
}
