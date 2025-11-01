package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p000X.AbstractC78133k5;
import p000X.AbstractC83623uT;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C38921mD;
import p000X.C4HE;
import p000X.C4MV;
import p000X.C4VY;
import p000X.EnumC38931mE;
import p000X.EnumC39341nK;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import redex.C$StoreFenceHelper;

@JacksonStdImpl
/* loaded from: classes3.dex */
public final class UntypedObjectDeserializerNR extends StdDeserializer {
    public static final long serialVersionUID = 1;
    public final boolean _nonMerging;
    public static final Object[] A01 = new Object[0];
    public static final UntypedObjectDeserializerNR A00 = new UntypedObjectDeserializerNR(false);

    public UntypedObjectDeserializerNR(boolean z) {
        super(Object.class);
        this._nonMerging = z;
    }

    public static Object A00(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        Integer numA1m = abstractC78133k5.A1m();
        return (numA1m == C0RG.A0N || (!abstractC78133k5.A1v() && c4mv.A0r(EnumC38931mE.A0N))) ? abstractC78133k5.A1r() : numA1m == C0RG.A01 ? Float.valueOf(abstractC78133k5.A1e()) : Double.valueOf(abstractC78133k5.A1d());
    }

    private Object A01(AbstractC78133k5 abstractC78133k5, C4MV c4mv, int i) {
        switch (i) {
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
                C4HE.A01(abstractC78133k5, c4mv, this);
                throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:136:0x002e, code lost:
    
        p000X.C4HE.A01(r9, r10, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0035, code lost:
    
        throw p000X.C0RU.createAndThrow();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:189:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x00f2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Object A02(AbstractC78133k5 abstractC78133k5, C4MV c4mv, C4VY c4vy) {
        List listA0u;
        C4VY c4vy2;
        boolean z;
        Object objA00;
        List listA0t;
        Object objA24;
        boolean zA1N = AnonymousClass001.A1N(StdDeserializer.A00 & c4mv._featureFlags);
        boolean zA0r = c4mv.A0r(EnumC38931mE.A0P);
        C4VY c4vy3 = c4vy;
        while (true) {
            if (c4vy3.A04) {
                String strA26 = abstractC78133k5.A26();
                while (strA26 != null) {
                    EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                    if (enumC39391nPA22 == null) {
                        enumC39391nPA22 = EnumC39391nP.A04;
                    }
                    int i = enumC39391nPA22._id;
                    if (i == 1) {
                        c4vy3.A01 = strA26;
                        boolean z2 = c4vy3.A05;
                        C4VY c4vy4 = new C4VY();
                        c4vy4.A00 = c4vy3;
                        c4vy4.A04 = true;
                        c4vy4.A05 = z2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c4vy3 = c4vy4;
                    } else if (i != 3) {
                        switch (i) {
                            case 6:
                                objA24 = abstractC78133k5.A24();
                                break;
                            case 7:
                                if (!zA1N) {
                                    objA24 = abstractC78133k5.A1n();
                                    break;
                                } else {
                                    objA24 = StdDeserializer.A0D(abstractC78133k5, c4mv);
                                    break;
                                }
                            case 8:
                                objA24 = A00(abstractC78133k5, c4mv);
                                break;
                            case 9:
                                objA24 = Boolean.TRUE;
                                break;
                            case 10:
                                objA24 = Boolean.FALSE;
                                break;
                            case 11:
                                objA24 = null;
                                break;
                            case 12:
                                objA24 = abstractC78133k5.A1o();
                                break;
                        }
                        if (c4vy3.A05) {
                            C4VY.A02(c4vy3, objA24, strA26);
                        } else {
                            Map mapA10 = c4vy3.A03;
                            if (mapA10 == null) {
                                mapA10 = C18N.A10();
                                c4vy3.A03 = mapA10;
                            }
                            mapA10.put(strA26, objA24);
                        }
                    } else {
                        c4vy3.A01 = strA26;
                        c4vy2 = new C4VY();
                        c4vy2.A00 = c4vy3;
                        z = false;
                        c4vy2.A04 = false;
                    }
                    strA26 = abstractC78133k5.A26();
                }
                if (c4vy3 == c4vy) {
                    Map map = c4vy3.A03;
                    return map == null ? new LinkedHashMap(2) : map;
                }
                Object objA10 = c4vy3.A03;
                if (objA10 == null) {
                    objA10 = C18N.A10();
                } else {
                    c4vy3.A03 = null;
                }
                c4vy2 = c4vy3.A00;
                if (c4vy2.A04) {
                    C4VY.A01(c4vy2, objA10);
                } else {
                    List listA0t2 = c4vy2.A02;
                    if (listA0t2 == null) {
                        listA0t2 = AnonymousClass001.A0t();
                        c4vy2.A02 = listA0t2;
                    }
                    listA0t2.add(objA10);
                }
                c4vy3 = c4vy2;
            } else {
                while (true) {
                    EnumC39391nP enumC39391nPA222 = abstractC78133k5.A22();
                    if (enumC39391nPA222 == null) {
                        enumC39391nPA222 = EnumC39391nP.A04;
                    }
                    switch (enumC39391nPA222._id) {
                        case 1:
                            z = c4vy3.A05;
                            c4vy2 = new C4VY();
                            c4vy2.A00 = c4vy3;
                            c4vy2.A04 = true;
                            break;
                        case 4:
                            List list = c4vy3.A02;
                            List array = list;
                            if (c4vy3 != c4vy) {
                                if (list == null) {
                                    listA0u = zA0r ? A01 : AnonymousClass001.A0u(2);
                                } else {
                                    if (zA0r) {
                                        array = list.toArray(A01);
                                    }
                                    c4vy3.A02 = null;
                                    listA0u = array;
                                }
                                c4vy2 = c4vy3.A00;
                                if (!c4vy2.A04) {
                                    List listA0t3 = c4vy2.A02;
                                    if (listA0t3 == null) {
                                        listA0t3 = AnonymousClass001.A0t();
                                        c4vy2.A02 = listA0t3;
                                    }
                                    listA0t3.add(listA0u);
                                    break;
                                } else {
                                    C4VY.A01(c4vy2, listA0u);
                                    break;
                                }
                            } else {
                                return list == null ? zA0r ? A01 : AnonymousClass001.A0u(2) : zA0r ? list.toArray(A01) : list;
                            }
                        case 6:
                            objA00 = abstractC78133k5.A24();
                            listA0t = c4vy3.A02;
                            if (listA0t == null) {
                                listA0t = AnonymousClass001.A0t();
                                c4vy3.A02 = listA0t;
                            }
                            listA0t.add(objA00);
                        case 7:
                            objA00 = zA1N ? StdDeserializer.A0D(abstractC78133k5, c4mv) : abstractC78133k5.A1n();
                            listA0t = c4vy3.A02;
                            if (listA0t == null) {
                            }
                            listA0t.add(objA00);
                            break;
                        case 8:
                            objA00 = A00(abstractC78133k5, c4mv);
                            listA0t = c4vy3.A02;
                            if (listA0t == null) {
                            }
                            listA0t.add(objA00);
                            break;
                        case 9:
                            objA00 = Boolean.TRUE;
                            listA0t = c4vy3.A02;
                            if (listA0t == null) {
                            }
                            listA0t.add(objA00);
                            break;
                        case 10:
                            objA00 = Boolean.FALSE;
                            listA0t = c4vy3.A02;
                            if (listA0t == null) {
                            }
                            listA0t.add(objA00);
                            break;
                        case 11:
                            objA00 = null;
                            listA0t = c4vy3.A02;
                            if (listA0t == null) {
                            }
                            listA0t.add(objA00);
                            break;
                        case 12:
                            objA00 = abstractC78133k5.A1o();
                            listA0t = c4vy3.A02;
                            if (listA0t == null) {
                            }
                            listA0t.add(objA00);
                            break;
                    }
                }
                c4vy3 = c4vy2;
            }
            c4vy2.A05 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c4vy3 = c4vy2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Map A03(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        boolean z;
        C4VY c4vy;
        Object objA02;
        boolean zA0q = c4mv.A0q(EnumC39341nK.DUPLICATE_PROPERTIES);
        C4VY c4vy2 = new C4VY();
        c4vy2.A00 = null;
        c4vy2.A04 = true;
        c4vy2.A05 = zA0q;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strA1p = abstractC78133k5.A1p();
        while (strA1p != null) {
            EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
            if (enumC39391nPA22 == null) {
                enumC39391nPA22 = EnumC39391nP.A04;
            }
            int i = enumC39391nPA22._id;
            if (i == 1) {
                z = c4vy2.A05;
                c4vy = new C4VY();
                c4vy.A00 = c4vy2;
                c4vy.A04 = true;
            } else {
                if (i == 2) {
                    break;
                }
                if (i != 3) {
                    objA02 = A01(abstractC78133k5, c4mv, i);
                    if (c4vy2.A05) {
                        Map mapA10 = c4vy2.A03;
                        if (mapA10 == null) {
                            mapA10 = C18N.A10();
                            c4vy2.A03 = mapA10;
                        }
                        mapA10.put(strA1p, objA02);
                    } else {
                        C4VY.A02(c4vy2, objA02, strA1p);
                    }
                    strA1p = abstractC78133k5.A26();
                } else {
                    c4vy = new C4VY();
                    c4vy.A00 = c4vy2;
                    z = false;
                    c4vy.A04 = false;
                }
            }
            c4vy.A05 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            objA02 = A02(abstractC78133k5, c4mv, c4vy);
            if (c4vy2.A05) {
            }
            strA1p = abstractC78133k5.A26();
        }
        Map map = c4vy2.A03;
        return map == null ? new LinkedHashMap(2) : map;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        switch (abstractC78133k5.A14()) {
            case 1:
                return A02(abstractC78133k5, c4mv, C4VY.A00(c4mv.A0q(EnumC39341nK.DUPLICATE_PROPERTIES)));
            case 2:
                return new LinkedHashMap(2);
            case 3:
                return A02(abstractC78133k5, c4mv, new C4VY());
            case 4:
            default:
                C4HE.A01(abstractC78133k5, c4mv, this);
                throw C0RU.createAndThrow();
            case 5:
                return A03(abstractC78133k5, c4mv);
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
    public Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) {
        int iA14 = abstractC78133k5.A14();
        return (iA14 == 1 || iA14 == 3 || iA14 == 5) ? abstractC83623uT.A05(abstractC78133k5, c4mv) : A01(abstractC78133k5, c4mv, iA14);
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

    public UntypedObjectDeserializerNR() {
        this(false);
    }
}
