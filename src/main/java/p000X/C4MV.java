package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.impl.TypeWrappedDeserializer;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Collection;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.4MV */
/* loaded from: classes3.dex */
public abstract class C4MV extends C4HE implements Serializable {
    public static final long serialVersionUID = 1;
    public transient AbstractC78133k5 A00;
    public transient DateFormat A01;
    public transient C4TZ A02;
    public transient C39201n4 A03;
    public transient C53933QjD A04;
    public final C39071mV _cache;
    public final C38921mD _config;
    public C78113k1 _currentType;
    public final AbstractC70223Jy _factory;
    public final int _featureFlags;
    public final AbstractC78123k3 _injectableValues;
    public final C39351nL _readCapabilities;
    public final Class _view;

    public C4MV(AbstractC78133k5 abstractC78133k5, C38921mD c38921mD, C4MV c4mv) {
        this._cache = c4mv._cache;
        this._factory = c4mv._factory;
        this._readCapabilities = abstractC78133k5.A1l();
        this._config = c38921mD;
        this._featureFlags = c38921mD._deserFeatures;
        this._view = c38921mD._view;
        this.A00 = abstractC78133k5;
        this._injectableValues = null;
        this.A02 = c38921mD._attributes;
    }

    @NeverInline
    public final AbstractC38111ku A0E(Class cls) {
        if (cls == null) {
            return null;
        }
        return AbstractC76803hP.A0D(this._config, cls);
    }

