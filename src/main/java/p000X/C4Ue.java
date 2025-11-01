package p000X;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ser.std.JsonValueSerializer;
import com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default;
import com.fasterxml.jackson.databind.ser.std.StdKeySerializers$EnumKeySerializer;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.UUID;
import p000X.AbstractC52808Ptk;
import p000X.AbstractC76803hP;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C51889PKs;
import redex.C$StoreFenceHelper;

/* renamed from: X.4Ue */
/* loaded from: classes3.dex */
public abstract class C4Ue {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0150  */
    /* JADX WARN: Type inference failed for: r14v0, types: [X.4Lo] */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Dynamic] */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default] */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default] */
    /* JADX WARN: Type inference failed for: r8v3, types: [com.fasterxml.jackson.databind.ser.std.StdKeySerializers$EnumKeySerializer, com.fasterxml.jackson.databind.ser.std.StdSerializer] */
    /* JADX WARN: Type inference failed for: r8v5, types: [com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default] */
    /* JADX WARN: Type inference failed for: r8v6, types: [com.fasterxml.jackson.databind.JsonSerializer] */
    /* JADX WARN: Type inference failed for: r8v7, types: [com.fasterxml.jackson.databind.JsonSerializer] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [com.fasterxml.jackson.databind.JsonSerializer] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonSerializer A04(AbstractC38111ku abstractC38111ku, JsonSerializer jsonSerializer, AbstractC90784Lo abstractC90784Lo) {
        Object objA0h;
        ?? stdKeySerializers$Default;
        AbstractC65042x3 abstractC65042x3A03;
        int i;
        C4I5 c4i5 = (C4I5) this;
        C38791m0 c38791m0 = abstractC90784Lo._config;
        C38421lP c38421lPA05 = c38791m0._base._classIntrospector.A05(abstractC38111ku, c38791m0, c38791m0);
        InterfaceC39141my[] interfaceC39141myArr = c4i5._factoryConfig._additionalKeySerializers;
        if (C18O.A1T(interfaceC39141myArr.length)) {
            C83023t7 c83023t7 = new C83023t7(interfaceC39141myArr);
            while (c83023t7.hasNext()) {
                stdKeySerializers$Default = ((InterfaceC39141my) c83023t7.next()).AUZ(abstractC38111ku);
                if (stdKeySerializers$Default != 0) {
                    break;
                }
            }
            C38381lL c38381lL = c38421lPA05.A07;
            objA0h = abstractC90784Lo._config.A02().A0h(c38381lL);
            if (objA0h == null && (stdKeySerializers$Default = abstractC90784Lo.A0Q(c38381lL, objA0h)) != 0) {
                jsonSerializer = stdKeySerializers$Default;
            } else if (jsonSerializer == null) {
                Class clsA02 = abstractC38111ku._class;
                if (clsA02 == null || clsA02 == Object.class) {
                    stdKeySerializers$Default = new StdSerializer() { // from class: com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Dynamic
                        public transient AbstractC52808Ptk A00 = C51889PKs.A00;

                        @Override // com.fasterxml.jackson.databind.JsonSerializer
                        public void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo2, Object obj) {
                            AbstractC52808Ptk abstractC52808PtkA01;
                            JsonSerializer jsonSerializer2;
                            Class<?> cls = obj.getClass();
                            AbstractC52808Ptk abstractC52808Ptk = this.A00;
                            JsonSerializer jsonSerializerA00 = abstractC52808Ptk.A00(cls);
                            JsonSerializer jsonSerializer3 = jsonSerializerA00;
                            if (jsonSerializerA00 == null) {
                                if (cls == Object.class) {
                                    StdKeySerializers$Default stdKeySerializers$Default2 = new StdKeySerializers$Default((Class) cls, false);
                                    stdKeySerializers$Default2._typeId = 8;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    abstractC52808PtkA01 = abstractC52808Ptk.A01(stdKeySerializers$Default2, cls);
                                    jsonSerializer2 = stdKeySerializers$Default2;
                                } else {
                                    JsonSerializer jsonSerializerA0G = abstractC90784Lo2.A0G(null, AbstractC76803hP.A0D(abstractC90784Lo2._config, cls));
                                    abstractC52808PtkA01 = abstractC52808Ptk.A01(jsonSerializerA0G, cls);
                                    jsonSerializer2 = jsonSerializerA0G;
                                    jsonSerializer3 = jsonSerializerA0G;
                                    if (abstractC52808Ptk != abstractC52808PtkA01) {
                                    }
                                }
                                this.A00 = abstractC52808PtkA01;
                                jsonSerializer3 = jsonSerializer2;
                            }
                            jsonSerializer3.A0D(c4mk, abstractC90784Lo2, obj);
                        }

                        public Object readResolve() {
                            this.A00 = C51889PKs.A00;
                            return this;
                        }
                    };
                    jsonSerializer = stdKeySerializers$Default;
                } else {
                    if (clsA02 == String.class) {
                        stdKeySerializers$Default = AbstractC53642QUm.A00;
                    } else {
                        if (clsA02.isPrimitive()) {
                            clsA02 = C38991mN.A02(clsA02);
                        }
                        if (clsA02 == Integer.class) {
                            i = 5;
                        } else if (clsA02 == Long.class) {
                            i = 6;
                        } else if (clsA02.isPrimitive() || Number.class.isAssignableFrom(clsA02)) {
                            stdKeySerializers$Default = new StdKeySerializers$Default(clsA02, 8);
                        } else if (clsA02 == Class.class) {
                            i = 3;
                        } else if (Date.class.isAssignableFrom(clsA02)) {
                            i = 1;
                        } else if (Calendar.class.isAssignableFrom(clsA02)) {
                            i = 2;
                        } else if (clsA02 != UUID.class) {
                            if (clsA02 == byte[].class) {
                                i = 7;
                            } else {
                                C61082po c61082po = c38421lPA05.A08;
                                if (c61082po == null) {
                                    abstractC65042x3A03 = c38421lPA05.A03();
                                    if (abstractC65042x3A03 == null) {
                                        Class cls = abstractC38111ku._class;
                                        if (cls == null) {
                                            stdKeySerializers$Default = new StdKeySerializers$Default(cls, 8);
                                        } else if (cls != Enum.class) {
                                            C39001mO[] c39001mOArr = C38991mN.A01;
                                            if (Enum.class.isAssignableFrom(cls)) {
                                                C54711RJr c54711RJrA00 = C54711RJr.A00(c38791m0, c38381lL);
                                                C92504Ul.A00(c38791m0.A02().A0k(c38381lL), c38791m0.A07());
                                                stdKeySerializers$Default = new StdKeySerializers$EnumKeySerializer(cls, false);
                                                stdKeySerializers$Default._values = c54711RJrA00;
                                                stdKeySerializers$Default._valuesByEnumNaming = null;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            }
                                        }
                                    }
                                    JsonSerializer jsonSerializerA04 = c4i5.A04(abstractC65042x3A03.A04(), jsonSerializer, abstractC90784Lo);
                                    AbstractC76803hP.A0Z(c38791m0, abstractC65042x3A03);
                                    jsonSerializer = JsonValueSerializer.A05(jsonSerializerA04, c38791m0, abstractC65042x3A03, null);
                                } else {
                                    if (!c61082po.A0B) {
                                        C61082po.A03(c61082po);
                                    }
                                    LinkedList linkedList = c61082po.A08;
                                    if (linkedList != null) {
                                        if (linkedList.size() > 1 && !C61082po.A08(linkedList)) {
                                            LinkedList linkedList2 = c61082po.A08;
                                            C61082po.A04(c61082po, "Multiple 'as-key' properties defined (%s vs %s)", linkedList2.get(0), linkedList2.get(1));
                                            throw C0RU.createAndThrow();
                                        }
                                        abstractC65042x3A03 = (AbstractC65042x3) c61082po.A08.get(0);
                                        if (abstractC65042x3A03 == null) {
                                        }
                                        JsonSerializer jsonSerializerA042 = c4i5.A04(abstractC65042x3A03.A04(), jsonSerializer, abstractC90784Lo);
                                        AbstractC76803hP.A0Z(c38791m0, abstractC65042x3A03);
                                        jsonSerializer = JsonValueSerializer.A05(jsonSerializerA042, c38791m0, abstractC65042x3A03, null);
                                    }
                                }
                            }
                        }
                        stdKeySerializers$Default = new StdKeySerializers$Default(clsA02, i);
                    }
                    jsonSerializer = stdKeySerializers$Default;
                }
            }
        } else {
            C38381lL c38381lL2 = c38421lPA05.A07;
            objA0h = abstractC90784Lo._config.A02().A0h(c38381lL2);
            if (objA0h == null) {
                if (jsonSerializer == null) {
                }
            }
        }
        AbstractC39151mz[] abstractC39151mzArr = c4i5._factoryConfig._modifiers;
        if (abstractC39151mzArr.length > 0) {
            C83023t7 c83023t72 = new C83023t7(abstractC39151mzArr);
            while (c83023t72.hasNext()) {
                c83023t72.next();
            }
        }
        return jsonSerializer;
    }

    public PKY A05(AbstractC38111ku abstractC38111ku, C38791m0 c38791m0) {
        C38381lL c38381lL = c38791m0.A05(AbstractC76803hP.A0D(c38791m0, abstractC38111ku._class)).A07;
        C4ZJ c4zjA0R = c38791m0.A02().A0R(c38791m0, c38381lL);
        ArrayList arrayList = null;
        if (c4zjA0R == null) {
            c4zjA0R = c38791m0._base._typeResolverBuilder;
            if (c4zjA0R == null) {
                return null;
            }
        } else {
            C38621lj c38621lj = (C38621lj) c38791m0._subtypeResolver;
            AbstractC72713Vx abstractC72713VxA02 = c38791m0.A02();
            HashMap mapA0w = AnonymousClass001.A0w();
            LinkedHashSet linkedHashSet = c38621lj._registeredSubtypes;
            if (linkedHashSet != null) {
                Class cls = c38381lL.A05;
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    C72683Vu c72683Vu = (C72683Vu) it.next();
                    if (cls.isAssignableFrom(c72683Vu._class)) {
                        C38621lj.A01(abstractC72713VxA02, c38791m0, C83133tJ.A01(c38791m0, c38791m0, c72683Vu._class), c72683Vu, c38621lj, mapA0w);
                    }
                }
            }
            C38621lj.A01(abstractC72713VxA02, c38791m0, c38381lL, new C72683Vu(c38381lL.A05, null), c38621lj, mapA0w);
            arrayList = new ArrayList(mapA0w.values());
        }
        return c4zjA0R.ACk(abstractC38111ku, c38791m0, arrayList);
    }

    public abstract JsonSerializer A06(AbstractC38111ku abstractC38111ku, AbstractC90784Lo abstractC90784Lo);
}
