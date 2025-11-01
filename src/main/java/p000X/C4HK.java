package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.AbstractDeserializer;
import com.fasterxml.jackson.databind.deser.std.ArrayBlockingQueueDeserializer;
import com.fasterxml.jackson.databind.deser.std.CollectionDeserializer;
import com.fasterxml.jackson.databind.deser.std.EnumDeserializer;
import com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer;
import com.fasterxml.jackson.databind.deser.std.FactoryBasedEnumDeserializer;
import com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer;
import com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers;
import com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer;
import com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer;
import com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer;
import com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder;
import java.io.Serializable;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import redex.C$StoreFenceHelper;

/* renamed from: X.4HK */
/* loaded from: classes3.dex */
public abstract class C4HK extends AbstractC70223Jy implements Serializable {
    public final C39011mP _factoryConfig;

    static {
        C38981mM c38981mM = C38981mM.A00;
        C39001mO[] c39001mOArr = C38991mN.A01;
    }

    public C4HK(C39011mP c39011mP) {
        this._factoryConfig = c39011mP;
    }

    public static JsonDeserializer A08(C4MV c4mv, C3K1 c3k1) {
        Object objA0e;
        AbstractC72713Vx abstractC72713VxA02 = c4mv._config.A02();
        if (abstractC72713VxA02 == null || (objA0e = abstractC72713VxA02.A0e(c3k1)) == null) {
            return null;
        }
        return c4mv.A0K(objA0e);
    }