    public final JsonDeserializer A0F(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC38111ku abstractC38111ku) {
        JsonDeserializer jsonDeserializerA04 = this._cache.A04(this, abstractC38111ku, this._factory);
        return jsonDeserializerA04 != null ? A0H(interfaceC56093Rvi, abstractC38111ku, jsonDeserializerA04) : jsonDeserializerA04;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JsonDeserializer A0G(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC38111ku abstractC38111ku, JsonDeserializer jsonDeserializer) {
        if (!(jsonDeserializer instanceof InterfaceC882849j)) {
            return jsonDeserializer;
        }
        this._currentType = new C78113k1(this._currentType, abstractC38111ku);
        try {
            return ((InterfaceC882849j) jsonDeserializer).AJs(interfaceC56093Rvi, this);
        } finally {
            this._currentType = this._currentType.A00;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JsonDeserializer A0H(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC38111ku abstractC38111ku, JsonDeserializer jsonDeserializer) {
        if (!(jsonDeserializer instanceof InterfaceC882849j)) {
            return jsonDeserializer;
        }
        this._currentType = new C78113k1(this._currentType, abstractC38111ku);
        try {
            return ((InterfaceC882849j) jsonDeserializer).AJs(interfaceC56093Rvi, this);
        } finally {
            this._currentType = this._currentType.A00;
        }
    }

    public final JsonDeserializer A0I(AbstractC38111ku abstractC38111ku) {
        return this._cache.A04(this, abstractC38111ku, this._factory);
    }

    public final JsonDeserializer A0J(AbstractC38111ku abstractC38111ku) {
        JsonDeserializer jsonDeserializerA04 = this._cache.A04(this, abstractC38111ku, this._factory);
        if (jsonDeserializerA04 == null) {
            return null;
        }
        JsonDeserializer jsonDeserializerA0H = A0H(null, abstractC38111ku, jsonDeserializerA04);
        PKK pkkA0J = this._factory.A0J(this._config, abstractC38111ku);
        return pkkA0J != null ? new TypeWrappedDeserializer(jsonDeserializerA0H, pkkA0J.A04(null)) : jsonDeserializerA0H;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonDeserializer A0K(Object obj) {
        boolean z;
        JsonDeserializer jsonDeserializer = null;
        jsonDeserializer = null;
        jsonDeserializer = null;
        if (obj != null) {
            if (obj instanceof JsonDeserializer) {
                JsonDeserializer jsonDeserializer2 = (JsonDeserializer) obj;
                z = jsonDeserializer2 instanceof C45M;
                jsonDeserializer = jsonDeserializer2;
                if (z) {
                    ((C45M) jsonDeserializer2).CsC(this);
                    jsonDeserializer = jsonDeserializer2;
                }
            } else {
                if (!(obj instanceof Class)) {
                    throw C18O.A0X("AnnotationIntrospector returned deserializer definition of type ", AnonymousClass001.A0Y(obj), "; expected type JsonDeserializer or Class<JsonDeserializer> instead");
                }
                Class cls = (Class) obj;
                if (cls != JsonDeserializer.None.class && !C38991mN.A0K(cls)) {
                    if (!JsonDeserializer.class.isAssignableFrom(cls)) {
                        throw C18O.A0X("AnnotationIntrospector returned Class ", cls.getName(), "; expected Class<JsonDeserializer>");
                    }
                    obj = C38991mN.A03(cls, this._config.A07());
                    JsonDeserializer jsonDeserializer22 = (JsonDeserializer) obj;
                    z = jsonDeserializer22 instanceof C45M;
                    jsonDeserializer = jsonDeserializer22;
                    if (z) {
                    }
                }
            }
        }
        return jsonDeserializer;
    }

    public final AbstractC83613uS A0L(AbstractC38111ku abstractC38111ku) {
        C38421lP c38421lPA05;
        AbstractC83613uS abstractC83613uSA09;
        Object objA0g;
        try {
            AbstractC70223Jy abstractC70223Jy = this._factory;
            AbstractC83773um.A00(abstractC38111ku, "Null 'type' passed");
            C4HK c4hk = (C4HK) abstractC70223Jy;
            C38921mD c38921mD = this._config;
            if (c4hk._factoryConfig._additionalKeyDeserializers.length > 0) {
                c38421lPA05 = c38921mD.A05(abstractC38111ku);
                C83023t7 c83023t7 = new C83023t7(c4hk._factoryConfig._additionalKeyDeserializers);
                while (c83023t7.hasNext()) {
                    abstractC83613uSA09 = ((C4GF) c83023t7.next()).AUN(abstractC38111ku);
                    if (abstractC83613uSA09 != null) {
                        break;
                    }
                }
            } else {
                c38421lPA05 = c38921mD.A05(AbstractC76803hP.A0D(c38921mD, abstractC38111ku._class));
            }
            C38381lL c38381lL = c38421lPA05.A07;
            AbstractC72713Vx abstractC72713VxA02 = this._config.A02();
            if (abstractC72713VxA02 == null || (objA0g = abstractC72713VxA02.A0g(c38381lL)) == null || (abstractC83613uSA09 = A0M(objA0g)) == null) {
                abstractC83613uSA09 = abstractC38111ku.A0a() ? C4HK.A09(this, abstractC38111ku, c4hk) : C39061mU.A00(c38921mD, abstractC38111ku);
                if (abstractC83613uSA09 == null) {
                    A0C(abstractC38111ku, AnonymousClass001.A0Z(abstractC38111ku, "Cannot find a (Map) Key deserializer for type ", AnonymousClass001.A0k()));
                    throw C0RU.createAndThrow();
                }
            }
            AbstractC39031mR[] abstractC39031mRArr = c4hk._factoryConfig._modifiers;
            if (abstractC39031mRArr.length > 0) {
                C83023t7 c83023t72 = new C83023t7(abstractC39031mRArr);
                if (c83023t72.hasNext()) {
                    c83023t72.next();
                    throw AnonymousClass001.A0R("modifyKeyDeserializer");
                }
            }
            if (abstractC83613uSA09 instanceof C45M) {
                ((C45M) abstractC83613uSA09).CsC(this);
            }
            return abstractC83613uSA09;
        } catch (IllegalArgumentException e) {
            A0C(abstractC38111ku, C38991mN.A0A(e));
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC83613uS A0M(Object obj) {
        boolean z;
        AbstractC83613uS abstractC83613uS = null;
        abstractC83613uS = null;
        abstractC83613uS = null;
        if (obj != null) {
            if (obj instanceof AbstractC83613uS) {
                AbstractC83613uS abstractC83613uS2 = (AbstractC83613uS) obj;
                z = abstractC83613uS2 instanceof C45M;
                abstractC83613uS = abstractC83613uS2;
                if (z) {
                    ((C45M) abstractC83613uS2).CsC(this);
                    abstractC83613uS = abstractC83613uS2;
                }
            } else {
                if (!(obj instanceof Class)) {
                    throw C18O.A0X("AnnotationIntrospector returned key deserializer definition of type ", AnonymousClass001.A0Y(obj), "; expected type KeyDeserializer or Class<KeyDeserializer> instead");
                }
                Class cls = (Class) obj;
                if (cls != C36U.class && !C38991mN.A0K(cls)) {
                    if (!AbstractC83613uS.class.isAssignableFrom(cls)) {
                        throw C18O.A0X("AnnotationIntrospector returned Class ", cls.getName(), "; expected Class<KeyDeserializer>");
                    }
                    obj = C38991mN.A03(cls, this._config.A07());
                    AbstractC83613uS abstractC83613uS22 = (AbstractC83613uS) obj;
                    z = abstractC83613uS22 instanceof C45M;
                    abstractC83613uS = abstractC83613uS22;
                    if (z) {
                    }
                }
            }
        }
        return abstractC83613uS;
    }

    public EnumC38731lu A0N(EnumC38731lu enumC38731lu, EnumC39421nW enumC39421nW, Class cls) {
        Boolean bool;
        EnumC38731lu enumC38731lu2;
        C38741lv c38741lv;
        C4MT c4mt;
        C38921mD c38921mD = this._config;
        C38721lt c38721lt = c38921mD._coercionConfigs;
        Map map = c38721lt._perClassCoercions;
        if (map == null || cls == null || (c4mt = (C4MT) map.get(cls)) == null) {
            bool = null;
            enumC38731lu2 = null;
        } else {
            bool = c4mt._acceptBlankAsEmpty;
            enumC38731lu2 = c4mt._coercionsByShape[9];
        }
        C38741lv[] c38741lvArr = c38721lt._perTypeCoercions;
        if (c38741lvArr != null && enumC39421nW != null && (c38741lv = c38741lvArr[enumC39421nW.ordinal()]) != null) {
            if (bool == null) {
                bool = c38741lv._acceptBlankAsEmpty;
            }
            if (enumC38731lu2 == null) {
                enumC38731lu2 = c38741lv._coercionsByShape[9];
            }
        }
        if (bool == null) {
            bool = c38721lt._defaultCoercions._acceptBlankAsEmpty;
        }
        if (enumC38731lu2 == null) {
            enumC38731lu2 = c38721lt._defaultCoercions._coercionsByShape[9];
        }
        if (!Boolean.FALSE.equals(bool)) {
            if (enumC38731lu2 != null) {
                return enumC38731lu2;
            }
            if (enumC39421nW == EnumC39421nW.Float || enumC39421nW == EnumC39421nW.Integer || enumC39421nW == EnumC39421nW.Boolean || enumC39421nW == EnumC39421nW.DateTime || c38921mD.A0G(EnumC38931mE.A02)) {
                return EnumC38731lu.AsNull;
            }
        }
        return enumC38731lu;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0064, code lost:
    
        if (r1.A0G(p000X.EnumC38931mE.A03) != false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0087, code lost:
    
        if (r8 != p000X.C0RG.A0C) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x009d, code lost:
    
        if (r1.A0G(r0) != false) goto L126;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EnumC38731lu A0O(EnumC39421nW enumC39421nW, Class cls, Integer num) {
        EnumC38731lu enumC38731lu;
        EnumC38931mE enumC38931mE;
        EnumC39421nW enumC39421nW2;
        boolean z;
        C38741lv c38741lv;
        EnumC38731lu enumC38731lu2;
        C4MT c4mt;
        C38921mD c38921mD = this._config;
        C38721lt c38721lt = c38921mD._coercionConfigs;
        Map map = c38721lt._perClassCoercions;
        if (map == null || cls == null || (c4mt = (C4MT) map.get(cls)) == null || (enumC38731lu = c4mt._coercionsByShape[num.intValue()]) == null) {
            C38741lv[] c38741lvArr = c38721lt._perTypeCoercions;
            if (c38741lvArr != null && enumC39421nW != null && (c38741lv = c38741lvArr[enumC39421nW.ordinal()]) != null && (enumC38731lu2 = c38741lv._coercionsByShape[num.intValue()]) != null) {
                return enumC38731lu2;
            }
            EnumC38731lu[] enumC38731luArr = c38721lt._defaultCoercions._coercionsByShape;
            int iIntValue = num.intValue();
            enumC38731lu = enumC38731luArr[iIntValue];
            if (enumC38731lu == null) {
                if (iIntValue == 7) {
                    enumC38931mE = EnumC38931mE.A01;
                } else {
                    if (iIntValue != 3) {
                        if (iIntValue != 2 || enumC39421nW != EnumC39421nW.Enum || !c38921mD.A0G(EnumC38931mE.A0C)) {
                            enumC39421nW2 = EnumC39421nW.Float;
                            if (enumC39421nW != enumC39421nW2 && enumC39421nW != EnumC39421nW.Integer && enumC39421nW != EnumC39421nW.Boolean) {
                                z = false;
                                if (enumC39421nW == EnumC39421nW.DateTime) {
                                }
                                if (num == C0RG.A1O) {
                                    return c38721lt._defaultAction;
                                }
                                if (enumC39421nW != EnumC39421nW.OtherScalar) {
                                    if (!z) {
                                        enumC38931mE = EnumC38931mE.A02;
                                    }
                                    return EnumC38731lu.AsNull;
                                }
                                return EnumC38731lu.TryConvert;
                            }
                            z = true;
                            if (!c38921mD.A09(EnumC38841m5.A04)) {
                                if (enumC39421nW != enumC39421nW2) {
                                }
                            }
                            if (num == C0RG.A1O) {
                            }
                        }
                        return EnumC38731lu.Fail;
                    }
                    if (enumC39421nW == EnumC39421nW.Integer) {
                    }
                    enumC39421nW2 = EnumC39421nW.Float;
                    if (enumC39421nW != enumC39421nW2) {
                        z = false;
                        if (enumC39421nW == EnumC39421nW.DateTime) {
                        }
                        if (num == C0RG.A1O) {
                        }
                    }
                    z = true;
                    if (!c38921mD.A09(EnumC38841m5.A04)) {
                    }
                    if (num == C0RG.A1O) {
                    }
                }
            }
        }
        return enumC38731lu;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0066, code lost:
    
        if (r0 != null) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C52866Pum A0P(C4XP c4xp, InterfaceC55557RkQ interfaceC55557RkQ, Object obj) {
        C4F6 c4f6 = (C4F6) this;
        C52866Pum c52866Pum = null;
        if (obj != null) {
            AbstractC51867P7i abstractC51867P7i = (AbstractC51867P7i) c4xp;
            C4XQ c4xq = new C4XQ(abstractC51867P7i.getClass(), abstractC51867P7i._scope, obj);
            LinkedHashMap linkedHashMap = c4f6.A00;
            if (linkedHashMap == null) {
                c4f6.A00 = C18N.A10();
            } else {
                c52866Pum = (C52866Pum) linkedHashMap.get(c4xq);
            }
            List<InterfaceC55557RkQ> list = c4f6._objectIdResolvers;
            if (list != null) {
                for (InterfaceC55557RkQ rdd : list) {
                    if (interfaceC55557RkQ.getClass() == rdd.getClass()) {
                        break;
                    }
                }
            } else {
                c4f6._objectIdResolvers = AnonymousClass001.A0u(8);
            }
            rdd = new RDD();
            c4f6._objectIdResolvers.add(rdd);
            C52866Pum c52866Pum2 = new C52866Pum();
            c52866Pum2.A00 = c4xq;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c52866Pum2.A01 = rdd;
            c4f6.A00.put(c4xq, c52866Pum2);
            return c52866Pum2;
        }
        return c52866Pum;
    }

    public C91974Ri A0Q(Class cls, String str, String str2) {
        return new C91974Ri(this.A00, cls, str, String.format("Cannot deserialize value of type %s from String %s: %s", C38991mN.A06(cls), A0B(str), str2));
    }

    public C4R3 A0R(Class cls, Throwable th) {
        String strA0A;
        if (th == null) {
            strA0A = "N/A";
        } else {
            strA0A = C38991mN.A0A(th);
            if (strA0A == null) {
                strA0A = C38991mN.A06(th.getClass());
            }
        }
        String str = String.format("Cannot construct instance of %s, problem: %s", C38991mN.A06(cls), strA0A);
        AbstractC78133k5 abstractC78133k5 = this.A00;
        AbstractC38111ku abstractC38111kuA0E = A0E(cls);
        C4R3 c4r3 = new C4R3(abstractC78133k5, str, th);
        c4r3._type = abstractC38111kuA0E;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4r3;
    }

    public final C39201n4 A0S() {
        C39201n4 c39201n4 = this.A03;
        if (c39201n4 != null) {
            return c39201n4;
        }
        C39201n4 c39201n42 = new C39201n4();
        this.A03 = c39201n42;
        return c39201n42;
    }

    public final C53933QjD A0T() {
        C53933QjD c53933QjD = this.A04;
        if (c53933QjD == null) {
            return new C53933QjD();
        }
        this.A04 = null;
        return c53933QjD;
    }

    public Date A0U(String str) {
        try {
            DateFormat dateFormat = this.A01;
            if (dateFormat == null) {
                dateFormat = (DateFormat) this._config._base._dateFormat.clone();
                this.A01 = dateFormat;
            }
            return dateFormat.parse(str);
        } catch (ParseException e) {
            throw C18O.A0T("Failed to parse Date value '%s': %s", new Object[]{str, C38991mN.A0A(e)});
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0V(AbstractC78133k5 abstractC78133k5, EnumC39391nP enumC39391nP, AbstractC38111ku abstractC38111ku, String str, Object... objArr) throws C4R4 {
        String strA00 = C4HE.A00(str, str, objArr);
        if (this._config._problemHandlers != null) {
            throw AnonymousClass001.A0R("handleUnexpectedToken");
        }
        if (strA00 == null) {
            String strA04 = C38991mN.A04(abstractC38111ku);
            if (enumC39391nP == null) {
                strA00 = String.format("Unexpected end-of-input when trying read value of type %s", strA04);
            } else {
                strA00 = String.format("Cannot deserialize value of type %s from %s (token `JsonToken.%s`)", strA04, EnumC39391nP.A00(enumC39391nP), enumC39391nP);
                if (enumC39391nP._isScalar) {
                    abstractC78133k5.A24();
                }
            }
        } else if (enumC39391nP != null) {
            if (enumC39391nP._isScalar) {
            }
        }
        throw C4R4.A00(this.A00, abstractC38111ku, strA00);
    }

    public void A0W(AbstractC78133k5 abstractC78133k5, AbstractC38111ku abstractC38111ku) throws C4R4 {
        A0V(abstractC78133k5, abstractC78133k5.A2C(), abstractC38111ku, null, C18N.A1Z());
        throw C0RU.createAndThrow();
    }

    public void A0X(AbstractC78133k5 abstractC78133k5, JsonDeserializer jsonDeserializer, Object obj, String str) throws C91984Rj {
        if (this._config._problemHandlers != null) {
            throw AnonymousClass001.A0R("handleUnknownProperty");
        }
        if (!A0r(EnumC38931mE.A0G)) {
            abstractC78133k5.A2B();
            return;
        }
        Collection collectionA0S = jsonDeserializer.A0S();
        AbstractC78133k5 abstractC78133k52 = this.A00;
        Class<?> cls = obj instanceof Class ? (Class) obj : obj.getClass();
        C91984Rj c91984Rj = new C91984Rj(abstractC78133k52.A20(), abstractC78133k52, cls, String.format("Unrecognized field \"%s\" (class %s), not marked as ignorable", str, cls.getName()), str, collectionA0S);
        c91984Rj.A08(obj, str);
        throw c91984Rj;
    }

    public void A0Y(AbstractC78133k5 abstractC78133k5, Class cls) throws C4R4 {
        A0V(abstractC78133k5, abstractC78133k5.A2C(), A0E(cls), null, C18N.A1Z());
        throw C0RU.createAndThrow();
    }

    public void A0Z(EnumC39391nP enumC39391nP, AbstractC38111ku abstractC38111ku, String str, Object... objArr) throws C4R4 {
        String strA00 = C4HE.A00(str, str, objArr);
        AbstractC78133k5 abstractC78133k5 = this.A00;
        String strA0k = String.format("Unexpected token (%s), expected %s", abstractC78133k5.A2C(), enumC39391nP);
        if (strA00 != null) {
            strA0k = AbstractC10760Rg.A0k(strA0k, ": ", strA00);
        }
        throw C4R4.A00(abstractC78133k5, abstractC38111ku, strA0k);
    }

    public void A0a(EnumC39391nP enumC39391nP, JsonDeserializer jsonDeserializer, String str, Object... objArr) throws C4R4 {
        String strA00 = C4HE.A00(str, str, objArr);
        AbstractC78133k5 abstractC78133k5 = this.A00;
        Class clsA0Y = jsonDeserializer.A0Y();
        String strA0k = String.format("Unexpected token (%s), expected %s", abstractC78133k5.A2C(), enumC39391nP);
        if (strA00 != null) {
            strA0k = AbstractC10760Rg.A0k(strA0k, ": ", strA00);
        }
        C4R4 c4r4 = new C4R4(abstractC78133k5, strA0k);
        c4r4._targetType = clsA0Y;
        throw c4r4;
    }

    public void A0b(InterfaceC56093Rvi interfaceC56093Rvi, String str, Object... objArr) throws C4R4 {
        AbstractC65042x3 abstractC65042x3Ayn;
        C4R4 c4r4A00 = C4R4.A00(this.A00, interfaceC56093Rvi == null ? null : interfaceC56093Rvi.BLU(), C4HE.A00(str, str, objArr));
        if (interfaceC56093Rvi == null || (abstractC65042x3Ayn = interfaceC56093Rvi.Ayn()) == null) {
            throw c4r4A00;
        }
        c4r4A00.A08(abstractC65042x3Ayn.A0A(), interfaceC56093Rvi.getName());
        throw c4r4A00;
    }

    public void A0c(AbstractC38111ku abstractC38111ku, String str, String str2, Object... objArr) throws C4R4 {
        Class cls = abstractC38111ku._class;
        C4R4 c4r4 = new C4R4(this.A00, String.format(str2, objArr));
        c4r4._targetType = cls;
        if (str == null) {
            throw c4r4;
        }
        c4r4.A08(cls, str);
        throw c4r4;
    }

    public void A0d(JsonDeserializer jsonDeserializer) throws C4R5 {
        if (this._config.A09(EnumC38841m5.A0I)) {
            return;
        }
        AbstractC38111ku abstractC38111kuA0E = A0E(jsonDeserializer.A0Y());
        throw C4R5.A00(this.A00, abstractC38111kuA0E, String.format("Invalid configuration: values of type %s cannot be merged", C38991mN.A04(abstractC38111kuA0E)));
    }

    public void A0e(JsonDeserializer jsonDeserializer, String str, Object... objArr) throws C4R4 {
        String strA00 = C4HE.A00(str, str, objArr);
        AbstractC78133k5 abstractC78133k5 = this.A00;
        Class clsA0Y = jsonDeserializer.A0Y();
        C4R4 c4r4 = new C4R4(abstractC78133k5, strA00);
        c4r4._targetType = clsA0Y;
        throw c4r4;
    }

    public void A0f(AbstractC50874OgB abstractC50874OgB, Class cls, String str, Object... objArr) {
        Object[] objArr2;
        String str2;
        String strA00 = C4HE.A00(str, str, objArr);
        if (this._config._problemHandlers != null) {
            throw AnonymousClass001.A0R("handleMissingInstantiator");
        }
        if (abstractC50874OgB == null) {
            objArr2 = new Object[]{C38991mN.A06(cls), strA00};
            str2 = "Cannot construct instance of %s: %s";
        } else {
            boolean zA03 = abstractC50874OgB.A03();
            objArr2 = new Object[]{C38991mN.A06(cls), strA00};
            if (zA03) {
                A0n(cls, String.format("Cannot construct instance of %s (although at least one Creator exists): %s", objArr2), new Object[0]);
                throw C0RU.createAndThrow();
            }
            str2 = "Cannot construct instance of %s (no Creators, like default constructor, exist): %s";
        }
        A0D(String.format(str2, objArr2), cls);
        throw C0RU.createAndThrow();
    }

    public void A0g(C54706RJl c54706RJl, Object obj) throws C4R4 {
        A0b(c54706RJl.idProperty, String.format("No Object Id found for an instance of %s, to assign to property '%s'", C38991mN.A07(obj), c54706RJl.propertyName), new Object[0]);
        throw C0RU.createAndThrow();
    }

    public void A0h(C38421lP c38421lP, AbstractC65082x7 abstractC65082x7, String str, Object... objArr) throws C4R5 {
        String strA00 = C4HE.A00(str, str, objArr);
        C39001mO[] c39001mOArr = C38991mN.A01;
        throw new C4R5(this.A00, c38421lP, abstractC65082x7, String.format(C18M.A00(764), C38991mN.A09(abstractC65082x7.A0M()), C38991mN.A06(c38421lP.A05._class), strA00));
    }

    public void A0i(C38421lP c38421lP, String str, Object... objArr) throws C4R5 {
        throw new C4R5(this.A00, c38421lP, null, String.format("Invalid type definition for type %s: %s", C38991mN.A06(c38421lP.A05._class), C4HE.A00(str, str, objArr)));
    }

    public final void A0j(C53933QjD c53933QjD) {
        C53933QjD c53933QjD2 = this.A04;
        if (c53933QjD2 != null) {
            Object[] objArr = c53933QjD.A01;
            int length = objArr == null ? 0 : objArr.length;
            Object[] objArr2 = c53933QjD2.A01;
            if (objArr2 != null && length < objArr2.length) {
                return;
            }
        }
        this.A04 = c53933QjD;
    }

    public void A0k(Class cls, Number number, String str, Object... objArr) throws C91974Ri {
        String strA00 = C4HE.A00(str, str, objArr);
        if (this._config._problemHandlers == null) {
            throw new C91974Ri(this.A00, cls, number, String.format("Cannot deserialize value of type %s from number %s: %s", C38991mN.A06(cls), String.valueOf(number), strA00));
        }
        throw AnonymousClass001.A0R("handleWeirdNumberValue");
    }

    public void A0l(Class cls, String str, String str2, Object... objArr) throws C91974Ri {
        String strA00 = C4HE.A00(str2, str2, objArr);
        if (this._config._problemHandlers == null) {
            throw new C91974Ri(this.A00, cls, str, String.format("Cannot deserialize Map key of type %s from String %s: %s", C38991mN.A06(cls), A0B(str), strA00));
        }
        throw AnonymousClass001.A0R("handleWeirdKey");
    }

    public void A0m(Class cls, String str, String str2, Object... objArr) throws C91974Ri {
        String strA00 = C4HE.A00(str2, str2, objArr);
        if (this._config._problemHandlers == null) {
            throw A0Q(cls, str, strA00);
        }
        throw AnonymousClass001.A0R("handleWeirdStringValue");
    }

    public void A0n(Class cls, String str, Object... objArr) throws C4R4 {
        C4R4 c4r4 = new C4R4(this.A00, C4HE.A00(str, str, objArr));
        c4r4._targetType = cls;
        throw c4r4;
    }

    public void A0o(Class cls, Throwable th) throws Throwable {
        if (this._config._problemHandlers != null) {
            throw AnonymousClass001.A0R("handleInstantiationProblem");
        }
        C39001mO[] c39001mOArr = C38991mN.A01;
        if (th instanceof IOException) {
            throw th;
        }
        if (!A0r(EnumC38931mE.A0R)) {
            C38991mN.A0H(th);
        }
        throw A0R(cls, th);
    }

    public final void A0p(Object obj) {
        C39001mO[] c39001mOArr = C38991mN.A01;
        A0D(String.format("No 'injectableValues' configured, cannot inject value with id [%s]", obj), obj == null ? null : obj.getClass());
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public final boolean A0q(EnumC39341nK enumC39341nK) {
        return (enumC39341nK.Axv() & this._readCapabilities._enabled) != 0;
    }

    @NeverInline
    public final boolean A0r(EnumC38931mE enumC38931mE) {
        return (enumC38931mE._mask & this._featureFlags) != 0;
    }

    public C4MV(C38921mD c38921mD, C4MV c4mv) {
        this._cache = c4mv._cache;
        this._factory = c4mv._factory;
        this._readCapabilities = null;
        this._config = c38921mD;
        this._featureFlags = c38921mD._deserFeatures;
        this._view = null;
        this.A00 = null;
        this._injectableValues = null;
        this.A02 = null;
    }

    public C4MV(C4MV c4mv, AbstractC70223Jy abstractC70223Jy) {
        this._cache = c4mv._cache;
        this._factory = abstractC70223Jy;
        this._config = c4mv._config;
        this._featureFlags = c4mv._featureFlags;
        this._readCapabilities = c4mv._readCapabilities;
        this._view = c4mv._view;
        this.A00 = c4mv.A00;
        this._injectableValues = null;
        this.A02 = c4mv.A02;
    }

    public C4MV(C39071mV c39071mV, AbstractC70223Jy abstractC70223Jy) {
        abstractC70223Jy.getClass();
        this._factory = abstractC70223Jy;
        this._cache = c39071mV;
        this._featureFlags = 0;
        this._readCapabilities = null;
        this._config = null;
        this._injectableValues = null;
        this._view = null;
        this.A02 = null;
    }
}
