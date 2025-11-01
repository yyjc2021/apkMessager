package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC38111ku;
import p000X.AbstractC50874OgB;
import p000X.AbstractC52758Pst;
import p000X.AbstractC65042x3;
import p000X.AbstractC72713Vx;
import p000X.AbstractC78133k5;
import p000X.AbstractC83613uS;
import p000X.AbstractC83623uT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass581;
import p000X.AnonymousClass583;
import p000X.C0RU;
import p000X.C18N;
import p000X.C38991mN;
import p000X.C45M;
import p000X.C4HE;
import p000X.C4MV;
import p000X.C4R4;
import p000X.C4RK;
import p000X.C4RM;
import p000X.C4U9;
import p000X.C53772Qal;
import p000X.C54707RJm;
import p000X.C83743ui;
import p000X.EnumC38841m5;
import p000X.EnumC39341nK;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC882849j;
import p000X.InterfaceC89324Ep;
import p000X.PDZ;
import p000X.QZZ;
import redex.C$StoreFenceHelper;

@JacksonStdImpl
/* loaded from: classes3.dex */
public class MapDeserializer extends ContainerDeserializerBase implements C45M, InterfaceC882849j {
    public static final long serialVersionUID = 1;
    public boolean _checkDupSquash;
    public JsonDeserializer _delegateDeserializer;
    public final boolean _hasDefaultCreator;
    public Set _ignorableProperties;
    public Set _includableProperties;
    public C54707RJm _inclusionChecker;
    public final AbstractC83613uS _keyDeserializer;
    public QZZ _propertyBasedCreator;
    public boolean _standardStringKey;
    public final JsonDeserializer _valueDeserializer;
    public final AbstractC50874OgB _valueInstantiator;
    public final AbstractC83623uT _valueTypeDeserializer;

