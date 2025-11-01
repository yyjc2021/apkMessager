package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import dalvik.annotation.optimization.NeverInline;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.47P */
/* loaded from: classes3.dex */
public class C47P extends AbstractC91914Qt implements Serializable {
    public static final AbstractC72713Vx A00;
    public static final C38361lJ DEFAULT_BASE;
    public static final long serialVersionUID = 2;
    public final C38721lt _coercionConfigs;
    public final C38651lm _configOverrides;
    public C38921mD _deserializationConfig;
    public C4F6 _deserializationContext;
    public AbstractC78123k3 _injectableValues;
    public final C38441lR _jsonFactory;
    public C38641ll _mixIns;
    public Set _registeredModuleTypes;
    public final ConcurrentHashMap _rootDeserializers;
    public C38791m0 _serializationConfig;
    public C4Ue _serializerFactory;
    public C4N8 _serializerProvider;
    public C4Ud _subtypeResolver;
    public C38101kt _typeFactory;

    static {
        C38001kZ c38001kZ = new C38001kZ();
        A00 = c38001kZ;
        C38101kt c38101kt = C38101kt.A08;
        C38281lB c38281lB = C38281lB.A03;
        Locale locale = Locale.getDefault();
        C38301lD c38301lD = C38291lC.A01;
        C38331lG c38331lG = C38331lG.A00;
        DEFAULT_BASE = new C38361lJ(c38301lD, c38001kZ, null, C38351lI.A00, new C38341lH(), null, c38331lG, null, c38101kt, c38281lB, locale, null);
    }

    public C47P(C38441lR c38441lR) {
        this(c38441lR, null, null);
    }

    private EnumC39391nP A01(AbstractC78133k5 abstractC78133k5, AbstractC38111ku abstractC38111ku) throws C4R4 {
        C38921mD c38921mD = this._deserializationConfig;
        int i = c38921mD._parserFeaturesToChange;
        if (i != 0) {
            abstractC78133k5.A1M(c38921mD._parserFeatures, i);
        }
        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
        if (enumC39391nPA2C == null && (enumC39391nPA2C = abstractC78133k5.A22()) == null) {
            throw C4R4.A00(abstractC78133k5, abstractC38111ku, "No content to map due to end-of-input");
        }
        return enumC39391nPA2C;
    }

