package p000X;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ser.impl.FailingSerializer;
import com.fasterxml.jackson.databind.ser.impl.TypeWrappedSerializer;
import com.fasterxml.jackson.databind.ser.impl.UnknownSerializer;
import com.fasterxml.jackson.databind.ser.std.NullSerializer;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.4Lo */
/* loaded from: classes3.dex */
public abstract class AbstractC90784Lo extends C4HE {
    public static final JsonSerializer A01 = new FailingSerializer();
    public static final JsonSerializer A02 = new UnknownSerializer();
    public transient C4TZ A00;
    public final C38791m0 _config;
    public DateFormat _dateFormat;
    public JsonSerializer _keySerializer;
    public final C3k2 _knownSerializers;
    public JsonSerializer _nullKeySerializer;
    public JsonSerializer _nullValueSerializer;
    public final Class _serializationView;
    public final C38961mK _serializerCache;
    public final C4Ue _serializerFactory;
    public final boolean _stdNullValueSerializer;
    public JsonSerializer _unknownTypeSerializer;

    public AbstractC90784Lo(C38791m0 c38791m0, AbstractC90784Lo abstractC90784Lo, C4Ue c4Ue) {
        this._unknownTypeSerializer = A02;
        this._nullValueSerializer = NullSerializer.A00;
        JsonSerializer jsonSerializer = A01;
        this._nullKeySerializer = jsonSerializer;
        this._serializerFactory = c4Ue;
        this._config = c38791m0;
        C38961mK c38961mK = abstractC90784Lo._serializerCache;
        this._serializerCache = c38961mK;
        this._unknownTypeSerializer = abstractC90784Lo._unknownTypeSerializer;
        this._keySerializer = abstractC90784Lo._keySerializer;
        JsonSerializer jsonSerializer2 = abstractC90784Lo._nullValueSerializer;
        this._nullValueSerializer = jsonSerializer2;
        this._nullKeySerializer = abstractC90784Lo._nullKeySerializer;
        this._stdNullValueSerializer = jsonSerializer2 == jsonSerializer;
        this._serializationView = c38791m0._view;
        this.A00 = c38791m0._attributes;
        AtomicReference atomicReference = c38961mK.A01;
        C3k2 c3k2 = (C3k2) atomicReference.get();
        if (c3k2 == null) {
            synchronized (c38961mK) {
                c3k2 = (C3k2) atomicReference.get();
                if (c3k2 == null) {
                    c3k2 = new C3k2(c38961mK.A00);
                    atomicReference.set(c3k2);
                }
            }
        }
        this._knownSerializers = c3k2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private JsonSerializer A03(AbstractC38111ku abstractC38111ku) throws C79333mP {
        try {
            JsonSerializer jsonSerializerA06 = this._serializerFactory.A06(abstractC38111ku, this);
            if (jsonSerializerA06 == 0) {
                return jsonSerializerA06;
            }
            C38961mK c38961mK = this._serializerCache;
            synchronized (c38961mK) {
                C49I c49i = c38961mK.A00;
                if (((C38031km) c49i).A00.put(new C83123tI(abstractC38111ku, false), jsonSerializerA06) == 0) {
                    c38961mK.A01.set(null);
                }
                if (jsonSerializerA06 instanceof InterfaceC83163tP) {
                    ((InterfaceC83163tP) jsonSerializerA06).CsD(this);
                }
            }
            return jsonSerializerA06;
        } catch (IllegalArgumentException e) {
            throw new C79333mP(((C4N8) this).A00, C38991mN.A0A(e), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private JsonSerializer A04(Class cls) {
        AbstractC38111ku abstractC38111kuA0A = this._config._base._typeFactory.A0A(cls);
        try {
            JsonSerializer jsonSerializerA06 = this._serializerFactory.A06(abstractC38111kuA0A, this);
            if (jsonSerializerA06 == 0) {
                return jsonSerializerA06;
            }
            C38961mK c38961mK = this._serializerCache;
            synchronized (c38961mK) {
                C49I c49i = c38961mK.A00;
                C83123tI c83123tI = new C83123tI(cls, false);
                ConcurrentMapC38041kn concurrentMapC38041kn = ((C38031km) c49i).A00;
                V vPut = concurrentMapC38041kn.put(c83123tI, jsonSerializerA06);
                V vPut2 = concurrentMapC38041kn.put(new C83123tI(abstractC38111kuA0A, false), jsonSerializerA06);
                if (vPut == 0 || vPut2 == 0) {
                    c38961mK.A01.set(null);
                }
                if (jsonSerializerA06 instanceof InterfaceC83163tP) {
                    ((InterfaceC83163tP) jsonSerializerA06).CsD(this);
                }
            }
            return jsonSerializerA06;
        } catch (IllegalArgumentException e) {
            A0C(abstractC38111kuA0A, C38991mN.A0A(e));
            throw C0RU.createAndThrow();
        }
    }

    public static C39121mv A05(AbstractC91914Qt abstractC91914Qt) {
        C39121mv c39121mv = new C39121mv();
        c39121mv.A03 = C38551lc.A00;
        c39121mv.A07 = false;
        c39121mv.A02 = abstractC91914Qt;
        c39121mv.A01 = C39121mv.A0E;
        c39121mv.A04 = new C83073tD(null, null, 0);
        C105464xI c105464xI = new C105464xI();
        c39121mv.A06 = c105464xI;
        c39121mv.A05 = c105464xI;
        c39121mv.A00 = 0;
        c39121mv.A09 = false;
        c39121mv.A08 = false;
        c39121mv.A0A = false;
        return c39121mv;
    }

    public AbstractC38111ku A0E(AbstractC38111ku abstractC38111ku, Class cls) {
        return abstractC38111ku._class == cls ? abstractC38111ku : this._config._base._typeFactory.A07(abstractC38111ku, cls, true);
    }

    public JsonSerializer A0F(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC38111ku abstractC38111ku) {
        JsonSerializer jsonSerializerA00 = this._knownSerializers.A00(abstractC38111ku);
        return (jsonSerializerA00 == null && (jsonSerializerA00 = this._serializerCache.A00(abstractC38111ku)) == null && (jsonSerializerA00 = A03(abstractC38111ku)) == null) ? A0T(abstractC38111ku._class) : A0K(interfaceC56093Rvi, jsonSerializerA00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JsonSerializer A0G(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC38111ku abstractC38111ku) {
        JsonSerializer jsonSerializerA04 = this._serializerFactory.A04(abstractC38111ku, this._keySerializer, this);
        if (jsonSerializerA04 instanceof InterfaceC83163tP) {
            ((InterfaceC83163tP) jsonSerializerA04).CsD(this);
        }
        return A0K(interfaceC56093Rvi, jsonSerializerA04);
    }

    public JsonSerializer A0H(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC38111ku abstractC38111ku) {
        JsonSerializer jsonSerializerA00 = this._knownSerializers.A00(abstractC38111ku);
        return (jsonSerializerA00 == null && (jsonSerializerA00 = this._serializerCache.A00(abstractC38111ku)) == null && (jsonSerializerA00 = A03(abstractC38111ku)) == null) ? A0T(abstractC38111ku._class) : A0J(interfaceC56093Rvi, jsonSerializerA00);
    }

    public JsonSerializer A0I(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC38111ku abstractC38111ku) throws C79333mP {
        if (abstractC38111ku == null) {
            A0a("Null passed for `valueType` of `findValueSerializer()`");
            throw C0RU.createAndThrow();
        }
        JsonSerializer jsonSerializerA00 = this._knownSerializers.A00(abstractC38111ku);
        return (jsonSerializerA00 == null && (jsonSerializerA00 = this._serializerCache.A00(abstractC38111ku)) == null && (jsonSerializerA00 = A03(abstractC38111ku)) == null) ? A0T(abstractC38111ku._class) : A0K(interfaceC56093Rvi, jsonSerializerA00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JsonSerializer A0J(InterfaceC56093Rvi interfaceC56093Rvi, JsonSerializer jsonSerializer) {
        return (jsonSerializer == 0 || !(jsonSerializer instanceof InterfaceC55745Rnp)) ? jsonSerializer : ((InterfaceC55745Rnp) jsonSerializer).AJt(interfaceC56093Rvi, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JsonSerializer A0K(InterfaceC56093Rvi interfaceC56093Rvi, JsonSerializer jsonSerializer) {
        return (jsonSerializer == 0 || !(jsonSerializer instanceof InterfaceC55745Rnp)) ? jsonSerializer : ((InterfaceC55745Rnp) jsonSerializer).AJt(interfaceC56093Rvi, this);
    }

    public JsonSerializer A0L(InterfaceC56093Rvi interfaceC56093Rvi, Class cls) {
        JsonSerializer jsonSerializerA01 = this._knownSerializers.A01(cls);
        return (jsonSerializerA01 == null && (jsonSerializerA01 = this._serializerCache.A01(cls)) == null && (jsonSerializerA01 = this._serializerCache.A00(AbstractC76803hP.A0D(this._config, cls))) == null && (jsonSerializerA01 = A04(cls)) == null) ? A0T(cls) : A0K(interfaceC56093Rvi, jsonSerializerA01);
    }

    public JsonSerializer A0M(InterfaceC56093Rvi interfaceC56093Rvi, Class cls) {
        JsonSerializer jsonSerializerA01 = this._knownSerializers.A01(cls);
        return (jsonSerializerA01 == null && (jsonSerializerA01 = this._serializerCache.A01(cls)) == null && (jsonSerializerA01 = this._serializerCache.A00(AbstractC76803hP.A0D(this._config, cls))) == null && (jsonSerializerA01 = A04(cls)) == null) ? A0T(cls) : A0J(interfaceC56093Rvi, jsonSerializerA01);
    }

    public JsonSerializer A0N(InterfaceC56093Rvi interfaceC56093Rvi, Class cls) {
        JsonSerializer jsonSerializerA01 = this._knownSerializers.A01(cls);
        return (jsonSerializerA01 == null && (jsonSerializerA01 = this._serializerCache.A01(cls)) == null && (jsonSerializerA01 = this._serializerCache.A00(this._config._base._typeFactory.A0A(cls))) == null && (jsonSerializerA01 = A04(cls)) == null) ? A0T(cls) : jsonSerializerA01 instanceof InterfaceC55745Rnp ? A0K(interfaceC56093Rvi, jsonSerializerA01) : jsonSerializerA01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JsonSerializer A0O(AbstractC38111ku abstractC38111ku) throws C79333mP {
        JsonSerializer jsonSerializer;
        C3k2 c3k2 = this._knownSerializers;
        C83093tF c83093tF = c3k2.A01[(abstractC38111ku.hashCode() - 2) & c3k2.A00];
        if (c83093tF != null) {
            while (true) {
                if (!c83093tF.A04 || !abstractC38111ku.equals(c83093tF.A00)) {
                    c83093tF = c83093tF.A02;
                    if (c83093tF == null) {
                        break;
                    }
                } else {
                    jsonSerializer = c83093tF.A01;
                    if (jsonSerializer == null) {
                        break;
                    }
                }
            }
        } else {
            C38961mK c38961mK = this._serializerCache;
            synchronized (c38961mK) {
                jsonSerializer = (JsonSerializer) ((C38031km) c38961mK.A00).A00.get(new C83123tI(abstractC38111ku, true));
            }
            if (jsonSerializer == null) {
                JsonSerializer jsonSerializerA0I = A0I(null, abstractC38111ku);
                PKY pkyA05 = this._serializerFactory.A05(abstractC38111ku, this._config);
                if (pkyA05 != null) {
                    AbstractC111145Jc abstractC111145JcA04 = pkyA05.A04(null);
                    TypeWrappedSerializer typeWrappedSerializer = new TypeWrappedSerializer();
                    typeWrappedSerializer.A01 = abstractC111145JcA04;
                    typeWrappedSerializer.A00 = jsonSerializerA0I;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    jsonSerializerA0I = typeWrappedSerializer;
                }
                C38961mK c38961mK2 = this._serializerCache;
                synchronized (c38961mK2) {
                    if (((C38031km) c38961mK2.A00).A00.put(new C83123tI(abstractC38111ku, true), jsonSerializerA0I) == 0) {
                        c38961mK2.A01.set(null);
                    }
                }
                return jsonSerializerA0I;
            }
        }
        return jsonSerializer;
    }

    public JsonSerializer A0P(AbstractC38111ku abstractC38111ku) throws C79333mP {
        JsonSerializer jsonSerializerA00 = this._knownSerializers.A00(abstractC38111ku);
        if (jsonSerializerA00 != null) {
            return jsonSerializerA00;
        }
        JsonSerializer jsonSerializerA002 = this._serializerCache.A00(abstractC38111ku);
        if (jsonSerializerA002 != null) {
            return jsonSerializerA002;
        }
        JsonSerializer jsonSerializerA03 = A03(abstractC38111ku);
        return jsonSerializerA03 == null ? A0T(abstractC38111ku._class) : jsonSerializerA03;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonSerializer A0Q(C3K1 c3k1, Object obj) {
        boolean z;
        AbstractC38111ku abstractC38111kuA04;
        StringBuilder sbA0k;
        String str;
        JsonSerializer jsonSerializer = null;
        jsonSerializer = null;
        if (!(obj instanceof JsonSerializer)) {
            if (obj instanceof Class) {
                Class cls = (Class) obj;
                if (cls != JsonSerializer.None.class && !C38991mN.A0K(cls)) {
                    if (JsonSerializer.class.isAssignableFrom(cls)) {
                        obj = C38991mN.A03(cls, this._config.A07());
                        JsonSerializer jsonSerializer2 = (JsonSerializer) obj;
                        z = jsonSerializer2 instanceof InterfaceC83163tP;
                        jsonSerializer = jsonSerializer2;
                        if (z) {
                        }
                    } else {
                        abstractC38111kuA04 = c3k1.A04();
                        sbA0k = AnonymousClass001.A0k();
                        C18P.A1G(cls, "AnnotationIntrospector returned Class ", sbA0k);
                        str = "; expected Class<JsonSerializer>";
                    }
                }
            } else {
                abstractC38111kuA04 = c3k1.A04();
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("AnnotationIntrospector returned serializer definition of type ");
                sbA0k.append(AnonymousClass001.A0Y(obj));
                str = "; expected type JsonSerializer or Class<JsonSerializer> instead";
            }
            A0C(abstractC38111kuA04, AnonymousClass001.A0e(str, sbA0k));
            throw C0RU.createAndThrow();
        }
        JsonSerializer jsonSerializer22 = (JsonSerializer) obj;
        z = jsonSerializer22 instanceof InterfaceC83163tP;
        jsonSerializer = jsonSerializer22;
        if (z) {
            ((InterfaceC83163tP) jsonSerializer22).CsD(this);
            jsonSerializer = jsonSerializer22;
        }
        return jsonSerializer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JsonSerializer A0R(Class cls) {
        JsonSerializer jsonSerializer;
        C3k2 c3k2 = this._knownSerializers;
        C83093tF c83093tF = c3k2.A01[(cls.getName().hashCode() + 1) & c3k2.A00];
        if (c83093tF != null) {
            while (true) {
                if (c83093tF.A03 != cls || !c83093tF.A04) {
                    c83093tF = c83093tF.A02;
                    if (c83093tF == null) {
                        break;
                    }
                } else {
                    jsonSerializer = c83093tF.A01;
                    if (jsonSerializer == null) {
                        break;
                    }
                }
            }
        } else {
            C38961mK c38961mK = this._serializerCache;
            synchronized (c38961mK) {
                C49I c49i = c38961mK.A00;
                jsonSerializer = (JsonSerializer) ((C38031km) c49i).A00.get(new C83123tI(cls, true));
            }
            if (jsonSerializer == null) {
                JsonSerializer jsonSerializerA0N = A0N(null, cls);
                C4Ue c4Ue = this._serializerFactory;
                C38791m0 c38791m0 = this._config;
                PKY pkyA05 = c4Ue.A05(c38791m0._base._typeFactory.A0A(cls), c38791m0);
                if (pkyA05 != null) {
                    jsonSerializerA0N = new TypeWrappedSerializer(jsonSerializerA0N, pkyA05.A04(null));
                }
                C38961mK c38961mK2 = this._serializerCache;
                synchronized (c38961mK2) {
                    C49I c49i2 = c38961mK2.A00;
                    if (((C38031km) c49i2).A00.put(new C83123tI(cls, true), jsonSerializerA0N) == 0) {
                        c38961mK2.A01.set(null);
                    }
                }
                return jsonSerializerA0N;
            }
        }
        return jsonSerializer;
    }

    public JsonSerializer A0S(Class cls) {
        JsonSerializer jsonSerializerA01 = this._knownSerializers.A01(cls);
        if (jsonSerializerA01 != null) {
            return jsonSerializerA01;
        }
        JsonSerializer jsonSerializerA012 = this._serializerCache.A01(cls);
        if (jsonSerializerA012 != null) {
            return jsonSerializerA012;
        }
        JsonSerializer jsonSerializerA00 = this._serializerCache.A00(AbstractC76803hP.A0D(this._config, cls));
        if (jsonSerializerA00 != null) {
            return jsonSerializerA00;
        }
        JsonSerializer jsonSerializerA04 = A04(cls);
        return jsonSerializerA04 == null ? A0T(cls) : jsonSerializerA04;
    }

    public JsonSerializer A0T(Class cls) {
        return cls == Object.class ? this._unknownTypeSerializer : new UnknownSerializer(cls, false);
    }

    public C52820Ptz A0U(C4XP c4xp, Object obj) {
        C4XP c4xp2;
        C4N8 c4n8 = (C4N8) this;
        Map map = c4n8.A02;
        if (map == null) {
            c4n8.A02 = c4n8._config.A0I(EnumC38901mB.USE_EQUALITY_FOR_OBJECT_ID) ? AnonymousClass001.A0w() : new IdentityHashMap();
        } else {
            C52820Ptz c52820Ptz = (C52820Ptz) map.get(obj);
            if (c52820Ptz != null) {
                return c52820Ptz;
            }
        }
        ArrayList arrayListA0u = c4n8.A01;
        if (arrayListA0u != null) {
            int size = arrayListA0u.size();
            for (int i = 0; i < size; i++) {
                c4xp2 = (C4XP) arrayListA0u.get(i);
                if (c4xp2.A02(c4xp)) {
                    break;
                }
            }
        } else {
            arrayListA0u = AnonymousClass001.A0u(8);
            c4n8.A01 = arrayListA0u;
        }
        c4xp2 = c4xp;
        arrayListA0u.add(c4xp);
        C52820Ptz c52820Ptz2 = new C52820Ptz();
        c52820Ptz2.A02 = false;
        c52820Ptz2.A00 = c4xp2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4n8.A02.put(obj, c52820Ptz2);
        return c52820Ptz2;
    }

    public Object A0V(Class cls) {
        if (cls != null) {
            return C38991mN.A03(cls, this._config.A07());
        }
        return null;
    }

    public final void A0W(C4MK c4mk) {
        if (this._stdNullValueSerializer) {
            c4mk.A0k();
        } else {
            this._nullValueSerializer.A0D(c4mk, this, null);
        }
    }

    public final void A0X(C4MK c4mk, Object obj, String str) {
        c4mk.A16(str);
        if (obj != null) {
            A0R(obj.getClass()).A0D(c4mk, this, obj);
        } else if (this._stdNullValueSerializer) {
            c4mk.A0k();
        } else {
            this._nullValueSerializer.A0D(c4mk, this, null);
        }
    }

    public void A0Y(AbstractC38111ku abstractC38111ku, Object obj) {
        if (abstractC38111ku._class.isPrimitive() && C38991mN.A02(abstractC38111ku._class).isAssignableFrom(obj.getClass())) {
            return;
        }
        A0C(abstractC38111ku, String.format("Incompatible types: declared root type (%s) vs %s", abstractC38111ku, C38991mN.A07(obj)));
        throw C0RU.createAndThrow();
    }

    public void A0Z(C38421lP c38421lP, String str, Object... objArr) throws C4R5 {
        AbstractC38111ku abstractC38111ku = c38421lP.A05;
        C4R5 c4r5 = new C4R5(((C4N8) this).A00, String.format("Invalid type definition for type %s: %s", C38991mN.A06(abstractC38111ku._class), C4HE.A00(str, str, objArr)));
        c4r5._type = abstractC38111ku;
        c4r5.A00 = c38421lP;
        c4r5.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        throw c4r5;
    }

    public void A0a(String str) throws C79333mP {
        throw new C79333mP(((C4N8) this).A00, str, null);
    }

    public boolean A0b(Object obj) throws C4R5 {
        C4N8 c4n8 = (C4N8) this;
        try {
            return obj.equals(null);
        } catch (Exception e) {
            Class<?> cls = obj.getClass();
            String str = String.format("Problem determining whether filter of type '%s' should filter out `null` values: (%s) %s", cls.getName(), AnonymousClass001.A0Y(e), C38991mN.A0A(e));
            C4MK c4mk = c4n8.A00;
            AbstractC38111ku abstractC38111kuA0A = c4n8.A09().A0A(cls);
            C4R5 c4r5 = new C4R5(c4mk, str);
            c4r5._type = abstractC38111kuA0A;
            c4r5.A00 = null;
            c4r5.A01 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c4r5.initCause(e);
            throw c4r5;
        }
    }

    public AbstractC90784Lo() {
        this._unknownTypeSerializer = A02;
        this._nullValueSerializer = NullSerializer.A00;
        this._nullKeySerializer = A01;
        this._config = null;
        this._serializerFactory = null;
        this._serializerCache = new C38961mK();
        this._knownSerializers = null;
        this._serializationView = null;
        this.A00 = null;
        this._stdNullValueSerializer = true;
    }
}
