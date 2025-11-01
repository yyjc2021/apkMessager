package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import java.lang.reflect.Modifier;
import java.util.Set;
import p000X.AbstractC10760Rg;
import p000X.AbstractC111145Jc;
import p000X.AbstractC38111ku;
import p000X.AbstractC52808Ptk;
import p000X.AbstractC65042x3;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C38791m0;
import p000X.C38991mN;
import p000X.C4MK;
import p000X.C4UL;
import p000X.C51889PKs;
import p000X.C55168Rbh;
import p000X.C79333mP;
import p000X.EnumC38841m5;
import p000X.EnumC39391nP;
import p000X.InterfaceC55745Rnp;
import p000X.InterfaceC56093Rvi;
import p000X.PKL;
import redex.C$StoreFenceHelper;

@JacksonStdImpl
/* loaded from: classes10.dex */
public class JsonValueSerializer extends StdSerializer implements InterfaceC55745Rnp {
    public transient AbstractC52808Ptk A00;
    public AbstractC65042x3 _accessor;
    public boolean _forceTypeInformation;
    public Set _ignoredProperties;
    public InterfaceC56093Rvi _property;
    public JsonSerializer _valueSerializer;
    public AbstractC38111ku _valueType;
    public AbstractC111145Jc _valueTypeSerializer;

    private JsonSerializer A00(AbstractC90784Lo abstractC90784Lo, Class cls) {
        JsonSerializer jsonSerializerA0M;
        AbstractC52808Ptk abstractC52808PtkA01;
        JsonSerializer jsonSerializerA00 = this.A00.A00(cls);
        if (jsonSerializerA00 != null) {
            return jsonSerializerA00;
        }
        AbstractC38111ku abstractC38111ku = this._valueType;
        if (abstractC38111ku.A0T()) {
            AbstractC38111ku abstractC38111kuA0E = abstractC90784Lo.A0E(abstractC38111ku, cls);
            jsonSerializerA0M = abstractC90784Lo.A0H(this._property, abstractC38111kuA0E);
            Set set = this._ignoredProperties;
            if (jsonSerializerA0M != null && !set.isEmpty()) {
                jsonSerializerA0M = jsonSerializerA0M.A0A(set);
            }
            abstractC52808PtkA01 = this.A00.A01(jsonSerializerA0M, abstractC38111kuA0E._class);
        } else {
            jsonSerializerA0M = abstractC90784Lo.A0M(this._property, cls);
            Set set2 = this._ignoredProperties;
            if (jsonSerializerA0M != null && !set2.isEmpty()) {
                jsonSerializerA0M = jsonSerializerA0M.A0A(set2);
            }
            abstractC52808PtkA01 = this.A00.A01(jsonSerializerA0M, cls);
        }
        this.A00 = abstractC52808PtkA01;
        return jsonSerializerA0M;
    }

    private JsonValueSerializer A01(InterfaceC56093Rvi interfaceC56093Rvi, JsonSerializer jsonSerializer, AbstractC111145Jc abstractC111145Jc, boolean z) {
        if (this._property == interfaceC56093Rvi && this._valueTypeSerializer == abstractC111145Jc && this._valueSerializer == jsonSerializer && z == this._forceTypeInformation) {
            return this;
        }
        Class<Object> cls = this._handledType;
        if (cls == null) {
            cls = Object.class;
        }
        JsonValueSerializer jsonValueSerializer = new JsonValueSerializer(cls);
        jsonValueSerializer._accessor = this._accessor;
        jsonValueSerializer._valueType = this._valueType;
        jsonValueSerializer._valueTypeSerializer = abstractC111145Jc;
        jsonValueSerializer._valueSerializer = jsonSerializer;
        jsonValueSerializer._property = interfaceC56093Rvi;
        jsonValueSerializer._forceTypeInformation = z;
        jsonValueSerializer._ignoredProperties = this._ignoredProperties;
        jsonValueSerializer.A00 = C51889PKs.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jsonValueSerializer;
    }