    public static AbstractC38141kx A02(AbstractC78133k5 abstractC78133k5, C47P c47p) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            AbstractC38111ku abstractC38111kuA0A = c47p._typeFactory.A0A(AbstractC38141kx.class);
            C38921mD c38921mD = c47p._deserializationConfig;
            int i = c38921mD._parserFeaturesToChange;
            if (i != 0) {
                abstractC78133k5.A1M(c38921mD._parserFeatures, i);
            }
            EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
            if (enumC39391nPA2C == null && (enumC39391nPA2C = abstractC78133k5.A22()) == null) {
                C126875yP c126875yP = C126875yP.A00;
                abstractC78133k5.close();
                return c126875yP;
            }
            C39081mW c39081mW = new C39081mW(abstractC78133k5, c38921mD, c47p._deserializationContext);
            AbstractC38141kx abstractC38141kx = enumC39391nPA2C == EnumC39391nP.A09 ? C105504xM.A00 : (AbstractC38141kx) c39081mW.A0s(abstractC78133k5, abstractC38111kuA0A, c47p.A0D(c39081mW, abstractC38111kuA0A), null);
            if (c38921mD.A0G(EnumC38931mE.A0E)) {
                A05(abstractC78133k5, abstractC38111kuA0A);
            }
            abstractC78133k5.close();
            return abstractC38141kx;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    abstractC78133k5.close();
                    throw th2;
                } catch (Throwable th3) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th3);
                    throw th2;
                }
            }
        }
    }

    public static Object A03(AbstractC38111ku abstractC38111ku, C47P c47p, Object obj) {
        Object objA0P;
        C4N8 c4n8A0I = c47p.A0I(c47p._serializationConfig.A0F(EnumC38901mB.WRAP_ROOT_VALUE));
        C39121mv c39121mvA05 = AbstractC90784Lo.A05(c47p);
        try {
            c4n8A0I.A0d(c39121mvA05, obj);
            C105484xK c105484xKA00 = C39121mv.A00(c39121mvA05.A02, c39121mvA05);
            C38921mD c38921mD = c47p._deserializationConfig;
            EnumC39391nP enumC39391nPA01 = c47p.A01(c105484xKA00, abstractC38111ku);
            if (enumC39391nPA01 == EnumC39391nP.A09) {
                C39081mW c39081mW = new C39081mW(c105484xKA00, c38921mD, c47p._deserializationContext);
                objA0P = c47p.A0D(c39081mW, abstractC38111ku).B2d(c39081mW);
            } else if (enumC39391nPA01 == EnumC39391nP.A01 || enumC39391nPA01 == EnumC39391nP.A02) {
                objA0P = null;
            } else {
                C39081mW c39081mW2 = new C39081mW(c105484xKA00, c38921mD, c47p._deserializationContext);
                objA0P = c47p.A0D(c39081mW2, abstractC38111ku).A0P(c105484xKA00, c39081mW2);
            }
            c105484xKA00.close();
            return objA0P;
        } catch (IOException e) {
            throw new IllegalArgumentException(e.getMessage(), e);
        }
    }

    private final void A04(C4MK c4mk, Object obj) throws IOException {
        C38791m0 c38791m0 = this._serializationConfig;
        if (c38791m0.A0I(EnumC38901mB.CLOSE_CLOSEABLE) && (obj instanceof Closeable)) {
            Closeable closeable = (Closeable) obj;
            try {
                A0I(c38791m0).A0d(c4mk, obj);
            } catch (Exception e) {
                e = e;
            }
            try {
                closeable.close();
            } catch (Exception e2) {
                e = e2;
                closeable = null;
                C38991mN.A0C(c4mk, closeable, e);
                throw C0RU.createAndThrow();
            }
        } else {
            try {
                A0I(c38791m0).A0d(c4mk, obj);
            } catch (Exception e3) {
                C38991mN.A0D(c4mk, e3);
                throw C0RU.createAndThrow();
            }
        }
        c4mk.close();
    }

    @NeverInline
    public static final void A05(AbstractC78133k5 abstractC78133k5, AbstractC38111ku abstractC38111ku) throws C4R4 {
        EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
        if (enumC39391nPA22 != null) {
            Class cls = abstractC38111ku == null ? null : abstractC38111ku._class;
            C4R4 c4r4 = new C4R4(abstractC78133k5, String.format("Trailing token (of type %s) found after value (bound as %s): not allowed as per `DeserializationFeature.FAIL_ON_TRAILING_TOKENS`", enumC39391nPA22, C38991mN.A06(cls)));
            c4r4._targetType = cls;
            throw c4r4;
        }
    }

    public static final void A06(String str, Object obj) {
        if (obj == null) {
            throw C18O.A0T("argument \"%s\" is null", new Object[]{str});
        }
    }

    public JsonDeserializer A0D(C4MV c4mv, AbstractC38111ku abstractC38111ku) {
        JsonDeserializer jsonDeserializerA0J = (JsonDeserializer) this._rootDeserializers.get(abstractC38111ku);
        if (jsonDeserializerA0J == null) {
            jsonDeserializerA0J = c4mv.A0J(abstractC38111ku);
            if (jsonDeserializerA0J == null) {
                c4mv.A0C(abstractC38111ku, AnonymousClass001.A0Z(abstractC38111ku, "Cannot find a deserializer for type ", AnonymousClass001.A0k()));
                throw C0RU.createAndThrow();
            }
            this._rootDeserializers.put(abstractC38111ku, jsonDeserializerA0J);
        }
        return jsonDeserializerA0J;
    }

    public AbstractC38141kx A0E(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (obj == null) {
            return C105504xM.A00;
        }
        C4N8 c4n8A0I = A0I(this._serializationConfig);
        C39121mv c39121mvA05 = AbstractC90784Lo.A05(this);
        try {
            c4n8A0I.A0d(c39121mvA05, obj);
            C105484xK c105484xKA00 = C39121mv.A00(c39121mvA05.A02, c39121mvA05);
            try {
                AbstractC38141kx abstractC38141kxA0A = A0A(c105484xKA00);
                c105484xKA00.close();
                return abstractC38141kxA0A;
            } finally {
            }
        } catch (IOException e) {
            throw new IllegalArgumentException(e.getMessage(), e);
        }
    }

    public AbstractC38141kx A0F(String str) throws AbstractC79203mA {
        if (str == null) {
            A06("content", str);
            throw C0RU.createAndThrow();
        }
        try {
            return A02(this._jsonFactory.A05(str), this);
        } catch (AbstractC79203mA e) {
            throw e;
        } catch (IOException e2) {
            throw C79333mP.A01(e2);
        }
    }

    public AbstractC38141kx A0G(byte[] bArr) {
        A06("content", bArr);
        return A02(this._jsonFactory.A0J(bArr), this);
    }

    public C2L6 A0H() {
        return new C2L6(this._deserializationConfig._nodeFactory);
    }

    public C4N8 A0I(C38791m0 c38791m0) {
        return this._serializerProvider.A0c(c38791m0, this._serializerFactory);
    }

    public Object A0J(AbstractC78133k5 abstractC78133k5, C38921mD c38921mD, AbstractC38111ku abstractC38111ku) throws C4R4 {
        EnumC39391nP enumC39391nPA01 = A01(abstractC78133k5, abstractC38111ku);
        Object objA0s = null;
        C39081mW c39081mW = new C39081mW(abstractC78133k5, c38921mD, this._deserializationContext);
        if (enumC39391nPA01 == EnumC39391nP.A09) {
            objA0s = A0D(c39081mW, abstractC38111ku).B2d(c39081mW);
        } else if (enumC39391nPA01 != EnumC39391nP.A01 && enumC39391nPA01 != EnumC39391nP.A02) {
            objA0s = c39081mW.A0s(abstractC78133k5, abstractC38111ku, A0D(c39081mW, abstractC38111ku), null);
        }
        abstractC78133k5.A1J();
        if (c38921mD.A0G(EnumC38931mE.A0E)) {
            A05(abstractC78133k5, abstractC38111ku);
        }
        return objA0s;
    }

    public Object A0K(AbstractC78133k5 abstractC78133k5, AbstractC38111ku abstractC38111ku) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            C38921mD c38921mD = this._deserializationConfig;
            Object objA0s = null;
            C39081mW c39081mW = new C39081mW(abstractC78133k5, c38921mD, this._deserializationContext);
            EnumC39391nP enumC39391nPA01 = A01(abstractC78133k5, abstractC38111ku);
            if (enumC39391nPA01 == EnumC39391nP.A09) {
                objA0s = A0D(c39081mW, abstractC38111ku).B2d(c39081mW);
            } else if (enumC39391nPA01 != EnumC39391nP.A01 && enumC39391nPA01 != EnumC39391nP.A02) {
                objA0s = c39081mW.A0s(abstractC78133k5, abstractC38111ku, A0D(c39081mW, abstractC38111ku), null);
                LinkedHashMap linkedHashMap = ((C4F6) c39081mW).A00;
                if (linkedHashMap != null && c39081mW.A0r(EnumC38931mE.A0H)) {
                    Iterator itA10 = AnonymousClass001.A10(linkedHashMap);
                    PDZ pdz = null;
                    while (itA10.hasNext()) {
                        C52866Pum c52866Pum = (C52866Pum) AnonymousClass001.A13(itA10).getValue();
                        LinkedList linkedList = c52866Pum.A03;
                        if (linkedList != null && !linkedList.isEmpty()) {
                            if (pdz == null) {
                                pdz = new PDZ(((C4MV) c39081mW).A00, "Unresolved forward references for: ");
                                pdz._unresolvedIds = AnonymousClass001.A0t();
                                pdz.A09();
                            }
                            Object obj = c52866Pum.A00.key;
                            LinkedList linkedList2 = c52866Pum.A03;
                            Iterator it = linkedList2 == null ? Collections.emptyList().iterator() : linkedList2.iterator();
                            while (it.hasNext()) {
                                AbstractC52758Pst abstractC52758Pst = (AbstractC52758Pst) it.next();
                                pdz.A0A(abstractC52758Pst.A00._location, abstractC52758Pst.A01, obj);
                            }
                        }
                    }
                    if (pdz != null) {
                        throw pdz;
                    }
                }
            }
            if (c38921mD.A0G(EnumC38931mE.A0E)) {
                A05(abstractC78133k5, abstractC38111ku);
            }
            abstractC78133k5.close();
            return objA0s;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    abstractC78133k5.close();
                    throw th2;
                } catch (Throwable th3) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th3);
                    throw th2;
                }
            }
        }
    }

    public Object A0L(AbstractC78133k5 abstractC78133k5, AbstractC38111ku abstractC38111ku) {
        return A0J(abstractC78133k5, this._deserializationConfig, abstractC38111ku);
    }

    public Object A0M(InterfaceC89754Go interfaceC89754Go, Class cls) throws AbstractC79203mA {
        Object obj;
        if (interfaceC89754Go == null) {
            return null;
        }
        try {
            if (InterfaceC89754Go.class.isAssignableFrom(cls) && cls.isAssignableFrom(interfaceC89754Go.getClass())) {
                return interfaceC89754Go;
            }
            if (interfaceC89754Go.AAH() != EnumC39391nP.A07 || !(interfaceC89754Go instanceof C83183tR) || ((obj = ((C83183tR) interfaceC89754Go)._value) != null && !cls.isInstance(obj))) {
                return A0B(new C4Qu(this, (AbstractC38141kx) interfaceC89754Go), cls);
            }
            return obj;
        } catch (AbstractC79203mA e) {
            throw e;
        } catch (IOException e2) {
            throw new IllegalArgumentException(e2.getMessage(), e2);
        }
    }

    public Object A0N(AbstractC64452vz abstractC64452vz, String str) {
        if (str == null) {
            A06("content", str);
            throw C0RU.createAndThrow();
        }
        return A0O(C38101kt.A02(null, C38101kt.A07, this._typeFactory, abstractC64452vz._type), str);
    }

    public Object A0O(AbstractC38111ku abstractC38111ku, String str) throws AbstractC79203mA {
        if (str == null) {
            A06("content", str);
            throw C0RU.createAndThrow();
        }
        try {
            return A0K(this._jsonFactory.A05(str), abstractC38111ku);
        } catch (AbstractC79203mA e) {
            throw e;
        } catch (IOException e2) {
            throw C79333mP.A01(e2);
        }
    }

    public Object A0P(InputStream inputStream, Class cls) {
        A06("src", inputStream);
        return A0K(this._jsonFactory.A0I(inputStream), this._typeFactory.A0A(cls));
    }

    public Object A0Q(Class cls, Object obj) {
        return A03(this._typeFactory.A0A(cls), this, obj);
    }

    public Object A0R(Class cls, byte[] bArr) {
        A06("src", bArr);
        return A0K(this._jsonFactory.A0J(bArr), this._typeFactory.A0A(cls));
    }

    public Object A0S(String str, Class cls) {
        if (str != null) {
            return A0O(this._typeFactory.A0A(cls), str);
        }
        A06("content", str);
        throw C0RU.createAndThrow();
    }

    public String A0T(Object obj) {
        try {
            C83043tA c83043tA = new C83043tA(this._jsonFactory.A08());
            try {
                C4MK c4mkA04 = this._jsonFactory.A04(c83043tA);
                this._serializationConfig.A0H(c4mkA04);
                A04(c4mkA04, obj);
                C96504fY c96504fY = c83043tA.A00;
                String strA07 = c96504fY.A07();
                c96504fY.A09();
                return strA07;
            } finally {
            }
        } catch (AbstractC79203mA e) {
            throw e;
        } catch (IOException e2) {
            throw C79333mP.A01(e2);
        }
    }

    public void A0U(EnumC38711ls enumC38711ls, Integer num) {
        EnumC38711ls enumC38711ls2 = enumC38711ls;
        C38651lm c38651lm = this._configOverrides;
        C38701lr c38701lr = (C38701lr) c38651lm._visibilityChecker;
        switch (num.intValue()) {
            case 3:
                if (enumC38711ls == EnumC38711ls.DEFAULT) {
                    enumC38711ls2 = C38701lr.A01._fieldMinLevel;
                }
                if (c38701lr._fieldMinLevel != enumC38711ls2) {
                    c38701lr = new C38701lr(c38701lr._getterMinLevel, c38701lr._isGetterMinLevel, c38701lr._setterMinLevel, c38701lr._creatorMinLevel, enumC38711ls2);
                    break;
                }
                break;
            case 6:
                if (enumC38711ls != EnumC38711ls.DEFAULT) {
                    c38701lr = new C38701lr(enumC38711ls);
                    break;
                } else {
                    c38701lr = C38701lr.A01;
                    break;
                }
        }
        c38651lm._visibilityChecker = c38701lr;
    }

    public void A0V(EnumC38931mE enumC38931mE) {
        C38921mD c38921mD;
        C38921mD c38921mD2 = this._deserializationConfig;
        int i = c38921mD2._deserFeatures;
        int i2 = i & (enumC38931mE._mask ^ (-1));
        if (i2 == i) {
            c38921mD = c38921mD2;
        } else {
            c38921mD = new C38921mD(c38921mD2, i2, c38921mD2._parserFeatures, c38921mD2._parserFeaturesToChange, c38921mD2._formatReadFeatures, c38921mD2._formatReadFeaturesToChange, c38921mD2._mapperFeatures);
        }
        this._deserializationConfig = c38921mD;
    }

    public void A0W(C4MW c4mw) {
        String strA01;
        if (c4mw == null) {
            A06("module", c4mw);
            throw C0RU.createAndThrow();
        }
        if (c4mw.A02() == null) {
            throw AnonymousClass001.A0L("Module without defined name");
        }
        if (c4mw.A00() == null) {
            throw AnonymousClass001.A0L("Module without defined version");
        }
        Iterator it = Collections.emptyList().iterator();
        while (it.hasNext()) {
            A0W((C4MW) it.next());
        }
        if (this._serializationConfig.A09(EnumC38841m5.A0H) && (strA01 = c4mw.A01()) != null) {
            Set linkedHashSet = this._registeredModuleTypes;
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
                this._registeredModuleTypes = linkedHashSet;
            }
            if (!linkedHashSet.add(strA01)) {
                return;
            }
        }
        c4mw.A03(new C39181n2(this));
    }

    public void A0X(File file, Object obj) throws IOException {
        Integer num = C0RG.A00;
        A06("outputFile", file);
        C4MK c4mkA03 = this._jsonFactory.A03(file, num);
        this._serializationConfig.A0H(c4mkA03);
        A04(c4mkA03, obj);
    }

    public void A0Y(OutputStream outputStream, Object obj) throws IOException {
        Integer num = C0RG.A00;
        A06("out", outputStream);
        C4MK c4mkA0C = this._jsonFactory.A0C(outputStream, num);
        this._serializationConfig.A0H(c4mkA0C);
        A04(c4mkA0C, obj);
    }

    public byte[] A0Z(Object obj) {
        byte[] bArr;
        try {
            C8R0 c8r0 = new C8R0(this._jsonFactory.A08());
            try {
                C4MK c4mkA0C = this._jsonFactory.A0C(c8r0, C0RG.A00);
                this._serializationConfig.A0H(c4mkA0C);
                A04(c4mkA0C, obj);
                byte[] bArrA05 = c8r0.A05();
                c8r0.A01();
                C39311nH c39311nH = c8r0.A03;
                if (c39311nH != null && (bArr = c8r0.A01) != null) {
                    c39311nH.A00(2, bArr);
                    c8r0.A01 = null;
                }
                return bArrA05;
            } finally {
            }
        } catch (AbstractC79203mA e) {
            throw e;
        } catch (IOException e2) {
            throw C79333mP.A01(e2);
        }
    }

    public C47P(C38441lR c38441lR, C4F6 c4f6, C4N8 c4n8) {
        this._rootDeserializers = new ConcurrentHashMap(64, 0.6f, 2);
        if (c38441lR == null) {
            this._jsonFactory = new C104184u2(this);
        } else {
            this._jsonFactory = c38441lR;
            if (c38441lR._objectCodec == null) {
                c38441lR._objectCodec = this;
            }
        }
        this._subtypeResolver = new C38621lj();
        C38631lk c38631lk = new C38631lk();
        this._typeFactory = C38101kt.A08;
        C38641ll c38641ll = new C38641ll();
        this._mixIns = c38641ll;
        C38361lJ c38361lJ = DEFAULT_BASE;
        C63352tm c63352tm = new C63352tm();
        if (c38361lJ._classIntrospector != c63352tm) {
            AbstractC72713Vx abstractC72713Vx = c38361lJ._annotationIntrospector;
            C72653Vp c72653Vp = c38361lJ._propertyNamingStrategy;
            C38101kt c38101kt = c38361lJ._typeFactory;
            c38361lJ = new C38361lJ(c38361lJ._defaultBase64, abstractC72713Vx, c72653Vp, c38361lJ._cacheProvider, c38361lJ._accessorNaming, c63352tm, c38361lJ._typeValidator, c38361lJ._typeResolverBuilder, c38101kt, c38361lJ._dateFormat, c38361lJ._locale, c38361lJ._timeZone);
        }
        C38651lm c38651lm = new C38651lm();
        this._configOverrides = c38651lm;
        C38721lt c38721lt = new C38721lt();
        this._coercionConfigs = c38721lt;
        C4Ud c4Ud = this._subtypeResolver;
        C38781lz c38781lz = C38751lw.A00;
        C38791m0 c38791m0 = new C38791m0(c38361lJ, c38651lm, c38781lz, c38641ll, c4Ud, c38631lk);
        this._serializationConfig = c38791m0;
        C38921mD c38921mD = new C38921mD(c38361lJ, c38721lt, c38651lm, c38781lz, c38641ll, c4Ud, c38631lk);
        this._deserializationConfig = c38921mD;
        EnumC38841m5 enumC38841m5 = EnumC38841m5.A0R;
        if (c38791m0.A09(enumC38841m5)) {
            long j = c38791m0._mapperFeatures;
            long j2 = j & (new EnumC38841m5[]{enumC38841m5}[0]._mask ^ (-1));
            this._serializationConfig = (C38791m0) (j2 != j ? c38791m0.A0G(j2) : c38791m0);
            long j3 = c38921mD._mapperFeatures;
            long j4 = j3 & (new EnumC38841m5[]{enumC38841m5}[0]._mask ^ (-1));
            this._deserializationConfig = j4 != j3 ? new C38921mD(c38921mD, c38921mD._deserFeatures, c38921mD._parserFeatures, c38921mD._parserFeaturesToChange, c38921mD._formatReadFeatures, c38921mD._formatReadFeaturesToChange, j4) : c38921mD;
        }
        this._serializerProvider = new C38951mG();
        this._deserializationContext = new C39081mW(new C39071mV(), C38971mL.A00);
        this._serializerFactory = C39091mY.A00;
    }

    public C47P() {
        this(null, null, null);
    }
}
