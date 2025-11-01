package p000X;

import com.fasterxml.jackson.annotation.JsonIgnoreType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonAppend;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.BeanSerializer;
import com.fasterxml.jackson.databind.ser.impl.IteratorSerializer;
import com.fasterxml.jackson.databind.ser.impl.UnsupportedTypeSerializer;
import com.fasterxml.jackson.databind.ser.std.AtomicReferenceSerializer;
import com.fasterxml.jackson.databind.ser.std.BeanSerializerBase;
import com.fasterxml.jackson.databind.ser.std.IterableSerializer;
import com.fasterxml.jackson.databind.ser.std.MapSerializer;
import com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer;
import com.fasterxml.jackson.databind.ser.std.ToEmptyObjectSerializer;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.fasterxml.jackson.datatype.guava.ser.GuavaOptionalSerializer;
import com.google.common.base.Optional;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.1mY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39091mY extends C4I5 implements Serializable {
    public static final C39091mY A00 = new C39091mY(null);
    public static final long serialVersionUID = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0078 A[EDGE_INSN: B:92:0x0078->B:29:0x0078 BREAK  A[LOOP:1: B:21:0x0055->B:93:0x0055], EDGE_INSN: B:97:0x0078->B:29:0x0078 BREAK  A[LOOP:2: B:68:0x0105->B:98:?], PHI: r0
      0x0078: PHI (r0v33 com.fasterxml.jackson.databind.JsonSerializer) = 
      (r0v7 com.fasterxml.jackson.databind.JsonSerializer)
      (r0v8 com.fasterxml.jackson.databind.JsonSerializer)
      (r0v17 com.fasterxml.jackson.databind.JsonSerializer)
      (r0v29 com.fasterxml.jackson.databind.JsonSerializer)
      (r0v38 com.fasterxml.jackson.databind.JsonSerializer)
      (r0v39 com.fasterxml.jackson.databind.JsonSerializer)
      (r0v40 com.fasterxml.jackson.databind.JsonSerializer)
      (r0v43 com.fasterxml.jackson.databind.JsonSerializer)
     binds: [B:97:0x0078, B:74:0x011d, B:56:0x00cb, B:92:0x0078, B:80:0x0140, B:82:0x0146, B:84:0x014c, B:86:0x0156] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private JsonSerializer A00(AbstractC38111ku abstractC38111ku, AbstractC90784Lo abstractC90784Lo, C38421lP c38421lP, boolean z) throws Throwable {
        JsonSerializer jsonSerializerAUZ;
        boolean zA0b;
        AbstractC39151mz[] abstractC39151mzArr;
        C38791m0 c38791m0 = abstractC90784Lo._config;
        if (abstractC38111ku.A0c()) {
            if (!z) {
                EnumC680138c enumC680138cA0K = c38791m0.A02().A0K(c38421lP.A07);
                if (enumC680138cA0K != null) {
                    int iOrdinal = enumC680138cA0K.ordinal();
                    z = true;
                    if (iOrdinal == 0) {
                        z = false;
                    } else if (iOrdinal != 1) {
                        z = c38791m0.A09(EnumC38841m5.A0V);
                    }
                }
                return jsonSerializerAUZ;
            }
            jsonSerializerAUZ = A08(abstractC38111ku, abstractC90784Lo, c38421lP, z);
            if (jsonSerializerAUZ == null) {
            }
            return jsonSerializerAUZ;
        }
        if (abstractC38111ku.A0A()) {
            AnonymousClass372 anonymousClass372 = (AnonymousClass372) abstractC38111ku;
            AbstractC38111ku abstractC38111ku2 = anonymousClass372._referencedType;
            AbstractC111145Jc abstractC111145JcA05 = (AbstractC111145Jc) abstractC38111ku2._typeHandler;
            if (abstractC111145JcA05 == null) {
                abstractC111145JcA05 = A05(abstractC38111ku2, c38791m0);
            }
            JsonSerializer jsonSerializer = (JsonSerializer) abstractC38111ku2._valueHandler;
            Iterator it = new C83023t7(this._factoryConfig._additionalSerializers).iterator();
            while (true) {
                if (it.hasNext()) {
                    RDI rdi = (RDI) ((InterfaceC39141my) it.next());
                    if (!(rdi instanceof C1n5)) {
                        jsonSerializerAUZ = rdi.AUZ(anonymousClass372);
                    } else if (Optional.class.isAssignableFrom(anonymousClass372._class)) {
                        jsonSerializerAUZ = new GuavaOptionalSerializer(jsonSerializer, abstractC111145JcA05, anonymousClass372);
                    } else {
                        continue;
                    }
                    if (jsonSerializerAUZ != null) {
                        break;
                    }
                } else if (anonymousClass372.A0d(AtomicReference.class)) {
                    AbstractC38111ku abstractC38111ku3 = anonymousClass372._referencedType;
                    C38661ln c38661lnA02 = C4I5.A02(abstractC38111ku3, abstractC90784Lo, c38421lP, AtomicReference.class);
                    EnumC38671lo enumC38671lo = c38661lnA02 == null ? EnumC38671lo.USE_DEFAULTS : c38661lnA02._contentInclusion;
                    Object objA00 = null;
                    if (enumC38671lo == EnumC38671lo.USE_DEFAULTS || enumC38671lo == EnumC38671lo.ALWAYS) {
                        zA0b = false;
                    } else {
                        int iOrdinal2 = enumC38671lo.ordinal();
                        zA0b = true;
                        if (iOrdinal2 == 4) {
                            objA00 = C57Q.A00(abstractC38111ku3);
                            if (objA00 != null && objA00.getClass().isArray()) {
                                objA00 = C39201n4.A00(objA00);
                            }
                        } else if (iOrdinal2 != 2) {
                            if (iOrdinal2 == 3) {
                                objA00 = MapSerializer.A00;
                            } else if (iOrdinal2 == 5 && (objA00 = abstractC90784Lo.A0V(c38661lnA02._contentFilter)) != null) {
                                zA0b = abstractC90784Lo.A0b(objA00);
                            }
                        } else if (abstractC38111ku3.A0A()) {
                        }
                    }
                    jsonSerializerAUZ = new AtomicReferenceSerializer(jsonSerializer, abstractC111145JcA05, anonymousClass372).A0K(objA00, zA0b);
                }
            }
            abstractC39151mzArr = this._factoryConfig._modifiers;
            if (abstractC39151mzArr.length > 0) {
                C83023t7 c83023t7 = new C83023t7(abstractC39151mzArr);
                while (c83023t7.hasNext()) {
                    c83023t7.next();
                }
            }
        } else {
            Iterator it2 = new C83023t7(this._factoryConfig._additionalSerializers).iterator();
            while (it2.hasNext()) {
                jsonSerializerAUZ = ((InterfaceC39141my) it2.next()).AUZ(abstractC38111ku);
                if (jsonSerializerAUZ != null) {
                    break;
                }
            }
            jsonSerializerAUZ = A07(abstractC38111ku, abstractC90784Lo, c38421lP);
            if (jsonSerializerAUZ != null) {
                abstractC39151mzArr = this._factoryConfig._modifiers;
                if (abstractC39151mzArr.length > 0) {
                }
            }
        }
        return jsonSerializerAUZ;
        String name = abstractC38111ku._class.getName();
        jsonSerializerAUZ = (JsonSerializer) C4I5.A00.get(name);
        if (jsonSerializerAUZ == null) {
            Class cls = (Class) C4I5.A01.get(name);
            if (cls != null) {
                jsonSerializerAUZ = (JsonSerializer) C38991mN.A03(cls, false);
                if (jsonSerializerAUZ != null) {
                }
            }
            jsonSerializerAUZ = A09(abstractC38111ku, abstractC90784Lo, c38421lP, z);
            if (jsonSerializerAUZ == null) {
                abstractC39151mzArr = this._factoryConfig._modifiers;
                if (abstractC39151mzArr.length > 0) {
                }
            }
        } else if (jsonSerializerAUZ != null) {
            jsonSerializerAUZ = A09(abstractC38111ku, abstractC90784Lo, c38421lP, z);
            if (jsonSerializerAUZ == null || (jsonSerializerAUZ = A01(abstractC38111ku, abstractC90784Lo, c38421lP, z)) != null || (jsonSerializerAUZ = abstractC90784Lo.A0T(c38421lP.A05._class)) != null) {
            }
        }
        return jsonSerializerAUZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0202 A[PHI: r37
      0x0202: PHI (r37v8 boolean) = (r37v7 boolean), (r37v9 boolean), (r37v9 boolean) binds: [B:92:0x01f1, B:97:0x01fb, B:98:0x01fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x04eb A[PHI: r9
      0x04eb: PHI (r9v6 java.lang.Object) = (r9v1 java.lang.Object), (r9v8 java.lang.Object), (r9v8 java.lang.Object) binds: [B:237:0x04a6, B:247:0x04cf, B:248:0x04d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r41v0, types: [X.1mY, X.4I5, X.4Ue] */
    /* JADX WARN: Type inference failed for: r43v0, types: [X.4HE, X.4Lo] */
    /* JADX WARN: Type inference failed for: r6v10, types: [com.fasterxml.jackson.databind.JsonSerializer] */
    /* JADX WARN: Type inference failed for: r6v63, types: [X.PKe, X.PKv] */
    /* JADX WARN: Type inference failed for: r6v86, types: [X.PKu, X.PKv] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private JsonSerializer A01(AbstractC38111ku abstractC38111ku, AbstractC90784Lo abstractC90784Lo, C38421lP c38421lP, boolean z) throws Throwable {
        ArrayList arrayListA0r;
        PKY pkyA05;
        String strA0A;
        AbstractC38111ku abstractC38111kuA0F;
        AbstractC38111ku abstractC38111ku2;
        C3K1 c3k1A0H;
        C38661ln[] c38661lnArr;
        int i;
        C38661ln c38661lnA00;
        EnumC38671lo enumC38671lo;
        int iOrdinal;
        Class[] clsArrA0U;
        C51892PKv c51892PKv;
        QY7 qy7A0S;
        JsonSerialize jsonSerializeA03;
        Class clsNullsUsing;
        QK1 qk1A00;
        C51892PKv[] c51892PKvArr;
        int length;
        C51881PKd c51881PKd;
        AbstractC65042x3 abstractC65042x3;
        Object[] objArrA1b;
        String str;
        C51880PKc c51880PKc;
        JsonAppend jsonAppend;
        Object obj;
        JsonIgnoreType jsonIgnoreType;
        Class cls = abstractC38111ku._class;
        if (C38991mN.A05(cls) == null) {
            String name = cls.getName();
            if (name.startsWith("net.sf.cglib.proxy.") || name.startsWith("org.hibernate.proxy.")) {
                if (!Enum.class.isAssignableFrom(abstractC38111ku._class)) {
                    return null;
                }
            }
        }
        AbstractC38111ku abstractC38111ku3 = c38421lP.A05;
        if (abstractC38111ku3._class == Object.class) {
            return abstractC90784Lo._unknownTypeSerializer;
        }
        String strA01 = C57Q.A01(abstractC38111ku);
        if (strA01 != null && abstractC90784Lo._config.AUU(abstractC38111ku._class) == null) {
            UnsupportedTypeSerializer unsupportedTypeSerializer = new UnsupportedTypeSerializer(Object.class);
            unsupportedTypeSerializer._type = abstractC38111ku;
            unsupportedTypeSerializer._message = strA01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return unsupportedTypeSerializer;
        }
        Class cls2 = abstractC38111ku._class;
        if (C47P.class.isAssignableFrom(cls2) || C83013t6.class.isAssignableFrom(cls2) || C82973t2.class.isAssignableFrom(cls2) || C4HE.class.isAssignableFrom(cls2) || C4JD.class.isAssignableFrom(cls2) || AbstractC78133k5.class.isAssignableFrom(cls2) || C4MK.class.isAssignableFrom(cls2)) {
            return new ToEmptyObjectSerializer(abstractC38111ku);
        }
        C38791m0 c38791m0 = abstractC90784Lo._config;
        C52610PqH c52610PqH = null;
        C51892PKv[] c51892PKvArr2 = null;
        AbstractC65042x3 abstractC65042x32 = null;
        Collections.emptyList();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        List<AbstractC65082x7> listA01 = C38421lP.A01(c38421lP);
        C38791m0 c38791m02 = abstractC90784Lo._config;
        AbstractC72713Vx abstractC72713VxA02 = c38791m02.A02();
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator it = listA01.iterator();
        while (it.hasNext()) {
            AbstractC65082x7 abstractC65082x7 = (AbstractC65082x7) it.next();
            if (abstractC65082x7.A0H() != null || abstractC65082x7.A0G() != null) {
                Class clsA0L = abstractC65082x7.A0L();
                Boolean boolValueOf = (Boolean) mapA0w.get(clsA0L);
                if (boolValueOf == null) {
                    boolValueOf = c38791m02.A03(clsA0L)._isIgnoredType;
                    if (boolValueOf == null) {
                        C38381lL c38381lL = c38791m02.A05(c38791m02._base._typeFactory.A0A(clsA0L)).A07;
                        if (!(abstractC72713VxA02 instanceof C38001kZ) || (jsonIgnoreType = (JsonIgnoreType) c38381lL.A07(JsonIgnoreType.class)) == null || (boolValueOf = Boolean.valueOf(jsonIgnoreType.value())) == null) {
                            boolValueOf = Boolean.FALSE;
                        }
                    }
                    mapA0w.put(clsA0L, boolValueOf);
                }
                if (boolValueOf.booleanValue()) {
                }
            }
            it.remove();
        }
        if (c38791m02.A09(EnumC38841m5.A0N)) {
            listA01.removeIf(new C74223al(1));
        }
        if (listA01.isEmpty()) {
            arrayListA0r = AnonymousClass001.A0t();
        } else {
            AbstractC72713Vx abstractC72713VxA022 = c38791m02.A02();
            C38381lL c38381lL2 = c38421lP.A07;
            EnumC680138c enumC680138cA0K = abstractC72713VxA022.A0K(c38381lL2);
            if (enumC680138cA0K != null) {
                int iOrdinal2 = enumC680138cA0K.ordinal();
                boolean zA09 = true;
                if (iOrdinal2 == 0) {
                    zA09 = false;
                } else if (iOrdinal2 != 1) {
                    zA09 = c38791m02.A09(EnumC38841m5.A0V);
                }
                Object objA0J = null;
                C38661ln c38661ln = C38661ln.A00;
                AbstractC72713Vx abstractC72713Vx = c38421lP.A04;
                C38661ln c38661lnA002 = abstractC72713Vx != null ? c38661ln.A00(abstractC72713Vx.A09(c38381lL2)) : c38661ln;
                C38661ln c38661ln2 = c38791m02.A03(abstractC38111ku3._class)._include;
                if (c38661ln2 != null) {
                    c38661ln = c38661ln2;
                }
                C38661ln c38661lnA003 = c38661lnA002.A00(c38661ln);
                C38661ln c38661ln3 = c38791m02._configOverrides._defaultInclusion;
                if (c38661ln3 != null) {
                    c38661lnA003 = c38661ln3.A00(c38661lnA003);
                }
                boolean zA1W = C18O.A1W(c38661lnA003._valueInclusion, EnumC38671lo.NON_DEFAULT);
                AbstractC72713Vx abstractC72713VxA023 = c38791m02.A02();
                arrayListA0r = C18O.A0r(listA01);
                for (AbstractC65082x7 abstractC65082x72 : listA01) {
                    AbstractC65042x3 abstractC65042x3A0H = abstractC65082x72.A0H();
                    if (abstractC65042x3A0H == null) {
                        abstractC65042x3A0H = abstractC65082x72.A0G();
                    }
                    if (!abstractC65082x72.A0T()) {
                        C57f c57fA0B = abstractC65082x72.A0B();
                        if (c57fA0B == null || c57fA0B.A00 != C0RG.A01) {
                            C38981mM c38981mMA0E = abstractC65082x72.A0E();
                            AbstractC38111ku abstractC38111kuA04 = abstractC65042x3A0H.A04();
                            abstractC65082x72.A0F();
                            C72423Ui c72423Ui = new C72423Ui(abstractC38111kuA04, abstractC65082x72.A0D(), c38981mMA0E, abstractC65042x3A0H);
                            ?? A0A = A0A(abstractC90784Lo, abstractC65042x3A0H);
                            if (A0A instanceof InterfaceC83163tP) {
                                ((InterfaceC83163tP) A0A).CsD(abstractC90784Lo);
                            }
                            JsonSerializer jsonSerializerA0J = abstractC90784Lo.A0J(c72423Ui, A0A);
                            if (abstractC38111kuA04.A0c() || abstractC38111kuA04.A0A()) {
                                C38791m0 c38791m03 = abstractC90784Lo._config;
                                AbstractC38111ku abstractC38111kuA0B = abstractC38111kuA04.A0B();
                                C4ZJ c4zjA0P = c38791m03.A02().A0P(abstractC38111kuA04, c38791m03, abstractC65042x3A0H);
                                pkyA05 = c4zjA0P == null ? A05(abstractC38111kuA0B, c38791m03) : c4zjA0P.ACk(abstractC38111kuA0B, c38791m03, c38791m03._subtypeResolver.A03(abstractC38111kuA0B, c38791m03, abstractC65042x3A0H));
                            } else {
                                pkyA05 = null;
                            }
                            C38791m0 c38791m04 = abstractC90784Lo._config;
                            C4ZJ c4zjA0Q = c38791m04.A02().A0Q(abstractC38111kuA04, c38791m04, abstractC65042x3A0H);
                            PKY pkyA052 = c4zjA0Q == null ? A05(abstractC38111kuA04, c38791m04) : c4zjA0Q.ACk(abstractC38111kuA04, c38791m04, c38791m04._subtypeResolver.A03(abstractC38111kuA04, c38791m04, abstractC65042x3A0H));
                            boolean z2 = zA09;
                            AbstractC38111ku abstractC38111ku4 = abstractC38111kuA04;
                            try {
                                AbstractC38111ku abstractC38111kuA0G = abstractC72713VxA023.A0G(abstractC38111kuA04, c38791m02, abstractC65042x3A0H);
                                if (abstractC38111kuA0G != abstractC38111kuA04) {
                                    Class<?> cls3 = abstractC38111kuA0G._class;
                                    Class<?> cls4 = abstractC38111kuA04._class;
                                    if (!cls3.isAssignableFrom(cls4) && !cls4.isAssignableFrom(cls3)) {
                                        throw AnonymousClass001.A0L(AbstractC10760Rg.A13("Illegal concrete-type annotation for method '", abstractC65042x3A0H.A06(), "': class ", cls3.getName(), " not a super-type of (declared) class ", cls4.getName()));
                                    }
                                    abstractC38111ku4 = abstractC38111kuA0G;
                                    z2 = true;
                                }
                                EnumC680138c enumC680138cA0K2 = abstractC72713VxA023.A0K(abstractC65042x3A0H);
                                if (enumC680138cA0K2 == null || enumC680138cA0K2 == EnumC680138c.DEFAULT_TYPING) {
                                    abstractC38111kuA0F = z2 ? abstractC38111ku4.A0F() : null;
                                } else if (enumC680138cA0K2 == EnumC680138c.STATIC) {
                                }
                            } catch (C79333mP e) {
                                strA0A = C38991mN.A0A(e);
                            }
                            if (pkyA05 != null) {
                                if (abstractC38111kuA0F == null) {
                                    abstractC38111kuA0F = abstractC38111kuA04;
                                }
                                if (abstractC38111kuA0F.A0B() == null) {
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append("serialization type ");
                                    sbA0k.append(abstractC38111kuA0F);
                                    strA0A = AnonymousClass001.A0e(" has no content", sbA0k);
                                    C4R5 c4r5 = new C4R5(((C4N8) abstractC90784Lo).A00, String.format("Invalid definition for property %s (of type %s): %s", abstractC90784Lo.A0B(abstractC65082x72.A0M()), C38991mN.A06(abstractC38111ku3._class), strA0A));
                                    c4r5._type = abstractC38111ku3;
                                    c4r5.A00 = c38421lP;
                                    c4r5.A01 = abstractC65082x72;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    throw c4r5;
                                }
                                abstractC38111kuA0F = abstractC38111kuA0F.A0L(pkyA05);
                            } else {
                                abstractC38111ku2 = abstractC38111kuA04;
                                if (abstractC38111kuA0F != null) {
                                }
                                c3k1A0H = abstractC65082x72.A0H();
                                if (c3k1A0H != null && (c3k1A0H = abstractC65082x72.A0G()) == null) {
                                    strA0A = "could not determine property type";
                                    C4R5 c4r52 = new C4R5(((C4N8) abstractC90784Lo).A00, String.format("Invalid definition for property %s (of type %s): %s", abstractC90784Lo.A0B(abstractC65082x72.A0M()), C38991mN.A06(abstractC38111ku3._class), strA0A));
                                    c4r52._type = abstractC38111ku3;
                                    c4r52.A00 = c38421lP;
                                    c4r52.A01 = abstractC65082x72;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    throw c4r52;
                                }
                                c38661lnArr = new C38661ln[]{c38661lnA003, c38791m02.A03(abstractC38111ku2._class)._include, c38791m02.A03(c3k1A0H.A05())._includeAsProperty};
                                C38661ln c38661ln4 = null;
                                i = 0;
                                do {
                                    c38661lnA00 = c38661lnArr[i];
                                    if (c38661lnA00 != null) {
                                        if (c38661ln4 != null) {
                                            c38661lnA00 = c38661ln4.A00(c38661lnA00);
                                        }
                                        c38661ln4 = c38661lnA00;
                                    }
                                    i++;
                                } while (i < 3);
                                C38661ln c38661lnA004 = c38661ln4.A00(abstractC65082x72.A0A());
                                enumC38671lo = c38661lnA004._valueInclusion;
                                if (enumC38671lo == EnumC38671lo.USE_DEFAULTS) {
                                    enumC38671lo = EnumC38671lo.ALWAYS;
                                }
                                iOrdinal = enumC38671lo.ordinal();
                                Object objA00 = null;
                                if (iOrdinal == 4) {
                                    if (iOrdinal == 2) {
                                        if (abstractC38111ku2.A0A()) {
                                        }
                                        z = true;
                                    } else if (iOrdinal != 3) {
                                        if (iOrdinal != 5) {
                                            z = iOrdinal == 1;
                                            EnumC38901mB enumC38901mB = EnumC38901mB.WRITE_EMPTY_JSON_ARRAYS;
                                            if (abstractC38111ku2.A0c() && !c38791m02.A0I(enumC38901mB)) {
                                                objA00 = C51892PKv.A05;
                                            }
                                        } else {
                                            objA00 = abstractC90784Lo.A0V(c38661lnA004._valueFilter);
                                        }
                                    }
                                    objA00 = C51892PKv.A05;
                                    z = true;
                                } else if (zA1W) {
                                    if (objA0J == null) {
                                        boolean zA07 = c38791m02.A07();
                                        C1084857o c1084857o = C38381lL.A00(c38381lL2).A00;
                                        if (c1084857o == null) {
                                            objA0J = AbstractC69273Fb.A00;
                                        } else {
                                            if (zA07) {
                                                c1084857o.A0E(c38421lP.A06.A09(EnumC38841m5.A0L));
                                            }
                                            try {
                                                objA0J = c1084857o.A0J();
                                                if (objA0J == null) {
                                                }
                                            } catch (Exception e2) {
                                                e = e2;
                                                while (e.getCause() != null) {
                                                    e = e.getCause();
                                                }
                                                if (e instanceof Error) {
                                                    throw e;
                                                }
                                                C38991mN.A0H(e);
                                                throw new IllegalArgumentException(AbstractC10760Rg.A13("Failed to instantiate bean of type ", c38381lL2.A05.getName(), ": (", AnonymousClass001.A0Y(e), ") ", C38991mN.A0A(e)), e);
                                            }
                                        }
                                    }
                                    if (objA0J != AbstractC69273Fb.A00 && objA0J != null) {
                                        if (abstractC90784Lo._config.A09(EnumC38841m5.A0F)) {
                                            abstractC65042x3A0H.A0E(c38791m02.A09(EnumC38841m5.A0L));
                                        }
                                        try {
                                            objA00 = abstractC65042x3A0H.A0B(objA0J);
                                        } catch (Exception e3) {
                                            e = e3;
                                            String strA0M = abstractC65082x72.A0M();
                                            while (e.getCause() != null) {
                                                e = e.getCause();
                                            }
                                            if (e instanceof Error) {
                                                throw e;
                                            }
                                            C38991mN.A0H(e);
                                            throw AnonymousClass001.A0L(AbstractC10760Rg.A12("Failed to get property '", strA0M, "' of default ", AnonymousClass001.A0Y(objA0J), " instance"));
                                        }
                                    }
                                    if (objA00 != null) {
                                    }
                                    objA00 = C51892PKv.A05;
                                    z = true;
                                } else {
                                    objA00 = C57Q.A00(abstractC38111ku2);
                                    z = true;
                                    if (objA00 != null) {
                                        if (objA00.getClass().isArray()) {
                                            objA00 = C39201n4.A00(objA00);
                                        }
                                    }
                                    objA00 = C51892PKv.A05;
                                    z = true;
                                }
                                clsArrA0U = abstractC65082x72.A0U();
                                if (clsArrA0U == null) {
                                    clsArrA0U = c38421lP.A05();
                                }
                                c51892PKv = new C51892PKv(abstractC38111kuA04, abstractC38111kuA0F, jsonSerializerA0J, abstractC65042x3A0H, abstractC65082x72, pkyA052, c38381lL2.A04, objA00, clsArrA0U, z);
                                if ((abstractC72713VxA023 instanceof C38001kZ) && (jsonSerializeA03 = AbstractC72713Vx.A03(abstractC65042x3A0H)) != null && (clsNullsUsing = jsonSerializeA03.nullsUsing()) != JsonSerializer.None.class && clsNullsUsing != null) {
                                    c51892PKv.A09(abstractC90784Lo.A0Q(abstractC65042x3A0H, clsNullsUsing));
                                }
                                qy7A0S = abstractC72713VxA023.A0S(abstractC65042x3A0H);
                                if (qy7A0S != null) {
                                    C51891PKu c51891PKu = new C51891PKu(c51892PKv._name, c51892PKv);
                                    c51891PKu._nameTransformer = qy7A0S;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c51892PKv = c51891PKu;
                                }
                                arrayListA0r.add(c51892PKv);
                            }
                            abstractC38111ku2 = abstractC38111kuA0F;
                            c3k1A0H = abstractC65082x72.A0H();
                            if (c3k1A0H != null) {
                            }
                            c38661lnArr = new C38661ln[]{c38661lnA003, c38791m02.A03(abstractC38111ku2._class)._include, c38791m02.A03(c3k1A0H.A05())._includeAsProperty};
                            C38661ln c38661ln42 = null;
                            i = 0;
                            do {
                                c38661lnA00 = c38661lnArr[i];
                                if (c38661lnA00 != null) {
                                }
                                i++;
                            } while (i < 3);
                            C38661ln c38661lnA0042 = c38661ln42.A00(abstractC65082x72.A0A());
                            enumC38671lo = c38661lnA0042._valueInclusion;
                            if (enumC38671lo == EnumC38671lo.USE_DEFAULTS) {
                            }
                            iOrdinal = enumC38671lo.ordinal();
                            Object objA002 = null;
                            if (iOrdinal == 4) {
                            }
                            clsArrA0U = abstractC65082x72.A0U();
                            if (clsArrA0U == null) {
                            }
                            c51892PKv = new C51892PKv(abstractC38111kuA04, abstractC38111kuA0F, jsonSerializerA0J, abstractC65042x3A0H, abstractC65082x72, pkyA052, c38381lL2.A04, objA002, clsArrA0U, z);
                            if (abstractC72713VxA023 instanceof C38001kZ) {
                                c51892PKv.A09(abstractC90784Lo.A0Q(abstractC65042x3A0H, clsNullsUsing));
                            }
                            qy7A0S = abstractC72713VxA023.A0S(abstractC65042x3A0H);
                            if (qy7A0S != null) {
                            }
                            arrayListA0r.add(c51892PKv);
                        }
                    } else if (abstractC65042x3A0H == null) {
                        continue;
                    } else {
                        if (abstractC65042x32 != null) {
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            sbA0k2.append("Multiple type ids specified with ");
                            sbA0k2.append(abstractC65042x32);
                            throw AnonymousClass002.A05(abstractC65042x3A0H, " and ", sbA0k2);
                        }
                        abstractC65042x32 = abstractC65042x3A0H;
                    }
                }
                int size = arrayListA0r.size();
                for (int i2 = 0; i2 < size; i2++) {
                    C51892PKv c51892PKv2 = (C51892PKv) arrayListA0r.get(i2);
                    AbstractC111145Jc abstractC111145Jc = c51892PKv2._typeSerializer;
                    if (abstractC111145Jc != null && abstractC111145Jc.A00() == PeW.EXTERNAL_PROPERTY) {
                        C38981mM c38981mMA00 = C38981mM.A00(abstractC111145Jc.A05());
                        Iterator it2 = arrayListA0r.iterator();
                        while (it2.hasNext()) {
                            C51892PKv c51892PKv3 = (C51892PKv) it2.next();
                            if (c51892PKv3 != c51892PKv2) {
                                C38981mM c38981mM = c51892PKv3._wrapperName;
                                if (c38981mM != null) {
                                    if (c38981mM.equals(c38981mMA00)) {
                                        c51892PKv2._typeSerializer = null;
                                        break;
                                    }
                                } else {
                                    if (c38981mMA00._simpleName.equals(c51892PKv3._name._value) && c38981mMA00._namespace == null) {
                                        c51892PKv2._typeSerializer = null;
                                        break;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        AbstractC72713Vx abstractC72713VxA024 = abstractC90784Lo._config.A02();
        C38381lL c38381lL3 = c38421lP.A07;
        if ((abstractC72713VxA024 instanceof C38001kZ) && (jsonAppend = (JsonAppend) c38381lL3.A07(JsonAppend.class)) != null) {
            boolean zPrepend = jsonAppend.prepend();
            JsonAppend.Attr[] attrArrAttrs = jsonAppend.attrs();
            int length2 = attrArrAttrs.length;
            AbstractC38111ku abstractC38111kuA0A = null;
            for (int i3 = 0; i3 < length2; i3++) {
                if (abstractC38111kuA0A == null) {
                    abstractC38111kuA0A = c38791m0._base._typeFactory.A0A(Object.class);
                }
                JsonAppend.Attr attr = attrArrAttrs[i3];
                C57z c57z = attr.required() ? C57z.A02 : C57z.A01;
                String strValue = attr.value();
                String strPropName = attr.propName();
                String strPropNamespace = attr.propNamespace();
                C38981mM c38981mMA002 = strPropName.isEmpty() ? C38981mM.A01 : (strPropNamespace == null || strPropNamespace.isEmpty()) ? C38981mM.A00(strPropName) : C38981mM.A01(strPropName, strPropNamespace);
                if (!(!c38981mMA002._simpleName.isEmpty())) {
                    c38981mMA002 = C38981mM.A00(strValue);
                }
                Class cls5 = c38381lL3.A05;
                C36q c36q = new C36q(null, c38381lL3);
                c36q._declaringClass = cls5;
                c36q._type = abstractC38111kuA0A;
                c36q._name = strValue;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C36r c36rA00 = C36r.A00(attr.include(), c57z, c38981mMA002, c38791m0, c36q);
                C4EZ c4ez = c38381lL3.A04;
                C38661ln c38661lnA0A = c36rA00.A0A();
                AbstractC65042x3 abstractC65042x33 = c36rA00.A04;
                if (c38661lnA0A == null) {
                    obj = false;
                } else {
                    EnumC38671lo enumC38671lo2 = c38661lnA0A._valueInclusion;
                    if (enumC38671lo2 == EnumC38671lo.ALWAYS) {
                        obj = null;
                    } else {
                        EnumC38671lo enumC38671lo3 = EnumC38671lo.USE_DEFAULTS;
                        z = enumC38671lo2 != enumC38671lo3;
                        if (enumC38671lo2 != EnumC38671lo.NON_NULL && enumC38671lo2 != enumC38671lo3) {
                            obj = C51892PKv.A05;
                        }
                    }
                }
                C51883PKf c51883PKf = new C51883PKf(abstractC38111kuA0A, null, null, abstractC65042x33, c36rA00, null, c4ez, obj, null, z);
                c51883PKf._attrName = strValue;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (zPrepend) {
                    arrayListA0r.add(i3, c51883PKf);
                } else {
                    arrayListA0r.add(c51883PKf);
                }
            }
            JsonAppend.Prop[] propArrProps = jsonAppend.props();
            if (0 < propArrProps.length) {
                JsonAppend.Prop prop = propArrProps[0];
                C57z c57z2 = prop.required() ? C57z.A02 : C57z.A01;
                String strName = prop.name();
                String strNamespace = prop.namespace();
                C38981mM c38981mMA003 = strName.isEmpty() ? C38981mM.A01 : (strNamespace == null || strNamespace.isEmpty()) ? C38981mM.A00(strName) : C38981mM.A01(strName, strNamespace);
                AbstractC38111ku abstractC38111kuA0A2 = c38791m0._base._typeFactory.A0A(prop.type());
                Class cls6 = c38381lL3.A05;
                String str2 = c38981mMA003._simpleName;
                C36q c36q2 = new C36q(null, c38381lL3);
                c36q2._declaringClass = cls6;
                c36q2._type = abstractC38111kuA0A2;
                c36q2._name = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C36r.A00(prop.include(), c57z2, c38981mMA003, c38791m0, c36q2);
                C38991mN.A03(prop.value(), c38791m0.A07());
                throw AnonymousClass001.A0P("Should not be called on this type");
            }
        }
        AbstractC39151mz[] abstractC39151mzArr = this._factoryConfig._modifiers;
        if (abstractC39151mzArr.length > 0) {
            C83023t7 c83023t7 = new C83023t7(abstractC39151mzArr);
            while (c83023t7.hasNext()) {
                c83023t7.next();
                for (int i4 = 0; i4 < arrayListA0r.size(); i4++) {
                    C51892PKv c51892PKv4 = (C51892PKv) arrayListA0r.get(i4);
                    if (Optional.class.isAssignableFrom(c51892PKv4._declaredType._class)) {
                        if (c51892PKv4 instanceof C51891PKu) {
                            QY7 qy7A0S2 = c38791m0.A02().A0S(c51892PKv4._member);
                            ?? c51890PKt = new C51890PKt(c51892PKv4._name, c51892PKv4);
                            c51890PKt._nameTransformer = qy7A0S2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c51880PKc = c51890PKt;
                        } else {
                            c51880PKc = new C51880PKc(c51892PKv4._name, c51892PKv4);
                        }
                        arrayListA0r.set(i4, c51880PKc);
                    }
                }
            }
        }
        if (abstractC38111ku3.A0d(CharSequence.class) && arrayListA0r.size() == 1) {
            AbstractC65042x3 abstractC65042x34 = ((C51892PKv) arrayListA0r.get(0))._member;
            if ((abstractC65042x34 instanceof C1084557k) && "isEmpty".equals(abstractC65042x34.A06()) && abstractC65042x34.A0A() == CharSequence.class) {
                arrayListA0r.remove(0);
            }
        }
        C83743ui c83743uiA0A = c38791m0.A0A(c38381lL3, abstractC38111ku3._class);
        Set set = null;
        Set setA02 = c83743uiA0A != null ? c83743uiA0A.A02() : null;
        AbstractC72713Vx abstractC72713VxA025 = c38791m0.A02();
        if ((abstractC72713VxA025 != null && (set = abstractC72713VxA025.A0A(c38381lL3)._included) != null) || (setA02 != null && !setA02.isEmpty())) {
            Iterator it3 = arrayListA0r.iterator();
            while (it3.hasNext()) {
                if (AnonymousClass583.A01(((C51892PKv) it3.next())._name._value, setA02, set)) {
                    it3.remove();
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
        C3LL c3ll = c38421lP.A00;
        if (c3ll == null) {
            qk1A00 = null;
        } else {
            Class cls7 = c3ll.A01;
            if (cls7 == AbstractC51866P7h.class) {
                String str3 = c3ll.A00._simpleName;
                int size2 = arrayListA0r.size();
                for (int i5 = 0; i5 != size2; i5++) {
                    C51892PKv c51892PKv5 = (C51892PKv) arrayListA0r.get(i5);
                    if (str3.equals(c51892PKv5._name._value)) {
                        if (i5 > 0) {
                            arrayListA0r.remove(i5);
                            arrayListA0r.add(0, c51892PKv5);
                        }
                        AbstractC38111ku abstractC38111ku5 = c51892PKv5._declaredType;
                        Class cls8 = c3ll.A03;
                        C51864P7f c51864P7f = new C51864P7f();
                        c51864P7f._scope = cls8;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c51864P7f._property = c51892PKv5;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        qk1A00 = QK1.A00(c51864P7f, abstractC38111ku5, null, c3ll.A04);
                    }
                }
                throw C18O.A0T(AbstractC50862Ofx.A00(58), new Object[]{C38991mN.A04(abstractC38111ku3), str3 == null ? "[null]" : C38991mN.A09(str3)});
            }
            qk1A00 = QK1.A00(abstractC90784Lo.A06(c3ll), C38101kt.A06(cls7 == null ? null : abstractC90784Lo.A09().A0A(cls7), C4XP.class)[0], c3ll.A00, c3ll.A04);
        }
        Object objA0f = c38791m0.A02().A0f(c38381lL3);
        C61082po c61082po = c38421lP.A08;
        if (c61082po != null) {
            if (!c61082po.A0B) {
                C61082po.A03(c61082po);
            }
            LinkedList linkedList = c61082po.A05;
            if (linkedList == null) {
                abstractC65042x3 = null;
            } else {
                if (linkedList.size() > 1) {
                    objArrA1b = C18P.A1b(linkedList);
                    str = "Multiple 'any-getter' methods defined (%s vs %s)";
                    C61082po.A04(c61082po, str, objArrA1b);
                    throw C0RU.createAndThrow();
                }
                abstractC65042x3 = (AbstractC65042x3) linkedList.getFirst();
            }
            if (abstractC65042x3 == null) {
                if (!c61082po.A0B) {
                    C61082po.A03(c61082po);
                }
                LinkedList linkedList2 = c61082po.A04;
                if (linkedList2 != null) {
                    if (linkedList2.size() > 1) {
                        objArrA1b = C18P.A1b(linkedList2);
                        str = "Multiple 'any-getter' fields defined (%s vs %s)";
                        C61082po.A04(c61082po, str, objArrA1b);
                        throw C0RU.createAndThrow();
                    }
                    abstractC65042x3 = (AbstractC65042x3) linkedList2.getFirst();
                    if (abstractC65042x3 != null) {
                        if (!Map.class.isAssignableFrom(abstractC65042x3.A05())) {
                            throw C18O.A0T("Invalid 'any-getter' annotation on field '%s': type is not instance of java.util.Map", new Object[]{abstractC65042x3.A06()});
                        }
                    }
                }
            } else if (!Map.class.isAssignableFrom(abstractC65042x3.A05())) {
                throw C18O.A0T("Invalid 'any-getter' annotation on method %s(): return type is not instance of java.util.Map", new Object[]{abstractC65042x3.A06()});
            }
            if (abstractC65042x3 != null) {
                AbstractC38111ku abstractC38111kuA042 = abstractC65042x3.A04();
                AbstractC38111ku abstractC38111kuA0B2 = abstractC38111kuA042.A0B();
                PKY pkyA053 = A05(abstractC38111kuA0B2, c38791m0);
                JsonSerializer jsonSerializerA0A = A0A(abstractC90784Lo, abstractC65042x3);
                if (jsonSerializerA0A == null) {
                    jsonSerializerA0A = MapSerializer.A01(abstractC38111kuA042, null, null, pkyA053, null, null, null, c38791m0.A09(EnumC38841m5.A0V));
                }
                C72423Ui c72423Ui2 = new C72423Ui(abstractC38111kuA0B2, C57z.A01, C38981mM.A00(abstractC65042x3.A06()), abstractC65042x3);
                c52610PqH = new C52610PqH();
                c52610PqH.A02 = abstractC65042x3;
                c52610PqH.A00 = c72423Ui2;
                c52610PqH.A01 = jsonSerializerA0A;
                if (jsonSerializerA0A instanceof MapSerializer) {
                    c52610PqH.A03 = (MapSerializer) jsonSerializerA0A;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        boolean zA092 = c38791m0.A09(EnumC38841m5.A0G);
        int size3 = arrayListA0r.size();
        C51892PKv[] c51892PKvArr3 = new C51892PKv[size3];
        int i6 = 0;
        for (int i7 = 0; i7 < size3; i7++) {
            C51892PKv c51892PKv6 = (C51892PKv) arrayListA0r.get(i7);
            Class[] clsArr = c51892PKv6._includeInViews;
            if (clsArr == null || clsArr.length == 0) {
                if (zA092) {
                }
            } else {
                i6++;
                if (clsArr.length == 1) {
                    Class cls9 = clsArr[0];
                    ?? c51882PKe = new C51882PKe(c51892PKv6._name, c51892PKv6);
                    c51882PKe._delegate = c51892PKv6;
                    c51882PKe._view = cls9;
                    c51881PKd = c51882PKe;
                } else {
                    C51881PKd c51881PKd2 = new C51881PKd(c51892PKv6._name, c51892PKv6);
                    c51881PKd2._delegate = c51892PKv6;
                    c51881PKd2._views = clsArr;
                    c51881PKd = c51881PKd2;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c51892PKv6 = c51881PKd;
            }
            c51892PKvArr3[i7] = c51892PKv6;
        }
        if (!zA092 || i6 != 0) {
            if (size3 != arrayListA0r.size()) {
                throw C18O.A0T("Trying to set %d filtered properties; must match length of non-filtered `properties` (%d)", AnonymousClass001.A1a(Integer.valueOf(size3), arrayListA0r.size()));
            }
            c51892PKvArr2 = c51892PKvArr3;
        }
        AbstractC39151mz[] abstractC39151mzArr3 = this._factoryConfig._modifiers;
        if (abstractC39151mzArr3.length > 0) {
            C83023t7 c83023t73 = new C83023t7(abstractC39151mzArr3);
            while (c83023t73.hasNext()) {
                c83023t73.next();
            }
        }
        if (abstractC65042x32 != null) {
            try {
                if (c38791m0.A09(EnumC38841m5.A0F)) {
                    abstractC65042x32.A0E(c38791m0.A09(EnumC38841m5.A0L));
                }
            } catch (RuntimeException e4) {
                abstractC90784Lo.A0Z(c38421lP, "Failed to construct BeanSerializer for %s: (%s) %s", abstractC38111ku3, AnonymousClass001.A0Y(e4), e4.getMessage());
                throw C0RU.createAndThrow();
            }
        }
        if (c52610PqH != null) {
            c52610PqH.A02.A0E(c38791m0.A09(EnumC38841m5.A0L));
        }
        if (!arrayListA0r.isEmpty()) {
            c51892PKvArr = (C51892PKv[]) arrayListA0r.toArray(new C51892PKv[arrayListA0r.size()]);
            if (c38791m0.A09(EnumC38841m5.A0F)) {
                for (C51892PKv c51892PKv7 : c51892PKvArr) {
                    c51892PKv7._member.A0E(c38791m0.A09(EnumC38841m5.A0L));
                }
            }
        } else {
            if (c52610PqH == null && qk1A00 == null) {
                if (!abstractC38111ku.A0b() || C3M0.A00(abstractC38111ku._class)) {
                    Class cls10 = abstractC38111ku._class;
                    if (Iterator.class.isAssignableFrom(cls10)) {
                        AbstractC38111ku[] abstractC38111kuArrA06 = C38101kt.A06(abstractC38111ku, Iterator.class);
                        AbstractC38111ku abstractC38111ku6 = (abstractC38111kuArrA06 == null || abstractC38111kuArrA06.length != 1) ? C38101kt.A05 : abstractC38111kuArrA06[0];
                        return new IteratorSerializer(abstractC38111ku6, null, A05(abstractC38111ku6, c38791m0), Iterator.class, z);
                    }
                    if (Iterable.class.isAssignableFrom(cls10)) {
                        AbstractC38111ku[] abstractC38111kuArrA062 = C38101kt.A06(abstractC38111ku, Iterable.class);
                        AbstractC38111ku abstractC38111ku7 = (abstractC38111kuArrA062 == null || abstractC38111kuArrA062.length != 1) ? C38101kt.A05 : abstractC38111kuArrA062[0];
                        return new IterableSerializer(abstractC38111ku7, null, A05(abstractC38111ku7, c38791m0), Iterable.class, z);
                    }
                    if (CharSequence.class.isAssignableFrom(cls10)) {
                        return ToStringSerializer.A00;
                    }
                    if (c38381lL3.A04.size() <= 0) {
                        return null;
                    }
                }
                return new BeanSerializer(abstractC38111ku3, abstractC65042x32, c38421lP, c52610PqH, qk1A00, objA0f, BeanSerializerBase.A00, null);
            }
            c51892PKvArr = AbstractC69263Fa.A00;
        }
        if (c51892PKvArr2 == null || (length = c51892PKvArr2.length) == arrayListA0r.size()) {
            return new BeanSerializer(abstractC38111ku3, abstractC65042x32, c38421lP, c52610PqH, qk1A00, objA0f, c51892PKvArr, c51892PKvArr2);
        }
        throw AnonymousClass001.A0P(String.format("Mismatch between `properties` size (%d), `filteredProperties` (%s): should have as many (or `null` for latter)", Integer.valueOf(arrayListA0r.size()), Integer.valueOf(length)));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0063 A[PHI: r4 r5
      0x0063: PHI (r4v2 X.1lP) = (r4v1 X.1lP), (r4v3 X.1lP) binds: [B:21:0x004f, B:23:0x0061] A[DONT_GENERATE, DONT_INLINE]
      0x0063: PHI (r5v1 com.fasterxml.jackson.databind.JsonSerializer) = (r5v0 com.fasterxml.jackson.databind.JsonSerializer), (r5v4 com.fasterxml.jackson.databind.JsonSerializer) binds: [B:21:0x004f, B:23:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C4Ue
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonSerializer A06(AbstractC38111ku abstractC38111ku, AbstractC90784Lo abstractC90784Lo) throws Throwable {
        AbstractC38111ku abstractC38111kuA0G;
        Object objA0i;
        InterfaceC55881Rrc interfaceC55881RrcA00;
        C38791m0 c38791m0 = abstractC90784Lo._config;
        C38421lP c38421lPA05 = ((C63352tm) c38791m0._base._classIntrospector).A05(abstractC38111ku, c38791m0, c38791m0);
        C38381lL c38381lL = c38421lPA05.A07;
        JsonSerializer jsonSerializerA0A = A0A(abstractC90784Lo, c38381lL);
        if (jsonSerializerA0A != null) {
            return jsonSerializerA0A;
        }
        AbstractC72713Vx abstractC72713VxA02 = c38791m0.A02();
        boolean z = false;
        if (abstractC72713VxA02 == null) {
            abstractC38111kuA0G = abstractC38111ku;
        } else {
            try {
                abstractC38111kuA0G = abstractC72713VxA02.A0G(abstractC38111ku, c38791m0, c38381lL);
            } catch (C79333mP e) {
                abstractC90784Lo.A0Z(c38421lPA05, e.getMessage(), new Object[0]);
                throw C0RU.createAndThrow();
            }
        }
        if (abstractC38111kuA0G != abstractC38111ku) {
            if (abstractC38111kuA0G._class != abstractC38111ku._class) {
                c38421lPA05 = ((C63352tm) c38791m0._base._classIntrospector).A05(abstractC38111kuA0G, c38791m0, c38791m0);
            }
            z = true;
        }
        AbstractC72713Vx abstractC72713Vx = c38421lPA05.A04;
        if (abstractC72713Vx == null || (objA0i = abstractC72713Vx.A0i(c38421lPA05.A07)) == null || (interfaceC55881RrcA00 = C38421lP.A00(c38421lPA05, objA0i)) == null) {
            return A00(abstractC38111kuA0G, abstractC90784Lo, c38421lPA05, z);
        }
        AbstractC38111ku abstractC38111kuB3r = interfaceC55881RrcA00.B3r(abstractC90784Lo.A09());
        if (abstractC38111kuB3r._class != abstractC38111kuA0G._class) {
            c38421lPA05 = ((C63352tm) c38791m0._base._classIntrospector).A05(abstractC38111kuB3r, c38791m0, c38791m0);
            jsonSerializerA0A = A0A(abstractC90784Lo, c38421lPA05.A07);
            if (jsonSerializerA0A == null) {
                if (abstractC38111kuB3r._class != Object.class) {
                    jsonSerializerA0A = A00(abstractC38111kuB3r, abstractC90784Lo, c38421lPA05, true);
                }
            }
        }
        return new StdDelegatingSerializer(abstractC38111kuB3r, jsonSerializerA0A, interfaceC55881RrcA00);
    }

    @Override // p000X.C4I5
    public C39091mY A0B(C39131mx c39131mx) {
        if (this._factoryConfig == c39131mx) {
            return this;
        }
        Class<?> cls = getClass();
        if (cls == C39091mY.class) {
            return new C39091mY(c39131mx);
        }
        throw C18O.A0X("Subtype of BeanSerializerFactory (", cls.getName(), ") has not properly overridden method 'withAdditionalSerializers': cannot instantiate subtype with additional serializer definitions");
    }
}
