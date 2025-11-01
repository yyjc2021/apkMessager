package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p000X.AbstractC38111ku;
import p000X.AbstractC78133k5;
import p000X.AbstractC83623uT;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18Q;
import p000X.C38101kt;
import p000X.C38151ky;
import p000X.C38921mD;
import p000X.C38991mN;
import p000X.C45M;
import p000X.C4MV;
import p000X.C4R4;
import p000X.C53933QjD;
import p000X.EnumC38931mE;
import p000X.EnumC39341nK;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC882849j;

@JacksonStdImpl
/* loaded from: classes2.dex */
public class UntypedObjectDeserializer extends StdDeserializer implements C45M, InterfaceC882849j {
    public static final Object[] A00 = new Object[0];
    public static final long serialVersionUID = 1;
    public JsonDeserializer _listDeserializer;
    public AbstractC38111ku _listType;
    public JsonDeserializer _mapDeserializer;
    public AbstractC38111ku _mapType;
    public final boolean _nonMerging;
    public JsonDeserializer _numberDeserializer;
    public JsonDeserializer _stringDeserializer;

    @JacksonStdImpl
    @Deprecated
    public class Vanilla extends StdDeserializer {
        public static final long serialVersionUID = 1;
        public final boolean _nonMerging;

        public Vanilla() {
            super(Object.class);
            this._nonMerging = false;
        }

        public static Object A00(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Integer numA1m = abstractC78133k5.A1m();
            return (numA1m == C0RG.A0N || (!abstractC78133k5.A1v() && c4mv.A0r(EnumC38931mE.A0N))) ? abstractC78133k5.A1r() : numA1m == C0RG.A01 ? Float.valueOf(abstractC78133k5.A1e()) : Double.valueOf(abstractC78133k5.A1d());
        }

        /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
        