    public static AbstractC83613uS A09(C4MV c4mv, AbstractC38111ku abstractC38111ku, C4HK c4hk) {
        JsonDeserializer jsonDeserializerA08;
        EnumC1085057r enumC1085057rA06;
        Object objA0g;
        AbstractC83613uS abstractC83613uSA0M;
        C38921mD c38921mD = c4mv._config;
        Class<?> cls = abstractC38111ku._class;
        C38421lP c38421lPA04 = c38921mD._base._classIntrospector.A04(c38921mD, abstractC38111ku, c38921mD);
        C38381lL c38381lL = c38421lPA04.A07;
        AbstractC72713Vx abstractC72713VxA02 = c4mv._config.A02();
        if (abstractC72713VxA02 != null && (objA0g = abstractC72713VxA02.A0g(c38381lL)) != null && (abstractC83613uSA0M = c4mv.A0M(objA0g)) != null) {
            return abstractC83613uSA0M;
        }
        C83023t7 c83023t7 = new C83023t7(c4hk._factoryConfig._additionalDeserializers);
        while (true) {
            if (c83023t7.hasNext()) {
                jsonDeserializerA08 = ((InterfaceC39021mQ) c83023t7.next()).AUI(cls);
                if (jsonDeserializerA08 != null) {
                    break;
                }
            } else {
                jsonDeserializerA08 = A08(c4mv, c38381lL);
                if (jsonDeserializerA08 == null) {
                    C4XS c4xsA0C = A0C(c38921mD, c38421lPA04);
                    C92504Ul.A00(c38921mD.A02().A0k(c38381lL), c38921mD.A07());
                    C4XS c4xsA00 = C4XS.A00(c38921mD, c38381lL);
                    AbstractC72713Vx abstractC72713VxA022 = c38921mD.A02();
                    boolean zA09 = c38921mD.A09(EnumC38841m5.A01);
                    Class cls2 = c38381lL.A05;
                    Enum[] enumArrA02 = C4XS.A02(cls2);
                    HashMap mapA0w = AnonymousClass001.A0w();
                    int length = enumArrA02.length;
                    while (true) {
                        length--;
                        if (length < 0) {
                            break;
                        }
                        mapA0w.put(String.valueOf(length), enumArrA02[length]);
                    }
                    C4XS c4xs = new C4XS(cls2, abstractC72713VxA022 != null ? abstractC72713VxA022.A0Y(c38381lL, enumArrA02) : null, mapA0w, enumArrA02, zA09, false);
                    for (C1084557k c1084557k : c38421lPA04.A04()) {
                        AbstractC72713Vx abstractC72713VxA023 = c38921mD.A02();
                        if (abstractC72713VxA023 != null && (enumC1085057rA06 = abstractC72713VxA023.A06(c1084557k)) != null && enumC1085057rA06 != EnumC1085057r.DISABLED) {
                            if (c1084557k.A0F() == 1) {
                                Method method = c1084557k.A00;
                                if (method.getReturnType().isAssignableFrom(cls)) {
                                    if (c1084557k.A0I(0) == String.class) {
                                        if (c38921mD.A07()) {
                                            C38991mN.A0J(method, c4mv._config.A09(EnumC38841m5.A0L));
                                        }
                                        return new C91964Rd(c1084557k, c4xsA0C, c4xsA00, c4xs);
                                    }
                                }
                            }
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Unsuitable method (");
                            sbA0k.append(c1084557k);
                            C18P.A1G(cls, ") decorated with @JsonCreator (for Enum type ", sbA0k);
                            throw AnonymousClass001.A0M(")", sbA0k);
                        }
                    }
                    return new C91964Rd(null, c4xsA0C, c4xsA00, c4xs);
                }
            }
        }
        Class cls3 = abstractC38111ku._class;
        C4RC c4rc = new C4RC();
        c4rc._keyClass = cls3;
        c4rc._delegate = jsonDeserializerA08;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4rc;
    }

    private AnonymousClass581 A0A(C72703Vw c72703Vw, C4MV c4mv, C38981mM c38981mM, C1085257t c1085257t, C38421lP c38421lP, int i) {
        EnumC38691lq enumC38691lq;
        C38921mD c38921mD = c4mv._config;
        AbstractC72713Vx abstractC72713VxA02 = c38921mD.A02();
        C57z c57zA00 = abstractC72713VxA02 == null ? C57z.A03 : C57z.A00(abstractC72713VxA02.A0W(c1085257t), abstractC72713VxA02.A0a(c1085257t), abstractC72713VxA02.A0p(c1085257t), abstractC72713VxA02.A0o(c1085257t));
        AbstractC38111ku abstractC38111kuA0K = A0K(c4mv, c1085257t._type, c1085257t);
        AbstractC83623uT abstractC83623uTA0J = (AbstractC83623uT) abstractC38111kuA0K._typeHandler;
        if (abstractC83623uTA0J == null) {
            abstractC83623uTA0J = A0J(c38921mD, abstractC38111kuA0K);
        }
        AbstractC72713Vx abstractC72713VxA022 = c38921mD.A02();
        EnumC38691lq enumC38691lq2 = null;
        if (abstractC72713VxA022 != null) {
            C38681lp c38681lpA0C = abstractC72713VxA022.A0C(c1085257t);
            enumC38691lq2 = c38681lpA0C._nulls;
            EnumC38691lq enumC38691lq3 = EnumC38691lq.DEFAULT;
            if (enumC38691lq2 == enumC38691lq3) {
                enumC38691lq2 = null;
            }
            enumC38691lq = c38681lpA0C._contentNulls;
            if (enumC38691lq == enumC38691lq3) {
                enumC38691lq = null;
            }
        } else {
            enumC38691lq = null;
        }
        C38681lp c38681lp = c38921mD.A03(abstractC38111kuA0K._class)._setterInfo;
        if (c38681lp != null) {
            if (enumC38691lq2 == null && (enumC38691lq2 = c38681lp._nulls) == EnumC38691lq.DEFAULT) {
                enumC38691lq2 = null;
            }
            if (enumC38691lq == null && (enumC38691lq = c38681lp._contentNulls) == EnumC38691lq.DEFAULT) {
                enumC38691lq = null;
            }
        }
        C38681lp c38681lp2 = c38921mD._configOverrides._defaultSetterInfo;
        if (enumC38691lq2 == null && (enumC38691lq2 = c38681lp2._nulls) == EnumC38691lq.DEFAULT) {
            enumC38691lq2 = null;
        }
        if (enumC38691lq == null && (enumC38691lq = c38681lp2._contentNulls) == EnumC38691lq.DEFAULT) {
            enumC38691lq = null;
        }
        if (enumC38691lq2 != null || enumC38691lq != null) {
            c57zA00 = c57zA00.A01(enumC38691lq2, enumC38691lq);
        }
        PJa pJa = new PJa(abstractC38111kuA0K, c57zA00, c38981mM, abstractC83623uTA0J, c38421lP.A07.A04);
        pJa._annotated = c1085257t;
        pJa._creatorIndex = i;
        pJa._injectableValue = c72703Vw;
        pJa._fallbackSetter = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        JsonDeserializer jsonDeserializerA08 = A08(c4mv, c1085257t);
        return (jsonDeserializerA08 == null && (jsonDeserializerA08 = (JsonDeserializer) abstractC38111kuA0K._valueHandler) == null) ? pJa : pJa.A07(c4mv.A0G(pJa, abstractC38111kuA0K, jsonDeserializerA08));
    }

    /* JADX WARN: Removed duplicated region for block: B:199:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0155 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C83763ul A0B(C4MV c4mv, C38421lP c38421lP) throws C4R5 {
        C57R c57r;
        List listEmptyList;
        Iterator it;
        boolean z;
        Object[] objArrA1Z;
        String str;
        AbstractC72713Vx abstractC72713VxA02;
        EnumC1085057r enumC1085057rA06;
        boolean zA0D;
        AbstractC65082x7[] abstractC65082x7Arr;
        C38921mD c38921mD = c4mv._config;
        C61082po c61082po = c38421lP.A08;
        if (c61082po == null) {
            c57r = new C57R();
        } else {
            if (!c61082po.A0B) {
                C61082po.A03(c61082po);
            }
            c57r = c61082po.A00;
        }
        C78103k0 c78103k0A04 = c38921mD.A04();
        AbstractC38111ku abstractC38111ku = c38421lP.A05;
        Class cls = abstractC38111ku._class;
        C38381lL c38381lL = c38421lP.A07;
        C4BI c4biA06 = c38921mD.A06(c38381lL, cls);
        AnonymousClass580 anonymousClass580 = new AnonymousClass580(c38921mD, c38421lP);
        C1084957q c1084957q = c57r.A00;
        if (c1084957q != null) {
            AbstractC72713Vx abstractC72713VxA022 = c38921mD.A02();
            AbstractC65052x4 abstractC65052x4 = c1084957q.A04;
            List list = c1084957q.A01;
            if (list == null || list.isEmpty()) {
                abstractC65082x7Arr = new AbstractC65082x7[0];
            } else {
                List list2 = c1084957q.A01;
                abstractC65082x7Arr = (AbstractC65082x7[]) list2.toArray(new AbstractC65082x7[list2.size()]);
            }
            C4UX c4uxA00 = C4UX.A00(abstractC72713VxA022, abstractC65052x4, abstractC65082x7Arr);
            int i = c4uxA00.A00;
            AnonymousClass581[] anonymousClass581Arr = new AnonymousClass581[i];
            int i2 = -1;
            for (int i3 = 0; i3 < i; i3++) {
                C92184Sr c92184Sr = c4uxA00.A03[i3];
                C72703Vw c72703Vw = c92184Sr.A00;
                C1085257t c1085257t = c92184Sr.A01;
                AbstractC65082x7 abstractC65082x7 = c92184Sr.A02;
                C38981mM c38981mMA0E = abstractC65082x7 != null ? abstractC65082x7.A0E() : null;
                if (!Boolean.TRUE.equals(c4mv._config.A02().A0V(c1085257t))) {
                    if (c38981mMA0E == null) {
                        if (c4mv._config.A02().A0S(c1085257t) != null) {
                            objArrA1Z = AnonymousClass001.A1Z(c1085257t._index);
                            str = "Cannot define Creator parameter %d as `@JsonUnwrapped`: combination not yet supported";
                            break;
                        }
                        if (c72703Vw == null) {
                            objArrA1Z = new Object[]{Integer.valueOf(i3), c4uxA00};
                            str = "Argument #%d of Creator %s has no property name (and is not Injectable): can not use as property-based Creator";
                            break;
                        }
                    } else {
                        continue;
                    }
                    anonymousClass581Arr[i3] = A0A(c72703Vw, c4mv, c38981mMA0E, c1085257t, c38421lP, i3);
                } else {
                    if (i2 >= 0) {
                        objArrA1Z = AnonymousClass001.A1a(Integer.valueOf(i2), i3);
                        str = "More than one 'any-setter' specified (parameter #%d vs #%d)";
                        break;
                    }
                    i2 = i3;
                    anonymousClass581Arr[i3] = A0A(c72703Vw, c4mv, c38981mMA0E, c1085257t, c38421lP, i3);
                }
            }
            anonymousClass580.A02(c4uxA00.A02, anonymousClass581Arr);
            listEmptyList = c57r.A01;
            if (listEmptyList == null) {
                listEmptyList = Collections.emptyList();
            }
            AbstractC72713Vx abstractC72713VxA023 = c4mv._config.A02();
            it = listEmptyList.iterator();
            z = false;
            loop1: while (true) {
                if (it.hasNext()) {
                    if (abstractC38111ku.A0Y() && !c38381lL.A09()) {
                        C1084857o c1084857o = C38381lL.A00(c38381lL).A00;
                        if (c1084857o != null) {
                            AbstractC65052x4[] abstractC65052x4Arr = anonymousClass580.A08;
                            if (abstractC65052x4Arr[0] == null || ((abstractC72713VxA02 = c38921mD.A02()) != null && (enumC1085057rA06 = abstractC72713VxA02.A06(c1084857o)) != null && enumC1085057rA06 != EnumC1085057r.DISABLED)) {
                                if (anonymousClass580.A06) {
                                    C38991mN.A0J((Member) c1084857o.A08(), anonymousClass580.A07);
                                }
                                abstractC65052x4Arr[0] = c1084857o;
                            }
                        }
                        Class cls2 = abstractC38111ku._class;
                        if (!c78103k0A04._requireCtorAnnotation && (c78103k0A04._allowJDKTypeCtors || !C38991mN.A0L(cls2) || Throwable.class.isAssignableFrom(cls2))) {
                            List listEmptyList2 = c57r.A02;
                            if (listEmptyList2 == null) {
                                listEmptyList2 = Collections.emptyList();
                            }
                            AbstractC72713Vx abstractC72713VxA024 = c4mv._config.A02();
                            Iterator it2 = listEmptyList2.iterator();
                            while (it2.hasNext()) {
                                AbstractC65052x4 abstractC65052x42 = ((C1084957q) it2.next()).A04;
                                int iA0F = abstractC65052x42.A0F();
                                if (iA0F == 1) {
                                    A0D(anonymousClass580, abstractC65052x42, false, ((C38701lr) c4biA06)._creatorMinLevel.A00(abstractC65052x42.A0D()));
                                } else {
                                    AnonymousClass581[] anonymousClass581Arr2 = new AnonymousClass581[iA0F];
                                    int i4 = 0;
                                    for (int i5 = 0; i5 < iA0F; i5++) {
                                        C1085257t c1085257tA0H = abstractC65052x42.A0H(i5);
                                        C72703Vw c72703VwA05 = abstractC72713VxA024.A05(c1085257tA0H);
                                        if (c72703VwA05 != null) {
                                            i4++;
                                            anonymousClass581Arr2[i5] = A0A(c72703VwA05, c4mv, null, c1085257tA0H, c38421lP, i5);
                                        } else if (abstractC72713VxA024.A0S(c1085257tA0H) != null) {
                                            objArrA1Z = AnonymousClass001.A1Z(c1085257tA0H._index);
                                            str = "Cannot define Creator parameter %d as `@JsonUnwrapped`: combination not yet supported";
                                        }
                                    }
                                    if (i4 + 1 == iA0F) {
                                        anonymousClass580.A03(abstractC65052x42, anonymousClass581Arr2, 0, false);
                                    }
                                }
                            }
                        }
                    }
                    if (!z) {
                        List listEmptyList3 = c57r.A03;
                        if (listEmptyList3 == null) {
                            listEmptyList3 = Collections.emptyList();
                        }
                        Iterator it3 = listEmptyList3.iterator();
                        while (it3.hasNext()) {
                            AbstractC65052x4 abstractC65052x43 = ((C1084957q) it3.next()).A04;
                            if (abstractC65052x43.A0F() == 1) {
                                A0D(anonymousClass580, abstractC65052x43, false, ((C38701lr) c4biA06)._creatorMinLevel.A00(abstractC65052x43.A0D()));
                            }
                        }
                    }
                    AbstractC65052x4[] abstractC65052x4Arr2 = anonymousClass580.A08;
                    AbstractC38111ku abstractC38111kuA00 = anonymousClass580.A01 ? AnonymousClass580.A00(c4mv, anonymousClass580, abstractC65052x4Arr2[8], anonymousClass580.A03) : null;
                    AbstractC38111ku abstractC38111kuA002 = anonymousClass580.A01 ? AnonymousClass580.A00(c4mv, anonymousClass580, abstractC65052x4Arr2[10], anonymousClass580.A02) : null;
                    C83763ul c83763ul = new C83763ul(anonymousClass580.A05.A05);
                    AbstractC65052x4 abstractC65052x44 = abstractC65052x4Arr2[0];
                    AbstractC65052x4 abstractC65052x45 = abstractC65052x4Arr2[8];
                    AnonymousClass581[] anonymousClass581Arr3 = anonymousClass580.A03;
                    AbstractC65052x4 abstractC65052x46 = abstractC65052x4Arr2[9];
                    AnonymousClass581[] anonymousClass581Arr4 = anonymousClass580.A04;
                    c83763ul._defaultCreator = abstractC65052x44;
                    c83763ul._delegateCreator = abstractC65052x45;
                    c83763ul._delegateType = abstractC38111kuA00;
                    c83763ul._delegateArguments = anonymousClass581Arr3;
                    c83763ul._withArgsCreator = abstractC65052x46;
                    c83763ul._constructorArguments = anonymousClass581Arr4;
                    AbstractC65052x4 abstractC65052x47 = abstractC65052x4Arr2[10];
                    AnonymousClass581[] anonymousClass581Arr5 = anonymousClass580.A02;
                    c83763ul._arrayDelegateCreator = abstractC65052x47;
                    c83763ul._arrayDelegateType = abstractC38111kuA002;
                    c83763ul._arrayDelegateArguments = anonymousClass581Arr5;
                    c83763ul._fromStringCreator = abstractC65052x4Arr2[1];
                    c83763ul._fromIntCreator = abstractC65052x4Arr2[2];
                    c83763ul._fromLongCreator = abstractC65052x4Arr2[3];
                    c83763ul._fromBigIntegerCreator = abstractC65052x4Arr2[4];
                    c83763ul._fromDoubleCreator = abstractC65052x4Arr2[5];
                    c83763ul._fromBigDecimalCreator = abstractC65052x4Arr2[6];
                    c83763ul._fromBooleanCreator = abstractC65052x4Arr2[7];
                    return c83763ul;
                }
                C4UX c4uxA002 = C4UX.A00(abstractC72713VxA023, ((C1084957q) it.next()).A04, null);
                int i6 = c4uxA002.A00;
                AnonymousClass581[] anonymousClass581Arr6 = new AnonymousClass581[i6];
                if (i6 == 0) {
                    anonymousClass580.A02(c4uxA002.A02, anonymousClass581Arr6);
                } else {
                    int i7 = 0;
                    int i8 = -1;
                    while (true) {
                        if (i7 < i6) {
                            C92184Sr c92184Sr2 = c4uxA002.A03[i7];
                            C1085257t c1085257t2 = c92184Sr2.A01;
                            C72703Vw c72703Vw2 = c92184Sr2.A00;
                            if (c72703Vw2 == null) {
                                if (i8 >= 0) {
                                    objArrA1Z = new Object[]{Integer.valueOf(i8), Integer.valueOf(i7), c4uxA002};
                                    str = "More than one argument (#%d and #%d) left as delegating for Creator %s: only one allowed";
                                    break loop1;
                                }
                                i8 = i7;
                            } else {
                                anonymousClass581Arr6[i7] = A0A(c72703Vw2, c4mv, null, c1085257t2, c38421lP, i7);
                            }
                            i7++;
                        } else {
                            if (i8 < 0) {
                                objArrA1Z = new Object[]{c4uxA002};
                                str = "No argument left as delegating for Creator %s: exactly one required";
                                break;
                            }
                            AbstractC65052x4 abstractC65052x48 = c4uxA002.A02;
                            if (i6 == 1) {
                                zA0D = A0D(anonymousClass580, abstractC65052x48, true, true);
                            } else {
                                anonymousClass580.A03(abstractC65052x48, anonymousClass581Arr6, i8, true);
                            }
                        }
                    }
                }
                zA0D = true;
                z |= zA0D;
            }
        } else {
            listEmptyList = c57r.A01;
            if (listEmptyList == null) {
            }
            AbstractC72713Vx abstractC72713VxA0232 = c4mv._config.A02();
            it = listEmptyList.iterator();
            z = false;
            loop1: while (true) {
                if (it.hasNext()) {
                }
                z |= zA0D;
            }
        }
        c4mv.A0i(c38421lP, str, objArrA1Z);
        throw C0RU.createAndThrow();
    }

    public static C4XS A0C(C38921mD c38921mD, C38421lP c38421lP) {
        boolean zA09;
        Class cls;
        Enum[] enumArrA02;
        HashMap mapA0w;
        Enum enumA0Y;
        AbstractC65042x3 abstractC65042x3A03 = c38421lP.A03();
        if (abstractC65042x3A03 != null) {
            AbstractC76803hP.A0Z(c38921mD, abstractC65042x3A03);
            C38381lL c38381lL = c38421lP.A07;
            AbstractC72713Vx abstractC72713VxA02 = c38921mD.A02();
            zA09 = c38921mD.A09(EnumC38841m5.A01);
            cls = c38381lL.A05;
            enumArrA02 = C4XS.A02(cls);
            mapA0w = AnonymousClass001.A0w();
            int length = enumArrA02.length;
            while (true) {
                length--;
                if (length < 0) {
                    break;
                }
                Enum r3 = enumArrA02[length];
                try {
                    Object objA0B = abstractC65042x3A03.A0B(r3);
                    if (objA0B != null) {
                        mapA0w.put(objA0B.toString(), r3);
                    }
                } catch (Exception e) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Failed to access @JsonValue of Enum value ");
                    sbA0k.append(r3);
                    sbA0k.append(": ");
                    throw AnonymousClass001.A0M(e.getMessage(), sbA0k);
                }
            }
            enumA0Y = abstractC72713VxA02 != null ? abstractC72713VxA02.A0Y(c38381lL, enumArrA02) : null;
            Class clsA05 = abstractC65042x3A03.A05();
            if (clsA05.isPrimitive()) {
                clsA05 = C38991mN.A02(clsA05);
            }
            boolean z = clsA05 == Long.class || clsA05 == Integer.class || clsA05 == Short.class || clsA05 == Byte.class;
            return new C4XS(cls, enumA0Y, mapA0w, enumArrA02, zA09, z);
        }
        C38381lL c38381lL2 = c38421lP.A07;
        AbstractC72713Vx abstractC72713VxA022 = c38921mD.A02();
        zA09 = c38921mD.A09(EnumC38841m5.A01);
        cls = c38381lL2.A05;
        enumArrA02 = C4XS.A02(cls);
        int length2 = enumArrA02.length;
        String[] strArr = new String[length2];
        abstractC72713VxA022.A0t(c38381lL2, enumArrA02, strArr);
        String[][] strArr2 = new String[length2][];
        abstractC72713VxA022.A0u(c38381lL2, enumArrA02, strArr2);
        mapA0w = AnonymousClass001.A0w();
        for (int i = 0; i < length2; i++) {
            Enum r4 = enumArrA02[i];
            String strName = strArr[i];
            if (strName == null) {
                strName = r4.name();
            }
            mapA0w.put(strName, r4);
            String[] strArr3 = strArr2[i];
            if (strArr3 != null) {
                for (String str : strArr3) {
                    mapA0w.putIfAbsent(str, r4);
                }
            }
        }
        enumA0Y = abstractC72713VxA022.A0Y(c38381lL2, enumArrA02);
        return new C4XS(cls, enumA0Y, mapA0w, enumArrA02, zA09, z);
    }

    public static boolean A0D(AnonymousClass580 anonymousClass580, AbstractC65052x4 abstractC65052x4, boolean z, boolean z2) {
        int i;
        Class clsA0I = abstractC65052x4.A0I(0);
        if (clsA0I == String.class || clsA0I == CharSequence.class) {
            if (z || z2) {
                AnonymousClass580.A01(anonymousClass580, abstractC65052x4, 1, z);
                return true;
            }
        } else if (clsA0I == Integer.TYPE || clsA0I == Integer.class) {
            if (z || z2) {
                i = 2;
                AnonymousClass580.A01(anonymousClass580, abstractC65052x4, i, z);
                return true;
            }
        } else if (clsA0I == Long.TYPE || clsA0I == Long.class) {
            if (z || z2) {
                i = 3;
                AnonymousClass580.A01(anonymousClass580, abstractC65052x4, i, z);
                return true;
            }
        } else if (clsA0I == Double.TYPE || clsA0I == Double.class) {
            if (z || z2) {
                i = 5;
                AnonymousClass580.A01(anonymousClass580, abstractC65052x4, i, z);
                return true;
            }
        } else {
            if (clsA0I != Boolean.TYPE && clsA0I != Boolean.class) {
                if (clsA0I == BigInteger.class && (z || z2)) {
                    AnonymousClass580.A01(anonymousClass580, abstractC65052x4, 4, z);
                }
                if (clsA0I == BigDecimal.class) {
                    if (z || z2) {
                        AnonymousClass580.A01(anonymousClass580, abstractC65052x4, 6, z);
                    }
                    return false;
                }
                if (z) {
                    anonymousClass580.A03(abstractC65052x4, null, 0, z);
                }
                return false;
            }
            if (z || z2) {
                i = 7;
                AnonymousClass580.A01(anonymousClass580, abstractC65052x4, i, z);
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0063, code lost:
    
        return r7;
     */
    @Override // p000X.AbstractC70223Jy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC38111ku A0F(C38921mD c38921mD, AbstractC38111ku abstractC38111ku) {
        AbstractC38111ku abstractC38111kuA07;
        Class<?> cls;
        loop0: while (true) {
            Class cls2 = abstractC38111ku._class;
            AbstractC39041mS[] abstractC39041mSArr = this._factoryConfig._abstractTypeResolvers;
            if (abstractC39041mSArr.length <= 0) {
                break;
            }
            C83023t7 c83023t7 = new C83023t7(abstractC39041mSArr);
            while (c83023t7.hasNext()) {
                Class cls3 = (Class) ((C4R2) ((AbstractC39041mS) c83023t7.next()))._mappings.get(new RKO(abstractC38111ku._class));
                if (cls3 != null && (abstractC38111kuA07 = c38921mD._base._typeFactory.A07(abstractC38111ku, cls3, false)) != null && (cls = abstractC38111kuA07._class) != cls2) {
                    Class cls4 = abstractC38111ku._class;
                    if (cls4 == cls || !cls4.isAssignableFrom(cls)) {
                        break;
                    }
                    abstractC38111ku = abstractC38111kuA07;
                }
            }
            break loop0;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Invalid abstract type resolution from ");
        sbA0k.append(abstractC38111ku);
        sbA0k.append(" to ");
        sbA0k.append(abstractC38111kuA07);
        throw AnonymousClass001.A0M(": latter is not a subtype of former", sbA0k);
    }

    @Override // p000X.AbstractC70223Jy
    public JsonDeserializer A0G(C4MV c4mv, AbstractC38111ku abstractC38111ku, C38421lP c38421lP) throws C4R5 {
        JsonDeserializer jsonDeserializerAUI;
        EnumC1085057r enumC1085057rA06;
        FactoryBasedEnumDeserializer factoryBasedEnumDeserializer;
        C38921mD c38921mD = c4mv._config;
        Class<?> cls = abstractC38111ku._class;
        C83023t7 c83023t7 = new C83023t7(this._factoryConfig._additionalDeserializers);
        while (true) {
            if (c83023t7.hasNext()) {
                jsonDeserializerAUI = ((InterfaceC39021mQ) c83023t7.next()).AUI(cls);
                if (jsonDeserializerAUI != null) {
                    break;
                }
            } else {
                if (cls == Enum.class) {
                    return new AbstractDeserializer(c38421lP);
                }
                C83763ul c83763ulA0B = A0B(c4mv, c38421lP);
                AnonymousClass581[] anonymousClass581Arr = c83763ulA0B._constructorArguments;
                Iterator it = c38421lP.A04().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        C4XS c4xsA0C = A0C(c38921mD, c38421lP);
                        boolean zA09 = c38921mD.A09(EnumC38841m5.A01);
                        C38381lL c38381lL = c38421lP.A07;
                        C92504Ul.A00(c38921mD.A02().A0k(c38381lL), c38921mD.A07());
                        C4XS c4xsA00 = C4XS.A00(c38921mD, c38381lL);
                        EnumDeserializer enumDeserializer = new EnumDeserializer(c4xsA0C._enumClass);
                        enumDeserializer._lookupByName = c4xsA0C.A03();
                        enumDeserializer._enumsByIndex = c4xsA0C._enums;
                        enumDeserializer._enumDefaultValue = c4xsA0C._defaultValue;
                        enumDeserializer._caseInsensitive = Boolean.valueOf(zA09);
                        enumDeserializer._isFromIntValue = c4xsA0C._isFromIntValue;
                        enumDeserializer._lookupByEnumNaming = null;
                        enumDeserializer._lookupByToString = c4xsA00.A03();
                        jsonDeserializerAUI = enumDeserializer;
                        break;
                    }
                    C1084557k c1084557k = (C1084557k) it.next();
                    AbstractC72713Vx abstractC72713VxA02 = c38921mD.A02();
                    if (abstractC72713VxA02 != null && (enumC1085057rA06 = abstractC72713VxA02.A06(c1084557k)) != null && enumC1085057rA06 != EnumC1085057r.DISABLED) {
                        if (c1084557k.A0F() == 0) {
                            if (c38921mD.A07()) {
                                C38991mN.A0J(c1084557k.A00, c38921mD.A09(EnumC38841m5.A0L));
                            }
                            FactoryBasedEnumDeserializer factoryBasedEnumDeserializer2 = new FactoryBasedEnumDeserializer(cls);
                            factoryBasedEnumDeserializer2._factory = c1084557k;
                            factoryBasedEnumDeserializer2._hasArgs = false;
                            anonymousClass581Arr = null;
                            factoryBasedEnumDeserializer2._inputType = null;
                            factoryBasedEnumDeserializer2._deser = null;
                            factoryBasedEnumDeserializer2._valueInstantiator = null;
                            factoryBasedEnumDeserializer = factoryBasedEnumDeserializer2;
                        } else {
                            Method method = c1084557k.A00;
                            if (!method.getReturnType().isAssignableFrom(cls)) {
                                c4mv.A0C(abstractC38111ku, String.format("Invalid `@JsonCreator` annotated Enum factory method [%s]: needs to return compatible type", c1084557k.toString()));
                                throw C0RU.createAndThrow();
                            }
                            if (c38921mD.A07()) {
                                C38991mN.A0J(method, c38921mD.A09(EnumC38841m5.A0L));
                            }
                            AbstractC38111ku abstractC38111kuA0G = c1084557k.A0G(0);
                            FactoryBasedEnumDeserializer factoryBasedEnumDeserializer3 = new FactoryBasedEnumDeserializer(cls);
                            factoryBasedEnumDeserializer3._factory = c1084557k;
                            factoryBasedEnumDeserializer3._hasArgs = true;
                            Class cls2 = abstractC38111kuA0G._class;
                            if (C18O.A1W(cls2, String.class) || cls2 == CharSequence.class) {
                                abstractC38111kuA0G = null;
                            }
                            factoryBasedEnumDeserializer3._inputType = abstractC38111kuA0G;
                            factoryBasedEnumDeserializer3._deser = null;
                            factoryBasedEnumDeserializer3._valueInstantiator = c83763ulA0B;
                            factoryBasedEnumDeserializer = factoryBasedEnumDeserializer3;
                        }
                        factoryBasedEnumDeserializer._creatorProps = anonymousClass581Arr;
                        jsonDeserializerAUI = factoryBasedEnumDeserializer;
                    }
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        AbstractC39031mR[] abstractC39031mRArr = this._factoryConfig._modifiers;
        if (abstractC39031mRArr.length > 0) {
            C83023t7 c83023t72 = new C83023t7(abstractC39031mRArr);
            if (c83023t72.hasNext()) {
                c83023t72.next();
                throw AnonymousClass001.A0R("modifyEnumDeserializer");
            }
        }
        return jsonDeserializerAUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00ba  */
    @Override // p000X.AbstractC70223Jy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonDeserializer A0H(C4MV c4mv, C38421lP c38421lP, C83823us c83823us) {
        JsonDeserializer abstractDeserializer;
        AbstractC38111ku abstractC38111kuA07;
        AbstractC50874OgB abstractC50874OgBA0M;
        C83823us c83823us2 = c83823us;
        C38421lP c38421lPA0F = c38421lP;
        AbstractC38111ku abstractC38111ku = c83823us2._elementType;
        JsonDeserializer jsonDeserializer = (JsonDeserializer) abstractC38111ku._valueHandler;
        C38921mD c38921mD = c4mv._config;
        AbstractC83623uT abstractC83623uTA0J = (AbstractC83623uT) abstractC38111ku._typeHandler;
        if (abstractC83623uTA0J == null) {
            abstractC83623uTA0J = A0J(c38921mD, abstractC38111ku);
        }
        C83023t7 c83023t7 = new C83023t7(this._factoryConfig._additionalDeserializers);
        while (true) {
            if (c83023t7.hasNext()) {
                abstractDeserializer = ((InterfaceC39021mQ) c83023t7.next()).AUB(jsonDeserializer, abstractC83623uTA0J, c83823us2);
                if (abstractDeserializer != null) {
                    break;
                }
            } else {
                Class cls = c83823us2._class;
                if (jsonDeserializer == null && EnumSet.class.isAssignableFrom(cls)) {
                    abstractDeserializer = new EnumSetDeserializer(abstractC38111ku, abstractC83623uTA0J);
                } else if (!c83823us2._class.isInterface()) {
                    boolean zA0V = c83823us2.A0V();
                    AbstractC38111ku abstractC38111ku2 = c83823us2;
                    if (zA0V) {
                        Class cls2 = (Class) C83643uV.A00.get(c83823us2._class.getName());
                        if (cls2 != null && (abstractC38111kuA07 = c38921mD._base._typeFactory.A07(c83823us2, cls2, true)) != null) {
                            c38421lPA0F = c38921mD.A0F(abstractC38111kuA07);
                            abstractC38111ku2 = abstractC38111kuA07;
                            abstractC50874OgBA0M = A0M(c4mv, c38421lPA0F);
                            if (!abstractC50874OgBA0M.A0V()) {
                                if (abstractC38111ku2._class == ArrayBlockingQueue.class) {
                                    return new ArrayBlockingQueueDeserializer(abstractC38111ku2, jsonDeserializer, null, null, abstractC50874OgBA0M, abstractC83623uTA0J, null);
                                }
                                StdDelegatingDeserializer stdDelegatingDeserializerA01 = AbstractC70533Lk.A01(abstractC38111ku2);
                                if (stdDelegatingDeserializerA01 != null) {
                                    return stdDelegatingDeserializerA01;
                                }
                            }
                            abstractDeserializer = abstractC38111ku._class != String.class ? new StringCollectionDeserializer(abstractC38111ku2, jsonDeserializer, abstractC50874OgBA0M) : new CollectionDeserializer(abstractC38111ku2, jsonDeserializer, null, null, abstractC50874OgBA0M, abstractC83623uTA0J, null);
                        } else {
                            if (c83823us2._typeHandler == null) {
                                throw AnonymousClass002.A05(c83823us2, "Cannot find a deserializer for non-concrete Collection type ", AnonymousClass001.A0k());
                            }
                            abstractDeserializer = new AbstractDeserializer(c38421lPA0F);
                        }
                    } else {
                        abstractC50874OgBA0M = A0M(c4mv, c38421lPA0F);
                        if (!abstractC50874OgBA0M.A0V()) {
                        }
                        if (abstractC38111ku._class != String.class) {
                        }
                    }
                }
            }
        }
        AbstractC39031mR[] abstractC39031mRArr = this._factoryConfig._modifiers;
        if (abstractC39031mRArr.length > 0) {
            C83023t7 c83023t72 = new C83023t7(abstractC39031mRArr);
            if (c83023t72.hasNext()) {
                c83023t72.next();
                throw AnonymousClass001.A0R("modifyCollectionDeserializer");
            }
        }
        return abstractDeserializer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00a8  */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase, com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer] */
    /* JADX WARN: Type inference failed for: r3v10, types: [com.fasterxml.jackson.databind.JsonDeserializer] */
    /* JADX WARN: Type inference failed for: r3v11, types: [com.fasterxml.jackson.databind.JsonDeserializer] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$CharDeser] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$BooleanDeser] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$DoubleDeser] */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$FloatDeser] */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$ShortDeser] */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$ByteDeser] */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$LongDeser] */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$IntDeser] */
    @Override // p000X.AbstractC70223Jy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonDeserializer A0I(C4MV c4mv, AnonymousClass373 anonymousClass373) {
        ?? objectArrayDeserializer;
        C38921mD c38921mD = c4mv._config;
        AbstractC38111ku abstractC38111ku = anonymousClass373._componentType;
        JsonDeserializer jsonDeserializer = (JsonDeserializer) abstractC38111ku._valueHandler;
        AbstractC83623uT abstractC83623uTA0J = (AbstractC83623uT) abstractC38111ku._typeHandler;
        if (abstractC83623uTA0J == null) {
            abstractC83623uTA0J = A0J(c38921mD, abstractC38111ku);
        }
        C83023t7 c83023t7 = new C83023t7(this._factoryConfig._additionalDeserializers);
        while (true) {
            if (c83023t7.hasNext()) {
                objectArrayDeserializer = ((InterfaceC39021mQ) c83023t7.next()).AU4(anonymousClass373);
                if (objectArrayDeserializer != 0) {
                    break;
                }
            } else if (jsonDeserializer != null) {
                objectArrayDeserializer = new ObjectArrayDeserializer(anonymousClass373, null, null);
                Class cls = anonymousClass373._componentType._class;
                objectArrayDeserializer._elementClass = cls;
                objectArrayDeserializer._untyped = C18O.A1W(cls, Object.class);
                objectArrayDeserializer._elementDeserializer = jsonDeserializer;
                objectArrayDeserializer._elementTypeDeserializer = abstractC83623uTA0J;
                objectArrayDeserializer._emptyValue = (Object[]) anonymousClass373._emptyArray;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else if (abstractC38111ku._class.isPrimitive()) {
                Class cls2 = abstractC38111ku._class;
                if (cls2 == Integer.TYPE) {
                    objectArrayDeserializer = PrimitiveArrayDeserializers.IntDeser.A00;
                } else if (cls2 == Long.TYPE) {
                    objectArrayDeserializer = PrimitiveArrayDeserializers.LongDeser.A00;
                } else if (cls2 == Byte.TYPE) {
                    objectArrayDeserializer = new PrimitiveArrayDeserializers.ByteDeser();
                } else if (cls2 == Short.TYPE) {
                    objectArrayDeserializer = new PrimitiveArrayDeserializers.ShortDeser();
                } else if (cls2 == Float.TYPE) {
                    objectArrayDeserializer = new PrimitiveArrayDeserializers.FloatDeser();
                } else if (cls2 == Double.TYPE) {
                    objectArrayDeserializer = new PrimitiveArrayDeserializers.DoubleDeser();
                } else if (cls2 == Boolean.TYPE) {
                    objectArrayDeserializer = new PrimitiveArrayDeserializers.BooleanDeser();
                } else {
                    if (cls2 != Character.TYPE) {
                        throw AnonymousClass002.A05(cls2, "Unknown primitive array element type: ", AnonymousClass001.A0k());
                    }
                    objectArrayDeserializer = new PrimitiveArrayDeserializers.CharDeser();
                }
            } else if (abstractC38111ku._class == String.class) {
                objectArrayDeserializer = StringArrayDeserializer.A00;
            }
        }
        AbstractC39031mR[] abstractC39031mRArr = this._factoryConfig._modifiers;
        if (abstractC39031mRArr.length > 0) {
            C83023t7 c83023t72 = new C83023t7(abstractC39031mRArr);
            if (c83023t72.hasNext()) {
                c83023t72.next();
                throw AnonymousClass001.A0R("modifyArrayDeserializer");
            }
        }
        return objectArrayDeserializer;
    }

    @Override // p000X.AbstractC70223Jy
    public PKK A0J(C38921mD c38921mD, AbstractC38111ku abstractC38111ku) throws C4R5 {
        C38381lL c38381lL = c38921mD.A05(c38921mD._base._typeFactory.A0A(abstractC38111ku._class)).A07;
        C4ZJ c4zjA0R = c38921mD.A02().A0R(c38921mD, c38381lL);
        if (c4zjA0R == null && (c4zjA0R = c38921mD._base._typeResolverBuilder) == null) {
            return null;
        }
        ArrayList arrayListA05 = c38921mD._subtypeResolver.A05(c38921mD, c38381lL);
        StdTypeResolverBuilder stdTypeResolverBuilder = (StdTypeResolverBuilder) c4zjA0R;
        if (stdTypeResolverBuilder._defaultImpl == null && abstractC38111ku.A0V()) {
            AbstractC38111ku abstractC38111kuA0F = A0F(c38921mD, abstractC38111ku);
            Class cls = abstractC38111ku._class;
            Class cls2 = abstractC38111kuA0F._class;
            if (cls2 != cls) {
                if (stdTypeResolverBuilder._defaultImpl != cls2) {
                    C38991mN.A0G(StdTypeResolverBuilder.class, stdTypeResolverBuilder, "withDefaultImpl");
                    stdTypeResolverBuilder = new StdTypeResolverBuilder();
                    stdTypeResolverBuilder._typeIdVisible = false;
                    stdTypeResolverBuilder._idType = stdTypeResolverBuilder._idType;
                    stdTypeResolverBuilder._includeAs = stdTypeResolverBuilder._includeAs;
                    stdTypeResolverBuilder._typeProperty = stdTypeResolverBuilder._typeProperty;
                    stdTypeResolverBuilder._typeIdVisible = stdTypeResolverBuilder._typeIdVisible;
                    stdTypeResolverBuilder._customIdResolver = stdTypeResolverBuilder._customIdResolver;
                    stdTypeResolverBuilder._defaultImpl = cls2;
                    stdTypeResolverBuilder._requireTypeIdForSubtypes = stdTypeResolverBuilder._requireTypeIdForSubtypes;
                }
                c4zjA0R = stdTypeResolverBuilder;
            }
        }
        try {
            return c4zjA0R.ACj(c38921mD, abstractC38111ku, arrayListA05);
        } catch (IllegalArgumentException | IllegalStateException e) {
            C4R5 c4r5A00 = C4R5.A00(null, abstractC38111ku, C38991mN.A0A(e));
            c4r5A00.initCause(e);
            throw c4r5A00;
        }
    }

    public AbstractC38111ku A0K(C4MV c4mv, AbstractC38111ku abstractC38111ku, AbstractC65042x3 abstractC65042x3) {
        PKK pkkACj;
        AbstractC83613uS abstractC83613uSA0M;
        AbstractC72713Vx abstractC72713VxA02 = c4mv._config.A02();
        if (abstractC72713VxA02 == null) {
            return abstractC38111ku;
        }
        if (abstractC38111ku.A0Z() && abstractC38111ku.A0C() != null && (abstractC83613uSA0M = c4mv.A0M(abstractC72713VxA02.A0g(abstractC65042x3))) != null) {
            abstractC38111ku = ((C63862uu) abstractC38111ku).A0j(abstractC83613uSA0M);
        }
        if (abstractC38111ku.A0S()) {
            JsonDeserializer jsonDeserializerA0K = c4mv.A0K(abstractC72713VxA02.A0b(abstractC65042x3));
            if (jsonDeserializerA0K != null) {
                abstractC38111ku = abstractC38111ku.A0M(jsonDeserializerA0K);
            }
            C38921mD c38921mD = c4mv._config;
            C4ZJ c4zjA0P = c38921mD.A02().A0P(abstractC38111ku, c38921mD, abstractC65042x3);
            AbstractC38111ku abstractC38111kuA0B = abstractC38111ku.A0B();
            PKK pkkA0J = c4zjA0P == null ? A0J(c38921mD, abstractC38111kuA0B) : c4zjA0P.ACj(c38921mD, abstractC38111kuA0B, c38921mD._subtypeResolver.A04(abstractC38111kuA0B, c38921mD, abstractC65042x3));
            if (pkkA0J != null) {
                abstractC38111ku = abstractC38111ku.A0L(pkkA0J);
            }
        }
        C38921mD c38921mD2 = c4mv._config;
        C4ZJ c4zjA0Q = c38921mD2.A02().A0Q(abstractC38111ku, c38921mD2, abstractC65042x3);
        if (c4zjA0Q == null) {
            pkkACj = A0J(c38921mD2, abstractC38111ku);
        } else {
            try {
                pkkACj = c4zjA0Q.ACj(c38921mD2, abstractC38111ku, c38921mD2._subtypeResolver.A04(abstractC38111ku, c38921mD2, abstractC65042x3));
            } catch (IllegalArgumentException | IllegalStateException e) {
                C4R5 c4r5A00 = C4R5.A00(null, abstractC38111ku, C38991mN.A0A(e));
                c4r5A00.initCause(e);
                throw c4r5A00;
            }
        }
        if (pkkACj != null) {
            abstractC38111ku = abstractC38111ku.A0N(pkkACj);
        }
        return abstractC72713VxA02.A0F(abstractC38111ku, c4mv._config, abstractC65042x3);
    }

    public abstract C38971mL A0L(C39011mP c39011mP);

    /* JADX WARN: Removed duplicated region for block: B:54:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC50874OgB A0M(C4MV c4mv, C38421lP c38421lP) {
        AbstractC50874OgB abstractC50874OgBA00;
        C38921mD c38921mD = c4mv._config;
        Object objA0l = c38921mD.A02().A0l(c38421lP.A07);
        if (objA0l == null) {
            abstractC50874OgBA00 = AbstractC83693ub.A00(c38421lP.A05._class);
            if (abstractC50874OgBA00 == null) {
                abstractC50874OgBA00 = A0B(c4mv, c38421lP);
            }
        } else if (objA0l instanceof AbstractC50874OgB) {
            abstractC50874OgBA00 = (AbstractC50874OgB) objA0l;
            if (abstractC50874OgBA00 == null) {
            }
        } else {
            if (!(objA0l instanceof Class)) {
                throw C18O.A0X("AnnotationIntrospector returned key deserializer definition of type ", AnonymousClass001.A0Y(objA0l), "; expected type KeyDeserializer or Class<KeyDeserializer> instead");
            }
            Class cls = (Class) objA0l;
            if (!C38991mN.A0K(cls)) {
                if (!AbstractC50874OgB.class.isAssignableFrom(cls)) {
                    throw C18O.A0X("AnnotationIntrospector returned Class ", cls.getName(), "; expected Class<ValueInstantiator>");
                }
                objA0l = C38991mN.A03(cls, c38921mD.A07());
                abstractC50874OgBA00 = (AbstractC50874OgB) objA0l;
                if (abstractC50874OgBA00 == null) {
                }
            }
            abstractC50874OgBA00 = AbstractC83693ub.A00(c38421lP.A05._class);
            if (abstractC50874OgBA00 == null) {
            }
        }
        InterfaceC39051mT[] interfaceC39051mTArr = this._factoryConfig._valueInstantiators;
        if (interfaceC39051mTArr.length > 0) {
            C83023t7 c83023t7 = new C83023t7(interfaceC39051mTArr);
            while (c83023t7.hasNext()) {
                InterfaceC39051mT interfaceC39051mT = (InterfaceC39051mT) c83023t7.next();
                AbstractC50874OgB abstractC50874OgB = (AbstractC50874OgB) ((C4X6) interfaceC39051mT)._classMappings.get(new RKO(c38421lP.A05._class));
                if (abstractC50874OgB != null) {
                    abstractC50874OgBA00 = abstractC50874OgB;
                }
                if (abstractC50874OgBA00 == null) {
                    c4mv.A0i(c38421lP, "Broken registered ValueInstantiators (of type %s): returned null ValueInstantiator", interfaceC39051mT.getClass().getName());
                    throw C0RU.createAndThrow();
                }
            }
        }
        return abstractC50874OgBA00;
    }
}
