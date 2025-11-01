package p000X;

import java.io.Serializable;
import java.text.DateFormat;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;

/* renamed from: X.48W */
/* loaded from: classes3.dex */
public abstract class C48W extends AbstractC63372to implements Serializable {
    public static final long A00;
    public static final C4UN A01 = C38831m4.A00;
    public static final long A02;
    public final C4TZ _attributes;
    public final C38651lm _configOverrides;
    public final C38781lz _datatypeFeatures;
    public final C38641ll _mixIns;
    public final C38981mM _rootName;
    public final C38631lk _rootNames;
    public final C4Ud _subtypeResolver;
    public final Class _view;

    static {
        long j = 0;
        for (EnumC38841m5 enumC38841m5 : EnumC38841m5.values()) {
            if (enumC38841m5._defaultState) {
                j |= enumC38841m5._mask;
            }
        }
        A02 = j;
        A00 = EnumC38841m5.A0A._mask | EnumC38841m5.A0B._mask | EnumC38841m5.A0C._mask | EnumC38841m5.A0D._mask | EnumC38841m5.A09._mask;
    }

    public C48W(C38361lJ c38361lJ, C38651lm c38651lm, C38781lz c38781lz, C38641ll c38641ll, C4Ud c4Ud, C38631lk c38631lk) {
        super(c38361lJ, A02);
        this._mixIns = c38641ll;
        this._subtypeResolver = c4Ud;
        this._rootNames = c38631lk;
        this._rootName = null;
        this._view = null;
        this._attributes = C38911mC.A01;
        this._configOverrides = c38651lm;
        this._datatypeFeatures = c38781lz;
    }

    @Override // p000X.AbstractC63372to
    public final C38801m1 A00(Class cls) {
        C4UN c4un;
        C38801m1 c38801m1;
        Boolean bool;
        C38651lm c38651lm = this._configOverrides;
        Map map = c38651lm._overrides;
        if (map == null || (c4un = (C4UN) map.get(cls)) == null || (c38801m1 = c4un._format) == null) {
            Boolean bool2 = c38651lm._defaultLeniency;
            return bool2 == null ? C38801m1.A01 : new C38801m1(C38821m3.A02, null, bool2, "", null, null, null);
        }
        Boolean bool3 = c38801m1._lenient;
        if (bool3 != null || (bool = c38651lm._defaultLeniency) == bool3) {
            return c38801m1;
        }
        return new C38801m1(c38801m1._features, c38801m1._shape, bool, c38801m1._pattern, c38801m1._timezoneStr, c38801m1._locale, c38801m1.A00);
    }

    @Override // p000X.AbstractC63372to
    public final C38661ln A01(Class cls) {
        C38661ln c38661ln = A03(cls)._include;
        C38661ln c38661ln2 = this._configOverrides._defaultInclusion;
        return c38661ln2 == null ? c38661ln : c38661ln2.A00(c38661ln);
    }

