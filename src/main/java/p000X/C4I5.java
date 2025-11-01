package p000X;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ext.NioPathSerializer;
import com.fasterxml.jackson.databind.ser.impl.IndexedListSerializer;
import com.fasterxml.jackson.databind.ser.impl.IndexedStringListSerializer;
import com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer;
import com.fasterxml.jackson.databind.ser.impl.StringArraySerializer;
import com.fasterxml.jackson.databind.ser.impl.StringCollectionSerializer;
import com.fasterxml.jackson.databind.ser.std.BooleanSerializer;
import com.fasterxml.jackson.databind.ser.std.ByteBufferSerializer;
import com.fasterxml.jackson.databind.ser.std.CalendarSerializer;
import com.fasterxml.jackson.databind.ser.std.ClassSerializer;
import com.fasterxml.jackson.databind.ser.std.CollectionSerializer;
import com.fasterxml.jackson.databind.ser.std.DateSerializer;
import com.fasterxml.jackson.databind.ser.std.EnumSerializer;
import com.fasterxml.jackson.databind.ser.std.EnumSetSerializer;
import com.fasterxml.jackson.databind.ser.std.FileSerializer;
import com.fasterxml.jackson.databind.ser.std.InetAddressSerializer;
import com.fasterxml.jackson.databind.ser.std.InetSocketAddressSerializer;
import com.fasterxml.jackson.databind.ser.std.JsonValueSerializer;
import com.fasterxml.jackson.databind.ser.std.MapSerializer;
import com.fasterxml.jackson.databind.ser.std.NullSerializer;
import com.fasterxml.jackson.databind.ser.std.NumberSerializer;
import com.fasterxml.jackson.databind.ser.std.NumberSerializers$DoubleSerializer;
import com.fasterxml.jackson.databind.ser.std.NumberSerializers$FloatSerializer;
import com.fasterxml.jackson.databind.ser.std.NumberSerializers$IntLikeSerializer;
import com.fasterxml.jackson.databind.ser.std.NumberSerializers$IntegerSerializer;
import com.fasterxml.jackson.databind.ser.std.NumberSerializers$LongSerializer;
import com.fasterxml.jackson.databind.ser.std.NumberSerializers$ShortSerializer;
import com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer;
import com.fasterxml.jackson.databind.ser.std.SerializableSerializer;
import com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer;
import com.fasterxml.jackson.databind.ser.std.StdJdkSerializers$AtomicBooleanSerializer;
import com.fasterxml.jackson.databind.ser.std.StdJdkSerializers$AtomicIntegerSerializer;
import com.fasterxml.jackson.databind.ser.std.StdJdkSerializers$AtomicLongSerializer;
import com.fasterxml.jackson.databind.ser.std.StringSerializer;
import com.fasterxml.jackson.databind.ser.std.TimeZoneSerializer;
import com.fasterxml.jackson.databind.ser.std.ToEmptyObjectSerializer;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.fasterxml.jackson.databind.ser.std.TokenBufferSerializer;
import com.fasterxml.jackson.databind.ser.std.UUIDSerializer;
import java.io.File;
import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* renamed from: X.4I5 */
/* loaded from: classes3.dex */
public abstract class C4I5 extends C4Ue implements Serializable {
    public static final HashMap A00;
    public static final HashMap A01;
    public final C39131mx _factoryConfig;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put(String.class.getName(), new StringSerializer());
        ToStringSerializer toStringSerializer = ToStringSerializer.A00;
        map2.put(StringBuffer.class.getName(), toStringSerializer);
        map2.put(StringBuilder.class.getName(), toStringSerializer);
        map2.put(Character.class.getName(), toStringSerializer);
        map2.put(Character.TYPE.getName(), toStringSerializer);
        String name = Integer.class.getName();
        EnumC39101mb enumC39101mb = EnumC39101mb.INT;
        map2.put(name, new NumberSerializers$IntegerSerializer(enumC39101mb, Integer.class, "integer"));
        Class cls = Integer.TYPE;
        map2.put(cls.getName(), new NumberSerializers$IntegerSerializer(enumC39101mb, cls, "integer"));
        String name2 = Long.class.getName();
        EnumC39101mb enumC39101mb2 = EnumC39101mb.LONG;
        map2.put(name2, new NumberSerializers$LongSerializer(enumC39101mb2, Long.class, "integer"));
        Class cls2 = Long.TYPE;
        map2.put(cls2.getName(), new NumberSerializers$LongSerializer(enumC39101mb2, cls2, "integer"));
        String name3 = Byte.class.getName();
        NumberSerializers$IntLikeSerializer numberSerializers$IntLikeSerializer = NumberSerializers$IntLikeSerializer.A00;
        map2.put(name3, numberSerializers$IntLikeSerializer);
        map2.put(Byte.TYPE.getName(), numberSerializers$IntLikeSerializer);
        String name4 = Short.class.getName();
        NumberSerializers$ShortSerializer numberSerializers$ShortSerializer = NumberSerializers$ShortSerializer.A00;
        map2.put(name4, numberSerializers$ShortSerializer);
        map2.put(Short.TYPE.getName(), numberSerializers$ShortSerializer);
        String name5 = Double.class.getName();
        EnumC39101mb enumC39101mb3 = EnumC39101mb.DOUBLE;
        map2.put(name5, new NumberSerializers$DoubleSerializer(enumC39101mb3, Double.class, "number"));
        Class cls3 = Double.TYPE;
        map2.put(cls3.getName(), new NumberSerializers$DoubleSerializer(enumC39101mb3, cls3, "number"));
        String name6 = Float.class.getName();
        NumberSerializers$FloatSerializer numberSerializers$FloatSerializer = NumberSerializers$FloatSerializer.A00;
        map2.put(name6, numberSerializers$FloatSerializer);
        map2.put(Float.TYPE.getName(), numberSerializers$FloatSerializer);
        map2.put(Boolean.TYPE.getName(), new BooleanSerializer(true));
        map2.put(Boolean.class.getName(), new BooleanSerializer(false));
        map2.put(BigInteger.class.getName(), new NumberSerializer(BigInteger.class));
        map2.put(BigDecimal.class.getName(), new NumberSerializer(BigDecimal.class));
        map2.put(Calendar.class.getName(), CalendarSerializer.A00);
        map2.put(Date.class.getName(), DateSerializer.A00);
        HashMap map3 = new HashMap();
        map3.put(URL.class, new ToStringSerializer(URL.class, false));
        map3.put(URI.class, new ToStringSerializer(URI.class, false));
        map3.put(Currency.class, new ToStringSerializer(Currency.class, false));
        map3.put(UUID.class, new UUIDSerializer());
        map3.put(Pattern.class, new ToStringSerializer(Pattern.class, false));
        map3.put(Locale.class, new ToStringSerializer(Locale.class, false));
        map3.put(AtomicBoolean.class, StdJdkSerializers$AtomicBooleanSerializer.class);
        map3.put(AtomicInteger.class, StdJdkSerializers$AtomicIntegerSerializer.class);
        map3.put(AtomicLong.class, StdJdkSerializers$AtomicLongSerializer.class);
        map3.put(File.class, FileSerializer.class);
        map3.put(Class.class, ClassSerializer.class);
        NullSerializer nullSerializer = NullSerializer.A00;
        map3.put(Void.class, nullSerializer);
        map3.put(Void.TYPE, nullSerializer);
        for (Map.Entry entry : map3.entrySet()) {
            Object value = entry.getValue();
            boolean z = value instanceof JsonSerializer;
            String name7 = ((Class) entry.getKey()).getName();
            if (z) {
                map2.put(name7, value);
            } else {
                map.put(name7, value);
            }
        }
        map.put(C39121mv.class.getName(), TokenBufferSerializer.class);
        A00 = map2;
        A01 = map;
    }

    public C4I5(C39131mx c39131mx) {
        this._factoryConfig = c39131mx == null ? new C39131mx() : c39131mx;
    }

    public static C38661ln A02(AbstractC38111ku abstractC38111ku, AbstractC90784Lo abstractC90784Lo, C38421lP c38421lP, Class cls) {
        C38661ln c38661lnA09;
        Class cls2;
        EnumC38671lo enumC38671lo;
        Class cls3;
        C38791m0 c38791m0 = abstractC90784Lo._config;
        C38661ln c38661ln = c38791m0._configOverrides._defaultInclusion;
        AbstractC72713Vx abstractC72713Vx = c38421lP.A04;
        if (abstractC72713Vx != null) {
            c38661lnA09 = abstractC72713Vx.A09(c38421lP.A07);
            if (c38661ln != null) {
                c38661lnA09 = c38661ln.A00(c38661lnA09);
            }
        } else {
            c38661lnA09 = c38661ln;
        }
        C38661ln c38661ln2 = c38791m0.A03(cls)._include;
        if (c38661ln2 != null) {
            c38661lnA09 = c38661ln2;
        }
        C38661ln c38661ln3 = c38791m0.A03(abstractC38111ku._class)._include;
        if (c38661ln3 != null) {
            EnumC38671lo enumC38671lo2 = c38661ln3._valueInclusion;
            int iOrdinal = enumC38671lo2.ordinal();
            if (iOrdinal == 5) {
                cls2 = c38661ln3._contentFilter;
                if (cls2 == null || cls2 == Void.class) {
                    enumC38671lo2 = EnumC38671lo.USE_DEFAULTS;
                    cls2 = null;
                } else {
                    enumC38671lo2 = EnumC38671lo.CUSTOM;
                }
                enumC38671lo = c38661lnA09._valueInclusion;
                cls3 = c38661lnA09._valueFilter;
                if (cls3 == Void.class) {
                    cls3 = null;
                }
                if (cls2 == Void.class) {
                    cls2 = null;
                }
                EnumC38671lo enumC38671lo3 = EnumC38671lo.USE_DEFAULTS;
                if ((enumC38671lo == enumC38671lo3 || enumC38671lo == null) && enumC38671lo2 == enumC38671lo3 && cls3 == null && cls2 == null) {
                    return C38661ln.A00;
                }
            } else if (iOrdinal != 6 && enumC38671lo2 != c38661lnA09._contentInclusion) {
                enumC38671lo = c38661lnA09._valueInclusion;
                cls3 = c38661lnA09._valueFilter;
                cls2 = c38661lnA09._contentFilter;
            }
            return new C38661ln(enumC38671lo, enumC38671lo2, cls3, cls2);
        }
        return c38661lnA09;
    }

    public static Iterator A03(C4I5 c4i5) {
        return new C83023t7(c4i5._factoryConfig._additionalSerializers).iterator();
    }

    public final JsonSerializer A07(AbstractC38111ku abstractC38111ku, AbstractC90784Lo abstractC90784Lo, C38421lP c38421lP) {
        if (C4L4.class.isAssignableFrom(abstractC38111ku._class)) {
            return SerializableSerializer.A00;
        }
        AbstractC65042x3 abstractC65042x3A03 = c38421lP.A03();
        if (abstractC65042x3A03 == null) {
            return null;
        }
        AbstractC76803hP.A0Z(abstractC90784Lo._config, abstractC65042x3A03);
        AbstractC38111ku abstractC38111kuA04 = abstractC65042x3A03.A04();
        JsonSerializer jsonSerializerA0A = A0A(abstractC90784Lo, abstractC65042x3A03);
        if (jsonSerializerA0A == null) {
            jsonSerializerA0A = (JsonSerializer) abstractC38111kuA04._valueHandler;
        }
        AbstractC111145Jc abstractC111145JcA05 = (AbstractC111145Jc) abstractC38111kuA04._typeHandler;
        if (abstractC111145JcA05 == null) {
            abstractC111145JcA05 = A05(abstractC38111kuA04, abstractC90784Lo._config);
        }
        return JsonValueSerializer.A05(jsonSerializerA0A, abstractC90784Lo._config, abstractC65042x3A03, abstractC111145JcA05);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x02ae  */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.fasterxml.jackson.databind.ser.std.ArraySerializerBase, com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer] */
    /* JADX WARN: Type inference failed for: r0v16, types: [com.fasterxml.jackson.databind.JsonSerializer] */
    /* JADX WARN: Type inference failed for: r0v19, types: [com.fasterxml.jackson.databind.JsonSerializer] */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Type inference failed for: r0v87 */
    /* JADX WARN: Type inference failed for: r19v0, types: [X.4I5, X.4Ue] */
    /* JADX WARN: Type inference failed for: r21v0, types: [X.4Lo] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [com.fasterxml.jackson.databind.JsonSerializer] */
    /* JADX WARN: Type inference failed for: r3v12, types: [com.fasterxml.jackson.databind.JsonSerializer] */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.fasterxml.jackson.databind.JsonSerializer] */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.fasterxml.jackson.databind.ser.std.MapSerializer, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonSerializer A08(AbstractC38111ku abstractC38111ku, AbstractC90784Lo abstractC90784Lo, C38421lP c38421lP, boolean z) throws C4R5 {
        ?? objectArraySerializer;
        JsonSerializer jsonSerializerA07;
        ?? A07;
        boolean z2 = z;
        C38791m0 c38791m0 = abstractC90784Lo._config;
        if (!z && abstractC38111ku._asStatic && (!abstractC38111ku.A0c() || abstractC38111ku.A0B()._class != Object.class)) {
            z2 = true;
        }
        PKY pkyA05 = A05(abstractC38111ku.A0B(), c38791m0);
        if (pkyA05 != null) {
            z2 = false;
        }
        C38381lL c38381lL = c38421lP.A07;
        Object objA0c = abstractC90784Lo._config.A02().A0c(c38381lL);
        JsonSerializer jsonSerializerA0Q = objA0c != null ? abstractC90784Lo.A0Q(c38381lL, objA0c) : null;
        JsonSerializer jsonSerializerA072 = null;
        jsonSerializerA072 = null;
        jsonSerializerA072 = null;
        if (abstractC38111ku.A0Z()) {
            C63862uu c63862uu = (C63862uu) abstractC38111ku;
            Object objA0h = abstractC90784Lo._config.A02().A0h(c38381lL);
            JsonSerializer jsonSerializerA0Q2 = objA0h != null ? abstractC90784Lo.A0Q(c38381lL, objA0h) : null;
            if (c63862uu instanceof C83603uR) {
                C83603uR c83603uR = (C83603uR) c63862uu;
                if (c38421lP.A02()._shape != EnumC38811m2.OBJECT) {
                    C38791m0 c38791m02 = abstractC90784Lo._config;
                    Iterator itA03 = A03(this);
                    while (true) {
                        if (itA03.hasNext()) {
                            A07 = ((InterfaceC39141my) itA03.next()).AUT(c83603uR);
                            if (A07 != 0) {
                                break;
                            }
                        } else {
                            A07 = A07(c83603uR, abstractC90784Lo, c38421lP);
                            if (A07 == 0) {
                                Object objA0f = c38791m02.A02().A0f(c38381lL);
                                C83743ui c83743uiA0A = c38791m02.A0A(c38381lL, Map.class);
                                Set setA02 = c83743uiA0A != null ? c83743uiA0A.A02() : null;
                                AbstractC72713Vx abstractC72713VxA02 = c38791m02.A02();
                                A07 = MapSerializer.A01(c83603uR, jsonSerializerA0Q2, jsonSerializerA0Q, pkyA05, objA0f, setA02, abstractC72713VxA02 != null ? abstractC72713VxA02.A0A(c38381lL)._included : null, z2);
                                AbstractC38111ku abstractC38111ku2 = A07._valueType;
                                C38661ln c38661lnA02 = A02(abstractC38111ku2, abstractC90784Lo, c38421lP, Map.class);
                                EnumC38671lo enumC38671lo = c38661lnA02 == null ? EnumC38671lo.USE_DEFAULTS : c38661lnA02._contentInclusion;
                                boolean zA0b = true;
                                Object objA00 = null;
                                if (enumC38671lo != EnumC38671lo.USE_DEFAULTS && enumC38671lo != EnumC38671lo.ALWAYS) {
                                    int iOrdinal = enumC38671lo.ordinal();
                                    if (iOrdinal == 4) {
                                        objA00 = C57Q.A00(abstractC38111ku2);
                                        if (objA00 != null && objA00.getClass().isArray()) {
                                            objA00 = C39201n4.A00(objA00);
                                        }
                                    } else if (iOrdinal != 2) {
                                        if (iOrdinal == 3) {
                                            objA00 = MapSerializer.A00;
                                        } else if (iOrdinal == 5 && (objA00 = abstractC90784Lo.A0V(c38661lnA02._contentFilter)) != null) {
                                            zA0b = abstractC90784Lo.A0b(objA00);
                                        }
                                    } else if (abstractC38111ku2.A0A()) {
                                    }
                                } else if (!abstractC90784Lo._config.A0I(EnumC38901mB.WRITE_NULL_MAP_VALUES)) {
                                }
                                if (objA00 != A07._suppressableValue || zA0b != A07._suppressNulls) {
                                    C38991mN.A0G(MapSerializer.class, A07, C18M.A00(2240));
                                    A07 = new MapSerializer(A07._valueTypeSerializer, A07, objA00, zA0b);
                                }
                            }
                        }
                    }
                    AbstractC39151mz[] abstractC39151mzArr = this._factoryConfig._modifiers;
                    if (abstractC39151mzArr.length > 0) {
                        C83023t7 c83023t7 = new C83023t7(abstractC39151mzArr);
                        while (c83023t7.hasNext()) {
                            c83023t7.next();
                        }
                    }
                    return A07;
                }
            } else {
                Iterator itA032 = A03(this);
                while (true) {
                    if (!itA032.hasNext()) {
                        jsonSerializerA072 = A07(abstractC38111ku, abstractC90784Lo, c38421lP);
                        if (jsonSerializerA072 != null) {
                            break;
                        }
                    } else {
                        jsonSerializerA072 = ((InterfaceC39141my) itA032.next()).AUS(jsonSerializerA0Q2, jsonSerializerA0Q, c38791m0, c38421lP, pkyA05, c63862uu);
                        if (jsonSerializerA072 != null) {
                            break;
                        }
                    }
                }
                AbstractC39151mz[] abstractC39151mzArr2 = this._factoryConfig._modifiers;
                if (abstractC39151mzArr2.length > 0) {
                    C83023t7 c83023t72 = new C83023t7(abstractC39151mzArr2);
                    while (c83023t72.hasNext()) {
                        c83023t72.next();
                    }
                }
            }
        } else if (abstractC38111ku.A0X()) {
            C63872uv c63872uv = (C63872uv) abstractC38111ku;
            if (c63872uv instanceof C83823us) {
                C83823us c83823us = (C83823us) c63872uv;
                Iterator itA033 = A03(this);
                AbstractC38111ku abstractC38111ku3 = null;
                while (true) {
                    if (itA033.hasNext()) {
                        jsonSerializerA07 = ((InterfaceC39141my) itA033.next()).AUE(c83823us);
                        if (jsonSerializerA07 != null) {
                            break;
                        }
                    } else {
                        jsonSerializerA07 = A07(c83823us, abstractC90784Lo, c38421lP);
                        if (jsonSerializerA07 == null) {
                            if (c38421lP.A02()._shape != EnumC38811m2.OBJECT) {
                                Class cls = c83823us._class;
                                if (EnumSet.class.isAssignableFrom(cls)) {
                                    AbstractC38111ku abstractC38111ku4 = c83823us._elementType;
                                    Class cls2 = abstractC38111ku4._class;
                                    C39001mO[] c39001mOArr = C38991mN.A01;
                                    if (Enum.class.isAssignableFrom(cls2) && abstractC38111ku4._class != Enum.class) {
                                        abstractC38111ku3 = abstractC38111ku4;
                                    }
                                    jsonSerializerA07 = new EnumSetSerializer(abstractC38111ku3, null, null, EnumSet.class, true);
                                } else {
                                    Class cls3 = c83823us._elementType._class;
                                    if (RandomAccess.class.isAssignableFrom(cls)) {
                                        jsonSerializerA07 = cls3 == String.class ? C38991mN.A0N(jsonSerializerA0Q) ? IndexedStringListSerializer.A00 : new CollectionSerializer(c83823us._elementType, jsonSerializerA0Q, pkyA05, Collection.class, z2) : new IndexedListSerializer(c83823us._elementType, jsonSerializerA0Q, pkyA05, List.class, z2);
                                    } else if (cls3 == String.class && C38991mN.A0N(jsonSerializerA0Q)) {
                                        jsonSerializerA07 = StringCollectionSerializer.A00;
                                    }
                                }
                            }
                        }
                    }
                }
                AbstractC39151mz[] abstractC39151mzArr3 = this._factoryConfig._modifiers;
                if (abstractC39151mzArr3.length > 0) {
                    C83023t7 c83023t73 = new C83023t7(abstractC39151mzArr3);
                    while (c83023t73.hasNext()) {
                        c83023t73.next();
                    }
                }
                return jsonSerializerA07;
            }
            Iterator itA034 = A03(this);
            while (true) {
                if (!itA034.hasNext()) {
                    jsonSerializerA072 = A07(abstractC38111ku, abstractC90784Lo, c38421lP);
                    if (jsonSerializerA072 != null) {
                        break;
                    }
                } else {
                    jsonSerializerA072 = ((InterfaceC39141my) itA034.next()).AUD(c63872uv);
                    if (jsonSerializerA072 != null) {
                        break;
                    }
                }
            }
            AbstractC39151mz[] abstractC39151mzArr4 = this._factoryConfig._modifiers;
            if (abstractC39151mzArr4.length > 0) {
                C83023t7 c83023t74 = new C83023t7(abstractC39151mzArr4);
                while (c83023t74.hasNext()) {
                    c83023t74.next();
                }
            }
        } else if (abstractC38111ku.A0W()) {
            AnonymousClass373 anonymousClass373 = (AnonymousClass373) abstractC38111ku;
            Iterator itA035 = A03(this);
            while (true) {
                if (itA035.hasNext()) {
                    objectArraySerializer = ((InterfaceC39141my) itA035.next()).AU5(anonymousClass373);
                    if (objectArraySerializer != 0) {
                        break;
                    }
                } else {
                    Class cls4 = anonymousClass373._class;
                    if (jsonSerializerA0Q == null || C38991mN.A0N(jsonSerializerA0Q)) {
                        objectArraySerializer = String[].class == cls4 ? StringArraySerializer.A00 : (JsonSerializer) C53641QUl.A00.get(cls4.getName());
                        if (objectArraySerializer == 0) {
                            AbstractC38111ku abstractC38111ku5 = anonymousClass373._componentType;
                            objectArraySerializer = new ObjectArraySerializer(Object[].class);
                            objectArraySerializer._elementType = abstractC38111ku5;
                            objectArraySerializer._staticTyping = z2;
                            objectArraySerializer._valueTypeSerializer = pkyA05;
                            objectArraySerializer._dynamicSerializers = C51889PKs.A00;
                            objectArraySerializer._elementSerializer = jsonSerializerA0Q;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                    }
                }
            }
            AbstractC39151mz[] abstractC39151mzArr5 = this._factoryConfig._modifiers;
            if (abstractC39151mzArr5.length > 0) {
                C83023t7 c83023t75 = new C83023t7(abstractC39151mzArr5);
                while (c83023t75.hasNext()) {
                    c83023t75.next();
                }
            }
            return objectArraySerializer;
        }
        return jsonSerializerA072;
    }

    /* JADX WARN: Removed duplicated region for block: B:226:0x00c0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JsonSerializer A09(AbstractC38111ku abstractC38111ku, AbstractC90784Lo abstractC90784Lo, C38421lP c38421lP, boolean z) throws Throwable {
        Object objA00;
        Object objA002;
        JsonSerializer jsonSerializerAUZ;
        String str;
        if (abstractC38111ku.A0a()) {
            C38791m0 c38791m0 = abstractC90784Lo._config;
            C38801m1 c38801m1A02 = c38421lP.A02();
            if (c38801m1A02._shape != EnumC38811m2.OBJECT) {
                EnumSerializer enumSerializerA00 = EnumSerializer.A00(c38801m1A02, c38791m0, c38421lP, abstractC38111ku._class);
                AbstractC39151mz[] abstractC39151mzArr = this._factoryConfig._modifiers;
                if (abstractC39151mzArr.length > 0) {
                    C83023t7 c83023t7 = new C83023t7(abstractC39151mzArr);
                    while (c83023t7.hasNext()) {
                        c83023t7.next();
                    }
                }
                return enumSerializerA00;
            }
            Iterator it = C38421lP.A01(c38421lP).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((AbstractC65082x7) it.next()).A0M().equals("declaringClass")) {
                    it.remove();
                    break;
                }
            }
            if (!abstractC38111ku.A0a()) {
                return null;
            }
            Class superclass = c38421lP.A05._class;
            C39001mO[] c39001mOArr = C38991mN.A01;
            if (superclass.getSuperclass() != Enum.class) {
                superclass = superclass.getSuperclass();
            }
            Iterator it2 = C38421lP.A01(c38421lP).iterator();
            while (it2.hasNext()) {
                AbstractC65082x7 abstractC65082x7 = (AbstractC65082x7) it2.next();
                AbstractC38111ku abstractC38111kuA0C = abstractC65082x7.A0C();
                if (abstractC38111kuA0C.A0a() && abstractC38111kuA0C.A0d(superclass)) {
                    C3K1 c3k1A0H = abstractC65082x7.A0H();
                    if (c3k1A0H == null) {
                        c3k1A0H = abstractC65082x7.A0G();
                    }
                    if (Modifier.isStatic(c3k1A0H.A03())) {
                        it2.remove();
                    }
                }
            }
            return null;
        }
        Class<? super Object> cls = abstractC38111ku._class;
        C57M c57m = C57M.A01;
        Class cls2 = C57M.A03;
        if (cls2 == null || !cls2.isAssignableFrom(cls)) {
            if (C57M.A00 != null && Path.class.isAssignableFrom(cls)) {
                return new NioPathSerializer();
            }
            String name = cls.getName();
            objA00 = c57m._sqlSerializers.get(name);
            if (objA00 != null) {
                str = objA00 instanceof JsonSerializer ? "com.fasterxml.jackson.databind.ext.DOMSerializer" : (String) objA00;
                jsonSerializerAUZ = (JsonSerializer) objA00;
                if (jsonSerializerAUZ != null) {
                    return jsonSerializerAUZ;
                }
                if (Calendar.class.isAssignableFrom(cls)) {
                    return CalendarSerializer.A00;
                }
                if (Date.class.isAssignableFrom(cls)) {
                    return DateSerializer.A00;
                }
                if (!Map.Entry.class.isAssignableFrom(cls)) {
                    if (ByteBuffer.class.isAssignableFrom(cls)) {
                        return new ByteBufferSerializer();
                    }
                    if (InetAddress.class.isAssignableFrom(cls)) {
                        return new InetAddressSerializer();
                    }
                    if (InetSocketAddress.class.isAssignableFrom(cls)) {
                        return new InetSocketAddressSerializer();
                    }
                    if (TimeZone.class.isAssignableFrom(cls)) {
                        return new TimeZoneSerializer();
                    }
                    if (!Charset.class.isAssignableFrom(cls)) {
                        if (!Number.class.isAssignableFrom(cls)) {
                            if (ClassLoader.class.isAssignableFrom(cls)) {
                                return new ToEmptyObjectSerializer(abstractC38111ku);
                            }
                            return null;
                        }
                        int iOrdinal = c38421lP.A02()._shape.ordinal();
                        if (iOrdinal != 8) {
                            if (iOrdinal == 4 || iOrdinal == 3) {
                                return null;
                            }
                            return NumberSerializer.A00;
                        }
                    }
                    return ToStringSerializer.A00;
                }
                AbstractC38111ku abstractC38111kuA0K = abstractC38111ku.A0K(Map.Entry.class);
                AbstractC38111ku abstractC38111kuA0G = abstractC38111kuA0K.A0G(0);
                if (abstractC38111kuA0G == null) {
                    abstractC38111kuA0G = C38101kt.A05;
                }
                AbstractC38111ku abstractC38111kuA0G2 = abstractC38111kuA0K.A0G(1);
                if (abstractC38111kuA0G2 == null) {
                    abstractC38111kuA0G2 = C38101kt.A05;
                }
                C38801m1 c38801m1A00 = abstractC90784Lo._config.A00(Map.Entry.class);
                C38801m1 c38801m1A022 = c38421lP.A02();
                C38801m1 c38801m1 = C38801m1.A01;
                Object objA003 = null;
                if (c38801m1A022.A00(c38801m1A00)._shape == EnumC38811m2.OBJECT) {
                    return null;
                }
                PKY pkyA05 = A05(abstractC38111kuA0G2, abstractC90784Lo._config);
                MapEntrySerializer mapEntrySerializer = new MapEntrySerializer(abstractC38111kuA0G2);
                mapEntrySerializer._entryType = abstractC38111kuA0G2;
                mapEntrySerializer._keyType = abstractC38111kuA0G;
                mapEntrySerializer._valueType = abstractC38111kuA0G2;
                mapEntrySerializer._valueTypeIsStatic = z;
                mapEntrySerializer._valueTypeSerializer = pkyA05;
                mapEntrySerializer._property = null;
                mapEntrySerializer._dynamicValueSerializers = C51889PKs.A00;
                mapEntrySerializer._suppressableValue = null;
                mapEntrySerializer._suppressNulls = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C38661ln c38661lnA02 = A02(abstractC38111kuA0G2, abstractC90784Lo, c38421lP, Map.Entry.class);
                EnumC38671lo enumC38671lo = c38661lnA02 == null ? EnumC38671lo.USE_DEFAULTS : c38661lnA02._contentInclusion;
                if (enumC38671lo != EnumC38671lo.USE_DEFAULTS && enumC38671lo != EnumC38671lo.ALWAYS) {
                    int iOrdinal2 = enumC38671lo.ordinal();
                    boolean zA0b = true;
                    if (iOrdinal2 == 4) {
                        objA003 = C57Q.A00(abstractC38111kuA0G2);
                        if (objA003 != null && objA003.getClass().isArray()) {
                            objA003 = C39201n4.A00(objA003);
                        }
                    } else if (iOrdinal2 != 2) {
                        if (iOrdinal2 == 3) {
                            objA003 = MapSerializer.A00;
                        } else if (iOrdinal2 == 5 && (objA003 = abstractC90784Lo.A0V(c38661lnA02._contentFilter)) != null) {
                            zA0b = abstractC90784Lo.A0b(objA003);
                        }
                    } else if (abstractC38111kuA0G2.A0A()) {
                    }
                    if (mapEntrySerializer._suppressableValue != objA003 || mapEntrySerializer._suppressNulls != zA0b) {
                        return new MapEntrySerializer(mapEntrySerializer._keySerializer, mapEntrySerializer._valueSerializer, mapEntrySerializer, objA003, zA0b);
                    }
                }
                return mapEntrySerializer;
            }
            if (name.startsWith("javax.xml.")) {
                objA002 = C57M.A00(abstractC38111ku, "com.fasterxml.jackson.databind.ext.CoreXMLSerializers");
                if (objA002 != null) {
                }
            } else {
                Class<? super Object> superclass2 = cls;
                do {
                    superclass2 = superclass2.getSuperclass();
                    if (superclass2 == null || superclass2 == Object.class) {
                        break;
                    }
                } while (!superclass2.getName().startsWith("javax.xml."));
                objA002 = C57M.A00(abstractC38111ku, "com.fasterxml.jackson.databind.ext.CoreXMLSerializers");
                if (objA002 != null) {
                    jsonSerializerAUZ = ((InterfaceC39141my) objA002).AUZ(abstractC38111ku);
                    if (jsonSerializerAUZ != null) {
                    }
                }
            }
            if (Calendar.class.isAssignableFrom(cls)) {
            }
        }
        objA00 = C57M.A00(abstractC38111ku, str);
        jsonSerializerAUZ = (JsonSerializer) objA00;
        if (jsonSerializerAUZ != null) {
        }
        if (Calendar.class.isAssignableFrom(cls)) {
        }
    }

    public JsonSerializer A0A(AbstractC90784Lo abstractC90784Lo, C3K1 c3k1) {
        InterfaceC55881Rrc interfaceC55881RrcA0A;
        Object objA0j = abstractC90784Lo._config.A02().A0j(c3k1);
        if (objA0j == null) {
            return null;
        }
        JsonSerializer jsonSerializerA0Q = abstractC90784Lo.A0Q(c3k1, objA0j);
        Object objA0i = abstractC90784Lo._config.A02().A0i(c3k1);
        return (objA0i == null || (interfaceC55881RrcA0A = abstractC90784Lo.A0A(objA0i)) == null) ? jsonSerializerA0Q : new StdDelegatingSerializer(interfaceC55881RrcA0A.B3r(abstractC90784Lo.A09()), jsonSerializerA0Q, interfaceC55881RrcA0A);
    }

    public abstract C39091mY A0B(C39131mx c39131mx);
}
