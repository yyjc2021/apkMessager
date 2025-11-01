package p000X;

import com.fasterxml.jackson.annotation.JacksonAnnotationsInside;
import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonEnumDefaultValue;
import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIdentityReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonIncludeProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonMerge;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonRawValue;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeId;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.fasterxml.jackson.annotation.JsonView;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.EnumNaming;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.annotation.JsonValueInstantiator;
import com.fasterxml.jackson.databind.ser.std.RawSerializer;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Vx */
/* loaded from: classes2.dex */
public abstract class AbstractC72713Vx implements Serializable {
    public static JsonSerialize A03(C3K1 c3k1) {
        return (JsonSerialize) c3k1.A07(JsonSerialize.class);
    }

    public static Object[] A04(C3K1 c3k1, Class cls, Object obj, Throwable th) {
        return new Object[]{obj, cls.getName(), c3k1.A06(), th.getMessage()};
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C72703Vw A05(AbstractC65042x3 abstractC65042x3) {
        JacksonInject jacksonInject;
        Class clsA0I;
        if (!(this instanceof C38001kZ) || (jacksonInject = (JacksonInject) abstractC65042x3.A07(JacksonInject.class)) == null) {
            return null;
        }
        C72703Vw c72703VwA00 = C72703Vw.A00(jacksonInject);
        if (c72703VwA00._id != null) {
            return c72703VwA00;
        }
        if (abstractC65042x3 instanceof C1084557k) {
            AbstractC65052x4 abstractC65052x4 = (AbstractC65052x4) abstractC65042x3;
            clsA0I = abstractC65052x4.A0F() != 0 ? abstractC65052x4.A0I(0) : abstractC65042x3.A05();
        }
        return c72703VwA00.A01(clsA0I.getName());
    }

    public EnumC1085057r A06(C3K1 c3k1) {
        JsonCreator jsonCreator;
        if (!(this instanceof C38001kZ) || (jsonCreator = (JsonCreator) c3k1.A07(JsonCreator.class)) == null) {
            return null;
        }
        return jsonCreator.mode();
    }

    public C38801m1 A07(C3K1 c3k1) {
        if (!(this instanceof C38001kZ)) {
            return C38801m1.A01;
        }
        JsonFormat jsonFormat = (JsonFormat) c3k1.A07(JsonFormat.class);
        if (jsonFormat == null) {
            return null;
        }
        C38801m1 c38801m1 = C38801m1.A01;
        String strPattern = jsonFormat.pattern();
        EnumC38811m2 enumC38811m2Shape = jsonFormat.shape();
        String strLocale = jsonFormat.locale();
        String strTimezone = jsonFormat.timezone();
        AnonymousClass588[] anonymousClass588ArrWith = jsonFormat.with();
        AnonymousClass588[] anonymousClass588ArrWithout = jsonFormat.without();
        int iOrdinal = 0;
        for (AnonymousClass588 anonymousClass588 : anonymousClass588ArrWith) {
            iOrdinal |= 1 << anonymousClass588.ordinal();
        }
        int iOrdinal2 = 0;
        for (AnonymousClass588 anonymousClass5882 : anonymousClass588ArrWithout) {
            iOrdinal2 |= 1 << anonymousClass5882.ordinal();
        }
        C38821m3 c38821m3 = new C38821m3(iOrdinal, iOrdinal2);
        Boolean boolA00 = jsonFormat.lenient().A00();
        Locale locale = (strLocale == null || strLocale.length() == 0 || "##default".equals(strLocale)) ? null : new Locale(strLocale);
        if (strTimezone == null || strTimezone.length() == 0 || "##default".equals(strTimezone)) {
            strTimezone = null;
        }
        return new C38801m1(c38821m3, enumC38811m2Shape, boolA00, strPattern, strTimezone, locale, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.AbstractCollection, java.util.HashSet] */
    public C83743ui A08(C3K1 c3k1) {
        JsonIgnoreProperties jsonIgnoreProperties;
        ?? EmptySet;
        int length;
        if (!(this instanceof C38001kZ) || (jsonIgnoreProperties = (JsonIgnoreProperties) c3k1.A07(JsonIgnoreProperties.class)) == null) {
            return C83743ui.A00;
        }
        C83743ui c83743ui = C83743ui.A00;
        String[] strArrValue = jsonIgnoreProperties.value();
        if (strArrValue == null || (length = strArrValue.length) == 0) {
            EmptySet = Collections.emptySet();
        } else {
            EmptySet = new HashSet(length);
            int i = 0;
            do {
                EmptySet.add(strArrValue[i]);
                i++;
            } while (i < length);
        }
        return C83743ui.A00(EmptySet, jsonIgnoreProperties.ignoreUnknown(), jsonIgnoreProperties.allowGetters(), jsonIgnoreProperties.allowSetters(), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C38661ln A09(C3K1 c3k1) {
        C38661ln c38661ln;
        JsonSerialize jsonSerializeA03;
        EnumC38671lo enumC38671lo;
        if (!(this instanceof C38001kZ)) {
            return C38661ln.A00;
        }
        JsonInclude jsonInclude = (JsonInclude) c3k1.A07(JsonInclude.class);
        if (jsonInclude != null) {
            EnumC38671lo enumC38671loValue = jsonInclude.value();
            EnumC38671lo enumC38671loContent = jsonInclude.content();
            EnumC38671lo enumC38671lo2 = EnumC38671lo.USE_DEFAULTS;
            if (enumC38671loValue == enumC38671lo2 && enumC38671loContent == enumC38671lo2) {
                c38661ln = C38661ln.A00;
            } else {
                Class clsValueFilter = jsonInclude.valueFilter();
                if (clsValueFilter == Void.class) {
                    clsValueFilter = null;
                }
                Class clsContentFilter = jsonInclude.contentFilter();
                c38661ln = new C38661ln(enumC38671loValue, enumC38671loContent, clsValueFilter, clsContentFilter != Void.class ? clsContentFilter : null);
            }
        }
        if (c38661ln._valueInclusion == EnumC38671lo.USE_DEFAULTS && (jsonSerializeA03 = A03(c3k1)) != null) {
            int iOrdinal = jsonSerializeA03.include().ordinal();
            if (iOrdinal == 0) {
                enumC38671lo = EnumC38671lo.ALWAYS;
            } else if (iOrdinal == 1) {
                enumC38671lo = EnumC38671lo.NON_NULL;
            } else if (iOrdinal == 2) {
                enumC38671lo = EnumC38671lo.NON_DEFAULT;
            } else if (iOrdinal == 3) {
                enumC38671lo = EnumC38671lo.NON_EMPTY;
            }
            if (enumC38671lo != c38661ln._valueInclusion) {
                return new C38661ln(enumC38671lo, c38661ln._contentInclusion, c38661ln._valueFilter, c38661ln._contentFilter);
            }
        }
        return c38661ln;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.AbstractCollection, java.util.HashSet] */
    public C83753uk A0A(C3K1 c3k1) {
        JsonIncludeProperties jsonIncludeProperties;
        ?? EmptySet;
        int length;
        if (!(this instanceof C38001kZ) || (jsonIncludeProperties = (JsonIncludeProperties) c3k1.A07(JsonIncludeProperties.class)) == null) {
            return C83753uk.A00;
        }
        String[] strArrValue = jsonIncludeProperties.value();
        if (strArrValue == null || (length = strArrValue.length) == 0) {
            EmptySet = Collections.emptySet();
        } else {
            EmptySet = new HashSet(length);
            int i = 0;
            do {
                EmptySet.add(strArrValue[i]);
                i++;
            } while (i < length);
        }
        return new C83753uk(EmptySet);
    }

    public EnumC1085357u A0B(C3K1 c3k1) {
        JsonProperty jsonProperty;
        if (!(this instanceof C38001kZ) || (jsonProperty = (JsonProperty) c3k1.A07(JsonProperty.class)) == null) {
            return null;
        }
        return jsonProperty.access();
    }

    public C38681lp A0C(C3K1 c3k1) {
        JsonSetter jsonSetter;
        if ((this instanceof C38001kZ) && (jsonSetter = (JsonSetter) c3k1.A07(JsonSetter.class)) != null) {
            EnumC38691lq enumC38691lqNulls = jsonSetter.nulls();
            EnumC38691lq enumC38691lqContentNulls = jsonSetter.contentNulls();
            if (enumC38691lqNulls == null) {
                enumC38691lqNulls = EnumC38691lq.DEFAULT;
            }
            if (enumC38691lqContentNulls == null) {
                enumC38691lqContentNulls = EnumC38691lq.DEFAULT;
            }
            EnumC38691lq enumC38691lq = EnumC38691lq.DEFAULT;
            if (enumC38691lqNulls != enumC38691lq || enumC38691lqContentNulls != enumC38691lq) {
                return new C38681lp(enumC38691lqNulls, enumC38691lqContentNulls);
            }
        }
        return C38681lp.A00;
    }

    public C72693Vv A0D(C3K1 c3k1) {
        JsonTypeInfo jsonTypeInfo;
        if (!(this instanceof C38001kZ) || (jsonTypeInfo = (JsonTypeInfo) c3k1.A07(JsonTypeInfo.class)) == null) {
            return null;
        }
        return C72693Vv.A00(jsonTypeInfo);
    }

    public C57f A0E(AbstractC65042x3 abstractC65042x3) {
        String strValue;
        Integer num;
        if (!(this instanceof C38001kZ)) {
            return null;
        }
        JsonManagedReference jsonManagedReference = (JsonManagedReference) abstractC65042x3.A07(JsonManagedReference.class);
        if (jsonManagedReference != null) {
            strValue = jsonManagedReference.value();
            num = C0RG.A00;
        } else {
            JsonBackReference jsonBackReference = (JsonBackReference) abstractC65042x3.A07(JsonBackReference.class);
            if (jsonBackReference == null) {
                return null;
            }
            strValue = jsonBackReference.value();
            num = C0RG.A01;
        }
        return new C57f(num, strValue);
    }

    public AbstractC38111ku A0F(AbstractC38111ku abstractC38111ku, AbstractC63372to abstractC63372to, C3K1 c3k1) throws C79333mP {
        Class clsM402as;
        Class clsContentAs;
        Object[] objArrA04;
        String str;
        Class clsKeyAs;
        if (this instanceof C38001kZ) {
            C38101kt c38101kt = abstractC63372to._base._typeFactory;
            JsonDeserialize jsonDeserialize = (JsonDeserialize) c3k1.A07(JsonDeserialize.class);
            if (jsonDeserialize == null) {
                clsM402as = null;
            } else {
                clsM402as = jsonDeserialize.m402as();
                if (clsM402as == null || C38991mN.A0K(clsM402as)) {
                    clsM402as = null;
                }
            }
            if (clsM402as != null && abstractC38111ku._class != clsM402as && !C38001kZ.A01(abstractC38111ku, clsM402as)) {
                try {
                    abstractC38111ku = c38101kt.A07(abstractC38111ku, clsM402as, false);
                } catch (IllegalArgumentException e) {
                    e = e;
                    objArrA04 = A04(c3k1, clsM402as, abstractC38111ku, e);
                    str = "Failed to narrow type %s with annotation (value %s), from '%s': %s";
                    throw new C79333mP(null, String.format(str, objArrA04), e);
                }
            }
            if (abstractC38111ku.A0Z()) {
                AbstractC38111ku abstractC38111kuA0C = abstractC38111ku.A0C();
                if (jsonDeserialize != null && (clsKeyAs = jsonDeserialize.keyAs()) != null && !C38991mN.A0K(clsKeyAs) && !C38001kZ.A01(abstractC38111kuA0C, clsKeyAs)) {
                    try {
                        abstractC38111ku = ((C63862uu) abstractC38111ku).A0g(c38101kt.A07(abstractC38111kuA0C, clsKeyAs, false));
                    } catch (IllegalArgumentException e2) {
                        e = e2;
                        objArrA04 = A04(c3k1, clsKeyAs, abstractC38111ku, e);
                        str = "Failed to narrow key type of %s with concrete-type annotation (value %s), from '%s': %s";
                        throw new C79333mP(null, String.format(str, objArrA04), e);
                    }
                }
            }
            AbstractC38111ku abstractC38111kuA0B = abstractC38111ku.A0B();
            if (abstractC38111kuA0B != null && jsonDeserialize != null && (clsContentAs = jsonDeserialize.contentAs()) != null && !C38991mN.A0K(clsContentAs) && !C38001kZ.A01(abstractC38111kuA0B, clsContentAs)) {
                try {
                    abstractC38111ku = abstractC38111ku.A0I(c38101kt.A07(abstractC38111kuA0B, clsContentAs, false));
                    return abstractC38111ku;
                } catch (IllegalArgumentException e3) {
                    e = e3;
                    objArrA04 = A04(c3k1, clsContentAs, abstractC38111ku, e);
                    str = "Failed to narrow value type of %s with concrete-type annotation (value %s), from '%s': %s";
                    throw new C79333mP(null, String.format(str, objArrA04), e);
                }
            }
        }
        return abstractC38111ku;
    }

    public AbstractC38111ku A0G(AbstractC38111ku abstractC38111ku, AbstractC63372to abstractC63372to, C3K1 c3k1) throws C79333mP {
        Class<?> clsM403as;
        Class<?> clsContentAs;
        Object[] objArrA04;
        String str;
        AbstractC38111ku abstractC38111kuA0F;
        Class<?> clsKeyAs;
        AbstractC38111ku abstractC38111kuA0F2;
        if (this instanceof C38001kZ) {
            C38101kt c38101kt = abstractC63372to._base._typeFactory;
            JsonSerialize jsonSerializeA03 = A03(c3k1);
            if (jsonSerializeA03 == null) {
                clsM403as = null;
            } else {
                clsM403as = jsonSerializeA03.m403as();
                if (clsM403as == null || C38991mN.A0K(clsM403as)) {
                    clsM403as = null;
                }
            }
            if (clsM403as != null) {
                Class cls = abstractC38111ku._class;
                if (cls == clsM403as) {
                    abstractC38111ku = abstractC38111ku.A0F();
                } else {
                    try {
                        if (clsM403as.isAssignableFrom(cls)) {
                            abstractC38111ku = C38101kt.A01(abstractC38111ku, clsM403as);
                        } else if (cls.isAssignableFrom(clsM403as)) {
                            abstractC38111ku = c38101kt.A07(abstractC38111ku, clsM403as, false);
                        } else {
                            if (!C38001kZ.A02(cls, clsM403as)) {
                                throw new C79333mP(null, String.format("Cannot refine serialization type %s into %s; types not related", abstractC38111ku, clsM403as.getName()));
                            }
                            abstractC38111ku = abstractC38111ku.A0F();
                        }
                    } catch (IllegalArgumentException e) {
                        e = e;
                        objArrA04 = A04(c3k1, clsM403as, abstractC38111ku, e);
                        str = "Failed to widen type %s with annotation (value %s), from '%s': %s";
                        throw new C79333mP(null, String.format(str, objArrA04), e);
                    }
                }
            }
            if (abstractC38111ku.A0Z()) {
                AbstractC38111ku abstractC38111kuA0C = abstractC38111ku.A0C();
                if (jsonSerializeA03 != null && (clsKeyAs = jsonSerializeA03.keyAs()) != null && !C38991mN.A0K(clsKeyAs)) {
                    Class cls2 = abstractC38111kuA0C._class;
                    if (cls2 == clsKeyAs) {
                        abstractC38111kuA0F2 = abstractC38111kuA0C.A0F();
                    } else {
                        try {
                            if (clsKeyAs.isAssignableFrom(cls2)) {
                                abstractC38111kuA0F2 = C38101kt.A01(abstractC38111kuA0C, clsKeyAs);
                            } else if (cls2.isAssignableFrom(clsKeyAs)) {
                                abstractC38111kuA0F2 = c38101kt.A07(abstractC38111kuA0C, clsKeyAs, false);
                            } else {
                                if (!C38001kZ.A02(cls2, clsKeyAs)) {
                                    throw new C79333mP(null, String.format("Cannot refine serialization key type %s into %s; types not related", abstractC38111kuA0C, clsKeyAs.getName()));
                                }
                                abstractC38111kuA0F2 = abstractC38111kuA0C.A0F();
                            }
                        } catch (IllegalArgumentException e2) {
                            e = e2;
                            objArrA04 = A04(c3k1, clsKeyAs, abstractC38111ku, e);
                            str = "Failed to widen key type of %s with concrete-type annotation (value %s), from '%s': %s";
                            throw new C79333mP(null, String.format(str, objArrA04), e);
                        }
                    }
                    abstractC38111ku = ((C63862uu) abstractC38111ku).A0g(abstractC38111kuA0F2);
                }
            }
            AbstractC38111ku abstractC38111kuA0B = abstractC38111ku.A0B();
            if (abstractC38111kuA0B != null && jsonSerializeA03 != null && (clsContentAs = jsonSerializeA03.contentAs()) != null && !C38991mN.A0K(clsContentAs)) {
                Class cls3 = abstractC38111kuA0B._class;
                if (cls3 == clsContentAs) {
                    abstractC38111kuA0F = abstractC38111kuA0B.A0F();
                } else {
                    try {
                        if (clsContentAs.isAssignableFrom(cls3)) {
                            abstractC38111kuA0F = C38101kt.A01(abstractC38111kuA0B, clsContentAs);
                        } else if (cls3.isAssignableFrom(clsContentAs)) {
                            abstractC38111kuA0F = c38101kt.A07(abstractC38111kuA0B, clsContentAs, false);
                        } else {
                            if (!C38001kZ.A02(cls3, clsContentAs)) {
                                throw new C79333mP(null, String.format("Cannot refine serialization content type %s into %s; types not related", abstractC38111kuA0B, clsContentAs.getName()));
                            }
                            abstractC38111kuA0F = abstractC38111kuA0B.A0F();
                        }
                    } catch (IllegalArgumentException e3) {
                        e = e3;
                        objArrA04 = A04(c3k1, clsContentAs, abstractC38111ku, e);
                        str = "Internal error: failed to refine value type of %s with concrete-type annotation (value %s), from '%s': %s";
                        throw new C79333mP(null, String.format(str, objArrA04), e);
                    }
                }
                return abstractC38111ku.A0I(abstractC38111kuA0F);
            }
        }
        return abstractC38111ku;
    }

    public C38981mM A0H(C3K1 c3k1) {
        boolean z;
        boolean zBRe;
        if (!(this instanceof C38001kZ)) {
            return null;
        }
        JsonSetter jsonSetter = (JsonSetter) c3k1.A07(JsonSetter.class);
        if (jsonSetter != null) {
            String strValue = jsonSetter.value();
            if (!strValue.isEmpty()) {
                return C38981mM.A00(strValue);
            }
            z = true;
        } else {
            z = false;
        }
        JsonProperty jsonProperty = (JsonProperty) c3k1.A07(JsonProperty.class);
        if (jsonProperty != null) {
            String strNamespace = jsonProperty.namespace();
            return C38981mM.A01(jsonProperty.value(), (strNamespace == null || !strNamespace.isEmpty()) ? strNamespace : null);
        }
        if (!z) {
            Class[] clsArr = C38001kZ.A01;
            if (c3k1 instanceof AbstractC65042x3) {
                C57T c57t = ((AbstractC65042x3) c3k1).A00;
                if (c57t == null || c57t.A00 == null) {
                    return null;
                }
                zBRe = c57t.BRe(clsArr);
            } else {
                zBRe = ((C38381lL) c3k1).A04.BRe(clsArr);
            }
            if (!zBRe) {
                return null;
            }
        }
        return C38981mM.A01;
    }

    public C38981mM A0I(C3K1 c3k1) {
        boolean z;
        boolean zBRe;
        if (!(this instanceof C38001kZ)) {
            return null;
        }
        JsonGetter jsonGetter = (JsonGetter) c3k1.A07(JsonGetter.class);
        if (jsonGetter != null) {
            String strValue = jsonGetter.value();
            if (!strValue.isEmpty()) {
                return C38981mM.A00(strValue);
            }
            z = true;
        } else {
            z = false;
        }
        JsonProperty jsonProperty = (JsonProperty) c3k1.A07(JsonProperty.class);
        if (jsonProperty != null) {
            String strNamespace = jsonProperty.namespace();
            return C38981mM.A01(jsonProperty.value(), (strNamespace == null || !strNamespace.isEmpty()) ? strNamespace : null);
        }
        if (!z) {
            Class[] clsArr = C38001kZ.A02;
            if (c3k1 instanceof AbstractC65042x3) {
                C57T c57t = ((AbstractC65042x3) c3k1).A00;
                if (c57t == null || c57t.A00 == null) {
                    return null;
                }
                zBRe = c57t.BRe(clsArr);
            } else {
                zBRe = ((C38381lL) c3k1).A04.BRe(clsArr);
            }
            if (!zBRe) {
                return null;
            }
        }
        return C38981mM.A01;
    }

    public C3BB A0J(C38381lL c38381lL) {
        JsonPOJOBuilder jsonPOJOBuilder;
        if (!(this instanceof C38001kZ) || (jsonPOJOBuilder = (JsonPOJOBuilder) c38381lL.A07(JsonPOJOBuilder.class)) == null) {
            return null;
        }
        String strBuildMethodName = jsonPOJOBuilder.buildMethodName();
        String strWithPrefix = jsonPOJOBuilder.withPrefix();
        C3BB c3bb = new C3BB();
        c3bb.A00 = strBuildMethodName;
        c3bb.A01 = strWithPrefix;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3bb;
    }

    public EnumC680138c A0K(C3K1 c3k1) {
        JsonSerialize jsonSerializeA03;
        if (!(this instanceof C38001kZ) || (jsonSerializeA03 = A03(c3k1)) == null) {
            return null;
        }
        return jsonSerializeA03.typing();
    }

    public C1084557k A0L(C1084557k c1084557k, C1084557k c1084557k2) {
        if (!(this instanceof C38001kZ)) {
            return null;
        }
        Class clsA0I = c1084557k.A0I(0);
        Class clsA0I2 = c1084557k2.A0I(0);
        if (clsA0I.isPrimitive()) {
            if (!clsA0I2.isPrimitive()) {
                return c1084557k;
            }
        } else {
            if (clsA0I2.isPrimitive()) {
                return c1084557k2;
            }
            if (clsA0I == String.class) {
                if (clsA0I2 != String.class) {
                    return c1084557k;
                }
            } else if (clsA0I2 == String.class) {
                return c1084557k2;
            }
        }
        return null;
    }

    public C3LL A0M(C3K1 c3k1) {
        JsonIdentityInfo jsonIdentityInfo;
        if (!(this instanceof C38001kZ) || (jsonIdentityInfo = (JsonIdentityInfo) c3k1.A07(JsonIdentityInfo.class)) == null || jsonIdentityInfo.generator() == AnonymousClass369.class) {
            return null;
        }
        C38981mM c38981mMA00 = C38981mM.A00(jsonIdentityInfo.property());
        C3LL c3ll = C3LL.A05;
        return new C3LL(c38981mMA00, jsonIdentityInfo.scope(), jsonIdentityInfo.generator(), jsonIdentityInfo.resolver(), false);
    }

    public C3LL A0N(C3K1 c3k1, C3LL c3ll) {
        JsonIdentityReference jsonIdentityReference;
        if ((this instanceof C38001kZ) && (jsonIdentityReference = (JsonIdentityReference) c3k1.A07(JsonIdentityReference.class)) != null) {
            if (c3ll == null) {
                c3ll = C3LL.A05;
            }
            boolean zAlwaysAsId = jsonIdentityReference.alwaysAsId();
            if (c3ll.A04 != zAlwaysAsId) {
                return new C3LL(c3ll.A00, c3ll.A03, c3ll.A01, c3ll.A02, zAlwaysAsId);
            }
        }
        return c3ll;
    }

    public C4BI A0O(C38381lL c38381lL, C4BI c4bi) {
        JsonAutoDetect jsonAutoDetect;
        if (!(this instanceof C38001kZ) || (jsonAutoDetect = (JsonAutoDetect) c38381lL.A07(JsonAutoDetect.class)) == null) {
            return c4bi;
        }
        C38701lr c38701lr = (C38701lr) c4bi;
        EnumC38711ls enumC38711ls = c38701lr._getterMinLevel;
        EnumC38711ls enumC38711ls2 = jsonAutoDetect.getterVisibility();
        EnumC38711ls enumC38711ls3 = EnumC38711ls.DEFAULT;
        if (enumC38711ls2 == enumC38711ls3) {
            enumC38711ls2 = enumC38711ls;
        }
        EnumC38711ls enumC38711ls4 = c38701lr._isGetterMinLevel;
        EnumC38711ls enumC38711lsIsGetterVisibility = jsonAutoDetect.isGetterVisibility();
        if (enumC38711lsIsGetterVisibility == enumC38711ls3) {
            enumC38711lsIsGetterVisibility = enumC38711ls4;
        }
        EnumC38711ls enumC38711ls5 = c38701lr._setterMinLevel;
        EnumC38711ls enumC38711ls6 = jsonAutoDetect.setterVisibility();
        if (enumC38711ls6 == enumC38711ls3) {
            enumC38711ls6 = enumC38711ls5;
        }
        EnumC38711ls enumC38711ls7 = c38701lr._creatorMinLevel;
        EnumC38711ls enumC38711lsCreatorVisibility = jsonAutoDetect.creatorVisibility();
        if (enumC38711lsCreatorVisibility == enumC38711ls3) {
            enumC38711lsCreatorVisibility = enumC38711ls7;
        }
        EnumC38711ls enumC38711ls8 = c38701lr._fieldMinLevel;
        EnumC38711ls enumC38711lsFieldVisibility = jsonAutoDetect.fieldVisibility();
        if (enumC38711lsFieldVisibility == enumC38711ls3) {
            enumC38711lsFieldVisibility = enumC38711ls8;
        }
        return (enumC38711ls2 == c38701lr._getterMinLevel && enumC38711lsIsGetterVisibility == c38701lr._isGetterMinLevel && enumC38711ls6 == c38701lr._setterMinLevel && enumC38711lsCreatorVisibility == c38701lr._creatorMinLevel && enumC38711lsFieldVisibility == c38701lr._fieldMinLevel) ? c38701lr : new C38701lr(enumC38711ls2, enumC38711lsIsGetterVisibility, enumC38711ls6, enumC38711lsCreatorVisibility, enumC38711lsFieldVisibility);
    }

    public C4ZJ A0P(AbstractC38111ku abstractC38111ku, AbstractC63372to abstractC63372to, AbstractC65042x3 abstractC65042x3) {
        if (!(this instanceof C38001kZ)) {
            return null;
        }
        C38001kZ c38001kZ = (C38001kZ) this;
        if (abstractC38111ku.A0B() != null) {
            return C38001kZ.A00(abstractC63372to, abstractC65042x3, c38001kZ);
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Must call method with a container or reference type (got ");
        sbA0k.append(abstractC38111ku);
        throw AnonymousClass001.A0M(")", sbA0k);
    }

    public C4ZJ A0Q(AbstractC38111ku abstractC38111ku, AbstractC63372to abstractC63372to, AbstractC65042x3 abstractC65042x3) {
        if (!(this instanceof C38001kZ)) {
            return null;
        }
        C38001kZ c38001kZ = (C38001kZ) this;
        if (abstractC38111ku.A0c() || abstractC38111ku.A0A()) {
            return null;
        }
        return C38001kZ.A00(abstractC63372to, abstractC65042x3, c38001kZ);
    }

    public C4ZJ A0R(AbstractC63372to abstractC63372to, C38381lL c38381lL) {
        if (this instanceof C38001kZ) {
            return C38001kZ.A00(abstractC63372to, c38381lL, (C38001kZ) this);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public QY7 A0S(AbstractC65042x3 abstractC65042x3) {
        JsonUnwrapped jsonUnwrapped;
        boolean z;
        if (!(this instanceof C38001kZ) || (jsonUnwrapped = (JsonUnwrapped) abstractC65042x3.A07(JsonUnwrapped.class)) == null || !jsonUnwrapped.enabled()) {
            return null;
        }
        final String strPrefix = jsonUnwrapped.prefix();
        final String strSuffix = jsonUnwrapped.suffix();
        QY7 qy7 = QY7.A00;
        if (strPrefix != null) {
            z = strPrefix.isEmpty() ? false : true;
        }
        boolean z2 = (strSuffix == null || strSuffix.isEmpty()) ? false : true;
        return z ? z2 ? new QY7() { // from class: X.376
            @Override // p000X.QY7
            public String A00(String str) {
                return AbstractC10760Rg.A0k(strPrefix, str, strSuffix);
            }

            public String toString() {
                return AbstractC10760Rg.A12("[PreAndSuffixTransformer('", strPrefix, "','", strSuffix, "')]");
            }
        } : new QY7() { // from class: X.374
            @Override // p000X.QY7
            public String A00(String str) {
                return AbstractC10760Rg.A0Z(strPrefix, str);
            }

            public String toString() {
                return AbstractC10760Rg.A0k("[PrefixTransformer('", strPrefix, "')]");
            }
        } : z2 ? new QY7() { // from class: X.375
            @Override // p000X.QY7
            public String A00(String str) {
                return AbstractC10760Rg.A0Z(str, strSuffix);
            }

            public String toString() {
                return AbstractC10760Rg.A0k("[SuffixTransformer('", strSuffix, "')]");
            }
        } : QY7.A00;
    }

    public Boolean A0T(C3K1 c3k1) {
        JsonMerge jsonMerge;
        if (!(this instanceof C38001kZ) || (jsonMerge = (JsonMerge) c3k1.A07(JsonMerge.class)) == null) {
            return null;
        }
        return jsonMerge.value().A00();
    }

    public Boolean A0U(C3K1 c3k1) {
        JsonPropertyOrder jsonPropertyOrder;
        if ((this instanceof C38001kZ) && (jsonPropertyOrder = (JsonPropertyOrder) c3k1.A07(JsonPropertyOrder.class)) != null && jsonPropertyOrder.alphabetic()) {
            return Boolean.TRUE;
        }
        return null;
    }

    public Boolean A0V(C3K1 c3k1) {
        JsonAnySetter jsonAnySetter;
        if (!(this instanceof C38001kZ) || (jsonAnySetter = (JsonAnySetter) c3k1.A07(JsonAnySetter.class)) == null) {
            return null;
        }
        return Boolean.valueOf(jsonAnySetter.enabled());
    }

    public Boolean A0W(AbstractC65042x3 abstractC65042x3) {
        JsonProperty jsonProperty;
        if (!(this instanceof C38001kZ) || (jsonProperty = (JsonProperty) abstractC65042x3.A07(JsonProperty.class)) == null) {
            return null;
        }
        return Boolean.valueOf(jsonProperty.required());
    }

    public Boolean A0X(AbstractC65042x3 abstractC65042x3) {
        HashMap map;
        if (!(this instanceof C38001kZ)) {
            return null;
        }
        C57T c57t = abstractC65042x3.A00;
        return Boolean.valueOf((c57t == null || (map = c57t.A00) == null) ? false : map.containsKey(JsonTypeId.class));
    }

    public Enum A0Y(C38381lL c38381lL, Enum[] enumArr) {
        if (!(this instanceof C38001kZ)) {
            return A0Z(c38381lL.A05);
        }
        for (C3K1 c3k1 : C38381lL.A02(c38381lL)) {
            if (c3k1.A04().A0a() && c3k1.A07(JsonEnumDefaultValue.class) != null) {
                for (Enum r2 : enumArr) {
                    if (r2.name().equals(c3k1.A06())) {
                        return r2;
                    }
                }
            }
        }
        return null;
    }

    @Deprecated
    public Enum A0Z(Class cls) {
        if (this instanceof C38001kZ) {
            C39001mO[] c39001mOArr = C38991mN.A01;
            for (Field field : cls.getDeclaredFields()) {
                if (field.isEnumConstant() && field.getAnnotation(JsonEnumDefaultValue.class) != null) {
                    String name = field.getName();
                    for (Enum r1 : (Enum[]) cls.getEnumConstants()) {
                        if (name.equals(r1.name())) {
                            return r1;
                        }
                    }
                }
            }
        }
        return null;
    }

    public Integer A0a(C3K1 c3k1) {
        JsonProperty jsonProperty;
        int iIndex;
        if (!(this instanceof C38001kZ) || (jsonProperty = (JsonProperty) c3k1.A07(JsonProperty.class)) == null || (iIndex = jsonProperty.index()) == -1) {
            return null;
        }
        return Integer.valueOf(iIndex);
    }

    public Object A0b(C3K1 c3k1) {
        JsonDeserialize jsonDeserialize;
        Class clsContentUsing;
        if (!(this instanceof C38001kZ) || (jsonDeserialize = (JsonDeserialize) c3k1.A07(JsonDeserialize.class)) == null || (clsContentUsing = jsonDeserialize.contentUsing()) == JsonDeserializer.None.class) {
            return null;
        }
        return clsContentUsing;
    }

    public Object A0c(C3K1 c3k1) {
        JsonSerialize jsonSerializeA03;
        Class clsContentUsing;
        if (!(this instanceof C38001kZ) || (jsonSerializeA03 = A03(c3k1)) == null || (clsContentUsing = jsonSerializeA03.contentUsing()) == JsonSerializer.None.class) {
            return null;
        }
        return clsContentUsing;
    }

    public Object A0d(C3K1 c3k1) {
        JsonDeserialize jsonDeserialize;
        Class clsConverter;
        if (!(this instanceof C38001kZ) || (jsonDeserialize = (JsonDeserialize) c3k1.A07(JsonDeserialize.class)) == null || (clsConverter = jsonDeserialize.converter()) == null || C38991mN.A0K(clsConverter) || clsConverter == AbstractC72453Ul.class) {
            return null;
        }
        return clsConverter;
    }

    public Object A0e(C3K1 c3k1) {
        JsonDeserialize jsonDeserialize;
        Class clsUsing;
        if (!(this instanceof C38001kZ) || (jsonDeserialize = (JsonDeserialize) c3k1.A07(JsonDeserialize.class)) == null || (clsUsing = jsonDeserialize.using()) == JsonDeserializer.None.class) {
            return null;
        }
        return clsUsing;
    }

    public Object A0f(C3K1 c3k1) {
        JsonFilter jsonFilter;
        if ((this instanceof C38001kZ) && (jsonFilter = (JsonFilter) c3k1.A07(JsonFilter.class)) != null) {
            String strValue = jsonFilter.value();
            if (!strValue.isEmpty()) {
                return strValue;
            }
        }
        return null;
    }

    public Object A0g(C3K1 c3k1) {
        JsonDeserialize jsonDeserialize;
        Class clsKeyUsing;
        if (!(this instanceof C38001kZ) || (jsonDeserialize = (JsonDeserialize) c3k1.A07(JsonDeserialize.class)) == null || (clsKeyUsing = jsonDeserialize.keyUsing()) == C36U.class) {
            return null;
        }
        return clsKeyUsing;
    }

    public Object A0h(C3K1 c3k1) {
        JsonSerialize jsonSerializeA03;
        Class clsKeyUsing;
        if (!(this instanceof C38001kZ) || (jsonSerializeA03 = A03(c3k1)) == null || (clsKeyUsing = jsonSerializeA03.keyUsing()) == JsonSerializer.None.class) {
            return null;
        }
        return clsKeyUsing;
    }

    public Object A0i(C3K1 c3k1) {
        JsonSerialize jsonSerializeA03;
        Class clsConverter;
        if (!(this instanceof C38001kZ) || (jsonSerializeA03 = A03(c3k1)) == null || (clsConverter = jsonSerializeA03.converter()) == null || C38991mN.A0K(clsConverter) || clsConverter == AbstractC72453Ul.class) {
            return null;
        }
        return clsConverter;
    }

    public Object A0j(C3K1 c3k1) {
        Class clsUsing;
        if (!(this instanceof C38001kZ)) {
            return null;
        }
        JsonSerialize jsonSerializeA03 = A03(c3k1);
        if (jsonSerializeA03 != null && (clsUsing = jsonSerializeA03.using()) != JsonSerializer.None.class) {
            return clsUsing;
        }
        JsonRawValue jsonRawValue = (JsonRawValue) c3k1.A07(JsonRawValue.class);
        if (jsonRawValue == null || !jsonRawValue.value()) {
            return null;
        }
        return new RawSerializer(c3k1.A05(), false);
    }

    public Object A0k(C38381lL c38381lL) {
        EnumNaming enumNaming;
        if (!(this instanceof C38001kZ) || (enumNaming = (EnumNaming) c38381lL.A07(EnumNaming.class)) == null) {
            return null;
        }
        return enumNaming.value();
    }

    public Object A0l(C38381lL c38381lL) {
        JsonValueInstantiator jsonValueInstantiator;
        if (!(this instanceof C38001kZ) || (jsonValueInstantiator = (JsonValueInstantiator) c38381lL.A07(JsonValueInstantiator.class)) == null) {
            return null;
        }
        return jsonValueInstantiator.value();
    }

    public Object A0m(AbstractC65042x3 abstractC65042x3) {
        JsonDeserialize jsonDeserialize;
        Class clsContentConverter;
        if (!(this instanceof C38001kZ) || (jsonDeserialize = (JsonDeserialize) abstractC65042x3.A07(JsonDeserialize.class)) == null || (clsContentConverter = jsonDeserialize.contentConverter()) == null || C38991mN.A0K(clsContentConverter) || clsContentConverter == AbstractC72453Ul.class) {
            return null;
        }
        return clsContentConverter;
    }

    public Object A0n(AbstractC65042x3 abstractC65042x3) {
        JsonSerialize jsonSerializeA03;
        Class clsContentConverter;
        if (!(this instanceof C38001kZ) || (jsonSerializeA03 = A03(abstractC65042x3)) == null || (clsContentConverter = jsonSerializeA03.contentConverter()) == null || C38991mN.A0K(clsContentConverter) || clsContentConverter == AbstractC72453Ul.class) {
            return null;
        }
        return clsContentConverter;
    }

    public String A0o(C3K1 c3k1) {
        JsonProperty jsonProperty;
        if ((this instanceof C38001kZ) && (jsonProperty = (JsonProperty) c3k1.A07(JsonProperty.class)) != null) {
            String strDefaultValue = jsonProperty.defaultValue();
            if (!strDefaultValue.isEmpty()) {
                return strDefaultValue;
            }
        }
        return null;
    }

    public String A0p(C3K1 c3k1) {
        JsonPropertyDescription jsonPropertyDescription;
        if (!(this instanceof C38001kZ) || (jsonPropertyDescription = (JsonPropertyDescription) c3k1.A07(JsonPropertyDescription.class)) == null) {
            return null;
        }
        return jsonPropertyDescription.value();
    }

    public String A0q(C38381lL c38381lL) {
        JsonTypeName jsonTypeName;
        if (!(this instanceof C38001kZ) || (jsonTypeName = (JsonTypeName) c38381lL.A07(JsonTypeName.class)) == null) {
            return null;
        }
        return jsonTypeName.value();
    }

    public List A0r(C3K1 c3k1) {
        JsonAlias jsonAlias;
        if (!(this instanceof C38001kZ) || (jsonAlias = (JsonAlias) c3k1.A07(JsonAlias.class)) == null) {
            return null;
        }
        String[] strArrValue = jsonAlias.value();
        int length = strArrValue.length;
        if (length == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(length);
        int i = 0;
        do {
            arrayListA0u.add(C38981mM.A00(strArrValue[i]));
            i++;
        } while (i < length);
        return arrayListA0u;
    }

    public List A0s(C3K1 c3k1) {
        JsonSubTypes jsonSubTypes;
        ArrayList arrayListA0u;
        if (!(this instanceof C38001kZ) || (jsonSubTypes = (JsonSubTypes) c3k1.A07(JsonSubTypes.class)) == null) {
            return null;
        }
        JsonSubTypes.Type[] typeArrValue = jsonSubTypes.value();
        if (jsonSubTypes.failOnRepeatedNames()) {
            String strA06 = c3k1.A06();
            arrayListA0u = AnonymousClass001.A0u(typeArrValue.length);
            HashSet hashSetA0x = AnonymousClass001.A0x();
            for (JsonSubTypes.Type type : typeArrValue) {
                String strName = type.name();
                if (!strName.isEmpty() && hashSetA0x.contains(strName)) {
                    throw AnonymousClass001.A0L(AbstractC10760Rg.A12("Annotated type [", strA06, "] got repeated subtype name [", strName, "]"));
                }
                hashSetA0x.add(strName);
                arrayListA0u.add(new C72683Vu(type.value(), strName));
                for (String str : type.names()) {
                    if (!str.isEmpty() && hashSetA0x.contains(str)) {
                        throw AnonymousClass001.A0L(AbstractC10760Rg.A12("Annotated type [", strA06, "] got repeated subtype name [", str, "]"));
                    }
                    hashSetA0x.add(str);
                    arrayListA0u.add(new C72683Vu(type.value(), str));
                }
            }
        } else {
            arrayListA0u = AnonymousClass001.A0u(typeArrValue.length);
            for (JsonSubTypes.Type type2 : typeArrValue) {
                arrayListA0u.add(new C72683Vu(type2.value(), type2.name()));
                for (String str2 : type2.names()) {
                    arrayListA0u.add(new C72683Vu(type2.value(), str2));
                }
            }
        }
        return arrayListA0u;
    }

    public void A0t(C38381lL c38381lL, Enum[] enumArr, String[] strArr) {
        String strValue;
        if (this instanceof C38001kZ) {
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            for (C57W c57w : C38381lL.A02(c38381lL)) {
                JsonProperty jsonProperty = (JsonProperty) c57w.A07(JsonProperty.class);
                if (jsonProperty != null && (strValue = jsonProperty.value()) != null && !strValue.isEmpty()) {
                    linkedHashMapA10.put(c57w.A00.getName(), strValue);
                }
            }
            int length = enumArr.length;
            for (int i = 0; i < length; i++) {
                Object obj = linkedHashMapA10.get(enumArr[i].name());
                if (obj != null) {
                    strArr[i] = obj;
                }
            }
        }
    }

    public void A0u(C38381lL c38381lL, Enum[] enumArr, String[][] strArr) {
        if (this instanceof C38001kZ) {
            HashMap mapA0w = AnonymousClass001.A0w();
            for (C57W c57w : C38381lL.A02(c38381lL)) {
                JsonAlias jsonAlias = (JsonAlias) c57w.A07(JsonAlias.class);
                if (jsonAlias != null) {
                    mapA0w.putIfAbsent(c57w.A00.getName(), jsonAlias.value());
                }
            }
            int length = enumArr.length;
            for (int i = 0; i < length; i++) {
                strArr[i] = mapA0w.getOrDefault(enumArr[i].name(), new String[0]);
            }
        }
    }

    @Deprecated
    public void A0v(Class cls, Enum[] enumArr, String[][] strArr) {
        JsonAlias jsonAlias;
        if (this instanceof C38001kZ) {
            for (Field field : cls.getDeclaredFields()) {
                if (field.isEnumConstant() && (jsonAlias = (JsonAlias) field.getAnnotation(JsonAlias.class)) != null) {
                    String[] strArrValue = jsonAlias.value();
                    if (strArrValue.length != 0) {
                        String name = field.getName();
                        int length = enumArr.length;
                        for (int i = 0; i < length; i++) {
                            if (name.equals(enumArr[i].name())) {
                                strArr[i] = strArrValue;
                            }
                        }
                    }
                }
            }
        }
    }

    public boolean A0w(AbstractC65042x3 abstractC65042x3) {
        JsonIgnore jsonIgnore;
        if (!(this instanceof C38001kZ) || (jsonIgnore = (JsonIgnore) abstractC65042x3.A07(JsonIgnore.class)) == null) {
            return false;
        }
        return jsonIgnore.value();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean A0x(Annotation annotation) {
        if (!(this instanceof C38001kZ)) {
            return false;
        }
        C38001kZ c38001kZ = (C38001kZ) this;
        Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
        String name = clsAnnotationType.getName();
        Boolean boolValueOf = (Boolean) c38001kZ.A00.A00.get(name);
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(AnonymousClass001.A1S(clsAnnotationType.getAnnotation(JacksonAnnotationsInside.class)));
            c38001kZ.A00.A00.putIfAbsent(name, boolValueOf);
        }
        return boolValueOf.booleanValue();
    }

    public Class[] A0y(C3K1 c3k1) {
        JsonView jsonView;
        if (!(this instanceof C38001kZ) || (jsonView = (JsonView) c3k1.A07(JsonView.class)) == null) {
            return null;
        }
        return jsonView.value();
    }
}
