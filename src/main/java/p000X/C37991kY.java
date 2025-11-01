package p000X;

import com.facebook.common.json.ArrayListDeserializer;
import com.facebook.common.json.ImmutableListDeserializer;
import com.facebook.common.json.ImmutableMapDeserializer;
import com.facebook.common.json.LinkedHashMapDeserializer;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;

/* renamed from: X.1kY */
/* loaded from: classes2.dex */
public final class C37991kY extends C47P {
    public static C37991kY A00;
    public boolean mHumanReadableFormatEnabled;
    public final C4L5 mJsonLogger;

    static {
        C38371lK c38371lK = new C63352tm() { // from class: X.1lK
            @Override // p000X.C63352tm
            /* renamed from: A06 */
            public C38421lP A04(C38921mD c38921mD, AbstractC38111ku abstractC38111ku, InterfaceC76043eP interfaceC76043eP) {
                C38421lP c38421lPA01 = C63352tm.A01(abstractC38111ku, null);
                if (c38421lPA01 != null) {
                    return c38421lPA01;
                }
                JsonDeserialize jsonDeserialize = (JsonDeserialize) abstractC38111ku._class.getAnnotation(JsonDeserialize.class);
                return (jsonDeserialize == null || jsonDeserialize.using() == null) ? super.A04(c38921mD, abstractC38111ku, interfaceC76043eP) : super.A08(abstractC38111ku, c38921mD, interfaceC76043eP);
            }

            @Override // p000X.C63352tm
            /* renamed from: A07 */
            public C38421lP A05(AbstractC38111ku abstractC38111ku, C38791m0 c38791m0, InterfaceC76043eP interfaceC76043eP) {
                C38421lP c38421lPA01 = C63352tm.A01(abstractC38111ku, null);
                if (c38421lPA01 != null) {
                    return c38421lPA01;
                }
                JsonSerialize jsonSerialize = (JsonSerialize) abstractC38111ku._class.getAnnotation(JsonSerialize.class);
                return (jsonSerialize == null || jsonSerialize.using() == null) ? super.A05(abstractC38111ku, c38791m0, interfaceC76043eP) : super.A08(abstractC38111ku, c38791m0, interfaceC76043eP);
            }
        };
        AbstractC72713Vx abstractC72713Vx = C47P.A00;
        C38101kt c38101kt = C38101kt.A08;
        C38281lB c38281lB = C38281lB.A03;
        Locale locale = Locale.getDefault();
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        C38301lD c38301lD = C38291lC.A01;
        C38431lQ c38431lQ = new AbstractC88514An() { // from class: X.1lQ
            public static final long serialVersionUID = 1;
            public final Set _invalidBaseTypes = null;
            public final AbstractC57710Stk[] _baseTypeMatchers = null;
            public final AbstractC57709Stj[] _subTypeNameMatchers = null;
            public final AbstractC57710Stk[] _subClassMatchers = null;

            @Override // p000X.AbstractC54709RJo
            public Integer A00() {
                AbstractC57709Stj[] abstractC57709StjArr = this._subTypeNameMatchers;
                if (abstractC57709StjArr == null || 0 >= abstractC57709StjArr.length) {
                    return C0RG.A0C;
                }
                throw AnonymousClass001.A0R("match");
            }

            @Override // p000X.AbstractC54709RJo
            public Integer A01() {
                AbstractC57710Stk[] abstractC57710StkArr = this._subClassMatchers;
                if (abstractC57710StkArr == null || 0 >= abstractC57710StkArr.length) {
                    return C0RG.A0C;
                }
                throw AnonymousClass001.A0R("match");
            }

            @Override // p000X.AbstractC54709RJo
            public Integer A02(AbstractC38111ku abstractC38111ku) {
                Class cls = abstractC38111ku._class;
                Set set = this._invalidBaseTypes;
                if (set != null && set.contains(cls)) {
                    return C0RG.A01;
                }
                AbstractC57710Stk[] abstractC57710StkArr = this._baseTypeMatchers;
                if (abstractC57710StkArr == null || 0 >= abstractC57710StkArr.length) {
                    return C0RG.A0C;
                }
                throw AnonymousClass001.A0R("match");
            }
        };
        C38361lJ c38361lJ = new C38361lJ(c38301lD, abstractC72713Vx, null, C38351lI.A00, new C38341lH(), c38371lK, c38431lQ, null, c38101kt, c38281lB, locale, timeZone);
        try {
            Field declaredField = C47P.class.getDeclaredField("DEFAULT_INTROSPECTOR");
            declaredField.setAccessible(true);
            declaredField.set(null, c38371lK);
            Field declaredField2 = C47P.class.getDeclaredField("DEFAULT_BASE");
            declaredField2.setAccessible(true);
            declaredField2.set(null, c38361lJ);
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
    }

    public C37991kY(C4L5 c4l5, C38441lR c38441lR, boolean z) {
        super(c38441lR);
        this.mJsonLogger = c4l5;
        A0W(new C39161n0());
        A0U(EnumC38711ls.NONE, C0RG.A0u);
        A0V(EnumC38931mE.A0G);
        EnumC38671lo enumC38671lo = EnumC38671lo.NON_NULL;
        this._configOverrides._defaultInclusion = new C38661ln(enumC38671lo, enumC38671lo, null, null);
        this.mHumanReadableFormatEnabled = z;
    }

    public static synchronized C37991kY A00() {
        C37991kY c37991kY;
        c37991kY = A00;
        if (c37991kY == null) {
            c37991kY = new C37991kY(new C38611li(), new C38441lR(null), false);
            A00 = c37991kY;
        }
        return c37991kY;
    }

    @Override // p000X.C47P
    public JsonDeserializer A0D(C4MV c4mv, AbstractC38111ku abstractC38111ku) {
        return A0b(c4mv, abstractC38111ku);
    }

    @Override // p000X.C47P
    public C4N8 A0I(C38791m0 c38791m0) {
        return new C90714Ld(this.mJsonLogger, c38791m0, this._serializerProvider, this._serializerFactory, this.mHumanReadableFormatEnabled);
    }

    @Override // p000X.C47P
    public Object A0J(AbstractC78133k5 abstractC78133k5, C38921mD c38921mD, AbstractC38111ku abstractC38111ku) {
        if (abstractC78133k5.A1k() == null) {
            abstractC78133k5.A1t(this);
        }
        return super.A0J(abstractC78133k5, c38921mD, abstractC38111ku);
    }

    @Override // p000X.C47P
    public Object A0K(AbstractC78133k5 abstractC78133k5, AbstractC38111ku abstractC38111ku) {
        if (abstractC78133k5.A1k() == null) {
            abstractC78133k5.A1t(this);
        }
        return super.A0K(abstractC78133k5, abstractC38111ku);
    }

    public C37991kY A0a() {
        C38441lR c38441lR = new C38441lR(null);
        C37991kY c37991kY = new C37991kY(this.mJsonLogger, c38441lR, true);
        c38441lR._objectCodec = c37991kY;
        return c37991kY;
    }

    public JsonDeserializer A0b(C4MV c4mv, AbstractC38111ku abstractC38111ku) {
        JsonDeserializer jsonDeserializerA00;
        Class cls;
        if (abstractC38111ku.A0T() || (jsonDeserializerA00 = AbstractC39401nQ.A00(abstractC38111ku._class)) == null) {
            Class cls2 = abstractC38111ku._class;
            if (cls2 == List.class || cls2 == ArrayList.class) {
                return new ArrayListDeserializer(abstractC38111ku);
            }
            if (cls2 == ImmutableList.class) {
                return new ImmutableListDeserializer(abstractC38111ku);
            }
            AbstractC38111ku abstractC38111kuA0G = abstractC38111ku.A0G(0);
            if (abstractC38111kuA0G != null && ((cls = abstractC38111kuA0G._class) == String.class || Enum.class.isAssignableFrom(cls))) {
                if (cls2 == Map.class || cls2 == HashMap.class || cls2 == LinkedHashMap.class) {
                    return new LinkedHashMapDeserializer(abstractC38111ku);
                }
                if (cls2 == ImmutableMap.class) {
                    return new ImmutableMapDeserializer(abstractC38111ku);
                }
            }
            try {
                jsonDeserializerA00 = super.A0D(c4mv, abstractC38111ku);
            } catch (NoClassDefFoundError unused) {
                Class cls3 = abstractC38111ku._class;
                jsonDeserializerA00 = C57O.A00(null, cls3, cls3.getName());
            }
            if (this.mJsonLogger != null) {
                abstractC38111ku.toString();
                return jsonDeserializerA00;
            }
        }
        return jsonDeserializerA00;
    }

    @NeverInline
    public JsonDeserializer A0c(C4MV c4mv, Class cls) {
        JsonDeserializer jsonDeserializerA00 = AbstractC39401nQ.A00(cls);
        if (jsonDeserializerA00 == null) {
            jsonDeserializerA00 = super.A0D(c4mv, this._typeFactory.A0A(cls));
            if (this.mJsonLogger != null) {
                cls.toString();
            }
        }
        return jsonDeserializerA00;
    }

    public JsonDeserializer A0d(C4MV c4mv, Type type) {
        return type instanceof Class ? A0c(c4mv, (Class) type) : A0b(c4mv, this._typeFactory.A0A(type));
    }
}
