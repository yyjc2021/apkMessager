package p000X;

import com.fasterxml.jackson.annotation.JsonIgnoreType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer;
import com.fasterxml.jackson.databind.deser.impl.ErrorThrowingDeserializer;
import com.fasterxml.jackson.databind.deser.std.ThrowableDeserializer;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.1mL */
/* loaded from: classes2.dex */
public final class C38971mL extends C4HK implements Serializable {
    public static final long serialVersionUID = 1;
    public static final Class[] A01 = {Throwable.class};
    public static final C38971mL A00 = new C38971mL(new C39011mP());

    /* JADX WARN: Multi-variable type inference failed */
    private AbstractC54710RJq A00(C4MV c4mv, AbstractC65042x3 abstractC65042x3, C38421lP c38421lP) {
        AbstractC38111ku abstractC38111ku;
        String str;
        Object[] objArr;
        String strA04;
        AbstractC38111ku abstractC38111kuA0K;
        AbstractC38111ku abstractC38111kuA0C;
        AbstractC38111ku abstractC38111kuA0B;
        C72423Ui c72423Ui;
        C36Z c36z;
        AbstractC83613uS abstractC83613uSA0L;
        JsonDeserializer jsonDeserializerA0G;
        Object objA0b;
        Object objA0g;
        boolean z = abstractC65042x3 instanceof C57W;
        boolean z2 = abstractC65042x3 instanceof C1085257t;
        int i = -1;
        if (!(abstractC65042x3 instanceof C1084557k)) {
            if (z) {
                AbstractC38111ku abstractC38111kuA04 = abstractC65042x3.A04();
                if (abstractC38111kuA04.A0Z()) {
                    abstractC38111kuA0K = A0K(c4mv, abstractC38111kuA04, abstractC65042x3);
                    abstractC38111kuA0C = abstractC38111kuA0K.A0C();
                    abstractC38111kuA0B = abstractC38111kuA0K.A0B();
                    c72423Ui = new C72423Ui(abstractC38111kuA0K, C57z.A01, C38981mM.A00(abstractC65042x3.A06()), abstractC65042x3);
                } else {
                    Class cls = abstractC38111kuA04._class;
                    if (cls != AbstractC38141kx.class && cls != C2L6.class) {
                        abstractC38111ku = c38421lP.A05;
                        objArr = new Object[1];
                        strA04 = C38991mN.A04(abstractC38111kuA04);
                        objArr[0] = strA04;
                        str = String.format("Unsupported type for any-setter: %s -- only support `Map`s, `JsonNode` and `ObjectNode` ", objArr);
                        c4mv.A0C(abstractC38111ku, str);
                        throw C0RU.createAndThrow();
                    }
                    AbstractC38111ku abstractC38111kuA0K2 = A0K(c4mv, abstractC38111kuA04, abstractC65042x3);
                    AbstractC38111ku abstractC38111kuA0E = c4mv.A0E(AbstractC38141kx.class);
                    C72423Ui c72423Ui2 = new C72423Ui(abstractC38111kuA0K2, C57z.A01, C38981mM.A00(abstractC65042x3.A06()), abstractC65042x3);
                    JsonDeserializer jsonDeserializerA0J = c4mv.A0J(abstractC38111kuA0E);
                    C38941mF c38941mF = c4mv._config._nodeFactory;
                    C678236a c678236a = new C678236a(c72423Ui2, abstractC38111kuA0E, jsonDeserializerA0J, null, abstractC65042x3, null);
                    c678236a._nodeFactory = c38941mF;
                    c36z = c678236a;
                }
            } else {
                if (!z2) {
                    abstractC38111ku = c38421lP.A05;
                    str = String.format("Unrecognized mutator type for any-setter: %s", C38991mN.A06(abstractC65042x3.getClass()));
                    c4mv.A0C(abstractC38111ku, str);
                    throw C0RU.createAndThrow();
                }
                C1085257t c1085257t = (C1085257t) abstractC65042x3;
                AbstractC38111ku abstractC38111ku2 = c1085257t._type;
                i = c1085257t._index;
                if (abstractC38111ku2.A0Z()) {
                    abstractC38111kuA0K = A0K(c4mv, abstractC38111ku2, abstractC65042x3);
                    abstractC38111kuA0C = abstractC38111kuA0K.A0C();
                    abstractC38111kuA0B = abstractC38111kuA0K.A0B();
                    c72423Ui = new C72423Ui(abstractC38111kuA0K, C57z.A01, C38981mM.A00(abstractC65042x3.A06()), abstractC65042x3);
                } else {
                    Class cls2 = abstractC38111ku2._class;
                    if (cls2 != AbstractC38141kx.class && cls2 != C2L6.class) {
                        abstractC38111ku = c38421lP.A05;
                        objArr = new Object[1];
                        strA04 = C38991mN.A04(abstractC38111ku2);
                        objArr[0] = strA04;
                        str = String.format("Unsupported type for any-setter: %s -- only support `Map`s, `JsonNode` and `ObjectNode` ", objArr);
                        c4mv.A0C(abstractC38111ku, str);
                        throw C0RU.createAndThrow();
                    }
                    AbstractC38111ku abstractC38111kuA0K3 = A0K(c4mv, abstractC38111ku2, abstractC65042x3);
                    AbstractC38111ku abstractC38111kuA0E2 = c4mv.A0E(AbstractC38141kx.class);
                    C72423Ui c72423Ui3 = new C72423Ui(abstractC38111kuA0K3, C57z.A01, C38981mM.A00(abstractC65042x3.A06()), abstractC65042x3);
                    JsonDeserializer jsonDeserializerA0J2 = c4mv.A0J(abstractC38111kuA0E2);
                    C38941mF c38941mF2 = c4mv._config._nodeFactory;
                    C36Z c36z2 = new C36Z(c72423Ui3, abstractC38111kuA0E2, jsonDeserializerA0J2, null, abstractC65042x3, null);
                    c36z2._nodeFactory = c38941mF2;
                    c36z2._parameterIndex = i;
                    c36z = c36z2;
                }
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c36z;
        }
        AbstractC65052x4 abstractC65052x4 = (AbstractC65052x4) abstractC65042x3;
        abstractC38111kuA0C = abstractC65052x4.A0G(0);
        abstractC38111kuA0B = A0K(c4mv, abstractC65052x4.A0G(1), abstractC65042x3);
        c72423Ui = new C72423Ui(abstractC38111kuA0B, C57z.A01, C38981mM.A00(abstractC65042x3.A06()), abstractC65042x3);
        AbstractC72713Vx abstractC72713VxA02 = c4mv._config.A02();
        if ((abstractC72713VxA02 == null || (objA0g = abstractC72713VxA02.A0g(abstractC65042x3)) == null || (abstractC83613uSA0L = c4mv.A0M(objA0g)) == null) && (abstractC83613uSA0L = (AbstractC83613uS) abstractC38111kuA0C._valueHandler) == null) {
            abstractC83613uSA0L = c4mv.A0L(abstractC38111kuA0C);
        }
        AbstractC72713Vx abstractC72713VxA022 = c4mv._config.A02();
        if ((abstractC72713VxA022 != null && (objA0b = abstractC72713VxA022.A0b(abstractC65042x3)) != null && (jsonDeserializerA0G = c4mv.A0K(objA0b)) != null) || (jsonDeserializerA0G = (JsonDeserializer) abstractC38111kuA0B._valueHandler) != null) {
            jsonDeserializerA0G = c4mv.A0G(c72423Ui, abstractC38111kuA0B, jsonDeserializerA0G);
        }
        AbstractC83623uT abstractC83623uT = (AbstractC83623uT) abstractC38111kuA0B._typeHandler;
        if (z) {
            Class<LinkedHashMap> clsA05 = abstractC65042x3.A05();
            if (clsA05 == Map.class) {
                clsA05 = LinkedHashMap.class;
            }
            C90944Mj c90944MjA00 = AbstractC83693ub.A00(clsA05);
            C36X c36x = new C36X(c72423Ui, abstractC38111kuA0B, jsonDeserializerA0G, abstractC83613uSA0L, abstractC65042x3, abstractC83623uT);
            c36x._valueInstantiator = c90944MjA00;
            c36z = c36x;
        } else {
            if (!z2) {
                return new C36W(c72423Ui, abstractC38111kuA0B, jsonDeserializerA0G, abstractC83613uSA0L, abstractC65042x3, abstractC83623uT);
            }
            Class<LinkedHashMap> clsA052 = abstractC65042x3.A05();
            if (clsA052 == Map.class) {
                clsA052 = LinkedHashMap.class;
            }
            C90944Mj c90944MjA002 = AbstractC83693ub.A00(clsA052);
            C36Y c36y = new C36Y(c72423Ui, abstractC38111kuA0B, jsonDeserializerA0G, abstractC83613uSA0L, abstractC65042x3, abstractC83623uT);
            AbstractC83773um.A00(c90944MjA002, "ValueInstantiator for MapParameterAnyProperty cannot be `null`");
            c36y._valueInstantiator = c90944MjA002;
            c36y._parameterIndex = i;
            c36z = c36y;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c36z;
    }

    private AnonymousClass581 A01(C4MV c4mv, AbstractC38111ku abstractC38111ku, C38421lP c38421lP, AbstractC65082x7 abstractC65082x7) throws C4R5 {
        AbstractC65042x3 abstractC65042x3A0I = abstractC65082x7.A0I();
        if (abstractC65042x3A0I == null && (abstractC65042x3A0I = abstractC65082x7.A0G()) == null) {
            c4mv.A0h(c38421lP, abstractC65082x7, "No non-constructor mutator available", C18N.A1Z());
            throw C0RU.createAndThrow();
        }
        AbstractC38111ku abstractC38111kuA0K = A0K(c4mv, abstractC38111ku, abstractC65042x3A0I);
        AbstractC83623uT abstractC83623uT = (AbstractC83623uT) abstractC38111kuA0K._typeHandler;
        boolean z = abstractC65042x3A0I instanceof C1084557k;
        C4EZ c4ez = c38421lP.A07.A04;
        AnonymousClass581 pjz = z ? new PJZ(abstractC38111kuA0K, (C1084557k) abstractC65042x3A0I, abstractC65082x7, abstractC83623uT, c4ez) : new AnonymousClass585(abstractC38111kuA0K, (C57W) abstractC65042x3A0I, abstractC65082x7, abstractC83623uT, c4ez);
        JsonDeserializer jsonDeserializerA08 = C4HK.A08(c4mv, abstractC65042x3A0I);
        if (jsonDeserializerA08 != null || (jsonDeserializerA08 = (JsonDeserializer) abstractC38111kuA0K._valueHandler) != null) {
            pjz = pjz.A07(c4mv.A0G(pjz, abstractC38111kuA0K, jsonDeserializerA08));
        }
        C57f c57fA0B = abstractC65082x7.A0B();
        if (c57fA0B != null && c57fA0B.A00 == C0RG.A00) {
            pjz._managedReferenceName = c57fA0B.A01;
        }
        C3LL c3llA0K = abstractC65082x7.A0K();
        if (c3llA0K != null) {
            pjz._objectIdInfo = c3llA0K;
        }
        return pjz;
    }

    private AnonymousClass581 A02(C4MV c4mv, C38421lP c38421lP, AbstractC65082x7 abstractC65082x7) {
        C1084557k c1084557kA0H = abstractC65082x7.A0H();
        AbstractC38111ku abstractC38111kuA0K = A0K(c4mv, c1084557kA0H.A04(), c1084557kA0H);
        PJW pjw = new PJW(abstractC38111kuA0K, abstractC65082x7, (AbstractC83623uT) abstractC38111kuA0K._typeHandler, c38421lP.A07.A04);
        pjw._annotated = c1084557kA0H;
        pjw._getter = c1084557kA0H.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        JsonDeserializer jsonDeserializerA08 = C4HK.A08(c4mv, c1084557kA0H);
        return (jsonDeserializerA08 == null && (jsonDeserializerA08 = (JsonDeserializer) abstractC38111kuA0K._valueHandler) == null) ? pjw : pjw.A07(c4mv.A0G(pjw, abstractC38111kuA0K, jsonDeserializerA08));
    }

    public static ThrowableDeserializer A03(C4MV c4mv, C38971mL c38971mL, C38421lP c38421lP) throws C4R5 {
        AbstractC65052x4 abstractC65052x4;
        AnonymousClass581[] anonymousClass581Arr;
        AnonymousClass582 anonymousClass582 = new AnonymousClass582(c4mv, c38421lP);
        AbstractC50874OgB abstractC50874OgBA0M = c38971mL.A0M(c4mv, c38421lP);
        anonymousClass582.A02 = abstractC50874OgBA0M;
        anonymousClass582.A0A = abstractC50874OgBA0M.A0X(anonymousClass582.A0B);
        A05(c4mv, anonymousClass582, c38971mL, c38421lP);
        Map map = anonymousClass582.A0E;
        Iterator itA0u = C18O.A0u(map);
        while (true) {
            if (!itA0u.hasNext()) {
                break;
            }
            if ("setCause".equals(((AnonymousClass581) itA0u.next()).Ayn().A06())) {
                itA0u.remove();
                break;
            }
        }
        Class[] clsArr = A01;
        Map map2 = C38381lL.A01(c38421lP.A07).A00;
        if (map2 != null && (abstractC65052x4 = (AbstractC65052x4) map2.get(new C1084357i("initCause", clsArr))) != null) {
            C38921mD c38921mD = c4mv._config;
            C38981mM c38981mM = new C38981mM("cause", null);
            C38661ln c38661ln = AbstractC65082x7.A00;
            AbstractC72713Vx abstractC72713VxA02 = c38921mD.A02();
            C36r c36r = new C36r();
            c36r.A01 = abstractC72713VxA02;
            c36r.A04 = abstractC65052x4;
            c36r.A03 = c38981mM;
            c36r.A02 = C57z.A01;
            c36r.A00 = c38661ln;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass581 anonymousClass581A01 = c38971mL.A01(c4mv, abstractC65052x4.A0G(0), c38421lP, c36r);
            Object objPut = map.put(anonymousClass581A01._propName._simpleName, anonymousClass581A01);
            if (objPut != null && (anonymousClass581Arr = anonymousClass582.A0A) != null) {
                int length = anonymousClass581Arr.length;
                for (int i = 0; i < length; i++) {
                    if (anonymousClass581Arr[i] == objPut) {
                        anonymousClass581Arr[i] = anonymousClass581A01;
                    }
                }
            }
        }
        AbstractC39031mR[] abstractC39031mRArr = c38971mL._factoryConfig._modifiers;
        if (abstractC39031mRArr.length > 0) {
            C83023t7 c83023t7 = new C83023t7(abstractC39031mRArr);
            if (c83023t7.hasNext()) {
                c83023t7.next();
                throw AnonymousClass001.A0R("updateBuilder");
            }
        }
        ThrowableDeserializer throwableDeserializer = new ThrowableDeserializer(anonymousClass582.A04(), null);
        throwableDeserializer._vanillaProcessing = false;
        AbstractC39031mR[] abstractC39031mRArr2 = c38971mL._factoryConfig._modifiers;
        if (abstractC39031mRArr2.length > 0) {
            C83023t7 c83023t72 = new C83023t7(abstractC39031mRArr2);
            if (c83023t72.hasNext()) {
                c83023t72.next();
                throw AnonymousClass001.A0R("modifyDeserializer");
            }
        }
        return throwableDeserializer;
    }

    public static void A04(C4MV c4mv, AnonymousClass582 anonymousClass582, C38971mL c38971mL, C38421lP c38421lP) throws C4R5 {
        ArrayList arrayListA0t = null;
        HashSet hashSetA0x = null;
        for (AbstractC65082x7 abstractC65082x7 : C38421lP.A01(c38421lP)) {
            C57f c57fA0B = abstractC65082x7.A0B();
            if (c57fA0B != null && c57fA0B.A00 == C0RG.A01) {
                String str = c57fA0B.A01;
                if (arrayListA0t == null) {
                    arrayListA0t = AnonymousClass001.A0t();
                    hashSetA0x = AnonymousClass001.A0x();
                    hashSetA0x.add(str);
                } else if (!hashSetA0x.add(str)) {
                    C39001mO[] c39001mOArr = C38991mN.A01;
                    throw AbstractC10760Rg.A04("Multiple back-reference properties with name ", str == null ? "[null]" : C38991mN.A09(str));
                }
                arrayListA0t.add(abstractC65082x7);
            }
        }
        if (arrayListA0t != null) {
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                AbstractC65082x7 abstractC65082x72 = (AbstractC65082x7) it.next();
                C57f c57fA0B2 = abstractC65082x72.A0B();
                String str2 = c57fA0B2 == null ? null : c57fA0B2.A01;
                AnonymousClass581 anonymousClass581A01 = c38971mL.A01(c4mv, abstractC65082x72.A0C(), c38421lP, abstractC65082x72);
                if (anonymousClass582.A05 == null) {
                    anonymousClass582.A05 = new HashMap(4);
                }
                C38921mD c38921mD = anonymousClass582.A0B;
                if (c38921mD.A07()) {
                    try {
                        anonymousClass581A01.A0N(c38921mD);
                    } catch (IllegalArgumentException e) {
                        AnonymousClass582.A01(anonymousClass582, e);
                        throw C0RU.createAndThrow();
                    }
                }
                anonymousClass582.A05.put(str2, anonymousClass581A01);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:281:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x0290 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0292 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:477:0x022f A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v127, types: [X.3Vx] */
    /* JADX WARN: Type inference failed for: r16v0, types: [X.582] */
    /* JADX WARN: Type inference failed for: r17v0, types: [X.1mL, X.4HK] */
    /* JADX WARN: Type inference failed for: r2v16, types: [X.2x3] */
    /* JADX WARN: Type inference failed for: r2v17, types: [X.2x3, X.3K1] */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.2x3, X.3K1] */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.2x4, X.57k] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A05(C4MV c4mv, AnonymousClass582 anonymousClass582, C38971mL c38971mL, C38421lP c38421lP) throws C4R5 {
        Set setEmptySet;
        Set set;
        C61082po c61082po;
        Set setEmptySet2;
        ?? Ayn;
        Object[] objArrA1b;
        String str;
        EnumC38841m5 enumC38841m5;
        C38921mD c38921mD;
        AnonymousClass581 anonymousClass581A02;
        AbstractC38111ku abstractC38111kuA04;
        Class clsA0L;
        JsonIgnoreType jsonIgnoreType;
        AbstractC38111ku abstractC38111ku = c38421lP.A05;
        AnonymousClass581[] anonymousClass581ArrA0X = !abstractC38111ku.A0V() ? anonymousClass582.A02.A0X(c4mv._config) : null;
        boolean z = anonymousClass581ArrA0X != null;
        C38921mD c38921mD2 = c4mv._config;
        Class cls = abstractC38111ku._class;
        C38381lL c38381lL = c38421lP.A07;
        C83743ui c83743uiA0A = c38921mD2.A0A(c38381lL, cls);
        if (c83743uiA0A != null) {
            anonymousClass582.A09 = c83743uiA0A._ignoreUnknown;
            setEmptySet = c83743uiA0A._allowSetters ? Collections.emptySet() : c83743uiA0A._ignored;
            for (Object obj : setEmptySet) {
                HashSet hashSetA0x = anonymousClass582.A06;
                if (hashSetA0x == null) {
                    hashSetA0x = AnonymousClass001.A0x();
                    anonymousClass582.A06 = hashSetA0x;
                }
                hashSetA0x.add(obj);
            }
        } else {
            setEmptySet = Collections.emptySet();
        }
        AbstractC72713Vx abstractC72713VxA02 = c4mv._config.A02();
        if (abstractC72713VxA02 == null) {
            set = null;
        } else {
            set = abstractC72713VxA02.A0A(c38381lL)._included;
            if (set != null) {
                for (Object obj2 : set) {
                    HashSet hashSetA0x2 = anonymousClass582.A07;
                    if (hashSetA0x2 == null) {
                        hashSetA0x2 = AnonymousClass001.A0x();
                        anonymousClass582.A07 = hashSetA0x2;
                    }
                    hashSetA0x2.add(obj2);
                }
            }
        }
        if (anonymousClass581ArrA0X != null) {
            for (AnonymousClass581 anonymousClass581 : anonymousClass581ArrA0X) {
                Ayn = anonymousClass581.Ayn();
                if (Ayn != 0 && Boolean.TRUE.equals(c4mv._config.A02().A0V(Ayn))) {
                    break;
                }
            }
            c61082po = c38421lP.A08;
            if (c61082po == null) {
                setEmptySet2 = Collections.emptySet();
                if (setEmptySet2 != null) {
                    for (Object obj3 : setEmptySet2) {
                        HashSet hashSetA0x3 = anonymousClass582.A06;
                        if (hashSetA0x3 == null) {
                            hashSetA0x3 = AnonymousClass001.A0x();
                            anonymousClass582.A06 = hashSetA0x3;
                        }
                        hashSetA0x3.add(obj3);
                    }
                }
                enumC38841m5 = EnumC38841m5.A0U;
                c38921mD = c4mv._config;
                if (c38921mD.A09(enumC38841m5)) {
                    boolean z2 = c38921mD.A09(EnumC38841m5.A0B);
                    List<AbstractC65082x7> listA01 = C38421lP.A01(c38421lP);
                    ArrayList arrayList = new ArrayList(Math.max(4, listA01.size()));
                    HashMap map = new HashMap();
                    for (AbstractC65082x7 abstractC65082x7 : listA01) {
                        String strA0M = abstractC65082x7.A0M();
                        if (!AnonymousClass583.A01(strA0M, setEmptySet, set)) {
                            if (!abstractC65082x7.A0P() && (clsA0L = abstractC65082x7.A0L()) != null) {
                                C38921mD c38921mD3 = c4mv._config;
                                Boolean boolValueOf = (Boolean) map.get(clsA0L);
                                if (boolValueOf == null) {
                                    if (clsA0L == String.class || clsA0L.isPrimitive()) {
                                        boolValueOf = Boolean.FALSE;
                                        map.put(clsA0L, boolValueOf);
                                    } else {
                                        boolValueOf = (c38921mD3._configOverrides._overrides == null ? C48W.A01 : c38921mD3.A03(clsA0L))._isIgnoredType;
                                        if (boolValueOf == null) {
                                            C38421lP c38421lPA05 = c38921mD3.A05(c38921mD3._base._typeFactory.A0A(clsA0L));
                                            AbstractC72713Vx abstractC72713VxA022 = c38921mD3.A02();
                                            C38381lL c38381lL2 = c38421lPA05.A07;
                                            if (!(abstractC72713VxA022 instanceof C38001kZ) || (jsonIgnoreType = (JsonIgnoreType) c38381lL2.A07(JsonIgnoreType.class)) == null || (boolValueOf = Boolean.valueOf(jsonIgnoreType.value())) == null) {
                                            }
                                        }
                                        map.put(clsA0L, boolValueOf);
                                    }
                                }
                                if (boolValueOf.booleanValue()) {
                                    HashSet hashSetA0x4 = anonymousClass582.A06;
                                    if (hashSetA0x4 == null) {
                                        hashSetA0x4 = AnonymousClass001.A0x();
                                        anonymousClass582.A06 = hashSetA0x4;
                                    }
                                    hashSetA0x4.add(strA0M);
                                }
                            }
                            arrayList.add(abstractC65082x7);
                        }
                    }
                    AbstractC39031mR[] abstractC39031mRArr = c38971mL._factoryConfig._modifiers;
                    if (abstractC39031mRArr.length > 0) {
                        C83023t7 c83023t7 = new C83023t7(abstractC39031mRArr);
                        if (c83023t7.hasNext()) {
                            c83023t7.next();
                            throw AnonymousClass001.A0R("updateProperties");
                        }
                    }
                    Iterator it = arrayList.iterator();
                    loop3: while (it.hasNext()) {
                        AbstractC65082x7 abstractC65082x72 = (AbstractC65082x7) it.next();
                        if (abstractC65082x72.A0R()) {
                            abstractC38111kuA04 = abstractC65082x72.A0I().A0G(0);
                        } else if (abstractC65082x72.A0Q()) {
                            abstractC38111kuA04 = abstractC65082x72.A0G().A04();
                        } else {
                            C1084557k c1084557kA0H = abstractC65082x72.A0H();
                            if (c1084557kA0H == null) {
                                anonymousClass581A02 = null;
                                if (z && abstractC65082x72.A0P()) {
                                    String strA0M2 = abstractC65082x72.A0M();
                                    int length = anonymousClass581ArrA0X.length;
                                    int i = 0;
                                    while (true) {
                                        if (i >= length) {
                                            break loop3;
                                        }
                                        AnonymousClass581 anonymousClass5812 = anonymousClass581ArrA0X[i];
                                        if (strA0M2.equals(anonymousClass5812._propName._simpleName) && (anonymousClass5812 instanceof PJa)) {
                                            PJa pJa = (PJa) anonymousClass5812;
                                            if (pJa != null) {
                                                if (anonymousClass581A02 != null) {
                                                    pJa._fallbackSetter = anonymousClass581A02;
                                                }
                                                Class[] clsArrA0U = abstractC65082x72.A0U();
                                                pJa._viewMatcher = (clsArrA0U == null && (clsArrA0U = c38421lP.A05()) == null) ? null : TsK.A00(clsArrA0U);
                                                anonymousClass582.A06(pJa);
                                            }
                                        } else {
                                            i++;
                                        }
                                    }
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    for (AnonymousClass581 anonymousClass5813 : anonymousClass581ArrA0X) {
                                        arrayListA0t.add(anonymousClass5813._propName._simpleName);
                                    }
                                    C39001mO[] c39001mOArr = C38991mN.A01;
                                    c4mv.A0h(c38421lP, abstractC65082x72, "Could not find creator property with name %s (known Creator properties: %s)", strA0M2 == null ? "[null]" : C38991mN.A09(strA0M2), arrayListA0t);
                                } else if (anonymousClass581A02 != null) {
                                    Class[] clsArrA0U2 = abstractC65082x72.A0U();
                                    anonymousClass581A02._viewMatcher = (clsArrA0U2 == null && (clsArrA0U2 = c38421lP.A05()) == null) ? null : TsK.A00(clsArrA0U2);
                                    anonymousClass582.A06(anonymousClass581A02);
                                }
                            } else if (z2) {
                                Class<?> returnType = c1084557kA0H.A00.getReturnType();
                                if (Collection.class.isAssignableFrom(returnType) || Map.class.isAssignableFrom(returnType)) {
                                    if (!AnonymousClass583.A01(abstractC65082x72.A0M(), anonymousClass582.A06, anonymousClass582.A07)) {
                                        anonymousClass581A02 = c38971mL.A02(c4mv, c38421lP, abstractC65082x72);
                                    }
                                } else if (abstractC65082x72.A0P() || abstractC65082x72.A0D().A00 == null) {
                                }
                                if (z) {
                                }
                                if (anonymousClass581A02 != null) {
                                }
                            }
                        }
                        anonymousClass581A02 = c38971mL.A01(c4mv, abstractC38111kuA04, c38421lP, abstractC65082x72);
                        if (z) {
                        }
                        if (anonymousClass581A02 != null) {
                        }
                    }
                    return;
                }
            } else {
                if (!c61082po.A0B) {
                    C61082po.A03(c61082po);
                }
                LinkedList linkedList = c61082po.A07;
                if (linkedList == null) {
                    if (!c61082po.A0B) {
                        C61082po.A03(c61082po);
                    }
                    LinkedList linkedList2 = c61082po.A06;
                    if (linkedList2 != null) {
                        if (linkedList2.size() > 1) {
                            objArrA1b = C18P.A1b(linkedList2);
                            str = "Multiple 'any-setter' fields defined (%s vs %s)";
                            C61082po.A04(c61082po, str, objArrA1b);
                        } else {
                            Ayn = (AbstractC65042x3) linkedList2.getFirst();
                            if (Ayn != 0) {
                                Class clsA05 = Ayn.A05();
                                if (!Map.class.isAssignableFrom(clsA05) && !AbstractC38141kx.class.isAssignableFrom(clsA05)) {
                                    throw C18O.A0T("Invalid 'any-setter' annotation on field '%s': type is not instance of `java.util.Map` or `JsonNode`", new Object[]{Ayn.A06()});
                                }
                                AbstractC54710RJq abstractC54710RJqA00 = c38971mL.A00(c4mv, Ayn, c38421lP);
                                if (anonymousClass582.A01 == null) {
                                    throw AnonymousClass001.A0P("_anySetter already set to non-null");
                                }
                                anonymousClass582.A01 = abstractC54710RJqA00;
                                enumC38841m5 = EnumC38841m5.A0U;
                                c38921mD = c4mv._config;
                                if (c38921mD.A09(enumC38841m5)) {
                                }
                            }
                        }
                    }
                    setEmptySet2 = c61082po.A01;
                    if (setEmptySet2 == null) {
                    }
                    if (setEmptySet2 != null) {
                    }
                    enumC38841m5 = EnumC38841m5.A0U;
                    c38921mD = c4mv._config;
                    if (c38921mD.A09(enumC38841m5)) {
                    }
                } else if (linkedList.size() > 1) {
                    objArrA1b = C18P.A1b(linkedList);
                    str = "Multiple 'any-setter' methods defined (%s vs %s)";
                    C61082po.A04(c61082po, str, objArrA1b);
                } else {
                    Ayn = (C1084557k) linkedList.getFirst();
                    if (Ayn != 0) {
                        Class clsA0I = Ayn.A0I(0);
                        if (clsA0I != String.class && clsA0I != Object.class) {
                            throw C18O.A0T("Invalid 'any-setter' annotation on method '%s()': first argument not of type String or Object, but %s", new Object[]{Ayn.A00.getName(), clsA0I.getName()});
                        }
                    }
                    AbstractC54710RJq abstractC54710RJqA002 = c38971mL.A00(c4mv, Ayn, c38421lP);
                    if (anonymousClass582.A01 == null) {
                    }
                }
            }
        } else {
            c61082po = c38421lP.A08;
            if (c61082po == null) {
            }
        }
        throw C0RU.createAndThrow();
    }

    public static void A06(C4MV c4mv, AnonymousClass582 anonymousClass582, C38421lP c38421lP) {
        AbstractC38111ku abstractC38111ku;
        C4XP c4xpA06;
        AnonymousClass581 anonymousClass581;
        C3LL c3ll = c38421lP.A00;
        if (c3ll != null) {
            Class cls = c3ll.A01;
            InterfaceC55557RkQ interfaceC55557RkQA07 = c4mv.A07(c3ll);
            if (cls == AbstractC51866P7h.class) {
                C38981mM c38981mM = c3ll.A00;
                anonymousClass581 = (AnonymousClass581) anonymousClass582.A0E.get(c38981mM._simpleName);
                if (anonymousClass581 == null) {
                    throw C18O.A0T(AbstractC50862Ofx.A00(58), new Object[]{C38991mN.A04(c38421lP.A05), C38991mN.A09(c38981mM._simpleName)});
                }
                abstractC38111ku = anonymousClass581._type;
                c4xpA06 = new C51865P7g(c3ll.A03);
            } else {
                abstractC38111ku = C38101kt.A06(c4mv.A0E(cls), C4XP.class)[0];
                c4xpA06 = c4mv.A06(c3ll);
                anonymousClass581 = null;
            }
            anonymousClass582.A03 = C54706RJl.A00(c4xpA06, interfaceC55557RkQA07, abstractC38111ku, c4mv.A0J(abstractC38111ku), c3ll.A00, anonymousClass581);
        }
    }

    public static void A07(AnonymousClass582 anonymousClass582, C38421lP c38421lP) {
        Map mapEmptyMap;
        C61082po c61082po = c38421lP.A08;
        if (c61082po != null) {
            if (!c61082po.A0B) {
                C61082po.A03(c61082po);
            }
            mapEmptyMap = c61082po.A02;
        } else {
            mapEmptyMap = Collections.emptyMap();
        }
        if (mapEmptyMap != null) {
            Iterator itA12 = AnonymousClass001.A12(mapEmptyMap);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                AbstractC65042x3 abstractC65042x3 = (AbstractC65042x3) entryA13.getValue();
                anonymousClass582.A05(abstractC65042x3.A04(), C38981mM.A00(abstractC65042x3.A06()), abstractC65042x3, entryA13.getKey());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x01e8  */
    @Override // p000X.AbstractC70223Jy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonDeserializer A0E(C4MV c4mv, AbstractC38111ku abstractC38111ku, Class cls) throws C4R5 {
        AbstractC38111ku abstractC38111kuA0E;
        C3BB c3bbA0J;
        Map map;
        C1084557k c1084557k;
        AbstractC39031mR[] abstractC39031mRArr;
        C4MV c4mv2;
        AbstractC38111ku abstractC38111ku2;
        Object[] objArr;
        String str;
        int length;
        int i;
        boolean zA09;
        C54706RJl c54706RJl;
        BuilderBasedDeserializer builderBasedDeserializer;
        AbstractC72713Vx abstractC72713VxA02;
        C3BB c3bbA0J2;
        if (c4mv._config.A09(EnumC38841m5.A0J)) {
            C38101kt c38101ktA09 = c4mv.A09();
            abstractC38111kuA0E = C38101kt.A00(c38101ktA09.A08(null, abstractC38111ku.A0P(), cls), c38101ktA09);
        } else {
            abstractC38111kuA0E = c4mv.A0E(cls);
        }
        C38921mD c38921mD = c4mv._config;
        C38381lL c38381lLA00 = C83133tJ.A00(abstractC38111kuA0E, c38921mD, c38921mD);
        C38341lH c38341lH = (C38341lH) c38921mD._base._accessorNaming;
        C38421lP c38421lP = new C38421lP(new C61082po(abstractC38111kuA0E, c38921mD, new C83153tL(c38921mD, c38381lLA00, (!c38921mD.A08() || (abstractC72713VxA02 = c38921mD.A02()) == null || (c3bbA0J2 = abstractC72713VxA02.A0J(c38381lLA00)) == null) ? c38341lH._withPrefix : c3bbA0J2.A01, c38341lH._getterPrefix, c38341lH._isGetterPrefix), c38381lLA00, false));
        try {
            AbstractC50874OgB abstractC50874OgBA0M = A0M(c4mv, c38421lP);
            C38921mD c38921mD2 = c4mv._config;
            AnonymousClass582 anonymousClass582 = new AnonymousClass582(c4mv, c38421lP);
            anonymousClass582.A02 = abstractC50874OgBA0M;
            C38921mD c38921mD3 = anonymousClass582.A0B;
            anonymousClass582.A0A = abstractC50874OgBA0M.A0X(c38921mD3);
            A05(c4mv, anonymousClass582, this, c38421lP);
            A06(c4mv, anonymousClass582, c38421lP);
            A04(c4mv, anonymousClass582, this, c38421lP);
            A07(anonymousClass582, c38421lP);
            AbstractC72713Vx abstractC72713Vx = c38421lP.A04;
            if (abstractC72713Vx == null) {
                c3bbA0J = null;
            } else {
                c3bbA0J = abstractC72713Vx.A0J(c38421lP.A07);
                String str2 = c3bbA0J != null ? c3bbA0J.A00 : "build";
                map = C38381lL.A01(c38421lP.A07).A00;
                if (map != null) {
                    c1084557k = null;
                } else {
                    c1084557k = (C1084557k) map.get(new C1084357i(str2, null));
                    if (c1084557k != null && c38921mD2.A07()) {
                        C38991mN.A0J(c1084557k.A00, c38921mD2.A09(EnumC38841m5.A0L));
                    }
                }
                anonymousClass582.A04 = c1084557k;
                anonymousClass582.A00 = c3bbA0J;
                abstractC39031mRArr = this._factoryConfig._modifiers;
                if (abstractC39031mRArr.length > 0) {
                    C83023t7 c83023t7 = new C83023t7(abstractC39031mRArr);
                    if (c83023t7.hasNext()) {
                        c83023t7.next();
                        throw AnonymousClass001.A0R("updateBuilder");
                    }
                }
                boolean z = true;
                if (c1084557k != null) {
                    if (!str2.isEmpty()) {
                        c4mv2 = anonymousClass582.A0C;
                        abstractC38111ku2 = anonymousClass582.A0D.A05;
                        objArr = new Object[]{C38991mN.A04(abstractC38111ku2), str2};
                        str = "Builder class %s does not have build method (name: '%s')";
                        c4mv2.A0C(abstractC38111ku2, String.format(str, objArr));
                        throw C0RU.createAndThrow();
                    }
                    Collection collectionValues = anonymousClass582.A0E.values();
                    AnonymousClass582.A02(anonymousClass582, collectionValues);
                    Map mapA00 = AnonymousClass582.A00(anonymousClass582, collectionValues);
                    C38421lP c38421lP2 = anonymousClass582.A0D;
                    Boolean boolA01 = c38421lP2.A02().A01(AnonymousClass588.A00);
                    AnonymousClass589 anonymousClass589 = new AnonymousClass589(collectionValues, c38921mD3._base._locale, mapA00, boolA01 != null ? c38921mD3.A09(EnumC38841m5.A02) : boolA01.booleanValue());
                    Object[] objArr2 = anonymousClass589._hashArea;
                    length = objArr2.length;
                    int i2 = 0;
                    for (i = 1; i < length; i += 2) {
                        AnonymousClass581 anonymousClass581 = (AnonymousClass581) objArr2[i];
                        if (anonymousClass581 != null) {
                            anonymousClass581.A0L(i2);
                            i2++;
                        }
                    }
                    zA09 = c38921mD3.A09(EnumC38841m5.A0G);
                    boolean z2 = !zA09;
                    if (zA09) {
                        z = z2;
                    } else {
                        Iterator it = collectionValues.iterator();
                        while (it.hasNext()) {
                            if (((AnonymousClass581) it.next()).A0S()) {
                                break;
                            }
                        }
                        z = z2;
                    }
                    c54706RJl = anonymousClass582.A03;
                    if (c54706RJl != null) {
                        anonymousClass589 = anonymousClass589.A03(new PJX(C57z.A02, c54706RJl));
                    }
                    builderBasedDeserializer = new BuilderBasedDeserializer(anonymousClass582, anonymousClass589, c38421lP2, anonymousClass582.A05, anonymousClass582.A06, anonymousClass582.A07, anonymousClass582.A09, z);
                    builderBasedDeserializer._targetType = abstractC38111ku;
                    builderBasedDeserializer._buildMethod = anonymousClass582.A04;
                    if (builderBasedDeserializer._objectIdReader == null) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Cannot use Object Id with Builder-based deserialization (type ");
                        sbA0k.append(c38421lP2.A05);
                        throw AnonymousClass001.A0M(")", sbA0k);
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC39031mR[] abstractC39031mRArr2 = this._factoryConfig._modifiers;
                    if (abstractC39031mRArr2.length > 0) {
                        C83023t7 c83023t72 = new C83023t7(abstractC39031mRArr2);
                        if (c83023t72.hasNext()) {
                            c83023t72.next();
                            throw AnonymousClass001.A0R("modifyDeserializer");
                        }
                    }
                    return builderBasedDeserializer;
                }
                Class<?> returnType = c1084557k.A00.getReturnType();
                Class<?> cls2 = abstractC38111ku._class;
                if (returnType != cls2 && !returnType.isAssignableFrom(cls2) && !cls2.isAssignableFrom(returnType)) {
                    c4mv2 = anonymousClass582.A0C;
                    abstractC38111ku2 = anonymousClass582.A0D.A05;
                    objArr = new Object[]{anonymousClass582.A04.A0C(), C38991mN.A08(returnType), C38991mN.A04(abstractC38111ku)};
                    str = "Build method `%s` has wrong return type (%s), not compatible with POJO type (%s)";
                    c4mv2.A0C(abstractC38111ku2, String.format(str, objArr));
                    throw C0RU.createAndThrow();
                }
                Collection collectionValues2 = anonymousClass582.A0E.values();
                AnonymousClass582.A02(anonymousClass582, collectionValues2);
                Map mapA002 = AnonymousClass582.A00(anonymousClass582, collectionValues2);
                C38421lP c38421lP22 = anonymousClass582.A0D;
                Boolean boolA012 = c38421lP22.A02().A01(AnonymousClass588.A00);
                AnonymousClass589 anonymousClass5892 = new AnonymousClass589(collectionValues2, c38921mD3._base._locale, mapA002, boolA012 != null ? c38921mD3.A09(EnumC38841m5.A02) : boolA012.booleanValue());
                Object[] objArr22 = anonymousClass5892._hashArea;
                length = objArr22.length;
                int i22 = 0;
                while (i < length) {
                }
                zA09 = c38921mD3.A09(EnumC38841m5.A0G);
                boolean z22 = !zA09;
                if (zA09) {
                }
                c54706RJl = anonymousClass582.A03;
                if (c54706RJl != null) {
                }
                builderBasedDeserializer = new BuilderBasedDeserializer(anonymousClass582, anonymousClass5892, c38421lP22, anonymousClass582.A05, anonymousClass582.A06, anonymousClass582.A07, anonymousClass582.A09, z);
                builderBasedDeserializer._targetType = abstractC38111ku;
                builderBasedDeserializer._buildMethod = anonymousClass582.A04;
                if (builderBasedDeserializer._objectIdReader == null) {
                }
            }
            map = C38381lL.A01(c38421lP.A07).A00;
            if (map != null) {
            }
            anonymousClass582.A04 = c1084557k;
            anonymousClass582.A00 = c3bbA0J;
            abstractC39031mRArr = this._factoryConfig._modifiers;
            if (abstractC39031mRArr.length > 0) {
            }
            boolean z3 = true;
            if (c1084557k != null) {
            }
        } catch (IllegalArgumentException e) {
            throw new C4R5(c4mv.A00, c38421lP, null, C38991mN.A0A(e));
        } catch (NoClassDefFoundError e2) {
            ErrorThrowingDeserializer errorThrowingDeserializer = new ErrorThrowingDeserializer();
            errorThrowingDeserializer.A00 = e2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return errorThrowingDeserializer;
        }
    }

    @Override // p000X.C4HK
    public C38971mL A0L(C39011mP c39011mP) {
        if (this._factoryConfig == c39011mP) {
            return this;
        }
        C38991mN.A0G(C38971mL.class, this, "withConfig");
        return new C38971mL(c39011mP);
    }
}