    public MapDeserializer(JsonDeserializer jsonDeserializer, AbstractC83613uS abstractC83613uS, InterfaceC89324Ep interfaceC89324Ep, MapDeserializer mapDeserializer, AbstractC83623uT abstractC83623uT, Set set, Set set2) {
        super(interfaceC89324Ep, mapDeserializer, mapDeserializer._unwrapSingle);
        this._keyDeserializer = abstractC83613uS;
        this._valueDeserializer = jsonDeserializer;
        this._valueTypeDeserializer = abstractC83623uT;
        this._valueInstantiator = mapDeserializer._valueInstantiator;
        this._propertyBasedCreator = mapDeserializer._propertyBasedCreator;
        this._delegateDeserializer = mapDeserializer._delegateDeserializer;
        this._hasDefaultCreator = mapDeserializer._hasDefaultCreator;
        this._ignorableProperties = set;
        this._includableProperties = set2;
        this._inclusionChecker = (set2 == null && set == null) ? null : AnonymousClass583.A00(set, set2);
        this._standardStringKey = A05(this._containerType, abstractC83613uS);
        this._checkDupSquash = mapDeserializer._checkDupSquash;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0086 A[Catch: Exception -> 0x008d, TRY_ENTER, TryCatch #0 {Exception -> 0x008d, blocks: (B:29:0x007c, B:20:0x0053, B:22:0x0057, B:24:0x005b, B:26:0x0064, B:27:0x0069, B:32:0x0086), top: B:37:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0030 -> B:7:0x001d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Map A00(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws Throwable {
        Object objA0P;
        QZZ qzz = this._propertyBasedCreator;
        String strA26 = null;
        C53772Qal c53772QalA01 = qzz.A01(abstractC78133k5, c4mv, null);
        JsonDeserializer jsonDeserializer = this._valueDeserializer;
        AbstractC83623uT abstractC83623uT = this._valueTypeDeserializer;
        if (abstractC78133k5.A1X()) {
            strA26 = abstractC78133k5.A26();
        } else if (abstractC78133k5.A1b(EnumC39391nP.A03)) {
            strA26 = abstractC78133k5.A1p();
        }
        if (strA26 == null) {
            EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
            C54707RJm c54707RJm = this._inclusionChecker;
            if (c54707RJm == null || !c54707RJm.A00(strA26)) {
                AnonymousClass581 anonymousClass581 = (AnonymousClass581) qzz.A01.get(strA26);
                if (anonymousClass581 == null) {
                    Object objA00 = this._keyDeserializer.A00(c4mv, strA26);
                    try {
                        if (enumC39391nPA22 != EnumC39391nP.A09) {
                            objA0P = abstractC83623uT == null ? jsonDeserializer.A0P(abstractC78133k5, c4mv) : jsonDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT);
                        } else if (!this._skipNullValues) {
                            objA0P = this._nullProvider.B2d(c4mv);
                        }
                        C4RK c4rk = new C4RK(c53772QalA01.A03, objA0P);
                        c4rk.A00 = objA00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c53772QalA01.A03 = c4rk;
                    } catch (Exception e) {
                        ContainerDeserializerBase.A06(c4mv, this._containerType._class, strA26, e);
                        throw C0RU.createAndThrow();
                    }
                } else if (c53772QalA01.A03(anonymousClass581, anonymousClass581.A0F(abstractC78133k5, c4mv))) {
                    abstractC78133k5.A22();
                    Map map = (Map) qzz.A02(c4mv, c53772QalA01);
                    A02(abstractC78133k5, c4mv, map);
                    return map;
                }
            } else {
                abstractC78133k5.A2B();
            }
            strA26 = abstractC78133k5.A26();
            if (strA26 == null) {
                return (Map) qzz.A02(c4mv, c53772QalA01);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x00b3 -> B:46:0x00a0). Please report as a decompilation issue!!! */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws Throwable {
        String strA26;
        Object objA0P;
        Object objA0s;
        if (this._propertyBasedCreator != null) {
            return A00(abstractC78133k5, c4mv);
        }
        JsonDeserializer jsonDeserializer = this._delegateDeserializer;
        if (jsonDeserializer == null) {
            if (this._hasDefaultCreator) {
                int iA14 = abstractC78133k5.A14();
                if (iA14 == 1 || iA14 == 2) {
                    Map map = (Map) this._valueInstantiator.A0A(c4mv);
                    if (this._standardStringKey) {
                        JsonDeserializer jsonDeserializer2 = this._valueDeserializer;
                        AbstractC83623uT abstractC83623uT = this._valueTypeDeserializer;
                        boolean z = jsonDeserializer2.A0O() != null;
                        C4U9 c4u9 = z ? new C4U9(this._containerType.A0B()._class, map) : null;
                        if (abstractC78133k5.A1X()) {
                            strA26 = abstractC78133k5.A26();
                        } else {
                            EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
                            if (enumC39391nPA2C != EnumC39391nP.A02) {
                                EnumC39391nP enumC39391nP = EnumC39391nP.A03;
                                if (enumC39391nPA2C != enumC39391nP) {
                                    c4mv.A0a(enumC39391nP, this, null, new Object[0]);
                                } else {
                                    strA26 = abstractC78133k5.A1p();
                                }
                            }
                        }
                        if (strA26 != null) {
                            EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                            C54707RJm c54707RJm = this._inclusionChecker;
                            if (c54707RJm == null || !c54707RJm.A00(strA26)) {
                                try {
                                } catch (PDZ e) {
                                    A03(c4mv, e, c4u9, strA26);
                                } catch (Exception e2) {
                                    ContainerDeserializerBase.A06(c4mv, map, strA26, e2);
                                    throw C0RU.createAndThrow();
                                }
                                if (enumC39391nPA22 != EnumC39391nP.A09) {
                                    objA0P = abstractC83623uT == null ? jsonDeserializer2.A0P(abstractC78133k5, c4mv) : jsonDeserializer2.A0Q(abstractC78133k5, c4mv, abstractC83623uT);
                                } else if (!this._skipNullValues) {
                                    objA0P = this._nullProvider.B2d(c4mv);
                                }
                                if (z) {
                                    List list = c4u9.A01;
                                    (list.isEmpty() ? c4u9.A02 : ((C4RM) list.get(list.size() - 1)).A02).put(strA26, objA0P);
                                } else {
                                    Object objPut = map.put(strA26, objA0P);
                                    if (objPut != null) {
                                        A04(c4mv, strA26, objPut, objA0P, map);
                                    }
                                }
                            } else {
                                abstractC78133k5.A2B();
                            }
                            strA26 = abstractC78133k5.A26();
                            if (strA26 != null) {
                            }
                        }
                    } else {
                        A02(abstractC78133k5, c4mv, map);
                    }
                    return map;
                }
                if (iA14 == 3) {
                    objA0s = A0s(abstractC78133k5, c4mv);
                } else if (iA14 != 5) {
                    if (iA14 != 6) {
                        C4HE.A01(abstractC78133k5, c4mv, this);
                    } else {
                        objA0s = A0t(abstractC78133k5, c4mv);
                    }
                }
            } else {
                c4mv.A0f(this._valueInstantiator, this._containerType._class, "no default constructor found", C18N.A1Z());
            }
            throw C0RU.createAndThrow();
        }
        objA0s = this._valueInstantiator.A0G(c4mv, jsonDeserializer.A0P(abstractC78133k5, c4mv));
        return (Map) objA0s;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x006c -> B:15:0x0055). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A02(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Map map) throws Throwable {
        C4U9 c4u9;
        String strA26;
        Object objA0P;
        AbstractC83613uS abstractC83613uS = this._keyDeserializer;
        JsonDeserializer jsonDeserializer = this._valueDeserializer;
        AbstractC83623uT abstractC83623uT = this._valueTypeDeserializer;
        boolean zA1S = AnonymousClass001.A1S(jsonDeserializer.A0O());
        if (zA1S) {
            Class cls = this._containerType.A0B()._class;
            c4u9 = new C4U9();
            c4u9.A01 = AnonymousClass001.A0t();
            c4u9.A00 = cls;
            c4u9.A02 = map;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c4u9 = null;
        }
        if (abstractC78133k5.A1X()) {
            strA26 = abstractC78133k5.A26();
        } else {
            EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
            EnumC39391nP enumC39391nP = EnumC39391nP.A03;
            if (enumC39391nPA2C != enumC39391nP) {
                if (enumC39391nPA2C != EnumC39391nP.A02) {
                    c4mv.A0a(enumC39391nP, this, null, new Object[0]);
                    throw C0RU.createAndThrow();
                }
                return;
            }
            strA26 = abstractC78133k5.A1p();
        }
        if (strA26 == null) {
            Object objA00 = abstractC83613uS.A00(c4mv, strA26);
            EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
            C54707RJm c54707RJm = this._inclusionChecker;
            if (c54707RJm == null || !c54707RJm.A00(strA26)) {
                try {
                } catch (PDZ e) {
                    A03(c4mv, e, c4u9, objA00);
                } catch (Exception e2) {
                    ContainerDeserializerBase.A06(c4mv, map, strA26, e2);
                    throw C0RU.createAndThrow();
                }
                if (enumC39391nPA22 != EnumC39391nP.A09) {
                    objA0P = abstractC83623uT == null ? jsonDeserializer.A0P(abstractC78133k5, c4mv) : jsonDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT);
                } else if (!this._skipNullValues) {
                    objA0P = this._nullProvider.B2d(c4mv);
                }
                if (zA1S) {
                    List list = c4u9.A01;
                    (list.isEmpty() ? c4u9.A02 : ((C4RM) list.get(list.size() - 1)).A02).put(objA00, objA0P);
                } else {
                    Object objPut = map.put(objA00, objA0P);
                    if (objPut != null) {
                        A04(c4mv, objA00, objPut, objA0P, map);
                    }
                }
            } else {
                abstractC78133k5.A2B();
            }
            strA26 = abstractC78133k5.A26();
            if (strA26 == null) {
            }
        }
    }

    private void A03(C4MV c4mv, PDZ pdz, C4U9 c4u9, Object obj) throws C4R4 {
        if (c4u9 == null) {
            c4mv.A0e(this, AnonymousClass001.A0Z(pdz, "Unresolved forward reference but no identity info: ", AnonymousClass001.A0k()), C18N.A1Z());
            throw C0RU.createAndThrow();
        }
        Class cls = c4u9.A00;
        C4RM c4rm = new C4RM();
        ((AbstractC52758Pst) c4rm).A00 = pdz;
        ((AbstractC52758Pst) c4rm).A01 = cls;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4rm.A02 = C18N.A10();
        c4rm.A00 = c4u9;
        c4rm.A01 = obj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4u9.A01.add(c4rm);
        pdz._roid.A00(c4rm);
    }

    @NeverInline
    private void A04(C4MV c4mv, Object obj, Object obj2, Object obj3, Map map) {
        if (this._checkDupSquash && c4mv.A0q(EnumC39341nK.DUPLICATE_PROPERTIES)) {
            if (obj2 instanceof List) {
                ((List) obj2).add(obj3);
                map.put(obj, obj2);
            } else {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                arrayListA0t.add(obj2);
                arrayListA0t.add(obj3);
                map.put(obj, arrayListA0t);
            }
        }
    }

    public static final boolean A05(AbstractC38111ku abstractC38111ku, AbstractC83613uS abstractC83613uS) {
        AbstractC38111ku abstractC38111kuA0C;
        Class cls;
        return abstractC83613uS == null || (abstractC38111kuA0C = abstractC38111ku.A0C()) == null || (((cls = abstractC38111kuA0C._class) == String.class || cls == Object.class) && C38991mN.A0N(abstractC83613uS));
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) {
        return abstractC83623uT.A07(abstractC78133k5, c4mv);
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00ea: INVOKE (r9v0 ?? I:X.4MV), (r10v1 ?? I:java.lang.Object), (r2 I:java.lang.String), (r0 I:java.lang.Throwable) STATIC call: com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase.A06(X.4MV, java.lang.Object, java.lang.String, java.lang.Throwable):void A[MD:(X.4MV, java.lang.Object, java.lang.String, java.lang.Throwable):void throws java.lang.Throwable (m)], block:B:69:0x00ea */
    /* JADX WARN: Path cross not found for [B:29:0x005d, B:25:0x004f], limit reached: 73 */
    /* JADX WARN: Path cross not found for [B:57:0x00bf, B:53:0x00b1], limit reached: 73 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0093  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0046 -> B:16:0x0033). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00a8 -> B:44:0x0091). Please report as a decompilation issue!!! */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object A0R(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) throws Throwable {
        String strA06;
        String strA26;
        Object objA0P;
        EnumC39391nP enumC39391nP;
        String strA262;
        Object objA0P2;
        Map map = (Map) obj;
        abstractC78133k5.A1O(map);
        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
        if (enumC39391nPA2C == EnumC39391nP.A06 || enumC39391nPA2C == EnumC39391nP.A03) {
            try {
                if (this._standardStringKey) {
                    JsonDeserializer jsonDeserializer = this._valueDeserializer;
                    AbstractC83623uT abstractC83623uT = this._valueTypeDeserializer;
                    if (abstractC78133k5.A1X()) {
                        strA262 = abstractC78133k5.A26();
                    } else {
                        enumC39391nP = EnumC39391nP.A03;
                        if (enumC39391nPA2C == enumC39391nP) {
                            strA262 = abstractC78133k5.A1p();
                        }
                        c4mv.A0a(enumC39391nP, this, null, C18N.A1Z());
                    }
                    if (strA262 != null) {
                        EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                        C54707RJm c54707RJm = this._inclusionChecker;
                        if (c54707RJm != null && c54707RJm.A00(strA262)) {
                            abstractC78133k5.A2B();
                        } else if (enumC39391nPA22 != EnumC39391nP.A09) {
                            Object obj2 = map.get(strA262);
                            objA0P2 = obj2 == null ? abstractC83623uT == null ? jsonDeserializer.A0P(abstractC78133k5, c4mv) : jsonDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT) : abstractC83623uT == null ? jsonDeserializer.A0R(abstractC78133k5, c4mv, obj2) : jsonDeserializer.A0L(abstractC78133k5, c4mv, abstractC83623uT, obj2);
                            if (objA0P2 != obj2) {
                                map.put(strA262, objA0P2);
                            }
                        } else if (!this._skipNullValues) {
                            objA0P2 = this._nullProvider.B2d(c4mv);
                            map.put(strA262, objA0P2);
                        }
                        strA262 = abstractC78133k5.A26();
                        if (strA262 != null) {
                        }
                    }
                    return map;
                }
                AbstractC83613uS abstractC83613uS = this._keyDeserializer;
                JsonDeserializer jsonDeserializer2 = this._valueDeserializer;
                AbstractC83623uT abstractC83623uT2 = this._valueTypeDeserializer;
                if (abstractC78133k5.A1X()) {
                    strA26 = abstractC78133k5.A26();
                } else {
                    enumC39391nP = EnumC39391nP.A03;
                    if (enumC39391nPA2C == enumC39391nP) {
                        strA26 = abstractC78133k5.A1p();
                    }
                    c4mv.A0a(enumC39391nP, this, null, C18N.A1Z());
                }
                if (strA26 != null) {
                    Object objA00 = abstractC83613uS.A00(c4mv, strA26);
                    EnumC39391nP enumC39391nPA222 = abstractC78133k5.A22();
                    C54707RJm c54707RJm2 = this._inclusionChecker;
                    if (c54707RJm2 != null && c54707RJm2.A00(strA26)) {
                        abstractC78133k5.A2B();
                    } else if (enumC39391nPA222 != EnumC39391nP.A09) {
                        Object obj3 = map.get(objA00);
                        objA0P = obj3 == null ? abstractC83623uT2 == null ? jsonDeserializer2.A0P(abstractC78133k5, c4mv) : jsonDeserializer2.A0Q(abstractC78133k5, c4mv, abstractC83623uT2) : abstractC83623uT2 == null ? jsonDeserializer2.A0R(abstractC78133k5, c4mv, obj3) : jsonDeserializer2.A0L(abstractC78133k5, c4mv, abstractC83623uT2, obj3);
                        if (objA0P != obj3) {
                            map.put(objA00, objA0P);
                        }
                    } else if (!this._skipNullValues) {
                        objA0P = this._nullProvider.B2d(c4mv);
                        map.put(objA00, objA0P);
                    }
                    strA26 = abstractC78133k5.A26();
                    if (strA26 != null) {
                    }
                }
                return map;
            } catch (Exception e) {
                ContainerDeserializerBase.A06(c4mv, map, strA06, e);
                throw C0RU.createAndThrow();
            }
        }
        c4mv.A0Y(abstractC78133k5, this._containerType._class);
        throw C0RU.createAndThrow();
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.Map;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean A0X() {
        return this._valueDeserializer == null && this._keyDeserializer == null && this._valueTypeDeserializer == null && this._ignorableProperties == null && this._includableProperties == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a4 A[PHI: r10
      0x00a4: PHI (r10v1 ??) = (r10v8 ??), (r10v9 ??), (r10v10 ??), (r10v11 ??) binds: [B:15:0x0035, B:16:0x0037, B:18:0x003d, B:34:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.Collection, java.util.Set] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.util.AbstractCollection] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.AbstractCollection, java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.HashSet] */
    @Override // p000X.InterfaceC882849j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        ?? A0x;
        AbstractC83613uS abstractC83613uSA0L = this._keyDeserializer;
        if (abstractC83613uSA0L == null) {
            abstractC83613uSA0L = c4mv.A0L(this._containerType.A0C());
        }
        JsonDeserializer jsonDeserializerA09 = this._valueDeserializer;
        if (interfaceC56093Rvi != null) {
            jsonDeserializerA09 = StdDeserializer.A09(interfaceC56093Rvi, c4mv, jsonDeserializerA09);
        }
        AbstractC38111ku abstractC38111kuA0B = this._containerType.A0B();
        JsonDeserializer jsonDeserializerA0F = jsonDeserializerA09 == null ? c4mv.A0F(interfaceC56093Rvi, abstractC38111kuA0B) : c4mv.A0H(interfaceC56093Rvi, abstractC38111kuA0B, jsonDeserializerA09);
        AbstractC83623uT abstractC83623uTA04 = this._valueTypeDeserializer;
        if (abstractC83623uTA04 != null) {
            abstractC83623uTA04 = abstractC83623uTA04.A04(interfaceC56093Rvi);
        }
        ?? A0x2 = this._ignorableProperties;
        Set set = this._includableProperties;
        AbstractC72713Vx abstractC72713VxA02 = c4mv._config.A02();
        A0x2 = A0x2;
        A0x2 = A0x2;
        if (abstractC72713VxA02 == null || interfaceC56093Rvi == null) {
            A0x = set;
        } else {
            AbstractC65042x3 abstractC65042x3Ayn = interfaceC56093Rvi.Ayn();
            A0x2 = A0x2;
            if (abstractC65042x3Ayn != null) {
                C83743ui c83743uiA08 = abstractC72713VxA02.A08(abstractC65042x3Ayn);
                Set setEmptySet = c83743uiA08._allowSetters ? Collections.emptySet() : c83743uiA08._ignored;
                if (!setEmptySet.isEmpty()) {
                    A0x2 = A0x2 == 0 ? AnonymousClass001.A0x() : new HashSet((Collection) A0x2);
                    Iterator it = setEmptySet.iterator();
                    while (it.hasNext()) {
                        A0x2.add(it.next());
                    }
                }
                Set set2 = abstractC72713VxA02.A0A(abstractC65042x3Ayn)._included;
                A0x2 = A0x2;
                if (set2 != null) {
                    A0x = AnonymousClass001.A0x();
                    if (set == null) {
                        A0x = new HashSet(set2);
                    } else {
                        for (Object obj : set2) {
                            if (set.contains(obj)) {
                                A0x.add(obj);
                            }
                        }
                    }
                }
            }
        }
        InterfaceC89324Ep interfaceC89324EpA0k = A0k(interfaceC56093Rvi, c4mv, jsonDeserializerA0F);
        return (this._keyDeserializer == abstractC83613uSA0L && this._valueDeserializer == jsonDeserializerA0F && this._valueTypeDeserializer == abstractC83623uTA04 && this._nullProvider == interfaceC89324EpA0k && this._ignorableProperties == A0x2 && this._includableProperties == A0x) ? this : new MapDeserializer(jsonDeserializerA0F, abstractC83613uSA0L, interfaceC89324EpA0k, this, abstractC83623uTA04, A0x2, A0x);
    }

    @Override // p000X.C45M
    public void CsC(C4MV c4mv) {
        AbstractC38111ku abstractC38111kuA04;
        AbstractC38111ku abstractC38111ku;
        Object[] objArr;
        String str;
        AbstractC50874OgB abstractC50874OgB = this._valueInstantiator;
        if (abstractC50874OgB.A0W()) {
            abstractC38111kuA04 = abstractC50874OgB.A05();
            if (abstractC38111kuA04 == null) {
                abstractC38111ku = this._containerType;
                objArr = new Object[]{abstractC38111ku, AnonymousClass001.A0Y(abstractC50874OgB)};
                str = "Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'";
                c4mv.A0C(abstractC38111ku, String.format(str, objArr));
                throw C0RU.createAndThrow();
            }
            this._delegateDeserializer = c4mv.A0F(null, abstractC38111kuA04);
        } else if (abstractC50874OgB.A0U()) {
            abstractC38111kuA04 = abstractC50874OgB.A04();
            if (abstractC38111kuA04 == null) {
                abstractC38111ku = this._containerType;
                objArr = new Object[]{abstractC38111ku, AnonymousClass001.A0Y(abstractC50874OgB)};
                str = "Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'";
                c4mv.A0C(abstractC38111ku, String.format(str, objArr));
                throw C0RU.createAndThrow();
            }
            this._delegateDeserializer = c4mv.A0F(null, abstractC38111kuA04);
        }
        AbstractC50874OgB abstractC50874OgB2 = this._valueInstantiator;
        if (abstractC50874OgB2.A0S()) {
            AnonymousClass581[] anonymousClass581ArrA0X = abstractC50874OgB2.A0X(c4mv._config);
            this._propertyBasedCreator = QZZ.A00(c4mv, this._valueInstantiator, anonymousClass581ArrA0X, c4mv._config.A09(EnumC38841m5.A02));
        }
        this._standardStringKey = A05(this._containerType, this._keyDeserializer);
    }

    public MapDeserializer(AbstractC38111ku abstractC38111ku, JsonDeserializer jsonDeserializer, AbstractC83613uS abstractC83613uS, AbstractC50874OgB abstractC50874OgB, AbstractC83623uT abstractC83623uT) {
        super(abstractC38111ku, (InterfaceC89324Ep) null, (Boolean) null);
        this._keyDeserializer = abstractC83613uS;
        this._valueDeserializer = jsonDeserializer;
        this._valueTypeDeserializer = abstractC83623uT;
        this._valueInstantiator = abstractC50874OgB;
        this._hasDefaultCreator = abstractC50874OgB.A0V();
        this._delegateDeserializer = null;
        this._propertyBasedCreator = null;
        this._standardStringKey = A05(abstractC38111ku, abstractC83613uS);
        this._inclusionChecker = null;
        this._checkDupSquash = abstractC38111ku.A0B()._class == Object.class;
    }
}