    @Override // p000X.AbstractC63372to
    public final C4UN A03(Class cls) {
        C4UN c4un;
        Map map = this._configOverrides._overrides;
        return (map == null || (c4un = (C4UN) map.get(cls)) == null) ? A01 : c4un;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x000f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0027  */
    @Override // p000X.AbstractC63372to
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C4BI A06(C38381lL c38381lL, Class cls) {
        C4BI c4bi;
        C4BI c4bi2;
        AbstractC72713Vx abstractC72713VxA02;
        C38701lr c38701lrA0O;
        Map map;
        C4UN c4un;
        C4XR c4xr;
        C38701lr c38701lr;
        if (!C38991mN.A0L(cls)) {
            C4BI c4bi3 = this._configOverrides._visibilityChecker;
            long j = this._mapperFeatures;
            long j2 = A00;
            C4BI c38701lr2 = c4bi3;
            if ((j & j2) != j2) {
                C4BI c38701lr3 = c4bi3;
                if (!A09(EnumC38841m5.A0A)) {
                    EnumC38711ls enumC38711ls = EnumC38711ls.NONE;
                    C38701lr c38701lr4 = (C38701lr) c4bi3;
                    EnumC38711ls enumC38711ls2 = c38701lr4._fieldMinLevel;
                    c38701lr3 = c38701lr4;
                    if (enumC38711ls2 != enumC38711ls) {
                        c38701lr3 = new C38701lr(c38701lr4._getterMinLevel, c38701lr4._isGetterMinLevel, c38701lr4._setterMinLevel, c38701lr4._creatorMinLevel, enumC38711ls);
                    }
                }
                C4BI c38701lr5 = c38701lr3;
                if (!A09(EnumC38841m5.A0B)) {
                    EnumC38711ls enumC38711ls3 = EnumC38711ls.NONE;
                    C38701lr c38701lr6 = (C38701lr) c38701lr3;
                    EnumC38711ls enumC38711ls4 = c38701lr6._getterMinLevel;
                    c38701lr5 = c38701lr6;
                    if (enumC38711ls4 != enumC38711ls3) {
                        c38701lr5 = new C38701lr(enumC38711ls3, c38701lr6._isGetterMinLevel, c38701lr6._setterMinLevel, c38701lr6._creatorMinLevel, c38701lr6._fieldMinLevel);
                    }
                }
                C4BI c38701lr7 = c38701lr5;
                if (!A09(EnumC38841m5.A0C)) {
                    EnumC38711ls enumC38711ls5 = EnumC38711ls.NONE;
                    C38701lr c38701lr8 = (C38701lr) c38701lr5;
                    EnumC38711ls enumC38711ls6 = c38701lr8._isGetterMinLevel;
                    c38701lr7 = c38701lr8;
                    if (enumC38711ls6 != enumC38711ls5) {
                        c38701lr7 = new C38701lr(c38701lr8._getterMinLevel, enumC38711ls5, c38701lr8._setterMinLevel, c38701lr8._creatorMinLevel, c38701lr8._fieldMinLevel);
                    }
                }
                C4BI c38701lr9 = c38701lr7;
                if (!A09(EnumC38841m5.A0D)) {
                    EnumC38711ls enumC38711ls7 = EnumC38711ls.NONE;
                    C38701lr c38701lr10 = (C38701lr) c38701lr7;
                    EnumC38711ls enumC38711ls8 = c38701lr10._setterMinLevel;
                    c38701lr9 = c38701lr10;
                    if (enumC38711ls8 != enumC38711ls7) {
                        c38701lr9 = new C38701lr(c38701lr10._getterMinLevel, c38701lr10._isGetterMinLevel, enumC38711ls7, c38701lr10._creatorMinLevel, c38701lr10._fieldMinLevel);
                    }
                }
                c38701lr2 = c38701lr9;
                if (!A09(EnumC38841m5.A09)) {
                    EnumC38711ls enumC38711ls9 = EnumC38711ls.NONE;
                    C38701lr c38701lr11 = (C38701lr) c38701lr9;
                    EnumC38711ls enumC38711ls10 = c38701lr11._creatorMinLevel;
                    c38701lr2 = c38701lr11;
                    if (enumC38711ls10 != enumC38711ls9) {
                        c38701lr2 = new C38701lr(c38701lr11._getterMinLevel, c38701lr11._isGetterMinLevel, c38701lr11._setterMinLevel, enumC38711ls9, c38701lr11._fieldMinLevel);
                    }
                }
            }
            C4BI c4bi4 = c38701lr2;
            Class superclass = cls.getSuperclass();
            c4bi2 = c4bi4;
            c4bi = c38701lr2;
            if (superclass != null) {
                c4bi2 = c4bi4;
                c4bi = c38701lr2;
                if ("java.lang.Record".equals(superclass.getName())) {
                    c4bi2 = c4bi4;
                    c4bi = c38701lr2;
                    if (A09(EnumC38841m5.A09)) {
                        C38701lr c38701lr12 = (C38701lr) c38701lr2;
                        EnumC38711ls enumC38711ls11 = C38701lr.A01._creatorMinLevel;
                        EnumC38711ls enumC38711ls12 = c38701lr12._creatorMinLevel;
                        c38701lr = c38701lr12;
                        if (enumC38711ls12 != enumC38711ls11) {
                            c38701lr = new C38701lr(c38701lr12._getterMinLevel, c38701lr12._isGetterMinLevel, c38701lr12._setterMinLevel, enumC38711ls11, c38701lr12._fieldMinLevel);
                        }
                    }
                }
            }
            abstractC72713VxA02 = A02();
            c38701lrA0O = c4bi2;
            if (abstractC72713VxA02 != null) {
                c38701lrA0O = abstractC72713VxA02.A0O(c38381lL, c4bi);
            }
            map = this._configOverrides._overrides;
            if (map != null && (c4un = (C4UN) map.get(cls)) != null) {
                c4xr = c4un._visibility;
                c38701lrA0O = c38701lrA0O;
                if (c4xr != null) {
                    EnumC38711ls enumC38711ls13 = c38701lrA0O._getterMinLevel;
                    EnumC38711ls enumC38711ls14 = c4xr._getterVisibility;
                    EnumC38711ls enumC38711ls15 = EnumC38711ls.DEFAULT;
                    if (enumC38711ls14 == enumC38711ls15) {
                        enumC38711ls14 = enumC38711ls13;
                    }
                    EnumC38711ls enumC38711ls16 = c38701lrA0O._isGetterMinLevel;
                    EnumC38711ls enumC38711ls17 = c4xr._isGetterVisibility;
                    if (enumC38711ls17 == enumC38711ls15) {
                        enumC38711ls17 = enumC38711ls16;
                    }
                    EnumC38711ls enumC38711ls18 = c38701lrA0O._setterMinLevel;
                    EnumC38711ls enumC38711ls19 = c4xr._setterVisibility;
                    if (enumC38711ls19 == enumC38711ls15) {
                        enumC38711ls19 = enumC38711ls18;
                    }
                    EnumC38711ls enumC38711ls20 = c38701lrA0O._creatorMinLevel;
                    EnumC38711ls enumC38711ls21 = c4xr._creatorVisibility;
                    if (enumC38711ls21 == enumC38711ls15) {
                        enumC38711ls21 = enumC38711ls20;
                    }
                    EnumC38711ls enumC38711ls22 = c38701lrA0O._fieldMinLevel;
                    EnumC38711ls enumC38711ls23 = c4xr._fieldVisibility;
                    if (enumC38711ls23 == enumC38711ls15) {
                        enumC38711ls23 = enumC38711ls22;
                    }
                    if (enumC38711ls14 != enumC38711ls13 || enumC38711ls17 != enumC38711ls16 || enumC38711ls19 != enumC38711ls18 || enumC38711ls21 != enumC38711ls20 || enumC38711ls23 != enumC38711ls22) {
                        return new C38701lr(enumC38711ls14, enumC38711ls17, enumC38711ls19, enumC38711ls21, enumC38711ls23);
                    }
                }
            }
            return c38701lrA0O;
        }
        c38701lr = C38701lr.A00;
        c4bi2 = c38701lr;
        c4bi = c38701lr;
        abstractC72713VxA02 = A02();
        c38701lrA0O = c4bi2;
        if (abstractC72713VxA02 != null) {
        }
        map = this._configOverrides._overrides;
        if (map != null) {
            c4xr = c4un._visibility;
            c38701lrA0O = c38701lrA0O;
            if (c4xr != null) {
            }
        }
        return c38701lrA0O;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C83743ui A0A(C38381lL c38381lL, Class cls) {
        C83743ui c83743ui;
        boolean z;
        boolean z2;
        C4UN c4un;
        AbstractC72713Vx abstractC72713VxA02 = A02();
        C83743ui c83743uiA08 = abstractC72713VxA02 == null ? null : abstractC72713VxA02.A08(c38381lL);
        Map map = this._configOverrides._overrides;
        if (map == null || (c4un = (C4UN) map.get(cls)) == null || (c83743ui = c4un._ignorals) == null) {
            c83743ui = null;
        }
        C83743ui c83743ui2 = C83743ui.A00;
        if (c83743uiA08 != null) {
            if (c83743ui != null && c83743ui != c83743ui2) {
                if (c83743ui._merge) {
                    if (!C83743ui.A01(c83743uiA08, c83743ui)) {
                        Set set = c83743uiA08._ignored;
                        Set set2 = c83743ui._ignored;
                        if (!set.isEmpty()) {
                            if (set2.isEmpty()) {
                                set2 = set;
                            } else {
                                HashSet hashSet = new HashSet(set.size() + set2.size());
                                hashSet.addAll(set);
                                hashSet.addAll(set2);
                                set2 = hashSet;
                            }
                        }
                        if (!c83743uiA08._ignoreUnknown) {
                            z = c83743ui._ignoreUnknown;
                        }
                        if (!c83743uiA08._allowGetters) {
                            z2 = c83743ui._allowGetters;
                        }
                        return C83743ui.A00(set2, z, z2, c83743uiA08._allowSetters || c83743ui._allowSetters, true);
                    }
                }
            }
            return c83743uiA08;
        }
        return c83743ui;
    }

    public final C48W A0B(C72653Vp c72653Vp) {
        C38361lJ c38361lJ = this._base;
        if (c38361lJ._propertyNamingStrategy != c72653Vp) {
            C4UZ c4uz = c38361lJ._classIntrospector;
            AbstractC72713Vx abstractC72713Vx = c38361lJ._annotationIntrospector;
            C38101kt c38101kt = c38361lJ._typeFactory;
            C4ZJ c4zj = c38361lJ._typeResolverBuilder;
            DateFormat dateFormat = c38361lJ._dateFormat;
            Locale locale = c38361lJ._locale;
            TimeZone timeZone = c38361lJ._timeZone;
            C38301lD c38301lD = c38361lJ._defaultBase64;
            AbstractC54709RJo abstractC54709RJo = c38361lJ._typeValidator;
            c38361lJ = new C38361lJ(c38301lD, abstractC72713Vx, c72653Vp, c38361lJ._cacheProvider, c38361lJ._accessorNaming, c4uz, abstractC54709RJo, c4zj, c38101kt, dateFormat, locale, timeZone);
        }
        return A0C(c38361lJ);
    }

    public abstract C48W A0C(C38361lJ c38361lJ);

    public final C48W A0D(C38101kt c38101kt) {
        C38361lJ c38361lJ = this._base;
        if (c38361lJ._typeFactory != c38101kt) {
            C4UZ c4uz = c38361lJ._classIntrospector;
            AbstractC72713Vx abstractC72713Vx = c38361lJ._annotationIntrospector;
            C72653Vp c72653Vp = c38361lJ._propertyNamingStrategy;
            C4ZJ c4zj = c38361lJ._typeResolverBuilder;
            DateFormat dateFormat = c38361lJ._dateFormat;
            Locale locale = c38361lJ._locale;
            TimeZone timeZone = c38361lJ._timeZone;
            C38301lD c38301lD = c38361lJ._defaultBase64;
            AbstractC54709RJo abstractC54709RJo = c38361lJ._typeValidator;
            c38361lJ = new C38361lJ(c38301lD, abstractC72713Vx, c72653Vp, c38361lJ._cacheProvider, c38361lJ._accessorNaming, c4uz, abstractC54709RJo, c4zj, c38101kt, dateFormat, locale, timeZone);
        }
        return A0C(c38361lJ);
    }

    public Boolean A0E(Class cls) {
        C4UN c4un;
        Boolean bool;
        Map map = this._configOverrides._overrides;
        return (map == null || (c4un = (C4UN) map.get(cls)) == null || (bool = c4un._mergeable) == null) ? this._configOverrides._defaultMergeable : bool;
    }

    @Override // p000X.InterfaceC76043eP
    public final Class AUU(Class cls) {
        return this._mixIns.AUU(cls);
    }

    public C48W(C38361lJ c38361lJ, C48W c48w) {
        super(c38361lJ, c48w);
        this._mixIns = c48w._mixIns;
        this._subtypeResolver = c48w._subtypeResolver;
        this._rootNames = c48w._rootNames;
        this._rootName = c48w._rootName;
        this._view = c48w._view;
        this._attributes = c48w._attributes;
        this._configOverrides = c48w._configOverrides;
        this._datatypeFeatures = c48w._datatypeFeatures;
    }

    public C48W(C48W c48w, long j) {
        super(c48w, j);
        this._mixIns = c48w._mixIns;
        this._subtypeResolver = c48w._subtypeResolver;
        this._rootNames = c48w._rootNames;
        this._rootName = c48w._rootName;
        this._view = c48w._view;
        this._attributes = c48w._attributes;
        this._configOverrides = c48w._configOverrides;
        this._datatypeFeatures = c48w._datatypeFeatures;
    }
}
