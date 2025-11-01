package com.fasterxml.jackson.databind.jsontype.impl;

import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p000X.AbstractC38111ku;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC54709RJo;
import p000X.AbstractC63372to;
import p000X.AbstractC65082x7;
import p000X.AbstractC76803hP;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C38331lG;
import p000X.C38421lP;
import p000X.C38791m0;
import p000X.C38921mD;
import p000X.C38981mM;
import p000X.C38991mN;
import p000X.C4ZJ;
import p000X.C53261Q9n;
import p000X.C63352tm;
import p000X.C72683Vu;
import p000X.C72693Vv;
import p000X.C83133tJ;
import p000X.EnumC38841m5;
import p000X.InterfaceC55923RsT;
import p000X.PKG;
import p000X.PKH;
import p000X.PKI;
import p000X.PKJ;
import p000X.PKK;
import p000X.PKM;
import p000X.PKN;
import p000X.PKO;
import p000X.PKP;
import p000X.PKQ;
import p000X.PKR;
import p000X.PKS;
import p000X.PKT;
import p000X.PKU;
import p000X.PKV;
import p000X.PKW;
import p000X.PKX;
import p000X.PKY;
import p000X.PeW;
import p000X.PfH;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class StdTypeResolverBuilder implements C4ZJ {
    public InterfaceC55923RsT _customIdResolver;
    public Class _defaultImpl;
    public PfH _idType;
    public PeW _includeAs;
    public Boolean _requireTypeIdForSubtypes;
    public boolean _typeIdVisible = false;
    public String _typeProperty;

    /* JADX WARN: Multi-variable type inference failed */
    private InterfaceC55923RsT A00(AbstractC38111ku abstractC38111ku, AbstractC63372to abstractC63372to, AbstractC54709RJo abstractC54709RJo, Collection collection, boolean z, boolean z2) {
        HashMap mapA0w;
        ConcurrentHashMap concurrentHashMap;
        PKR pkr;
        HashMap mapA0w2;
        ConcurrentHashMap concurrentHashMap2;
        int iLastIndexOf;
        InterfaceC55923RsT interfaceC55923RsT = this._customIdResolver;
        if (interfaceC55923RsT != null) {
            return interfaceC55923RsT;
        }
        PfH pfH = this._idType;
        if (pfH == null) {
            throw AnonymousClass001.A0P("Cannot build, 'init()' not yet called");
        }
        switch (pfH) {
            case NONE:
                return null;
            case CLASS:
            case DEDUCTION:
                PKR pkr2 = new PKR(abstractC38111ku, abstractC63372to._base._typeFactory);
                pkr2._subTypeValidator = abstractC54709RJo;
                pkr = pkr2;
                break;
            case MINIMAL_CLASS:
                PKO pko = new PKO(abstractC38111ku, abstractC63372to._base._typeFactory);
                pko._subTypeValidator = abstractC54709RJo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                String name = abstractC38111ku._class.getName();
                int iLastIndexOf2 = name.lastIndexOf(46);
                if (iLastIndexOf2 >= 0) {
                    pko._basePackagePrefix = name.substring(0, iLastIndexOf2 + 1);
                    pko._basePackageName = name.substring(0, iLastIndexOf2);
                    pkr = pko;
                    break;
                } else {
                    pko._basePackageName = "";
                    pko._basePackagePrefix = ".";
                    pkr = pko;
                    break;
                }
            case NAME:
                if (z == z2) {
                    throw AbstractC50863Ofy.A0f();
                }
                if (z) {
                    concurrentHashMap2 = AbstractC50863Ofy.A15();
                    mapA0w2 = null;
                } else {
                    mapA0w2 = AnonymousClass001.A0w();
                    concurrentHashMap2 = new ConcurrentHashMap(4);
                }
                EnumC38841m5 enumC38841m5 = EnumC38841m5.A03;
                boolean zA09 = abstractC63372to.A09(enumC38841m5);
                if (collection != null) {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        C72683Vu c72683Vu = (C72683Vu) it.next();
                        Class cls = c72683Vu._class;
                        String lowerCase = c72683Vu._name;
                        if (lowerCase == null && (iLastIndexOf = (lowerCase = cls.getName()).lastIndexOf(46)) >= 0) {
                            lowerCase = AnonymousClass001.A0W(iLastIndexOf, lowerCase);
                        }
                        if (z) {
                            concurrentHashMap2.put(cls.getName(), lowerCase);
                        }
                        if (z2) {
                            if (zA09) {
                                lowerCase = lowerCase.toLowerCase();
                            }
                            AbstractC38111ku abstractC38111ku2 = (AbstractC38111ku) mapA0w2.get(lowerCase);
                            if (abstractC38111ku2 == null || !cls.isAssignableFrom(abstractC38111ku2._class)) {
                                mapA0w2.put(lowerCase, AbstractC76803hP.A0D(abstractC63372to, cls));
                            }
                        }
                    }
                }
                PKT pkt = new PKT(abstractC38111ku, abstractC63372to._base._typeFactory);
                pkt._config = abstractC63372to;
                pkt._typeToId = concurrentHashMap2;
                pkt._idToType = mapA0w2;
                pkt._caseInsensitive = abstractC63372to.A09(enumC38841m5);
                pkr = pkt;
                break;
                break;
            case SIMPLE_NAME:
                if (z == z2) {
                    throw AbstractC50863Ofy.A0f();
                }
                if (z) {
                    concurrentHashMap = AbstractC50863Ofy.A15();
                    mapA0w = null;
                } else {
                    mapA0w = AnonymousClass001.A0w();
                    concurrentHashMap = new ConcurrentHashMap(4);
                }
                EnumC38841m5 enumC38841m52 = EnumC38841m5.A03;
                boolean zA092 = abstractC63372to.A09(enumC38841m52);
                if (collection != null) {
                    Iterator it2 = collection.iterator();
                    while (it2.hasNext()) {
                        C72683Vu c72683Vu2 = (C72683Vu) it2.next();
                        Class cls2 = c72683Vu2._class;
                        String lowerCase2 = c72683Vu2._name;
                        if (lowerCase2 == null) {
                            lowerCase2 = cls2.getName();
                            int iMax = Math.max(lowerCase2.lastIndexOf(46), lowerCase2.lastIndexOf(36));
                            if (iMax >= 0) {
                                lowerCase2 = AnonymousClass001.A0W(iMax, lowerCase2);
                            }
                        }
                        if (z) {
                            concurrentHashMap.put(cls2.getName(), lowerCase2);
                        }
                        if (z2) {
                            if (zA092) {
                                lowerCase2 = lowerCase2.toLowerCase();
                            }
                            AbstractC38111ku abstractC38111ku3 = (AbstractC38111ku) mapA0w.get(lowerCase2);
                            if (abstractC38111ku3 == null || !cls2.isAssignableFrom(abstractC38111ku3._class)) {
                                mapA0w.put(lowerCase2, AbstractC76803hP.A0D(abstractC63372to, cls2));
                            }
                        }
                    }
                }
                PKS pks = new PKS(abstractC38111ku, abstractC63372to._base._typeFactory);
                pks._config = abstractC63372to;
                pks._typeToId = concurrentHashMap;
                pks._idToType = mapA0w;
                pks._caseInsensitive = abstractC63372to.A09(enumC38841m52);
                pkr = pks;
                break;
                break;
            default:
                throw C18P.A0d(pfH, "Do not know how to construct standard type id resolver for idType: ", AnonymousClass001.A0k());
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pkr;
    }

    @NeverInline
    public static StdTypeResolverBuilder A01() {
        PfH pfH = PfH.NONE;
        String str = pfH._defaultPropertyName;
        C72693Vv c72693Vv = new C72693Vv();
        c72693Vv._defaultImpl = null;
        c72693Vv._idType = pfH;
        c72693Vv._inclusionType = null;
        c72693Vv._propertyName = str;
        c72693Vv._idVisible = false;
        c72693Vv._requireTypeIdForSubtypes = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        StdTypeResolverBuilder stdTypeResolverBuilder = new StdTypeResolverBuilder();
        A02(c72693Vv, stdTypeResolverBuilder);
        return stdTypeResolverBuilder;
    }

    @NeverInline
    public static void A02(C72693Vv c72693Vv, StdTypeResolverBuilder stdTypeResolverBuilder) {
        PfH pfH = c72693Vv._idType;
        pfH.getClass();
        stdTypeResolverBuilder._idType = pfH;
        stdTypeResolverBuilder._includeAs = c72693Vv._inclusionType;
        String str = c72693Vv._propertyName;
        if (str == null || str.isEmpty()) {
            str = pfH._defaultPropertyName;
        }
        stdTypeResolverBuilder._typeProperty = str;
        stdTypeResolverBuilder._defaultImpl = c72693Vv._defaultImpl;
        stdTypeResolverBuilder._typeIdVisible = c72693Vv._idVisible;
        stdTypeResolverBuilder._requireTypeIdForSubtypes = c72693Vv._requireTypeIdForSubtypes;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x017b  */
    @Override // p000X.C4ZJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PKK ACj(C38921mD c38921mD, AbstractC38111ku abstractC38111ku, Collection collection) {
        AbstractC38111ku abstractC38111kuA0D;
        if (this._idType == PfH.NONE || abstractC38111ku._class.isPrimitive()) {
            return null;
        }
        AbstractC54709RJo pkg = c38921mD._base._typeValidator;
        if (pkg == C38331lG.A00) {
            if ((c38921mD._mapperFeatures & EnumC38841m5.A0E._mask) != 0) {
                pkg = new PKG();
            }
        }
        PfH pfH = this._idType;
        if ((pfH == PfH.CLASS || pfH == PfH.MINIMAL_CLASS) && pkg.A02(abstractC38111ku) == C0RG.A01) {
            throw C18O.A0T("Configured `PolymorphicTypeValidator` (of type %s) denied resolution of all subtypes of base type %s", new Object[]{C38991mN.A07(pkg), C38991mN.A07(abstractC38111ku._class)});
        }
        InterfaceC55923RsT interfaceC55923RsTA00 = A00(abstractC38111ku, c38921mD, pkg, collection, false, true);
        Class<?> cls = this._defaultImpl;
        if (cls == null) {
            abstractC38111kuA0D = (!c38921mD.A09(EnumC38841m5.A0T) || abstractC38111ku.A0V()) ? null : abstractC38111ku;
        } else if (cls == Void.class || cls == C53261Q9n.class) {
            abstractC38111kuA0D = AbstractC76803hP.A0D(c38921mD, cls);
        } else {
            Class cls2 = abstractC38111ku._class;
            if (cls2 != cls) {
                if (cls2.isAssignableFrom(cls)) {
                    abstractC38111kuA0D = c38921mD._base._typeFactory.A07(abstractC38111ku, this._defaultImpl, false);
                } else if (abstractC38111ku._class == this._defaultImpl) {
                }
            }
        }
        if (this._idType != PfH.DEDUCTION) {
            PeW peW = this._includeAs;
            int iOrdinal = peW.ordinal();
            if (iOrdinal == 2) {
                return new PKP(abstractC38111ku, abstractC38111kuA0D, interfaceC55923RsTA00, this._typeProperty, this._typeIdVisible);
            }
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    return new PKQ(abstractC38111ku, abstractC38111kuA0D, interfaceC55923RsTA00, this._typeProperty, this._typeIdVisible);
                }
                if (iOrdinal == 3) {
                    return new PKH(abstractC38111ku, abstractC38111kuA0D, interfaceC55923RsTA00, this._typeProperty, this._typeIdVisible);
                }
                if (iOrdinal != 4) {
                    throw C18P.A0d(peW, "Do not know how to construct standard type serializer for inclusion type: ", AnonymousClass001.A0k());
                }
            }
            return new PKJ(peW, abstractC38111ku, abstractC38111kuA0D, interfaceC55923RsTA00, this._typeProperty, this._typeIdVisible, (this._requireTypeIdForSubtypes == null || !abstractC38111ku.A0Y()) ? c38921mD.A09(EnumC38841m5.A0O) ? true : AnonymousClass001.A1S(c38921mD.A02().A0D(C83133tJ.A01(c38921mD, c38921mD, abstractC38111ku._class))) : this._requireTypeIdForSubtypes.booleanValue());
        }
        PKI pki = new PKI(null, abstractC38111ku, abstractC38111kuA0D, interfaceC55923RsTA00, null, false, true);
        pki.fieldBitIndex = AnonymousClass001.A0w();
        boolean zA09 = c38921mD.A09(EnumC38841m5.A02);
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            C72683Vu c72683Vu = (C72683Vu) it.next();
            List<AbstractC65082x7> listA01 = C38421lP.A01(((C63352tm) c38921mD._base._classIntrospector).A04(c38921mD, c38921mD._base._typeFactory.A0A(c72683Vu._class), c38921mD));
            BitSet bitSet = new BitSet(listA01.size() + i);
            for (AbstractC65082x7 abstractC65082x7 : listA01) {
                String strA0M = abstractC65082x7.A0M();
                if (zA09) {
                    strA0M = strA0M.toLowerCase();
                }
                Number numberA0m = C18N.A0m(strA0M, pki.fieldBitIndex);
                if (numberA0m == null) {
                    numberA0m = Integer.valueOf(i);
                    pki.fieldBitIndex.put(strA0M, numberA0m);
                    i++;
                }
                Iterator it2 = abstractC65082x7.A0N().iterator();
                while (it2.hasNext()) {
                    String lowerCase = ((C38981mM) it2.next())._simpleName;
                    if (zA09) {
                        lowerCase = lowerCase.toLowerCase();
                    }
                    if (!pki.fieldBitIndex.containsKey(lowerCase)) {
                        pki.fieldBitIndex.put(lowerCase, numberA0m);
                    }
                }
                bitSet.set(numberA0m.intValue());
            }
            Object objPut = mapA0w.put(bitSet, c72683Vu._class.getName());
            if (objPut != null) {
                throw AnonymousClass001.A0P(String.format("Subtypes %s and %s have the same signature and cannot be uniquely deduced.", objPut, c72683Vu._class.getName()));
            }
        }
        pki.subtypeFingerprints = mapA0w;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pki;
    }

    @Override // p000X.C4ZJ
    public PKY ACk(AbstractC38111ku abstractC38111ku, C38791m0 c38791m0, Collection collection) {
        if (this._idType == PfH.NONE || abstractC38111ku._class.isPrimitive()) {
            return null;
        }
        if (this._idType == PfH.DEDUCTION) {
            return PKX.A00;
        }
        AbstractC54709RJo pkg = c38791m0._base._typeValidator;
        if (pkg == C38331lG.A00) {
            if ((c38791m0._mapperFeatures & EnumC38841m5.A0E._mask) != 0) {
                pkg = new PKG();
            }
        }
        InterfaceC55923RsT interfaceC55923RsTA00 = A00(abstractC38111ku, c38791m0, pkg, collection, true, false);
        PeW peW = this._includeAs;
        int iOrdinal = peW.ordinal();
        if (iOrdinal == 2) {
            return new PKU(null, interfaceC55923RsTA00);
        }
        if (iOrdinal == 0) {
            String str = this._typeProperty;
            PKN pkn = new PKN(null, interfaceC55923RsTA00);
            pkn.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return pkn;
        }
        if (iOrdinal == 1) {
            return new PKV(null, interfaceC55923RsTA00);
        }
        if (iOrdinal == 3) {
            String str2 = this._typeProperty;
            PKW pkw = new PKW(null, interfaceC55923RsTA00);
            pkw.A00 = str2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return pkw;
        }
        if (iOrdinal != 4) {
            throw C18P.A0d(peW, "Do not know how to construct standard type serializer for inclusion type: ", AnonymousClass001.A0k());
        }
        String str3 = this._typeProperty;
        PKM pkm = new PKM(null, interfaceC55923RsTA00);
        ((PKN) pkm).A00 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pkm;
    }
}