            if (r9.A22() == p000X.EnumC39391nP.A02) goto L8;
         */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
            switch (abstractC78133k5.A14()) {
                case 1:
                    break;
                case 2:
                    return new LinkedHashMap(2);
                case 3:
                    EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                    EnumC39391nP enumC39391nP = EnumC39391nP.A01;
                    boolean zA0r = c4mv.A0r(EnumC38931mE.A0P);
                    if (enumC39391nPA22 == enumC39391nP) {
                        return zA0r ? UntypedObjectDeserializer.A00 : AnonymousClass001.A0u(2);
                    }
                    if (zA0r) {
                        C53933QjD c53933QjDA0T = c4mv.A0T();
                        Object[] objArrA03 = c53933QjDA0T.A03();
                        int i = 0;
                        while (true) {
                            Object objA0P = A0P(abstractC78133k5, c4mv);
                            if (i >= objArrA03.length) {
                                objArrA03 = c53933QjDA0T.A04(objArrA03);
                                i = 0;
                            }
                            int i2 = i + 1;
                            objArrA03[i] = objA0P;
                            if (abstractC78133k5.A22() == enumC39391nP) {
                                int i3 = c53933QjDA0T.A00 + i2;
                                Object[] objArr = new Object[i3];
                                C53933QjD.A01(c53933QjDA0T, objArr, objArrA03, i3, i2);
                                C53933QjD.A00(c53933QjDA0T);
                                c4mv.A0j(c53933QjDA0T);
                                return objArr;
                            }
                            i = i2;
                        }
                    } else {
                        Object objA0P2 = A0P(abstractC78133k5, c4mv);
                        if (abstractC78133k5.A22() == enumC39391nP) {
                            ArrayList arrayListA0u = AnonymousClass001.A0u(2);
                            arrayListA0u.add(objA0P2);
                            return arrayListA0u;
                        }
                        C53933QjD c53933QjDA0T2 = c4mv.A0T();
                        Object[] objArrA032 = c53933QjDA0T2.A03();
                        int i4 = 1;
                        objArrA032[0] = objA0P2;
                        int i5 = 1;
                        while (true) {
                            Object objA0P3 = A0P(abstractC78133k5, c4mv);
                            i4++;
                            if (i5 >= objArrA032.length) {
                                objArrA032 = c53933QjDA0T2.A04(objArrA032);
                                i5 = 0;
                            }
                            int i6 = i5 + 1;
                            objArrA032[i5] = objA0P3;
                            if (abstractC78133k5.A22() == enumC39391nP) {
                                ArrayList arrayListA0u2 = AnonymousClass001.A0u(i4);
                                c53933QjDA0T2.A02(arrayListA0u2, objArrA032, i6);
                                c4mv.A0j(c53933QjDA0T2);
                                return arrayListA0u2;
                            }
                            i5 = i6;
                        }
                    }
                case 4:
                default:
                    c4mv.A0Y(abstractC78133k5, Object.class);
                    throw C0RU.createAndThrow();
                case 5:
                    String strA1p = abstractC78133k5.A1p();
                    abstractC78133k5.A22();
                    Object objA0P4 = A0P(abstractC78133k5, c4mv);
                    String strA26 = abstractC78133k5.A26();
                    if (strA26 == null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(2);
                        linkedHashMap.put(strA1p, objA0P4);
                        return linkedHashMap;
                    }
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    linkedHashMapA10.put(strA1p, objA0P4);
                    while (true) {
                        abstractC78133k5.A22();
                        Object objA0P5 = A0P(abstractC78133k5, c4mv);
                        Object objPut = linkedHashMapA10.put(strA26, objA0P5);
                        if (objPut != null) {
                            String strA262 = abstractC78133k5.A26();
                            boolean zA0q = c4mv.A0q(EnumC39341nK.DUPLICATE_PROPERTIES);
                            C18Q.A0Y(objPut, objA0P5, strA26, linkedHashMapA10, zA0q ? 1 : 0);
                            while (strA262 != null) {
                                abstractC78133k5.A22();
                                Object objA0P6 = A0P(abstractC78133k5, c4mv);
                                Object objPut2 = linkedHashMapA10.put(strA262, objA0P6);
                                if (objPut2 != null) {
                                    C18Q.A0Y(objPut2, objA0P6, strA262, linkedHashMapA10, zA0q ? 1 : 0);
                                }
                                strA262 = abstractC78133k5.A26();
                            }
                        } else {
                            strA26 = abstractC78133k5.A26();
                            if (strA26 == null) {
                            }
                        }
                    }
                    return linkedHashMapA10;
                case 6:
                    return abstractC78133k5.A24();
                case 7:
                    return (StdDeserializer.A00 & c4mv._featureFlags) != 0 ? StdDeserializer.A0D(abstractC78133k5, c4mv) : abstractC78133k5.A1n();
                case 8:
                    return A00(abstractC78133k5, c4mv);
                case 9:
                    return Boolean.TRUE;
                case 10:
                    return Boolean.FALSE;
                case 11:
                    return null;
                case 12:
                    return abstractC78133k5.A1o();
            }
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) throws C4R4 {
            int iA14 = abstractC78133k5.A14();
            if (iA14 != 1 && iA14 != 3) {
                switch (iA14) {
                    case 5:
                        break;
                    case 6:
                        return abstractC78133k5.A24();
                    case 7:
                        return c4mv.A0r(EnumC38931mE.A0O) ? abstractC78133k5.A1s() : abstractC78133k5.A1n();
                    case 8:
                        return A00(abstractC78133k5, c4mv);
                    case 9:
                        return Boolean.TRUE;
                    case 10:
                        return Boolean.FALSE;
                    case 11:
                        return null;
                    case 12:
                        return abstractC78133k5.A1o();
                    default:
                        c4mv.A0Y(abstractC78133k5, Object.class);
                        throw C0RU.createAndThrow();
                }
            }
            return abstractC83623uT.A05(abstractC78133k5, c4mv);
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public Object A0R(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) {
            if (!this._nonMerging) {
                int iA14 = abstractC78133k5.A14();
                if (iA14 != 1) {
                    if (iA14 != 2) {
                        if (iA14 == 3) {
                            EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                            EnumC39391nP enumC39391nP = EnumC39391nP.A01;
                            if (enumC39391nPA22 != enumC39391nP) {
                                if (obj instanceof Collection) {
                                    Collection collection = (Collection) obj;
                                    do {
                                        collection.add(A0P(abstractC78133k5, c4mv));
                                    } while (abstractC78133k5.A22() != enumC39391nP);
                                }
                            }
                        } else if (iA14 != 4) {
                            if (iA14 == 5) {
                            }
                        }
                    }
                    return obj;
                }
                if (abstractC78133k5.A22() == EnumC39391nP.A02) {
                    return obj;
                }
                if (obj instanceof Map) {
                    Map map = (Map) obj;
                    String strA1p = abstractC78133k5.A1p();
                    do {
                        abstractC78133k5.A22();
                        Object obj2 = map.get(strA1p);
                        Object objA0R = obj2 != null ? A0R(abstractC78133k5, c4mv, obj2) : A0P(abstractC78133k5, c4mv);
                        if (objA0R != obj2) {
                            map.put(strA1p, objA0R);
                        }
                        strA1p = abstractC78133k5.A26();
                    } while (strA1p != null);
                    return obj;
                }
            }
            return A0P(abstractC78133k5, c4mv);
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public EnumC39421nW A0V() {
            return EnumC39421nW.Untyped;
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public Boolean A0W(C38921mD c38921mD) {
            if (this._nonMerging) {
                return Boolean.FALSE;
            }
            return null;
        }
    }

    @NeverInline
    public UntypedObjectDeserializer(UntypedObjectDeserializer untypedObjectDeserializer, boolean z) {
        super(Object.class);
        this._mapDeserializer = untypedObjectDeserializer._mapDeserializer;
        this._listDeserializer = untypedObjectDeserializer._listDeserializer;
        this._stringDeserializer = untypedObjectDeserializer._stringDeserializer;
        this._numberDeserializer = untypedObjectDeserializer._numberDeserializer;
        this._listType = untypedObjectDeserializer._listType;
        this._mapType = untypedObjectDeserializer._mapType;
        this._nonMerging = z;
    }

    public static Object A00(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        Integer numA1m = abstractC78133k5.A1m();
        return (numA1m == C0RG.A0N || (!abstractC78133k5.A1v() && c4mv.A0r(EnumC38931mE.A0N))) ? abstractC78133k5.A1r() : numA1m == C0RG.A01 ? Float.valueOf(abstractC78133k5.A1e()) : Double.valueOf(abstractC78133k5.A1d());
    }

    private ArrayList A01(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
        EnumC39391nP enumC39391nP = EnumC39391nP.A01;
        if (enumC39391nPA22 == enumC39391nP) {
            return AnonymousClass001.A0u(2);
        }
        Object objA0P = A0P(abstractC78133k5, c4mv);
        if (abstractC78133k5.A22() == enumC39391nP) {
            ArrayList arrayListA0u = AnonymousClass001.A0u(2);
            arrayListA0u.add(objA0P);
            return arrayListA0u;
        }
        Object objA0P2 = A0P(abstractC78133k5, c4mv);
        if (abstractC78133k5.A22() == enumC39391nP) {
            ArrayList arrayListA0u2 = AnonymousClass001.A0u(2);
            arrayListA0u2.add(objA0P);
            arrayListA0u2.add(objA0P2);
            return arrayListA0u2;
        }
        C53933QjD c53933QjDA0T = c4mv.A0T();
        Object[] objArrA03 = c53933QjDA0T.A03();
        objArrA03[0] = objA0P;
        int i = 2;
        objArrA03[1] = objA0P2;
        int i2 = 2;
        while (true) {
            Object objA0P3 = A0P(abstractC78133k5, c4mv);
            i++;
            if (i2 >= objArrA03.length) {
                objArrA03 = c53933QjDA0T.A04(objArrA03);
                i2 = 0;
            }
            int i3 = i2 + 1;
            objArrA03[i2] = objA0P3;
            if (abstractC78133k5.A22() == enumC39391nP) {
                ArrayList arrayListA0u3 = AnonymousClass001.A0u(i);
                c53933QjDA0T.A02(arrayListA0u3, objArrA03, i3);
                c4mv.A0j(c53933QjDA0T);
                return arrayListA0u3;
            }
            i2 = i3;
        }
    }

    private LinkedHashMap A02(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        String strA1p;
        LinkedHashMap linkedHashMapA10;
        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
        if (enumC39391nPA2C == EnumC39391nP.A06) {
            strA1p = abstractC78133k5.A26();
        } else if (enumC39391nPA2C == EnumC39391nP.A03) {
            strA1p = abstractC78133k5.A1p();
        } else {
            if (enumC39391nPA2C != EnumC39391nP.A02) {
                c4mv.A0Y(abstractC78133k5, A0Y());
                throw C0RU.createAndThrow();
            }
            strA1p = null;
        }
        if (strA1p == null) {
            return new LinkedHashMap(2);
        }
        abstractC78133k5.A22();
        Object objA0P = A0P(abstractC78133k5, c4mv);
        String strA26 = abstractC78133k5.A26();
        if (strA26 == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(2);
            linkedHashMap.put(strA1p, objA0P);
            return linkedHashMap;
        }
        abstractC78133k5.A22();
        Object objA0P2 = A0P(abstractC78133k5, c4mv);
        String strA262 = abstractC78133k5.A26();
        if (strA262 == null) {
            linkedHashMapA10 = new LinkedHashMap(4);
            linkedHashMapA10.put(strA1p, objA0P);
            if (linkedHashMapA10.put(strA26, objA0P2) == null) {
                return linkedHashMapA10;
            }
        } else {
            linkedHashMapA10 = C18N.A10();
            linkedHashMapA10.put(strA1p, objA0P);
            if (linkedHashMapA10.put(strA26, objA0P2) == null) {
                do {
                    abstractC78133k5.A22();
                    Object objA0P3 = A0P(abstractC78133k5, c4mv);
                    Object objPut = linkedHashMapA10.put(strA262, objA0P3);
                    if (objPut != null) {
                        String strA263 = abstractC78133k5.A26();
                        boolean zA0q = c4mv.A0q(EnumC39341nK.DUPLICATE_PROPERTIES);
                        C18Q.A0Y(objPut, objA0P3, strA262, linkedHashMapA10, zA0q ? 1 : 0);
                        while (strA263 != null) {
                            abstractC78133k5.A22();
                            Object objA0P4 = A0P(abstractC78133k5, c4mv);
                            Object objPut2 = linkedHashMapA10.put(strA263, objA0P4);
                            if (objPut2 != null) {
                                C18Q.A0Y(objPut2, objA0P4, strA262, linkedHashMapA10, zA0q ? 1 : 0);
                            }
                            strA263 = abstractC78133k5.A26();
                        }
                        return linkedHashMapA10;
                    }
                    strA262 = abstractC78133k5.A26();
                } while (strA262 != null);
                return linkedHashMapA10;
            }
        }
        boolean zA0q2 = c4mv.A0q(EnumC39341nK.DUPLICATE_PROPERTIES);
        C18Q.A0Y(objA0P, objA0P2, strA1p, linkedHashMapA10, zA0q2 ? 1 : 0);
        while (strA262 != null) {
            abstractC78133k5.A22();
            Object objA0P5 = A0P(abstractC78133k5, c4mv);
            Object objPut3 = linkedHashMapA10.put(strA262, objA0P5);
            if (objPut3 != null) {
                C18Q.A0Y(objPut3, objA0P5, strA1p, linkedHashMapA10, zA0q2 ? 1 : 0);
            }
            strA262 = abstractC78133k5.A26();
        }
        return linkedHashMapA10;
    }

    private Object[] A03(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
        EnumC39391nP enumC39391nP = EnumC39391nP.A01;
        if (enumC39391nPA22 == enumC39391nP) {
            return A00;
        }
        C53933QjD c53933QjDA0T = c4mv.A0T();
        Object[] objArrA03 = c53933QjDA0T.A03();
        int i = 0;
        while (true) {
            Object objA0P = A0P(abstractC78133k5, c4mv);
            if (i >= objArrA03.length) {
                objArrA03 = c53933QjDA0T.A04(objArrA03);
                i = 0;
            }
            int i2 = i + 1;
            objArrA03[i] = objA0P;
            if (abstractC78133k5.A22() == enumC39391nP) {
                int i3 = c53933QjDA0T.A00 + i2;
                Object[] objArr = new Object[i3];
                C53933QjD.A01(c53933QjDA0T, objArr, objArrA03, i3, i2);
                C53933QjD.A00(c53933QjDA0T);
                c4mv.A0j(c53933QjDA0T);
                return objArr;
            }
            i = i2;
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        switch (abstractC78133k5.A14()) {
            case 1:
            case 2:
            case 5:
                JsonDeserializer jsonDeserializer = this._mapDeserializer;
                return jsonDeserializer != null ? jsonDeserializer.A0P(abstractC78133k5, c4mv) : A02(abstractC78133k5, c4mv);
            case 3:
                if (c4mv.A0r(EnumC38931mE.A0P)) {
                    return A03(abstractC78133k5, c4mv);
                }
                JsonDeserializer jsonDeserializer2 = this._listDeserializer;
                return jsonDeserializer2 != null ? jsonDeserializer2.A0P(abstractC78133k5, c4mv) : A01(abstractC78133k5, c4mv);
            case 4:
            default:
                c4mv.A0Y(abstractC78133k5, Object.class);
                throw C0RU.createAndThrow();
            case 6:
                JsonDeserializer jsonDeserializer3 = this._stringDeserializer;
                return jsonDeserializer3 != null ? jsonDeserializer3.A0P(abstractC78133k5, c4mv) : abstractC78133k5.A24();
            case 7:
                JsonDeserializer jsonDeserializer4 = this._numberDeserializer;
                return jsonDeserializer4 != null ? jsonDeserializer4.A0P(abstractC78133k5, c4mv) : (StdDeserializer.A00 & c4mv._featureFlags) != 0 ? StdDeserializer.A0D(abstractC78133k5, c4mv) : abstractC78133k5.A1n();
            case 8:
                JsonDeserializer jsonDeserializer5 = this._numberDeserializer;
                return jsonDeserializer5 != null ? jsonDeserializer5.A0P(abstractC78133k5, c4mv) : A00(abstractC78133k5, c4mv);
            case 9:
                return Boolean.TRUE;
            case 10:
                return Boolean.FALSE;
            case 11:
                return null;
            case 12:
                return abstractC78133k5.A1o();
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) throws C4R4 {
        JsonDeserializer jsonDeserializer;
        int iA14 = abstractC78133k5.A14();
        if (iA14 != 1 && iA14 != 3) {
            switch (iA14) {
                case 5:
                    break;
                case 6:
                    jsonDeserializer = this._stringDeserializer;
                    if (jsonDeserializer == null) {
                        return abstractC78133k5.A24();
                    }
                    break;
                case 7:
                    jsonDeserializer = this._numberDeserializer;
                    if (jsonDeserializer == null) {
                        return (StdDeserializer.A00 & c4mv._featureFlags) != 0 ? StdDeserializer.A0D(abstractC78133k5, c4mv) : abstractC78133k5.A1n();
                    }
                    break;
                case 8:
                    jsonDeserializer = this._numberDeserializer;
                    if (jsonDeserializer == null) {
                        return A00(abstractC78133k5, c4mv);
                    }
                    break;
                case 9:
                    return Boolean.TRUE;
                case 10:
                    return Boolean.FALSE;
                case 11:
                    return null;
                case 12:
                    return abstractC78133k5.A1o();
                default:
                    c4mv.A0Y(abstractC78133k5, Object.class);
                    throw C0RU.createAndThrow();
            }
            return jsonDeserializer.A0P(abstractC78133k5, c4mv);
        }
        return abstractC83623uT.A05(abstractC78133k5, c4mv);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, java.util.Map] */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0R(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) {
        Object obj2;
        if (this._nonMerging) {
            return A0P(abstractC78133k5, c4mv);
        }
        switch (abstractC78133k5.A14()) {
            case 1:
            case 2:
            case 5:
                JsonDeserializer jsonDeserializer = this._mapDeserializer;
                if (jsonDeserializer != null) {
                    return jsonDeserializer.A0R(abstractC78133k5, c4mv, obj);
                }
                if (!(obj instanceof Map)) {
                    return A02(abstractC78133k5, c4mv);
                }
                obj2 = (Map) obj;
                EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
                if (enumC39391nPA2C == EnumC39391nP.A06) {
                    enumC39391nPA2C = abstractC78133k5.A22();
                }
                if (enumC39391nPA2C != EnumC39391nP.A02) {
                    String strA1p = abstractC78133k5.A1p();
                    do {
                        abstractC78133k5.A22();
                        Object obj3 = obj2.get(strA1p);
                        Object objA0R = obj3 != null ? A0R(abstractC78133k5, c4mv, obj3) : A0P(abstractC78133k5, c4mv);
                        if (objA0R != obj3) {
                            obj2.put(strA1p, objA0R);
                        }
                        strA1p = abstractC78133k5.A26();
                    } while (strA1p != null);
                    return obj2;
                }
                return obj2;
            case 3:
                JsonDeserializer jsonDeserializer2 = this._listDeserializer;
                if (jsonDeserializer2 != null) {
                    return jsonDeserializer2.A0R(abstractC78133k5, c4mv, obj);
                }
                if (!(obj instanceof Collection)) {
                    return c4mv.A0r(EnumC38931mE.A0P) ? A03(abstractC78133k5, c4mv) : A01(abstractC78133k5, c4mv);
                }
                obj2 = (Collection) obj;
                while (abstractC78133k5.A22() != EnumC39391nP.A01) {
                    obj2.add(A0P(abstractC78133k5, c4mv));
                }
                return obj2;
            case 4:
            default:
                return A0P(abstractC78133k5, c4mv);
            case 6:
                JsonDeserializer jsonDeserializer3 = this._stringDeserializer;
                return jsonDeserializer3 != null ? jsonDeserializer3.A0R(abstractC78133k5, c4mv, obj) : abstractC78133k5.A24();
            case 7:
                JsonDeserializer jsonDeserializer4 = this._numberDeserializer;
                return jsonDeserializer4 != null ? jsonDeserializer4.A0R(abstractC78133k5, c4mv, obj) : (StdDeserializer.A00 & c4mv._featureFlags) != 0 ? StdDeserializer.A0D(abstractC78133k5, c4mv) : abstractC78133k5.A1n();
            case 8:
                JsonDeserializer jsonDeserializer5 = this._numberDeserializer;
                return jsonDeserializer5 != null ? jsonDeserializer5.A0R(abstractC78133k5, c4mv, obj) : A00(abstractC78133k5, c4mv);
            case 9:
                return Boolean.TRUE;
            case 10:
                return Boolean.FALSE;
            case 11:
                return null;
            case 12:
                return abstractC78133k5.A1o();
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.Untyped;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean A0X() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0013  */
    @Override // p000X.InterfaceC882849j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        boolean z;
        if (interfaceC56093Rvi == null) {
            z = Boolean.FALSE.equals(c4mv._config.A0E(Object.class));
        }
        return (this._stringDeserializer == null && this._numberDeserializer == null && this._mapDeserializer == null && this._listDeserializer == null && getClass() == UntypedObjectDeserializer.class) ? z ? new UntypedObjectDeserializerNR(true) : UntypedObjectDeserializerNR.A00 : z != this._nonMerging ? new UntypedObjectDeserializer(this, z) : this;
    }

    @Override // p000X.C45M
    public void CsC(C4MV c4mv) {
        JsonDeserializer jsonDeserializerA0I;
        JsonDeserializer jsonDeserializerA0I2;
        AbstractC38111ku abstractC38111kuA0E = c4mv.A0E(Object.class);
        AbstractC38111ku abstractC38111kuA0E2 = c4mv.A0E(String.class);
        C38101kt c38101ktA09 = c4mv.A09();
        AbstractC38111ku abstractC38111ku = this._listType;
        if (abstractC38111ku == null) {
            jsonDeserializerA0I = c4mv.A0I(c38101ktA09.A0B(abstractC38111kuA0E, List.class));
            if (C38991mN.A0N(jsonDeserializerA0I)) {
                jsonDeserializerA0I = null;
            }
        } else {
            jsonDeserializerA0I = c4mv.A0I(abstractC38111ku);
        }
        this._listDeserializer = jsonDeserializerA0I;
        AbstractC38111ku abstractC38111ku2 = this._mapType;
        if (abstractC38111ku2 == null) {
            jsonDeserializerA0I2 = c4mv.A0I(c38101ktA09.A0C(abstractC38111kuA0E2, abstractC38111kuA0E, Map.class));
            if (C38991mN.A0N(jsonDeserializerA0I2)) {
                jsonDeserializerA0I2 = null;
            }
        } else {
            jsonDeserializerA0I2 = c4mv.A0I(abstractC38111ku2);
        }
        this._mapDeserializer = jsonDeserializerA0I2;
        JsonDeserializer jsonDeserializerA0I3 = c4mv.A0I(abstractC38111kuA0E2);
        if (C38991mN.A0N(jsonDeserializerA0I3)) {
            jsonDeserializerA0I3 = null;
        }
        this._stringDeserializer = jsonDeserializerA0I3;
        JsonDeserializer jsonDeserializerA0I4 = c4mv.A0I(c38101ktA09.A0A(Number.class));
        if (C38991mN.A0N(jsonDeserializerA0I4)) {
            jsonDeserializerA0I4 = null;
        }
        this._numberDeserializer = jsonDeserializerA0I4;
        C38151ky c38151ky = C38101kt.A05;
        this._mapDeserializer = c4mv.A0H(null, c38151ky, this._mapDeserializer);
        this._listDeserializer = c4mv.A0H(null, c38151ky, this._listDeserializer);
        this._stringDeserializer = c4mv.A0H(null, c38151ky, this._stringDeserializer);
        this._numberDeserializer = c4mv.A0H(null, c38151ky, this._numberDeserializer);
    }

    public UntypedObjectDeserializer(AbstractC38111ku abstractC38111ku, AbstractC38111ku abstractC38111ku2) {
        super(Object.class);
        this._listType = abstractC38111ku;
        this._mapType = abstractC38111ku2;
        this._nonMerging = false;
    }

    @Deprecated
    public UntypedObjectDeserializer() {
        this((AbstractC38111ku) null, (AbstractC38111ku) null);
    }
}