    public static JsonValueSerializer A05(JsonSerializer jsonSerializer, C38791m0 c38791m0, AbstractC65042x3 abstractC65042x3, AbstractC111145Jc abstractC111145Jc) {
        Set setA02 = c38791m0.A02().A08(abstractC65042x3).A02();
        if (jsonSerializer != null && !setA02.isEmpty()) {
            jsonSerializer = jsonSerializer.A0A(setA02);
        }
        JsonValueSerializer jsonValueSerializer = new JsonValueSerializer(abstractC65042x3.A04());
        jsonValueSerializer._accessor = abstractC65042x3;
        jsonValueSerializer._valueType = abstractC65042x3.A04();
        jsonValueSerializer._valueTypeSerializer = abstractC111145Jc;
        jsonValueSerializer._valueSerializer = jsonSerializer;
        jsonValueSerializer._property = null;
        jsonValueSerializer._forceTypeInformation = true;
        jsonValueSerializer._ignoredProperties = setA02;
        jsonValueSerializer.A00 = C51889PKs.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jsonValueSerializer;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) throws Throwable {
        try {
            Object objA0B = this._accessor.A0B(obj);
            if (objA0B == null) {
                abstractC90784Lo.A0W(c4mk);
                return;
            }
            JsonSerializer jsonSerializerA00 = this._valueSerializer;
            if (jsonSerializerA00 == null) {
                jsonSerializerA00 = A00(abstractC90784Lo, objA0B.getClass());
            } else if (this._forceTypeInformation) {
                C4UL c4ulA06 = JsonSerializer.A06(c4mk, EnumC39391nP.A0C, abstractC111145Jc, obj);
                jsonSerializerA00.A0D(c4mk, abstractC90784Lo, objA0B);
                abstractC111145Jc.A02(c4mk, c4ulA06);
                return;
            }
            PKL pkl = new PKL();
            pkl.A00 = abstractC111145Jc;
            pkl.A01 = obj;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            jsonSerializerA00.A0C(c4mk, abstractC90784Lo, pkl, objA0B);
        } catch (Exception e) {
            StdSerializer.A03(abstractC90784Lo, obj, AbstractC10760Rg.A0Z(this._accessor.A06(), "()"), e);
            throw C0RU.createAndThrow();
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws Throwable {
        try {
            Object objA0B = this._accessor.A0B(obj);
            if (objA0B == null) {
                abstractC90784Lo.A0W(c4mk);
                return;
            }
            JsonSerializer jsonSerializerA00 = this._valueSerializer;
            if (jsonSerializerA00 == null) {
                jsonSerializerA00 = A00(abstractC90784Lo, objA0B.getClass());
            }
            AbstractC111145Jc abstractC111145Jc = this._valueTypeSerializer;
            if (abstractC111145Jc != null) {
                jsonSerializerA00.A0C(c4mk, abstractC90784Lo, abstractC111145Jc, objA0B);
            } else {
                jsonSerializerA00.A0D(c4mk, abstractC90784Lo, objA0B);
            }
        } catch (Exception e) {
            StdSerializer.A03(abstractC90784Lo, obj, AbstractC10760Rg.A0Z(this._accessor.A06(), "()"), e);
            throw C0RU.createAndThrow();
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
        Object objA0B = this._accessor.A0B(obj);
        if (objA0B == null) {
            return true;
        }
        JsonSerializer jsonSerializerA00 = this._valueSerializer;
        if (jsonSerializerA00 == null) {
            try {
                jsonSerializerA00 = A00(abstractC90784Lo, objA0B.getClass());
            } catch (C79333mP e) {
                throw new C55168Rbh(e);
            }
        }
        return jsonSerializerA00.A0G(abstractC90784Lo, objA0B);
    }

    @Override // p000X.InterfaceC55745Rnp
    public JsonSerializer AJt(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo) {
        JsonSerializer jsonSerializerA0J;
        boolean zA0N;
        Class<Double> cls;
        AbstractC111145Jc abstractC111145JcA04 = this._valueTypeSerializer;
        if (abstractC111145JcA04 != null) {
            abstractC111145JcA04 = abstractC111145JcA04.A04(interfaceC56093Rvi);
        }
        JsonSerializer jsonSerializer = this._valueSerializer;
        if (jsonSerializer == null) {
            if (!abstractC90784Lo._config.A09(EnumC38841m5.A0V) && !Modifier.isFinal(this._valueType._class.getModifiers())) {
                return interfaceC56093Rvi != this._property ? A01(interfaceC56093Rvi, jsonSerializer, abstractC111145JcA04, this._forceTypeInformation) : this;
            }
            jsonSerializerA0J = abstractC90784Lo.A0H(interfaceC56093Rvi, this._valueType);
            Set set = this._ignoredProperties;
            if (jsonSerializerA0J != null && !set.isEmpty()) {
                jsonSerializerA0J = jsonSerializerA0J.A0A(set);
            }
            Class<Double> cls2 = this._valueType._class;
            zA0N = false;
            if (cls2.isPrimitive()) {
                if (cls2 != Integer.TYPE && cls2 != Boolean.TYPE) {
                    cls = Double.TYPE;
                    if (cls2 == cls) {
                    }
                }
                zA0N = C38991mN.A0N(jsonSerializerA0J);
            } else {
                if (cls2 != String.class && cls2 != Integer.class && cls2 != Boolean.class) {
                    cls = Double.class;
                    if (cls2 == cls) {
                    }
                }
                zA0N = C38991mN.A0N(jsonSerializerA0J);
            }
        } else {
            jsonSerializerA0J = abstractC90784Lo.A0J(interfaceC56093Rvi, jsonSerializer);
            zA0N = this._forceTypeInformation;
        }
        return A01(interfaceC56093Rvi, jsonSerializerA0J, abstractC111145JcA04, zA0N);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("(@JsonValue serializer for method ");
        sbA0k.append(this._accessor.A0A());
        sbA0k.append("#");
        sbA0k.append(this._accessor.A06());
        return AnonymousClass001.A0e(")", sbA0k);
    }
}
