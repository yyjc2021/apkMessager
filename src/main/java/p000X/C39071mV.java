package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.deser.AbstractDeserializer;
import com.fasterxml.jackson.databind.deser.impl.ErrorThrowingDeserializer;
import com.fasterxml.jackson.databind.deser.impl.UnsupportedTypeDeserializer;
import com.fasterxml.jackson.databind.deser.std.AtomicReferenceDeserializer;
import com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer;
import com.fasterxml.jackson.databind.deser.std.JsonNodeDeserializer;
import com.fasterxml.jackson.databind.deser.std.MapDeserializer;
import com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer;
import com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer;
import com.fasterxml.jackson.databind.deser.std.StringDeserializer;
import com.fasterxml.jackson.databind.deser.std.TokenBufferDeserializer;
import com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer;
import com.fasterxml.jackson.databind.ext.NioPathDeserializer;
import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.nio.file.Path;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.1mV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39071mV implements Serializable {
    public static final long serialVersionUID = 1;
    public final C49I _cachedDeserializers;
    public final HashMap _incompleteDeserializers;
    public final ReentrantLock _incompleteDeserializersLock;

    public C39071mV() {
        C38031km c38031km = new C38031km(Math.min(64, 500), 2000);
        this._incompleteDeserializers = new HashMap(8);
        this._incompleteDeserializersLock = new ReentrantLock();
        this._cachedDeserializers = c38031km;
    }

    /* JADX WARN: Code restructure failed: missing block: B:306:0x04cf, code lost:
    
        if (r2.endsWith("DataSource") != false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e9, code lost:
    
        if (r0.contains("Map") != false) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5 A[PHI: r0
      0x00e5: PHI (r0v209 java.lang.String) = (r0v207 java.lang.String), (r0v224 java.lang.String) binds: [B:75:0x0134, B:53:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x018f  */
    /* JADX WARN: Type inference failed for: r5v11, types: [com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer] */
    /* JADX WARN: Type inference failed for: r5v12, types: [com.fasterxml.jackson.databind.JsonDeserializer] */
    /* JADX WARN: Type inference failed for: r5v13, types: [com.fasterxml.jackson.databind.JsonDeserializer] */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.fasterxml.jackson.databind.deser.AbstractDeserializer] */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.fasterxml.jackson.databind.deser.std.MapDeserializer] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JsonDeserializer A00(C4MV c4mv, AbstractC38111ku abstractC38111ku, AbstractC70223Jy abstractC70223Jy, C38421lP c38421lP) throws Throwable {
        AbstractC38111ku abstractC38111kuA0F;
        AbstractC38111ku abstractC38111kuA0F2;
        JsonDeserializer untypedObjectDeserializer;
        AbstractC39031mR[] abstractC39031mRArr;
        String str;
        Object objA00;
        JsonDeserializer jsonDeserializerAUY;
        ?? abstractDeserializer;
        AbstractC38111ku abstractC38111kuA07;
        Set setEmptySet;
        String strSubstring;
        String strSubstring2;
        if (abstractC38111ku.A0a()) {
            return abstractC70223Jy.A0G(c4mv, abstractC38111ku, c38421lP);
        }
        if (abstractC38111ku.A0c()) {
            if (abstractC38111ku.A0W()) {
                return abstractC70223Jy.A0I(c4mv, (AnonymousClass373) abstractC38111ku);
            }
            if (abstractC38111ku.A0Z() && c38421lP.A02()._shape != EnumC38811m2.OBJECT) {
                C63862uu c63862uu = (C63862uu) abstractC38111ku;
                if (!(c63862uu instanceof C83603uR)) {
                    return A02(c4mv, c63862uu, abstractC70223Jy);
                }
                C83603uR c83603uR = (C83603uR) c63862uu;
                C4HK c4hk = (C4HK) abstractC70223Jy;
                C38921mD c38921mD = c4mv._config;
                AbstractC38111ku abstractC38111ku2 = c83603uR._keyType;
                AbstractC38111ku abstractC38111ku3 = c83603uR._valueType;
                JsonDeserializer jsonDeserializer = (JsonDeserializer) abstractC38111ku3._valueHandler;
                AbstractC83613uS abstractC83613uS = (AbstractC83613uS) abstractC38111ku2._valueHandler;
                AbstractC83623uT abstractC83623uTA0J = (AbstractC83623uT) abstractC38111ku3._typeHandler;
                if (abstractC83623uTA0J == null) {
                    abstractC83623uTA0J = c4hk.A0J(c38921mD, abstractC38111ku3);
                }
                C83023t7 c83023t7 = new C83023t7(c4hk._factoryConfig._additionalDeserializers);
                while (true) {
                    if (c83023t7.hasNext()) {
                        abstractDeserializer = ((InterfaceC39021mQ) c83023t7.next()).AUQ(jsonDeserializer, abstractC83613uS, abstractC83623uTA0J, c83603uR);
                        if (abstractDeserializer != 0) {
                            break;
                        }
                    } else {
                        Class cls = c83603uR._class;
                        if (EnumMap.class.isAssignableFrom(cls)) {
                            AbstractC50874OgB abstractC50874OgBA0M = cls != EnumMap.class ? c4hk.A0M(c4mv, c38421lP) : null;
                            Class cls2 = abstractC38111ku2._class;
                            C39001mO[] c39001mOArr = C38991mN.A01;
                            if (!Enum.class.isAssignableFrom(cls2) || abstractC38111ku2._class == Enum.class) {
                                throw AnonymousClass001.A0L("Cannot construct EnumMap; generic (key) type not available");
                            }
                            abstractDeserializer = new EnumMapDeserializer(c83603uR, jsonDeserializer, abstractC50874OgBA0M, abstractC83623uTA0J);
                        } else {
                            if (c83603uR._class.isInterface() || c83603uR.A0V()) {
                                Class cls3 = (Class) C83643uV.A01.get(c83603uR._class.getName());
                                if (cls3 != null && (abstractC38111kuA07 = c38921mD._base._typeFactory.A07(c83603uR, cls3, true)) != null) {
                                    c38421lP = c38921mD.A0F(abstractC38111kuA07);
                                } else {
                                    if (c83603uR._typeHandler == null) {
                                        throw AnonymousClass002.A05(c83603uR, "Cannot find a deserializer for non-concrete Map type ", AnonymousClass001.A0k());
                                    }
                                    abstractDeserializer = new AbstractDeserializer(c38421lP);
                                }
                            } else {
                                String name = c83603uR._class.getName();
                                String strSubstring3 = name.startsWith("java.util.Collections$") ? name.substring(22) : null;
                                int i = 6;
                                if (strSubstring3 == null) {
                                    if (name.startsWith("java.util.ImmutableCollections$") && (r0 = name.substring(31)) != null) {
                                    }
                                    abstractC38111kuA07 = c83603uR;
                                } else if (!strSubstring3.startsWith("Unmodifiable") || (r0 = strSubstring3.substring(12)) == null) {
                                    if (!strSubstring3.startsWith("Singleton") || (strSubstring2 = strSubstring3.substring(9)) == null) {
                                        if (strSubstring3.startsWith("Synchronized") && (strSubstring = strSubstring3.substring(12)) != null && strSubstring.contains("Map")) {
                                            i = 10;
                                            return new StdDelegatingDeserializer(AbstractC70533Lk.A00(c83603uR, i));
                                        }
                                        abstractC38111kuA07 = c83603uR;
                                    } else {
                                        if (strSubstring2.contains("Map")) {
                                            i = 3;
                                            return new StdDelegatingDeserializer(AbstractC70533Lk.A00(c83603uR, i));
                                        }
                                        abstractC38111kuA07 = c83603uR;
                                    }
                                }
                            }
                            abstractDeserializer = new MapDeserializer(abstractC38111kuA07, jsonDeserializer, abstractC83613uS, c4hk.A0M(c4mv, c38421lP), abstractC83623uTA0J);
                            C38381lL c38381lL = c38421lP.A07;
                            C83743ui c83743uiA0A = c38921mD.A0A(c38381lL, Map.class);
                            if (c83743uiA0A == null) {
                                setEmptySet = null;
                                abstractDeserializer._ignorableProperties = setEmptySet;
                                Set set = abstractDeserializer._includableProperties;
                                abstractDeserializer._inclusionChecker = (set == null || setEmptySet != null) ? AnonymousClass583.A00(setEmptySet, set) : null;
                                AbstractC72713Vx abstractC72713VxA02 = c38921mD.A02();
                                Set set2 = abstractC72713VxA02 != null ? abstractC72713VxA02.A0A(c38381lL)._included : null;
                                abstractDeserializer._includableProperties = set2;
                                Set set3 = abstractDeserializer._ignorableProperties;
                                abstractDeserializer._inclusionChecker = (set2 == null || set3 != null) ? AnonymousClass583.A00(set3, set2) : null;
                            } else {
                                setEmptySet = c83743uiA0A._allowSetters ? Collections.emptySet() : c83743uiA0A._ignored;
                                if (setEmptySet == null || setEmptySet.isEmpty()) {
                                }
                                abstractDeserializer._ignorableProperties = setEmptySet;
                                Set set4 = abstractDeserializer._includableProperties;
                                if (set4 == null) {
                                    abstractDeserializer._inclusionChecker = (set4 == null || setEmptySet != null) ? AnonymousClass583.A00(setEmptySet, set4) : null;
                                    AbstractC72713Vx abstractC72713VxA022 = c38921mD.A02();
                                    if (abstractC72713VxA022 != null) {
                                    }
                                    abstractDeserializer._includableProperties = set2;
                                    Set set32 = abstractDeserializer._ignorableProperties;
                                    if (set2 == null) {
                                        abstractDeserializer._inclusionChecker = (set2 == null || set32 != null) ? AnonymousClass583.A00(set32, set2) : null;
                                    }
                                }
                            }
                        }
                    }
                }
                AbstractC39031mR[] abstractC39031mRArr2 = c4hk._factoryConfig._modifiers;
                if (abstractC39031mRArr2.length > 0) {
                    C83023t7 c83023t72 = new C83023t7(abstractC39031mRArr2);
                    if (c83023t72.hasNext()) {
                        c83023t72.next();
                        throw AnonymousClass001.A0R("modifyMapDeserializer");
                    }
                }
                return abstractDeserializer;
            }
            if (abstractC38111ku.A0X() && c38421lP.A02()._shape != EnumC38811m2.OBJECT) {
                C63872uv c63872uv = (C63872uv) abstractC38111ku;
                return c63872uv instanceof C83823us ? abstractC70223Jy.A0H(c4mv, c38421lP, (C83823us) c63872uv) : A01(c4mv, c63872uv, abstractC70223Jy);
            }
        }
        if (abstractC38111ku.A0A()) {
            AnonymousClass372 anonymousClass372 = (AnonymousClass372) abstractC38111ku;
            C4HK c4hk2 = (C4HK) abstractC70223Jy;
            AbstractC38111ku abstractC38111ku4 = anonymousClass372._referencedType;
            JsonDeserializer jsonDeserializer2 = (JsonDeserializer) abstractC38111ku4._valueHandler;
            C38921mD c38921mD2 = c4mv._config;
            AbstractC83623uT abstractC83623uTA0J2 = (AbstractC83623uT) abstractC38111ku4._typeHandler;
            if (abstractC83623uTA0J2 == null) {
                abstractC83623uTA0J2 = c4hk2.A0J(c38921mD2, abstractC38111ku4);
            }
            C83023t7 c83023t73 = new C83023t7(c4hk2._factoryConfig._additionalDeserializers);
            while (true) {
                if (c83023t73.hasNext()) {
                    jsonDeserializerAUY = ((InterfaceC39021mQ) c83023t73.next()).AUY(jsonDeserializer2, abstractC83623uTA0J2, anonymousClass372);
                    if (jsonDeserializerAUY != null) {
                        AbstractC39031mR[] abstractC39031mRArr3 = c4hk2._factoryConfig._modifiers;
                        if (abstractC39031mRArr3.length > 0) {
                            C83023t7 c83023t74 = new C83023t7(abstractC39031mRArr3);
                            if (c83023t74.hasNext()) {
                                c83023t74.next();
                                throw new NullPointerException("modifyReferenceDeserializer");
                            }
                        }
                    }
                } else {
                    jsonDeserializerAUY = null;
                    if (anonymousClass372.A0d(AtomicReference.class)) {
                        return new AtomicReferenceDeserializer(anonymousClass372, jsonDeserializer2, anonymousClass372._class == AtomicReference.class ? null : c4hk2.A0M(c4mv, c38421lP), abstractC83623uTA0J2);
                    }
                }
            }
            return jsonDeserializerAUY;
        }
        if (AbstractC38141kx.class.isAssignableFrom(abstractC38111ku._class)) {
            Class cls4 = abstractC38111ku._class;
            C83023t7 c83023t75 = new C83023t7(((C4HK) abstractC70223Jy)._factoryConfig._additionalDeserializers);
            while (c83023t75.hasNext()) {
                JsonDeserializer jsonDeserializerAUa = ((InterfaceC39021mQ) c83023t75.next()).AUa(cls4);
                if (jsonDeserializerAUa != null) {
                    return jsonDeserializerAUa;
                }
            }
            return cls4 == C2L6.class ? JsonNodeDeserializer.ObjectDeserializer.A00 : cls4 == C77173i9.class ? JsonNodeDeserializer.ArrayDeserializer.A00 : JsonNodeDeserializer.A00;
        }
        C38971mL c38971mL = (C38971mL) abstractC70223Jy;
        C83023t7 c83023t76 = new C83023t7(c38971mL._factoryConfig._additionalDeserializers);
        while (true) {
            if (c83023t76.hasNext()) {
                untypedObjectDeserializer = ((InterfaceC39021mQ) c83023t76.next()).AU6(abstractC38111ku);
                if (untypedObjectDeserializer != null) {
                    AbstractC39031mR[] abstractC39031mRArr4 = c38971mL._factoryConfig._modifiers;
                    if (abstractC39031mRArr4.length > 0) {
                        C83023t7 c83023t77 = new C83023t7(abstractC39031mRArr4);
                        if (c83023t77.hasNext()) {
                            c83023t77.next();
                            throw AnonymousClass001.A0R("modifyDeserializer");
                        }
                    }
                }
            } else {
                if (Throwable.class.isAssignableFrom(abstractC38111ku._class)) {
                    return C38971mL.A03(c4mv, c38971mL, c38421lP);
                }
                if (abstractC38111ku.A0V() && !abstractC38111ku._class.isPrimitive() && !abstractC38111ku.A0a()) {
                    C83023t7 c83023t78 = new C83023t7(c38971mL._factoryConfig._abstractTypeResolvers);
                    while (c83023t78.hasNext()) {
                        c83023t78.next();
                    }
                }
                Class cls5 = abstractC38111ku._class;
                if (cls5 == Object.class || cls5 == Serializable.class) {
                    C38921mD c38921mD3 = c4mv._config;
                    if (c38971mL._factoryConfig._abstractTypeResolvers.length > 0) {
                        abstractC38111kuA0F = c38971mL.A0F(c38921mD3, c38921mD3._base._typeFactory.A0A(List.class));
                        if (abstractC38111kuA0F._class == List.class) {
                            abstractC38111kuA0F = null;
                        }
                        abstractC38111kuA0F2 = c38971mL.A0F(c38921mD3, c38921mD3._base._typeFactory.A0A(Map.class));
                        if (abstractC38111kuA0F2._class == Map.class) {
                            abstractC38111kuA0F2 = null;
                        }
                    } else {
                        abstractC38111kuA0F = null;
                        abstractC38111kuA0F2 = null;
                    }
                    untypedObjectDeserializer = new UntypedObjectDeserializer(abstractC38111kuA0F, abstractC38111kuA0F2);
                } else if (cls5 == String.class || cls5 == CharSequence.class) {
                    untypedObjectDeserializer = StringDeserializer.A00;
                } else if (cls5 == Iterable.class) {
                    C38101kt c38101ktA09 = c4mv.A09();
                    AbstractC38111ku[] abstractC38111kuArrA06 = C38101kt.A06(abstractC38111ku, Iterable.class);
                    untypedObjectDeserializer = c38971mL.A0H(c4mv, c38421lP, c38101ktA09.A0B((abstractC38111kuArrA06 == null || abstractC38111kuArrA06.length != 1) ? C38101kt.A05 : abstractC38111kuArrA06[0], Collection.class));
                } else if (cls5 == Map.Entry.class) {
                    AbstractC38111ku abstractC38111kuA00 = AbstractC38111ku.A00(abstractC38111ku, 0);
                    AbstractC38111ku abstractC38111kuA002 = AbstractC38111ku.A00(abstractC38111ku, 1);
                    AbstractC83623uT abstractC83623uTA0J3 = (AbstractC83623uT) abstractC38111kuA002._typeHandler;
                    if (abstractC83623uTA0J3 == null) {
                        abstractC83623uTA0J3 = c38971mL.A0J(c4mv._config, abstractC38111kuA002);
                    }
                    untypedObjectDeserializer = new MapEntryDeserializer(abstractC38111ku, (JsonDeserializer) abstractC38111kuA002._valueHandler, (AbstractC83613uS) abstractC38111kuA00._valueHandler, abstractC83623uTA0J3);
                } else {
                    String name2 = cls5.getName();
                    if ((!cls5.isPrimitive() && !name2.startsWith("java.")) || ((untypedObjectDeserializer = C39411nU.A00(cls5, name2)) == null && (untypedObjectDeserializer = C3Lz.A00(cls5, name2)) == null)) {
                        if (cls5 == C39121mv.class) {
                            untypedObjectDeserializer = new TokenBufferDeserializer();
                        } else {
                            C57M c57m = C57M.A01;
                            Class<? super Object> superclass = abstractC38111ku._class;
                            if (C57M.A00 == null || superclass != Path.class) {
                                Class cls6 = C57M.A03;
                                if (cls6 == null || !cls6.isAssignableFrom(superclass)) {
                                    Class cls7 = C57M.A02;
                                    if (cls7 == null || !cls7.isAssignableFrom(superclass)) {
                                        String name3 = superclass.getName();
                                        str = (String) c57m._sqlDeserializers.get(name3);
                                        if (str == null) {
                                            if (name3.startsWith("javax.xml.")) {
                                                objA00 = C57M.A00(abstractC38111ku, "com.fasterxml.jackson.databind.ext.CoreXMLDeserializers");
                                                if (objA00 != null) {
                                                }
                                                untypedObjectDeserializer = C57O.A00(c4mv, cls5, name2);
                                            } else {
                                                do {
                                                    superclass = superclass.getSuperclass();
                                                    if (superclass == null || superclass == Object.class) {
                                                        break;
                                                    }
                                                } while (!superclass.getName().startsWith("javax.xml."));
                                                objA00 = C57M.A00(abstractC38111ku, "com.fasterxml.jackson.databind.ext.CoreXMLDeserializers");
                                                if (objA00 != null) {
                                                    untypedObjectDeserializer = ((InterfaceC39021mQ) objA00).AU6(abstractC38111ku);
                                                }
                                                untypedObjectDeserializer = C57O.A00(c4mv, cls5, name2);
                                            }
                                        }
                                    } else {
                                        str = "com.fasterxml.jackson.databind.ext.DOMDeserializer$DocumentDeserializer";
                                    }
                                } else {
                                    str = "com.fasterxml.jackson.databind.ext.DOMDeserializer$NodeDeserializer";
                                }
                                untypedObjectDeserializer = (JsonDeserializer) C57M.A00(abstractC38111ku, str);
                            } else {
                                untypedObjectDeserializer = new NioPathDeserializer();
                            }
                            if (untypedObjectDeserializer == null) {
                                untypedObjectDeserializer = C57O.A00(c4mv, cls5, name2);
                            }
                        }
                    }
                    abstractC39031mRArr = c38971mL._factoryConfig._modifiers;
                    if (abstractC39031mRArr.length > 0) {
                        C83023t7 c83023t79 = new C83023t7(abstractC39031mRArr);
                        if (c83023t79.hasNext()) {
                            c83023t79.next();
                            throw AnonymousClass001.A0R("modifyDeserializer");
                        }
                    }
                    if (untypedObjectDeserializer == null) {
                        Class cls8 = abstractC38111ku._class;
                        String strA05 = C38991mN.A05(cls8);
                        if (strA05 != null) {
                            throw AnonymousClass001.A0L(AbstractC10760Rg.A12("Cannot deserialize Class ", cls8.getName(), " (of type ", strA05, ") as a Bean"));
                        }
                        String name4 = cls8.getName();
                        if (name4.startsWith("net.sf.cglib.proxy.") || name4.startsWith("org.hibernate.proxy.")) {
                            throw C18O.A0S("Cannot deserialize Proxy class ", name4, " as a Bean");
                        }
                        try {
                            if (!Modifier.isStatic(cls8.getModifiers()) && cls8 != Object.class && !cls8.isPrimitive()) {
                                if (cls8.getEnclosingMethod() != null) {
                                    throw AnonymousClass001.A0L(AbstractC10760Rg.A12("Cannot deserialize Class ", name4, " (of type ", "local/anonymous", ") as a Bean"));
                                }
                            }
                        } catch (NullPointerException | SecurityException unused) {
                        }
                        C57P c57p = C57P.A01;
                        Class superclass2 = abstractC38111ku._class;
                        String name5 = superclass2.getName();
                        if (!c57p.A00.contains(name5)) {
                            if (!superclass2.isInterface()) {
                                if (name5.startsWith("org.springframework.")) {
                                    while (superclass2 != Object.class) {
                                        String simpleName = superclass2.getSimpleName();
                                        if (!"AbstractPointcutAdvisor".equals(simpleName) && !"AbstractApplicationContext".equals(simpleName)) {
                                            superclass2 = superclass2.getSuperclass();
                                            if (superclass2 == null) {
                                                break;
                                            }
                                        }
                                    }
                                } else if (name5.startsWith("com.mchange.v2.c3p0.")) {
                                }
                            }
                            String strA01 = C57Q.A01(abstractC38111ku);
                            if (strA01 != null && c4mv._config.AUU(abstractC38111ku._class) == null) {
                                return new UnsupportedTypeDeserializer(abstractC38111ku, strA01);
                            }
                            Class[] clsArr = C38971mL.A01;
                            try {
                                AbstractC50874OgB abstractC50874OgBA0M2 = c38971mL.A0M(c4mv, c38421lP);
                                AnonymousClass582 anonymousClass582 = new AnonymousClass582(c4mv, c38421lP);
                                anonymousClass582.A02 = abstractC50874OgBA0M2;
                                anonymousClass582.A0A = abstractC50874OgBA0M2.A0X(anonymousClass582.A0B);
                                C38971mL.A05(c4mv, anonymousClass582, c38971mL, c38421lP);
                                if (c38421lP.A00 != null) {
                                    C38971mL.A06(c4mv, anonymousClass582, c38421lP);
                                }
                                C38971mL.A04(c4mv, anonymousClass582, c38971mL, c38421lP);
                                C38971mL.A07(anonymousClass582, c38421lP);
                                AbstractC39031mR[] abstractC39031mRArr5 = c38971mL._factoryConfig._modifiers;
                                if (abstractC39031mRArr5.length > 0) {
                                    C83023t7 c83023t710 = new C83023t7(abstractC39031mRArr5);
                                    if (c83023t710.hasNext()) {
                                        c83023t710.next();
                                        throw AnonymousClass001.A0R("updateBuilder");
                                    }
                                }
                                JsonDeserializer jsonDeserializerA04 = (!abstractC38111ku.A0V() || abstractC50874OgBA0M2.A03()) ? anonymousClass582.A04() : anonymousClass582.A03();
                                AbstractC39031mR[] abstractC39031mRArr6 = c38971mL._factoryConfig._modifiers;
                                if (abstractC39031mRArr6.length > 0) {
                                    C83023t7 c83023t711 = new C83023t7(abstractC39031mRArr6);
                                    if (c83023t711.hasNext()) {
                                        c83023t711.next();
                                        throw AnonymousClass001.A0R("modifyDeserializer");
                                    }
                                }
                                return jsonDeserializerA04;
                            } catch (IllegalArgumentException e) {
                                C4R5 c4r5 = new C4R5(c4mv.A00, c38421lP, null, C38991mN.A0A(e));
                                c4r5.initCause(e);
                                throw c4r5;
                            } catch (NoClassDefFoundError e2) {
                                return new ErrorThrowingDeserializer(e2);
                            }
                        }
                        c4mv.A0i(c38421lP, "Illegal type (%s) to deserialize: prevented for security reasons", name5);
                        throw C0RU.createAndThrow();
                    }
                }
                if (untypedObjectDeserializer != null) {
                    abstractC39031mRArr = c38971mL._factoryConfig._modifiers;
                    if (abstractC39031mRArr.length > 0) {
                    }
                }
                if (untypedObjectDeserializer == null) {
                }
            }
        }
        return untypedObjectDeserializer;
    }

    public static JsonDeserializer A01(C4MV c4mv, C63872uv c63872uv, Object obj) {
        JsonDeserializer jsonDeserializerAUC;
        C4HK c4hk = (C4HK) obj;
        AbstractC38111ku abstractC38111ku = c63872uv._elementType;
        C38921mD c38921mD = c4mv._config;
        if (abstractC38111ku._typeHandler == null) {
            c4hk.A0J(c38921mD, abstractC38111ku);
        }
        C83023t7 c83023t7 = new C83023t7(c4hk._factoryConfig._additionalDeserializers);
        while (true) {
            if (!c83023t7.hasNext()) {
                jsonDeserializerAUC = null;
                break;
            }
            jsonDeserializerAUC = ((InterfaceC39021mQ) c83023t7.next()).AUC(c63872uv);
            if (jsonDeserializerAUC != null) {
                break;
            }
        }
        if (jsonDeserializerAUC != null) {
            AbstractC39031mR[] abstractC39031mRArr = c4hk._factoryConfig._modifiers;
            if (abstractC39031mRArr.length > 0) {
                C83023t7 c83023t72 = new C83023t7(abstractC39031mRArr);
                if (c83023t72.hasNext()) {
                    c83023t72.next();
                    throw new NullPointerException("modifyCollectionLikeDeserializer");
                }
            }
        }
        return jsonDeserializerAUC;
    }

    public static JsonDeserializer A02(C4MV c4mv, C63862uu c63862uu, Object obj) {
        JsonDeserializer jsonDeserializerAUR;
        C4HK c4hk = (C4HK) obj;
        AbstractC38111ku abstractC38111ku = c63862uu._keyType;
        AbstractC38111ku abstractC38111ku2 = c63862uu._valueType;
        C38921mD c38921mD = c4mv._config;
        JsonDeserializer jsonDeserializer = (JsonDeserializer) abstractC38111ku2._valueHandler;
        AbstractC83613uS abstractC83613uS = (AbstractC83613uS) abstractC38111ku._valueHandler;
        AbstractC83623uT abstractC83623uTA0J = (AbstractC83623uT) abstractC38111ku2._typeHandler;
        if (abstractC83623uTA0J == null) {
            abstractC83623uTA0J = c4hk.A0J(c38921mD, abstractC38111ku2);
        }
        C83023t7 c83023t7 = new C83023t7(c4hk._factoryConfig._additionalDeserializers);
        while (true) {
            if (!c83023t7.hasNext()) {
                jsonDeserializerAUR = null;
                break;
            }
            jsonDeserializerAUR = ((InterfaceC39021mQ) c83023t7.next()).AUR(jsonDeserializer, abstractC83613uS, abstractC83623uTA0J, c63862uu);
            if (jsonDeserializerAUR != null) {
                break;
            }
        }
        if (jsonDeserializerAUR != null) {
            AbstractC39031mR[] abstractC39031mRArr = c4hk._factoryConfig._modifiers;
            if (abstractC39031mRArr.length > 0) {
                C83023t7 c83023t72 = new C83023t7(abstractC39031mRArr);
                if (c83023t72.hasNext()) {
                    c83023t72.next();
                    throw new NullPointerException("modifyMapLikeDeserializer");
                }
            }
        }
        return jsonDeserializerAUR;
    }

    public static boolean A03(AbstractC38111ku abstractC38111ku) {
        if (!abstractC38111ku.A0c()) {
            return false;
        }
        AbstractC38111ku abstractC38111kuA0B = abstractC38111ku.A0B();
        if (abstractC38111kuA0B == null || (abstractC38111kuA0B._valueHandler == null && abstractC38111kuA0B._typeHandler == null)) {
            return abstractC38111ku.A0Z() && abstractC38111ku.A0C()._valueHandler != null;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0201: INVOKE (r3 I:X.4HE), (r2 I:X.1ku), (r0 I:java.lang.String) VIRTUAL call: X.4HE.A0C(X.1ku, java.lang.String):void A[Catch: all -> 0x0210, MD:(X.1ku, java.lang.String):void (m), TRY_LEAVE], block:B:126:0x01fd */
    /* JADX WARN: Removed duplicated region for block: B:100:0x018b A[PHI: r5
      0x018b: PHI (r5v6 com.fasterxml.jackson.databind.JsonDeserializer) = (r5v4 com.fasterxml.jackson.databind.JsonDeserializer), (r5v7 com.fasterxml.jackson.databind.JsonDeserializer) binds: [B:93:0x0174, B:97:0x0186] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x018d A[Catch: all -> 0x0210, TRY_ENTER, TryCatch #0 {all -> 0x0210, blocks: (B:25:0x005e, B:27:0x006b, B:29:0x0071, B:32:0x007b, B:34:0x0093, B:36:0x00a3, B:38:0x00a9, B:101:0x018d, B:104:0x0195, B:106:0x0199, B:108:0x01a4, B:129:0x020a, B:130:0x020f, B:110:0x01ab, B:39:0x00b8, B:74:0x0120, B:75:0x012b, B:77:0x012f, B:79:0x0135, B:81:0x013f, B:83:0x0145, B:85:0x014b, B:86:0x0150, B:88:0x0156, B:90:0x015c, B:92:0x016a, B:93:0x0174, B:94:0x017e, B:42:0x00c2, B:44:0x00c8, B:46:0x00ce, B:48:0x00d2, B:50:0x00d8, B:52:0x00de, B:53:0x00e4, B:55:0x00ea, B:57:0x00ee, B:59:0x00f4, B:61:0x00f8, B:63:0x0100, B:65:0x0104, B:68:0x010c, B:112:0x01b6, B:113:0x01c8, B:70:0x0112, B:71:0x0116, B:31:0x0077, B:126:0x01fd, B:107:0x019e), top: B:143:0x005e, outer: #3, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b8 A[Catch: IllegalArgumentException -> 0x01fc, all -> 0x0210, TryCatch #2 {IllegalArgumentException -> 0x01fc, blocks: (B:25:0x005e, B:27:0x006b, B:29:0x0071, B:32:0x007b, B:34:0x0093, B:36:0x00a3, B:38:0x00a9, B:39:0x00b8, B:74:0x0120, B:75:0x012b, B:77:0x012f, B:79:0x0135, B:81:0x013f, B:83:0x0145, B:85:0x014b, B:86:0x0150, B:88:0x0156, B:90:0x015c, B:92:0x016a, B:93:0x0174, B:94:0x017e, B:42:0x00c2, B:44:0x00c8, B:46:0x00ce, B:48:0x00d2, B:50:0x00d8, B:52:0x00de, B:53:0x00e4, B:55:0x00ea, B:57:0x00ee, B:59:0x00f4, B:61:0x00f8, B:63:0x0100, B:65:0x0104, B:68:0x010c, B:112:0x01b6, B:113:0x01c8, B:70:0x0112, B:71:0x0116, B:31:0x0077), top: B:143:0x005e, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0112 A[Catch: IllegalArgumentException -> 0x01fc, all -> 0x0210, PHI: r14
      0x0112: PHI (r14v1 java.lang.Object) = (r14v0 java.lang.Object), (r14v3 java.lang.Object) binds: [B:60:0x00f6, B:69:0x0110] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {IllegalArgumentException -> 0x01fc, blocks: (B:25:0x005e, B:27:0x006b, B:29:0x0071, B:32:0x007b, B:34:0x0093, B:36:0x00a3, B:38:0x00a9, B:39:0x00b8, B:74:0x0120, B:75:0x012b, B:77:0x012f, B:79:0x0135, B:81:0x013f, B:83:0x0145, B:85:0x014b, B:86:0x0150, B:88:0x0156, B:90:0x015c, B:92:0x016a, B:93:0x0174, B:94:0x017e, B:42:0x00c2, B:44:0x00c8, B:46:0x00ce, B:48:0x00d2, B:50:0x00d8, B:52:0x00de, B:53:0x00e4, B:55:0x00ea, B:57:0x00ee, B:59:0x00f4, B:61:0x00f8, B:63:0x0100, B:65:0x0104, B:68:0x010c, B:112:0x01b6, B:113:0x01c8, B:70:0x0112, B:71:0x0116, B:31:0x0077), top: B:143:0x005e, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x018a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonDeserializer A04(C4MV c4mv, AbstractC38111ku abstractC38111ku, AbstractC70223Jy abstractC70223Jy) {
        JsonDeserializer jsonDeserializer;
        C4HE c4heA0C;
        AbstractC38111ku abstractC38111kuA0F;
        Object objA0b;
        AbstractC38111ku abstractC38111kuA0C;
        Object objA0g;
        AbstractC83613uS abstractC83613uSA0M;
        InterfaceC55881Rrc interfaceC55881RrcA00;
        JsonDeserialize jsonDeserialize;
        Class clsBuilder;
        InterfaceC55881Rrc interfaceC55881RrcA0A;
        JsonDeserializer jsonDeserializer2;
        if (abstractC38111ku == null) {
            throw AnonymousClass001.A0R("Null 'propertyType' passed");
        }
        if (A03(abstractC38111ku) || (jsonDeserializer = (JsonDeserializer) ((C38031km) this._cachedDeserializers).A00.get(abstractC38111ku)) == null) {
            boolean zA03 = A03(abstractC38111ku);
            if (!zA03 && (jsonDeserializer2 = (JsonDeserializer) ((C38031km) this._cachedDeserializers).A00.get(abstractC38111ku)) != null) {
                return jsonDeserializer2;
            }
            this._incompleteDeserializersLock.lock();
            if (!zA03) {
                try {
                    JsonDeserializer jsonDeserializer3 = (JsonDeserializer) ((C38031km) this._cachedDeserializers).A00.get(abstractC38111ku);
                    if (jsonDeserializer3 != null) {
                    }
                    return jsonDeserializer3;
                } finally {
                    this._incompleteDeserializersLock.unlock();
                }
            }
            HashMap map = this._incompleteDeserializers;
            int size = map.size();
            if (size <= 0 || (jsonDeserializer3 = (JsonDeserializer) map.get(abstractC38111ku)) == null) {
                jsonDeserializer = null;
                try {
                    try {
                        AbstractC38111ku abstractC38111kuA0F2 = abstractC38111ku;
                        C38921mD c38921mD = c4mv._config;
                        if (abstractC38111ku.A0V() || abstractC38111ku.A0Z() || abstractC38111ku.A0X()) {
                            abstractC38111kuA0F2 = abstractC70223Jy.A0F(c38921mD, abstractC38111ku);
                        }
                        C38421lP c38421lPA04 = ((C63352tm) c38921mD._base._classIntrospector).A04(c38921mD, abstractC38111kuA0F2, c38921mD);
                        C38381lL c38381lL = c38421lPA04.A07;
                        Object objA0e = c4mv._config.A02().A0e(c38381lL);
                        if (objA0e != null) {
                            JsonDeserializer jsonDeserializerA0K = c4mv.A0K(objA0e);
                            Object objA0d = c4mv._config.A02().A0d(c38381lL);
                            JsonDeserializer jsonDeserializerA00 = (objA0d == null || (interfaceC55881RrcA0A = c4mv.A0A(objA0d)) == null) ? jsonDeserializerA0K : new StdDelegatingDeserializer(interfaceC55881RrcA0A.AtO(c4mv.A09()), jsonDeserializerA0K, interfaceC55881RrcA0A);
                            if (jsonDeserializerA00 != null) {
                                if (jsonDeserializerA00 != null) {
                                    if (zA03) {
                                        boolean z = jsonDeserializerA00.A0X();
                                        if (jsonDeserializerA00 instanceof C45M) {
                                            this._incompleteDeserializers.put(abstractC38111ku, jsonDeserializerA00);
                                            try {
                                                ((C45M) jsonDeserializerA00).CsC(c4mv);
                                                this._incompleteDeserializers.remove(abstractC38111ku);
                                            } catch (Throwable th) {
                                                this._incompleteDeserializers.remove(abstractC38111ku);
                                                throw th;
                                            }
                                        }
                                        if (z) {
                                            ((C38031km) this._cachedDeserializers).A00.put(abstractC38111ku, jsonDeserializerA00);
                                        }
                                        jsonDeserializer = jsonDeserializerA00;
                                    }
                                }
                                if (size == 0) {
                                    HashMap map2 = this._incompleteDeserializers;
                                    if (map2.size() > 0) {
                                        map2.clear();
                                    }
                                }
                                if (jsonDeserializer == null) {
                                    Class cls = abstractC38111ku._class;
                                    C39001mO[] c39001mOArr = C38991mN.A01;
                                    int modifiers = cls.getModifiers() & 1536;
                                    c4mv.A0C(abstractC38111ku, AnonymousClass001.A0Z(abstractC38111ku, modifiers == 0 ? "Cannot find a Value deserializer for type " : "Cannot find a Value deserializer for abstract type ", AnonymousClass001.A0k()));
                                    throw C0RU.createAndThrow();
                                }
                            } else {
                                AbstractC38111ku abstractC38111kuA0M = abstractC38111kuA0F2;
                                AbstractC72713Vx abstractC72713VxA02 = c4mv._config.A02();
                                if (abstractC72713VxA02 == null) {
                                    abstractC38111kuA0F = abstractC38111kuA0F2;
                                } else {
                                    if (abstractC38111kuA0F2.A0Z() && (abstractC38111kuA0C = abstractC38111kuA0F2.A0C()) != null && abstractC38111kuA0C._valueHandler == null && (objA0g = abstractC72713VxA02.A0g(c38381lL)) != null && (abstractC83613uSA0M = c4mv.A0M(objA0g)) != null) {
                                        abstractC38111kuA0M = ((C63862uu) abstractC38111kuA0M).A0j(abstractC83613uSA0M);
                                    }
                                    AbstractC38111ku abstractC38111kuA0B = abstractC38111kuA0M.A0B();
                                    if (abstractC38111kuA0B != null && abstractC38111kuA0B._valueHandler == null && (objA0b = abstractC72713VxA02.A0b(c38381lL)) != null) {
                                        if (objA0b instanceof JsonDeserializer) {
                                            abstractC38111kuA0M = abstractC38111kuA0M.A0M(objA0b);
                                        } else {
                                            if (!(objA0b instanceof Class)) {
                                                throw AnonymousClass001.A0P(AbstractC10760Rg.A12("AnnotationIntrospector.", "findContentDeserializer", "() returned value of type ", AnonymousClass001.A0Y(objA0b), ": expected type JsonSerializer or Class<JsonSerializer> instead"));
                                            }
                                            Class cls2 = (Class) objA0b;
                                            if (cls2 != JsonDeserializer.None.class && !C38991mN.A0K(cls2) && cls2 != null && (objA0b = c4mv.A0K(cls2)) != null) {
                                            }
                                        }
                                    }
                                    abstractC38111kuA0F = abstractC72713VxA02.A0F(abstractC38111kuA0M, c4mv._config, c38381lL);
                                }
                                if (abstractC38111kuA0F != abstractC38111kuA0F2) {
                                    c38421lPA04 = ((C63352tm) c38921mD._base._classIntrospector).A04(c38921mD, abstractC38111kuA0F, c38921mD);
                                    abstractC38111kuA0F2 = abstractC38111kuA0F;
                                }
                                AbstractC72713Vx abstractC72713Vx = c38421lPA04.A04;
                                if (abstractC72713Vx != null) {
                                    C38381lL c38381lL2 = c38421lPA04.A07;
                                    if (!(abstractC72713Vx instanceof C38001kZ) || (jsonDeserialize = (JsonDeserialize) c38381lL2.A07(JsonDeserialize.class)) == null || (clsBuilder = jsonDeserialize.builder()) == null || C38991mN.A0K(clsBuilder)) {
                                        Object objA0d2 = abstractC72713Vx.A0d(c38381lL2);
                                        if (objA0d2 != null && (interfaceC55881RrcA00 = C38421lP.A00(c38421lPA04, objA0d2)) != null) {
                                            AbstractC38111ku abstractC38111kuAtO = interfaceC55881RrcA00.AtO(c4mv.A09());
                                            if (abstractC38111kuAtO._class != abstractC38111kuA0F2._class) {
                                                c38421lPA04 = ((C63352tm) c38921mD._base._classIntrospector).A04(c38921mD, abstractC38111kuAtO, c38921mD);
                                            }
                                            jsonDeserializerA00 = new StdDelegatingDeserializer(abstractC38111kuAtO, A00(c4mv, abstractC38111kuAtO, abstractC70223Jy, c38421lPA04), interfaceC55881RrcA00);
                                            if (zA03) {
                                            }
                                        }
                                        jsonDeserializerA00 = A00(c4mv, abstractC38111kuA0F2, abstractC70223Jy, c38421lPA04);
                                        if (jsonDeserializerA00 != null) {
                                        }
                                        if (size == 0) {
                                        }
                                        if (jsonDeserializer == null) {
                                        }
                                    } else {
                                        jsonDeserializerA00 = abstractC70223Jy.A0E(c4mv, abstractC38111kuA0F2, clsBuilder);
                                        if (jsonDeserializerA00 != null) {
                                        }
                                        if (size == 0) {
                                        }
                                        if (jsonDeserializer == null) {
                                        }
                                    }
                                } else {
                                    jsonDeserializerA00 = A00(c4mv, abstractC38111kuA0F2, abstractC70223Jy, c38421lPA04);
                                    if (jsonDeserializerA00 != null) {
                                    }
                                    if (size == 0) {
                                    }
                                    if (jsonDeserializer == null) {
                                    }
                                }
                            }
                        }
                    } catch (IllegalArgumentException e) {
                        c4heA0C.A0C(abstractC38111ku, C38991mN.A0A(e));
                        throw C0RU.createAndThrow();
                    }
                } catch (Throwable th2) {
                    if (size == 0) {
                        HashMap map3 = this._incompleteDeserializers;
                        if (map3.size() > 0) {
                            map3.clear();
                        }
                    }
                    throw th2;
                }
            }
            return jsonDeserializer3;
        }
        return jsonDeserializer;
    }

    public Object writeReplace() {
        this._incompleteDeserializers.clear();
        return this;
    }
}
