package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer;
import com.fasterxml.jackson.databind.deser.impl.BeanAsArrayDeserializer;
import com.fasterxml.jackson.databind.deser.impl.TypeWrappedDeserializer;
import com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import p000X.AbstractC10760Rg;
import p000X.AbstractC38111ku;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50866Og1;
import p000X.AbstractC50874OgB;
import p000X.AbstractC51866P7h;
import p000X.AbstractC54710RJq;
import p000X.AbstractC65042x3;
import p000X.AbstractC65052x4;
import p000X.AbstractC72713Vx;
import p000X.AbstractC76793hO;
import p000X.AbstractC76803hP;
import p000X.AbstractC78133k5;
import p000X.AbstractC83623uT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass581;
import p000X.AnonymousClass582;
import p000X.AnonymousClass583;
import p000X.AnonymousClass588;
import p000X.AnonymousClass589;
import p000X.C0RU;
import p000X.C105484xK;
import p000X.C1085257t;
import p000X.C18N;
import p000X.C18O;
import p000X.C38101kt;
import p000X.C38381lL;
import p000X.C38421lP;
import p000X.C38551lc;
import p000X.C38681lp;
import p000X.C38801m1;
import p000X.C38921mD;
import p000X.C38981mM;
import p000X.C38991mN;
import p000X.C39001mO;
import p000X.C39121mv;
import p000X.C3LL;
import p000X.C3M0;
import p000X.C45M;
import p000X.C4MV;
import p000X.C4R5;
import p000X.C4S8;
import p000X.C4XP;
import p000X.C4XQ;
import p000X.C4ZJ;
import p000X.C51865P7g;
import p000X.C51879P7u;
import p000X.C52866Pum;
import p000X.C53484QJn;
import p000X.C53522QMj;
import p000X.C53772Qal;
import p000X.C53856QhQ;
import p000X.C53921Qiw;
import p000X.C54706RJl;
import p000X.C57z;
import p000X.C58C;
import p000X.C72423Ui;
import p000X.C79333mP;
import p000X.C83703uc;
import p000X.C83743ui;
import p000X.EnumC38691lq;
import p000X.EnumC38811m2;
import p000X.EnumC38841m5;
import p000X.EnumC38931mE;
import p000X.EnumC39101mb;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.InterfaceC55557RkQ;
import p000X.InterfaceC55881Rrc;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC882849j;
import p000X.InterfaceC89324Ep;
import p000X.PDZ;
import p000X.PJU;
import p000X.PJV;
import p000X.PJW;
import p000X.PJX;
import p000X.PJY;
import p000X.PJa;
import p000X.PK9;
import p000X.PKK;
import p000X.PeW;
import p000X.QY7;
import p000X.QZZ;
import p000X.RDD;
import p000X.RKO;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class BeanDeserializerBase extends StdDeserializer implements C45M, InterfaceC882849j, Serializable {
    public static final C38981mM A01 = new C38981mM("#temporary-name", null);
    public static final long serialVersionUID = 1;
    public transient ConcurrentHashMap A00;
    public AbstractC54710RJq _anySetter;
    public JsonDeserializer _arrayDelegateDeserializer;
    public final Map _backRefs;
    public final AnonymousClass589 _beanProperties;
    public final AbstractC38111ku _beanType;
    public JsonDeserializer _delegateDeserializer;
    public C53921Qiw _externalTypeIdHandler;
    public final Set _ignorableProps;
    public final boolean _ignoreAllUnknown;
    public final Set _includableProps;
    public final C51879P7u[] _injectables;
    public final boolean _needViewProcesing;
    public boolean _nonStandardCreation;
    public final C54706RJl _objectIdReader;
    public QZZ _propertyBasedCreator;
    public final EnumC38811m2 _serializationShape;
    public C53522QMj _unwrappedPropertyHandler;
    public final AbstractC50874OgB _valueInstantiator;
    public boolean _vanillaProcessing;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BeanDeserializerBase(AnonymousClass582 anonymousClass582, AnonymousClass589 anonymousClass589, C38421lP c38421lP, Map map, Set set, Set set2, boolean z, boolean z2) {
        boolean z3;
        AbstractC38111ku abstractC38111ku = c38421lP.A05;
        super(abstractC38111ku);
        this._beanType = abstractC38111ku;
        AbstractC50874OgB abstractC50874OgB = anonymousClass582.A02;
        this._valueInstantiator = abstractC50874OgB;
        C51879P7u[] c51879P7uArr = null;
        this._delegateDeserializer = null;
        this._arrayDelegateDeserializer = null;
        this._propertyBasedCreator = null;
        this._beanProperties = anonymousClass589;
        this._backRefs = map;
        this._ignorableProps = set;
        this._ignoreAllUnknown = z;
        this._includableProps = set2;
        this._anySetter = anonymousClass582.A01;
        List list = anonymousClass582.A08;
        if (list != null && !list.isEmpty()) {
            c51879P7uArr = (C51879P7u[]) list.toArray(new C51879P7u[list.size()]);
        }
        this._injectables = c51879P7uArr;
        C54706RJl c54706RJl = anonymousClass582.A03;
        this._objectIdReader = c54706RJl;
        boolean z4 = false;
        if (this._unwrappedPropertyHandler != null || abstractC50874OgB.A0W() || abstractC50874OgB.A0S()) {
            z3 = true;
        } else {
            z3 = false;
            if (!abstractC50874OgB.A0V()) {
            }
        }
        this._nonStandardCreation = z3;
        this._serializationShape = c38421lP.A02()._shape;
        this._needViewProcesing = z2;
        if (!this._nonStandardCreation && c51879P7uArr == null && !z2 && c54706RJl == null) {
            z4 = true;
        }
        this._vanillaProcessing = z4;
    }

    private JsonDeserializer A04(C4MV c4mv, AbstractC38111ku abstractC38111ku, AbstractC65052x4 abstractC65052x4) {
        C72423Ui c72423Ui;
        ArrayList arrayListA05;
        EnumC38691lq enumC38691lq;
        EnumC38691lq enumC38691lq2;
        if (abstractC65052x4 == null || abstractC65052x4.A0F() != 1) {
            c72423Ui = new C72423Ui(abstractC38111ku, C57z.A01, A01, abstractC65052x4);
        } else {
            C1085257t c1085257tA0H = abstractC65052x4.A0H(0);
            C38921mD c38921mD = c4mv._config;
            AbstractC72713Vx abstractC72713VxA02 = c38921mD.A02();
            C57z c57zA01 = C57z.A01;
            if (abstractC72713VxA02 != null) {
                C38681lp c38681lpA0C = abstractC72713VxA02.A0C(c1085257tA0H);
                enumC38691lq = c38681lpA0C._nulls;
                EnumC38691lq enumC38691lq3 = EnumC38691lq.DEFAULT;
                if (enumC38691lq == enumC38691lq3) {
                    enumC38691lq = null;
                }
                enumC38691lq2 = c38681lpA0C._contentNulls;
                if (enumC38691lq2 == enumC38691lq3) {
                    enumC38691lq2 = null;
                }
            } else {
                enumC38691lq = null;
                enumC38691lq2 = null;
            }
            C38681lp c38681lp = c38921mD.A03(abstractC38111ku._class)._setterInfo;
            if (c38681lp != null) {
                if (enumC38691lq == null && (enumC38691lq = c38681lp._nulls) == EnumC38691lq.DEFAULT) {
                    enumC38691lq = null;
                }
                if (enumC38691lq2 == null && (enumC38691lq2 = c38681lp._contentNulls) == EnumC38691lq.DEFAULT) {
                    enumC38691lq2 = null;
                }
            }
            C38681lp c38681lp2 = c38921mD._configOverrides._defaultSetterInfo;
            if (enumC38691lq == null && (enumC38691lq = c38681lp2._nulls) == EnumC38691lq.DEFAULT) {
                enumC38691lq = null;
            }
            if (enumC38691lq2 == null && (enumC38691lq2 = c38681lp2._contentNulls) == EnumC38691lq.DEFAULT) {
                enumC38691lq2 = null;
            }
            if (enumC38691lq != null || enumC38691lq2 != null) {
                c57zA01 = c57zA01.A01(enumC38691lq, enumC38691lq2);
            }
            c72423Ui = new C72423Ui(abstractC38111ku, c57zA01, A01, c1085257tA0H);
        }
        AbstractC83623uT abstractC83623uTACj = (AbstractC83623uT) abstractC38111ku._typeHandler;
        if (abstractC83623uTACj == null) {
            C38921mD c38921mD2 = c4mv._config;
            C38381lL c38381lL = c38921mD2.A05(AbstractC76803hP.A0D(c38921mD2, abstractC38111ku._class)).A07;
            C4ZJ c4zjA0R = c38921mD2.A02().A0R(c38921mD2, c38381lL);
            if (c4zjA0R == null) {
                c4zjA0R = c38921mD2._base._typeResolverBuilder;
                abstractC83623uTACj = null;
                arrayListA05 = null;
                if (c4zjA0R != null) {
                }
            } else {
                arrayListA05 = c38921mD2._subtypeResolver.A05(c38921mD2, c38381lL);
            }
            abstractC83623uTACj = c4zjA0R.ACj(c38921mD2, abstractC38111ku, arrayListA05);
        }
        JsonDeserializer jsonDeserializer = (JsonDeserializer) abstractC38111ku._valueHandler;
        JsonDeserializer jsonDeserializerA0F = jsonDeserializer == null ? c4mv.A0F(c72423Ui, abstractC38111ku) : c4mv.A0H(c72423Ui, abstractC38111ku, jsonDeserializer);
        if (abstractC83623uTACj == null) {
            return jsonDeserializerA0F;
        }
        AbstractC83623uT abstractC83623uTA04 = abstractC83623uTACj.A04(c72423Ui);
        TypeWrappedDeserializer typeWrappedDeserializer = new TypeWrappedDeserializer();
        typeWrappedDeserializer._typeDeserializer = abstractC83623uTA04;
        typeWrappedDeserializer._deserializer = jsonDeserializerA0F;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return typeWrappedDeserializer;
    }

    public static void A05(AnonymousClass581 anonymousClass581, AnonymousClass581 anonymousClass5812, AnonymousClass589 anonymousClass589, AnonymousClass581[] anonymousClass581Arr) {
        Object[] objArr = anonymousClass589._hashArea;
        int length = objArr.length;
        for (int i = 1; i < length; i += 2) {
            if (objArr[i] == anonymousClass581) {
                objArr[i] = anonymousClass5812;
                anonymousClass589._propsInOrder[AnonymousClass589.A00(anonymousClass581, anonymousClass589)] = anonymousClass5812;
                if (anonymousClass581Arr != null) {
                    int length2 = anonymousClass581Arr.length;
                    for (int i2 = 0; i2 < length2; i2++) {
                        if (anonymousClass581Arr[i2] == anonymousClass581) {
                            anonymousClass581Arr[i2] = anonymousClass5812;
                            return;
                        }
                    }
                    return;
                }
                return;
            }
        }
        throw new NoSuchElementException(AbstractC10760Rg.A0k("No entry '", anonymousClass581._propName._simpleName, "' found, can't replace"));
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public C54706RJl A0O() {
        return this._objectIdReader;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) {
        Object objA1D;
        if (this._objectIdReader != null) {
            if (abstractC78133k5.A1P() && (objA1D = abstractC78133k5.A1D()) != null) {
                return A1H(abstractC78133k5, c4mv, abstractC83623uT.A07(abstractC78133k5, c4mv), objA1D);
            }
            EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
            if (enumC39391nPA2C != null) {
                if (enumC39391nPA2C._isScalar) {
                    return A1E(abstractC78133k5, c4mv);
                }
                if (enumC39391nPA2C == EnumC39391nP.A06) {
                    abstractC78133k5.A22();
                }
            }
        }
        return abstractC83623uT.A07(abstractC78133k5, c4mv);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Collection A0S() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = this._beanProperties.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(((AnonymousClass581) it.next())._propName._simpleName);
        }
        return arrayListA0t;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public AnonymousClass581 A0T(String str) {
        Map map = this._backRefs;
        if (map == null) {
            return null;
        }
        return (AnonymousClass581) map.get(str);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0U(C4MV c4mv) throws IOException {
        try {
            return this._valueInstantiator.A0B(c4mv);
        } catch (IOException e) {
            C38991mN.A0E(c4mv, e);
            throw C0RU.createAndThrow();
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.POJO;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean A0W(C38921mD c38921mD) {
        return ((this instanceof BeanAsArrayBuilderDeserializer) || (this instanceof BuilderBasedDeserializer)) ? Boolean.FALSE : Boolean.TRUE;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean A0X() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Class A0Y() {
        return this._beanType._class;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer
    public AbstractC38111ku A0e() {
        return this._beanType;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer
    public AbstractC50874OgB A0l() {
        return this._valueInstantiator;
    }

    public BeanDeserializerBase A14() {
        if ((this instanceof BeanAsArrayDeserializer) || (this instanceof BeanAsArrayBuilderDeserializer)) {
            return this;
        }
        BuilderBasedDeserializer builderBasedDeserializer = (BuilderBasedDeserializer) this;
        return new BeanAsArrayBuilderDeserializer(builderBasedDeserializer._targetType, builderBasedDeserializer, builderBasedDeserializer._buildMethod, builderBasedDeserializer._beanProperties._propsInOrder);
    }

    public BeanDeserializerBase A15() {
        if (this instanceof BeanAsArrayDeserializer) {
            BeanAsArrayDeserializer beanAsArrayDeserializer = (BeanAsArrayDeserializer) this;
            return new BeanAsArrayDeserializer(beanAsArrayDeserializer._delegate.A15(), beanAsArrayDeserializer._orderedProperties);
        }
        if (!(this instanceof BeanAsArrayBuilderDeserializer)) {
            BuilderBasedDeserializer builderBasedDeserializer = (BuilderBasedDeserializer) this;
            BuilderBasedDeserializer builderBasedDeserializer2 = new BuilderBasedDeserializer(builderBasedDeserializer, true);
            AbstractC50866Og1.A1K(builderBasedDeserializer, builderBasedDeserializer2);
            return builderBasedDeserializer2;
        }
        BeanAsArrayBuilderDeserializer beanAsArrayBuilderDeserializer = (BeanAsArrayBuilderDeserializer) this;
        BeanDeserializerBase beanDeserializerBaseA15 = beanAsArrayBuilderDeserializer._delegate.A15();
        return new BeanAsArrayBuilderDeserializer(beanAsArrayBuilderDeserializer._targetType, beanDeserializerBaseA15, beanAsArrayBuilderDeserializer._buildMethod, beanAsArrayBuilderDeserializer._orderedProperties);
    }

    public BeanDeserializerBase A16(AnonymousClass589 anonymousClass589) {
        if (this instanceof BeanAsArrayDeserializer) {
            BeanAsArrayDeserializer beanAsArrayDeserializer = (BeanAsArrayDeserializer) this;
            return new BeanAsArrayDeserializer(beanAsArrayDeserializer._delegate.A16(anonymousClass589), beanAsArrayDeserializer._orderedProperties);
        }
        if (!(this instanceof BeanAsArrayBuilderDeserializer)) {
            BuilderBasedDeserializer builderBasedDeserializer = (BuilderBasedDeserializer) this;
            BuilderBasedDeserializer builderBasedDeserializer2 = new BuilderBasedDeserializer(builderBasedDeserializer, anonymousClass589);
            AbstractC50866Og1.A1K(builderBasedDeserializer, builderBasedDeserializer2);
            return builderBasedDeserializer2;
        }
        BeanAsArrayBuilderDeserializer beanAsArrayBuilderDeserializer = (BeanAsArrayBuilderDeserializer) this;
        BeanDeserializerBase beanDeserializerBaseA16 = beanAsArrayBuilderDeserializer._delegate.A16(anonymousClass589);
        return new BeanAsArrayBuilderDeserializer(beanAsArrayBuilderDeserializer._targetType, beanDeserializerBaseA16, beanAsArrayBuilderDeserializer._buildMethod, beanAsArrayBuilderDeserializer._orderedProperties);
    }

    public BeanDeserializerBase A17(C54706RJl c54706RJl) {
        if (this instanceof BeanAsArrayDeserializer) {
            BeanAsArrayDeserializer beanAsArrayDeserializer = (BeanAsArrayDeserializer) this;
            return new BeanAsArrayDeserializer(beanAsArrayDeserializer._delegate.A17(c54706RJl), beanAsArrayDeserializer._orderedProperties);
        }
        if (!(this instanceof BeanAsArrayBuilderDeserializer)) {
            BuilderBasedDeserializer builderBasedDeserializer = (BuilderBasedDeserializer) this;
            BuilderBasedDeserializer builderBasedDeserializer2 = new BuilderBasedDeserializer(builderBasedDeserializer, c54706RJl);
            AbstractC50866Og1.A1K(builderBasedDeserializer, builderBasedDeserializer2);
            return builderBasedDeserializer2;
        }
        BeanAsArrayBuilderDeserializer beanAsArrayBuilderDeserializer = (BeanAsArrayBuilderDeserializer) this;
        BeanDeserializerBase beanDeserializerBaseA17 = beanAsArrayBuilderDeserializer._delegate.A17(c54706RJl);
        return new BeanAsArrayBuilderDeserializer(beanAsArrayBuilderDeserializer._targetType, beanDeserializerBaseA17, beanAsArrayBuilderDeserializer._buildMethod, beanAsArrayBuilderDeserializer._orderedProperties);
    }

    public BeanDeserializerBase A18(Set set, Set set2) {
        if (this instanceof BeanAsArrayDeserializer) {
            BeanAsArrayDeserializer beanAsArrayDeserializer = (BeanAsArrayDeserializer) this;
            return new BeanAsArrayDeserializer(beanAsArrayDeserializer._delegate.A18(set, set2), beanAsArrayDeserializer._orderedProperties);
        }
        if (!(this instanceof BeanAsArrayBuilderDeserializer)) {
            BuilderBasedDeserializer builderBasedDeserializer = (BuilderBasedDeserializer) this;
            BuilderBasedDeserializer builderBasedDeserializer2 = new BuilderBasedDeserializer(builderBasedDeserializer, set, set2);
            AbstractC50866Og1.A1K(builderBasedDeserializer, builderBasedDeserializer2);
            return builderBasedDeserializer2;
        }
        BeanAsArrayBuilderDeserializer beanAsArrayBuilderDeserializer = (BeanAsArrayBuilderDeserializer) this;
        BeanDeserializerBase beanDeserializerBaseA18 = beanAsArrayBuilderDeserializer._delegate.A18(set, set2);
        return new BeanAsArrayBuilderDeserializer(beanAsArrayBuilderDeserializer._targetType, beanDeserializerBaseA18, beanAsArrayBuilderDeserializer._buildMethod, beanAsArrayBuilderDeserializer._orderedProperties);
    }

    public Object A19(AbstractC78133k5 abstractC78133k5, C38551lc c38551lc, C4MV c4mv, C39121mv c39121mv, Object obj) {
        JsonDeserializer jsonDeserializerA0J;
        Class<?> cls = obj.getClass();
        RKO rko = new RKO(cls);
        ConcurrentHashMap concurrentHashMap = this.A00;
        if ((concurrentHashMap == null || (jsonDeserializerA0J = (JsonDeserializer) concurrentHashMap.get(rko)) == null) && (jsonDeserializerA0J = c4mv.A0J(c4mv.A0E(cls))) != null) {
            if (this.A00 == null) {
                synchronized (this) {
                    if (this.A00 == null) {
                        this.A00 = AbstractC50863Ofy.A15();
                    }
                }
            }
            this.A00.put(rko, jsonDeserializerA0J);
        }
        if (jsonDeserializerA0J != null) {
            if (c39121mv != null) {
                c39121mv.A0j();
                C105484xK c105484xKA1L = c39121mv.A1L(c38551lc);
                c105484xKA1L.A22();
                obj = jsonDeserializerA0J.A0R(c105484xKA1L, c4mv, obj);
            }
            if (abstractC78133k5 != null) {
                return jsonDeserializerA0J.A0R(abstractC78133k5, c4mv, obj);
            }
        } else {
            if (c39121mv != null) {
                A1M(c4mv, c39121mv, obj);
            }
            if (abstractC78133k5 != null) {
                return A0R(abstractC78133k5, c4mv, obj);
            }
        }
        return obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x01dd, code lost:
    
        r2 = r7.A02(r19, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01e9, code lost:
    
        if (r2.getClass() == r11._beanType._class) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01f8, code lost:
    
        return r11.A19(r18, r18.A1A(), r19, r15, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01f9, code lost:
    
        if (r15 == null) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01fb, code lost:
    
        r11.A1M(r19, r15, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0200, code lost:
    
        if (r11._injectables == null) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0202, code lost:
    
        r11.A1L(r19);
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0207, code lost:
    
        if (r11._unwrappedPropertyHandler == null) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x020f, code lost:
    
        if (r18.A1b(p000X.EnumC39391nP.A06) == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0211, code lost:
    
        r18.A22();
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0214, code lost:
    
        r0 = new p000X.C39121mv(r18);
        r0.A0m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0220, code lost:
    
        return com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer.A00(r18, r19, r11, r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0223, code lost:
    
        if (r11._externalTypeIdHandler == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0229, code lost:
    
        return com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer.A02(r18, r19, r11, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x022c, code lost:
    
        if (r11._needViewProcesing == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x022e, code lost:
    
        r0 = r19._view;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0230, code lost:
    
        if (r0 == null) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0236, code lost:
    
        return com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer.A01(r18, r19, r11, r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0237, code lost:
    
        r1 = r18.A2C();
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x023d, code lost:
    
        if (r1 != p000X.EnumC39391nP.A06) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x023f, code lost:
    
        r1 = r18.A22();
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0243, code lost:
    
        if (r1 != r4) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0245, code lost:
    
        r1 = r18.A1p();
        r18.A22();
        r0 = r11._beanProperties.A02(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0252, code lost:
    
        if (r0 == null) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0254, code lost:
    
        r2 = r0.A0G(r18, r19, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0259, code lost:
    
        r11.A1K(r18, r19, r2, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x025d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x025e, code lost:
    
        r11.A1N(r19, r2, r1, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0262, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0263, code lost:
    
        r11.A1N(r19, r11._beanType._class, r2, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x026b, code lost:
    
        r2 = r7.A02(r19, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x026f, code lost:
    
        if (r15 == null) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0279, code lost:
    
        if (r2.getClass() == r11._beanType._class) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0286, code lost:
    
        return r11.A19(null, r18.A1A(), r19, r15, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0287, code lost:
    
        r11.A1M(r19, r15, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x023f, code lost:
    
        r1 = r18.A22();
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x023f, code lost:
    
        r1 = r18.A22();
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x019b, code lost:
    
        r18.A22();
     */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0136: IGET (r0 I:X.1mM) = (r12 I:X.581) X.581._propName X.1mM, block:B:74:0x0136 */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0295: INVOKE 
      (r5v2 ?? I:com.fasterxml.jackson.databind.deser.BeanDeserializerBase)
      (r14v0 ?? I:X.4MV)
      (r0v5 ?? I:java.lang.Object)
      (r2 I:java.lang.String)
      (r1 I:java.lang.Throwable)
     VIRTUAL call: com.fasterxml.jackson.databind.deser.BeanDeserializerBase.A1N(X.4MV, java.lang.Object, java.lang.String, java.lang.Throwable):void A[MD:(X.4MV, java.lang.Object, java.lang.String, java.lang.Throwable):void (m)], block:B:162:0x0291 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x013a: INVOKE 
      (r5 I:com.fasterxml.jackson.databind.deser.BeanDeserializerBase)
      (r14 I:X.4MV)
      (r6 I:java.lang.Object)
      (r0 I:java.lang.String)
      (r1 I:java.lang.Throwable)
     VIRTUAL call: com.fasterxml.jackson.databind.deser.BeanDeserializerBase.A1N(X.4MV, java.lang.Object, java.lang.String, java.lang.Throwable):void A[MD:(X.4MV, java.lang.Object, java.lang.String, java.lang.Throwable):void (m)], block:B:74:0x0136 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0147: INVOKE (r5 I:com.fasterxml.jackson.databind.deser.BeanDeserializerBase), (r14 I:X.4MV), (r0 I:java.lang.Throwable) VIRTUAL call: com.fasterxml.jackson.databind.deser.BeanDeserializerBase.A1O(X.4MV, java.lang.Throwable):void A[MD:(X.4MV, java.lang.Throwable):void (m)], block:B:79:0x0147 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0291: IGET (r0 I:X.1ku) = (r5 I:com.fasterxml.jackson.databind.deser.BeanDeserializerBase) com.fasterxml.jackson.databind.deser.BeanDeserializerBase._beanType X.1ku, block:B:162:0x0291 */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x013a: INVOKE 
      (r5v0 ?? I:com.fasterxml.jackson.databind.deser.BeanDeserializerBase)
      (r14v0 ?? I:X.4MV)
      (r6 I:java.lang.Object)
      (r0 I:java.lang.String)
      (r1 I:java.lang.Throwable)
     VIRTUAL call: com.fasterxml.jackson.databind.deser.BeanDeserializerBase.A1N(X.4MV, java.lang.Object, java.lang.String, java.lang.Throwable):void A[MD:(X.4MV, java.lang.Object, java.lang.String, java.lang.Throwable):void (m)], block:B:74:0x0136 */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.581] */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.fasterxml.jackson.databind.deser.BeanDeserializerBase] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A1A(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws IOException {
        ?? r12;
        BeanDeserializerBase beanDeserializerBaseA1N;
        Object objA1N;
        BeanDeserializerBase beanDeserializerBaseA1O;
        ?? r5;
        String strA1N;
        Object objA02;
        Object objA022;
        try {
            try {
                try {
                    if (this instanceof BeanAsArrayDeserializer) {
                        BeanAsArrayDeserializer beanAsArrayDeserializer = (BeanAsArrayDeserializer) this;
                        QZZ qzz = beanAsArrayDeserializer._propertyBasedCreator;
                        C53772Qal c53772QalA01 = qzz.A01(abstractC78133k5, c4mv, beanAsArrayDeserializer._objectIdReader);
                        AnonymousClass581[] anonymousClass581Arr = beanAsArrayDeserializer._orderedProperties;
                        int length = anonymousClass581Arr.length;
                        Class cls = beanAsArrayDeserializer._needViewProcesing ? c4mv._view : null;
                        objA022 = null;
                        int i = 0;
                        while (abstractC78133k5.A22() != EnumC39391nP.A01) {
                            AnonymousClass581 anonymousClass581 = i < length ? anonymousClass581Arr[i] : null;
                            if (anonymousClass581 == null) {
                                abstractC78133k5.A2B();
                            } else if (cls != null && !anonymousClass581.A0V(cls)) {
                                abstractC78133k5.A2B();
                            } else if (objA022 != null) {
                                anonymousClass581.A0O(objA022, abstractC78133k5, c4mv);
                            } else {
                                String str = anonymousClass581._propName._simpleName;
                                AnonymousClass581 anonymousClass5812 = (AnonymousClass581) qzz.A01.get(str);
                                if (!c53772QalA01.A04(str) || anonymousClass5812 != null) {
                                    if (anonymousClass5812 == null) {
                                        c53772QalA01.A02(anonymousClass581, anonymousClass581.A0F(abstractC78133k5, c4mv));
                                    } else if (c53772QalA01.A03(anonymousClass5812, anonymousClass5812.A0F(abstractC78133k5, c4mv))) {
                                        objA022 = qzz.A02(c4mv, c53772QalA01);
                                        abstractC78133k5.A1O(objA022);
                                        Class<?> cls2 = objA022.getClass();
                                        AbstractC38111ku abstractC38111ku = beanAsArrayDeserializer._beanType;
                                        if (cls2 != abstractC38111ku._class) {
                                            AbstractC50863Ofy.A1M(c4mv, abstractC38111ku, "Cannot support implicit polymorphic deserialization for POJOs-as-Arrays style: nominal type %s, actual type %s", new Object[]{C38991mN.A04(abstractC38111ku), C38991mN.A08(objA022)});
                                            throw C0RU.createAndThrow();
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            i++;
                        }
                        if (objA022 == null) {
                            return qzz.A02(c4mv, c53772QalA01);
                        }
                    } else {
                        if (!(this instanceof BeanAsArrayBuilderDeserializer)) {
                            BuilderBasedDeserializer builderBasedDeserializer = (BuilderBasedDeserializer) this;
                            QZZ qzz2 = builderBasedDeserializer._propertyBasedCreator;
                            C53772Qal c53772QalA012 = qzz2.A01(abstractC78133k5, c4mv, builderBasedDeserializer._objectIdReader);
                            C39121mv c39121mv = null;
                            Class cls3 = builderBasedDeserializer._needViewProcesing ? c4mv._view : null;
                            EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
                            while (true) {
                                EnumC39391nP enumC39391nP = EnumC39391nP.A03;
                                if (enumC39391nPA2C != enumC39391nP) {
                                    try {
                                        break;
                                    } catch (Exception e) {
                                        builderBasedDeserializer.A1O(c4mv, e);
                                        throw C0RU.createAndThrow();
                                    }
                                }
                                String strA1p = abstractC78133k5.A1p();
                                abstractC78133k5.A22();
                                AnonymousClass581 anonymousClass5813 = (AnonymousClass581) qzz2.A01.get(strA1p);
                                if (!c53772QalA012.A04(strA1p) || anonymousClass5813 != null) {
                                    if (anonymousClass5813 == null) {
                                        AnonymousClass581 anonymousClass581A02 = builderBasedDeserializer._beanProperties.A02(strA1p);
                                        if (anonymousClass581A02 != null) {
                                            c53772QalA012.A02(anonymousClass581A02, anonymousClass581A02.A0F(abstractC78133k5, c4mv));
                                        } else if (AnonymousClass583.A01(strA1p, builderBasedDeserializer._ignorableProps, builderBasedDeserializer._includableProps)) {
                                            builderBasedDeserializer.A1I(abstractC78133k5, c4mv, builderBasedDeserializer._beanType._class, strA1p);
                                        } else {
                                            AbstractC54710RJq abstractC54710RJq = builderBasedDeserializer._anySetter;
                                            if (abstractC54710RJq != null) {
                                                c53772QalA012.A01(abstractC54710RJq, abstractC54710RJq.A05(abstractC78133k5, c4mv), strA1p);
                                            } else {
                                                if (c39121mv == null) {
                                                    c39121mv = new C39121mv(abstractC78133k5);
                                                }
                                                c39121mv.A16(strA1p);
                                                c39121mv.A1N(abstractC78133k5);
                                            }
                                        }
                                    } else if (cls3 != null && !anonymousClass5813.A0V(cls3)) {
                                        abstractC78133k5.A2B();
                                    } else if (c53772QalA012.A03(anonymousClass5813, anonymousClass5813.A0F(abstractC78133k5, c4mv))) {
                                        break;
                                    }
                                }
                                enumC39391nPA2C = abstractC78133k5.A22();
                            }
                            return objA02;
                        }
                        BeanAsArrayBuilderDeserializer beanAsArrayBuilderDeserializer = (BeanAsArrayBuilderDeserializer) this;
                        QZZ qzz3 = beanAsArrayBuilderDeserializer._propertyBasedCreator;
                        C53772Qal c53772QalA013 = qzz3.A01(abstractC78133k5, c4mv, beanAsArrayBuilderDeserializer._objectIdReader);
                        AnonymousClass581[] anonymousClass581Arr2 = beanAsArrayBuilderDeserializer._orderedProperties;
                        int length2 = anonymousClass581Arr2.length;
                        Class cls4 = beanAsArrayBuilderDeserializer._needViewProcesing ? c4mv._view : null;
                        objA022 = null;
                        int i2 = 0;
                        while (abstractC78133k5.A22() != EnumC39391nP.A01) {
                            AnonymousClass581 anonymousClass5814 = i2 < length2 ? anonymousClass581Arr2[i2] : null;
                            if (anonymousClass5814 == null) {
                                abstractC78133k5.A2B();
                            } else if (cls4 != null && !anonymousClass5814.A0V(cls4)) {
                                abstractC78133k5.A2B();
                            } else if (objA022 != null) {
                                objA022 = anonymousClass5814.A0G(abstractC78133k5, c4mv, objA022);
                            } else {
                                String str2 = anonymousClass5814._propName._simpleName;
                                AnonymousClass581 anonymousClass5815 = (AnonymousClass581) qzz3.A01.get(str2);
                                if (!c53772QalA013.A04(str2) || anonymousClass5815 != null) {
                                    if (anonymousClass5815 == null) {
                                        c53772QalA013.A02(anonymousClass5814, anonymousClass5814.A0F(abstractC78133k5, c4mv));
                                    } else if (c53772QalA013.A03(anonymousClass5815, anonymousClass5815.A0F(abstractC78133k5, c4mv))) {
                                        objA022 = qzz3.A02(c4mv, c53772QalA013);
                                        Class<?> cls5 = objA022.getClass();
                                        AbstractC38111ku abstractC38111ku2 = beanAsArrayBuilderDeserializer._beanType;
                                        if (cls5 != abstractC38111ku2._class) {
                                            AbstractC50863Ofy.A1M(c4mv, abstractC38111ku2, "Cannot support implicit polymorphic deserialization for POJOs-as-Arrays style: nominal type %s, actual type %s", new Object[]{C38991mN.A04(abstractC38111ku2), cls5.getName()});
                                            throw C0RU.createAndThrow();
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            i2++;
                        }
                        if (objA022 == null) {
                            return qzz3.A02(c4mv, c53772QalA013);
                        }
                    }
                    return objA022;
                } catch (Exception e2) {
                    beanDeserializerBaseA1N.A1N(c4mv, objA1N, r12._propName._simpleName, e2);
                }
            } catch (Exception e3) {
                beanDeserializerBaseA1O.A1O(c4mv, e3);
            }
        } catch (Exception e4) {
            r5.A1N(c4mv, r5._beanType._class, strA1N, e4);
        }
    }

    public Object A1B(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        JsonDeserializer jsonDeserializer = this._delegateDeserializer;
        if (jsonDeserializer != null || (jsonDeserializer = this._arrayDelegateDeserializer) != null) {
            AbstractC50874OgB abstractC50874OgB = this._valueInstantiator;
            if (!abstractC50874OgB.A0O()) {
                Object objA0G = abstractC50874OgB.A0G(c4mv, jsonDeserializer.A0P(abstractC78133k5, c4mv));
                if (this._injectables != null) {
                    A1L(c4mv);
                }
                return objA0G;
            }
        }
        return this._valueInstantiator.A0K(c4mv, C18O.A1W(abstractC78133k5.A2C(), EnumC39391nP.A0D));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001e, code lost:
    
        if (r1.A0M() == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003e, code lost:
    
        if (r1.A0P() == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A1C(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        JsonDeserializer jsonDeserializer;
        AbstractC50874OgB abstractC50874OgB;
        EnumC39101mb enumC39101mbA1i = abstractC78133k5.A1i();
        if (enumC39101mbA1i == EnumC39101mb.DOUBLE || enumC39101mbA1i == EnumC39101mb.FLOAT) {
            jsonDeserializer = this._delegateDeserializer;
            if (jsonDeserializer != null || (jsonDeserializer = this._arrayDelegateDeserializer) != null) {
                abstractC50874OgB = this._valueInstantiator;
            }
            return this._valueInstantiator.A0C(c4mv, abstractC78133k5.A1d());
        }
        if (enumC39101mbA1i != EnumC39101mb.BIG_DECIMAL) {
            c4mv.A0f(this._valueInstantiator, this._beanType._class, "no suitable creator method found to deserialize from Number value (%s)", abstractC78133k5.A1n());
            throw C0RU.createAndThrow();
        }
        jsonDeserializer = this._delegateDeserializer;
        if (jsonDeserializer != null || (jsonDeserializer = this._arrayDelegateDeserializer) != null) {
            abstractC50874OgB = this._valueInstantiator;
        }
        return this._valueInstantiator.A0I(c4mv, abstractC78133k5.A1r());
        Object objA0G = abstractC50874OgB.A0G(c4mv, jsonDeserializer.A0P(abstractC78133k5, c4mv));
        if (this._injectables != null) {
            A1L(c4mv);
        }
        return objA0G;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001f, code lost:
    
        if (r1.A0Q() == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003d, code lost:
    
        if (r1.A0Q() == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004c, code lost:
    
        if (r1.A0N() == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A1D(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        AbstractC50874OgB abstractC50874OgB;
        if (this._objectIdReader != null) {
            return A1E(abstractC78133k5, c4mv);
        }
        JsonDeserializer jsonDeserializer = this._delegateDeserializer;
        if (jsonDeserializer == null) {
            jsonDeserializer = this._arrayDelegateDeserializer;
        }
        EnumC39101mb enumC39101mbA1i = abstractC78133k5.A1i();
        if (enumC39101mbA1i == EnumC39101mb.INT) {
            if (jsonDeserializer != null) {
                abstractC50874OgB = this._valueInstantiator;
            }
            return this._valueInstantiator.A0D(c4mv, abstractC78133k5.A1f());
        }
        if (enumC39101mbA1i == EnumC39101mb.LONG) {
            if (jsonDeserializer != null) {
                abstractC50874OgB = this._valueInstantiator;
            }
            return this._valueInstantiator.A0E(c4mv, abstractC78133k5.A1g());
        }
        if (enumC39101mbA1i == EnumC39101mb.BIG_INTEGER) {
            if (jsonDeserializer != null) {
                abstractC50874OgB = this._valueInstantiator;
            }
            return this._valueInstantiator.A0J(c4mv, abstractC78133k5.A1s());
        }
        c4mv.A0f(this._valueInstantiator, this._beanType._class, "no suitable creator method found to deserialize from Number value (%s)", abstractC78133k5.A1n());
        throw C0RU.createAndThrow();
        Object objA0G = abstractC50874OgB.A0G(c4mv, jsonDeserializer.A0P(abstractC78133k5, c4mv));
        if (this._injectables == null) {
            return objA0G;
        }
        A1L(c4mv);
        return objA0G;
    }

    public Object A1E(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws PDZ {
        Object objA0P = this._objectIdReader._deserializer.A0P(abstractC78133k5, c4mv);
        C54706RJl c54706RJl = this._objectIdReader;
        C52866Pum c52866PumA0P = c4mv.A0P(c54706RJl.generator, c54706RJl.resolver, objA0P);
        InterfaceC55557RkQ interfaceC55557RkQ = c52866PumA0P.A01;
        C4XQ c4xq = c52866PumA0P.A00;
        Map map = ((RDD) interfaceC55557RkQ).A00;
        Object obj = map == null ? null : map.get(c4xq);
        c52866PumA0P.A02 = obj;
        if (obj != null) {
            return obj;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Could not resolve Object Id [");
        sbA0k.append(objA0P);
        sbA0k.append("] (for ");
        sbA0k.append(this._beanType);
        String strA0e = AnonymousClass001.A0e(").", sbA0k);
        C83703uc c83703ucA20 = abstractC78133k5.A20();
        PDZ pdz = new PDZ(strA0e, null);
        pdz._location = c83703ucA20;
        pdz.A00 = abstractC78133k5;
        pdz._roid = c52866PumA0P;
        throw pdz;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A1F(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        JsonDeserializer jsonDeserializer;
        boolean z;
        String str;
        JsonDeserializer jsonDeserializer2 = this._delegateDeserializer;
        if (jsonDeserializer2 != null || (jsonDeserializer = this._arrayDelegateDeserializer) == null || (!abstractC78133k5.A1b(EnumC39391nP.A05) && this._propertyBasedCreator != null)) {
            jsonDeserializer = jsonDeserializer2;
            if (jsonDeserializer2 == null) {
                if (this._propertyBasedCreator != null) {
                    return A1A(abstractC78133k5, c4mv);
                }
                Class cls = this._beanType._class;
                C39001mO[] c39001mOArr = C38991mN.A01;
                if (Modifier.isStatic(cls.getModifiers()) || cls == Object.class || cls.isPrimitive()) {
                    z = false;
                } else {
                    z = true;
                    if (cls.getEnclosingClass() == null) {
                    }
                }
                if (z) {
                    str = "non-static inner classes like this can only by instantiated using default, no-argument constructor";
                } else {
                    if (!C3M0.A00(cls)) {
                        c4mv.A0f(this._valueInstantiator, cls, "cannot deserialize from Object value (no delegate- or property-based Creator)", new Object[0]);
                        throw C0RU.createAndThrow();
                    }
                    str = "cannot deserialize from Object value (no delegate- or property-based Creator): this appears to be a native image, in which case you may need to configure reflection for the class that is to be deserialized";
                }
                c4mv.A0f(null, cls, str, new Object[0]);
                throw C0RU.createAndThrow();
            }
        }
        Object objA0G = this._valueInstantiator.A0G(c4mv, jsonDeserializer.A0P(abstractC78133k5, c4mv));
        if (this._injectables != null) {
            A1L(c4mv);
        }
        return objA0G;
    }

    public Object A1G(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        if (this._objectIdReader != null) {
            return A1E(abstractC78133k5, c4mv);
        }
        JsonDeserializer jsonDeserializer = this._delegateDeserializer;
        if (jsonDeserializer != null || (jsonDeserializer = this._arrayDelegateDeserializer) != null) {
            AbstractC50874OgB abstractC50874OgB = this._valueInstantiator;
            if (!abstractC50874OgB.A0T()) {
                Object objA0G = abstractC50874OgB.A0G(c4mv, jsonDeserializer.A0P(abstractC78133k5, c4mv));
                if (this._injectables == null) {
                    return objA0G;
                }
                A1L(c4mv);
                return objA0G;
            }
        }
        return A0t(abstractC78133k5, c4mv);
    }

    public Object A1H(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj, Object obj2) throws IOException {
        JsonDeserializer jsonDeserializer = this._objectIdReader._deserializer;
        if (jsonDeserializer.A0Y() != obj2.getClass()) {
            C39121mv c39121mv = new C39121mv(abstractC78133k5);
            if (obj2 instanceof String) {
                c39121mv.A1A((String) obj2);
            } else if (obj2 instanceof Long) {
                c39121mv.A0u(AnonymousClass001.A07(obj2));
            } else if (obj2 instanceof Integer) {
                c39121mv.A0q(AnonymousClass001.A01(obj2));
            } else {
                c39121mv.A0X(obj2);
            }
            AbstractC78133k5 abstractC78133k5A1L = c39121mv.A1L(abstractC78133k5.A1A());
            abstractC78133k5A1L.A22();
            obj2 = jsonDeserializer.A0P(abstractC78133k5A1L, c4mv);
        }
        C54706RJl c54706RJl = this._objectIdReader;
        c4mv.A0P(c54706RJl.generator, c54706RJl.resolver, obj2).A01(obj);
        AnonymousClass581 anonymousClass581 = this._objectIdReader.idProperty;
        return anonymousClass581 != null ? anonymousClass581.A0I(obj, obj2) : obj;
    }

    public void A1I(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj, String str) {
        if (!c4mv.A0r(EnumC38931mE.A06)) {
            abstractC78133k5.A2B();
            return;
        }
        Collection collectionA0S = A0S();
        Class<?> cls = obj instanceof Class ? (Class) obj : obj.getClass();
        PK9 pk9 = new PK9(abstractC78133k5.A20(), abstractC78133k5, cls, String.format("Ignored field \"%s\" (class %s) encountered; mapper configured not to allow this", str, cls.getName()), str, collectionA0S);
        pk9.A08(obj, str);
        throw pk9;
    }

    public void A1J(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj, String str) {
        if (this._ignoreAllUnknown) {
            abstractC78133k5.A2B();
            return;
        }
        if (AnonymousClass583.A01(str, this._ignorableProps, this._includableProps)) {
            A1I(abstractC78133k5, c4mv, obj, str);
        }
        if (obj == null) {
            obj = A0Y();
        }
        c4mv.A0X(abstractC78133k5, this, obj, str);
    }

    public void A1K(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj, String str) {
        if (AnonymousClass583.A01(str, this._ignorableProps, this._includableProps)) {
            A1I(abstractC78133k5, c4mv, obj, str);
            return;
        }
        AbstractC54710RJq abstractC54710RJq = this._anySetter;
        if (abstractC54710RJq == null) {
            A1J(abstractC78133k5, c4mv, obj, str);
            return;
        }
        try {
            abstractC54710RJq.A06(abstractC78133k5, c4mv, obj, str);
        } catch (Exception e) {
            A1N(c4mv, obj, str, e);
            throw C0RU.createAndThrow();
        }
    }

    public void A1L(C4MV c4mv) {
        C51879P7u[] c51879P7uArr = this._injectables;
        if (0 < c51879P7uArr.length) {
            c4mv.A0p(c51879P7uArr[0]._valueId);
            throw C0RU.createAndThrow();
        }
    }

    public void A1M(C4MV c4mv, C39121mv c39121mv, Object obj) {
        c39121mv.A0j();
        C105484xK c105484xKA00 = C39121mv.A00(c39121mv.A02, c39121mv);
        while (c105484xKA00.A22() != EnumC39391nP.A02) {
            String strA1p = c105484xKA00.A1p();
            c105484xKA00.A22();
            A1J(c105484xKA00, c4mv, obj, strA1p);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1N(C4MV c4mv, Object obj, String str, Throwable th) {
        boolean z;
        while ((th instanceof InvocationTargetException) && th.getCause() != null) {
            th = th.getCause();
        }
        C39001mO[] c39001mOArr = C38991mN.A01;
        if (th instanceof Error) {
            throw th;
        }
        if (c4mv != null) {
            z = c4mv.A0r(EnumC38931mE.A0R);
        }
        if (th instanceof IOException) {
            if (!z || !(th instanceof C4S8)) {
                throw th;
            }
        } else if (!z) {
            C38991mN.A0H(th);
        }
        throw C79333mP.A02(obj, str, th);
    }

    public void A1O(C4MV c4mv, Throwable th) {
        while ((th instanceof InvocationTargetException) && th.getCause() != null) {
            th = th.getCause();
        }
        C39001mO[] c39001mOArr = C38991mN.A01;
        if ((th instanceof Error) || (th instanceof IOException)) {
            throw th;
        }
        if (c4mv == null) {
            throw new IllegalArgumentException(th.getMessage(), th);
        }
        if (!c4mv.A0r(EnumC38931mE.A0R)) {
            C38991mN.A0H(th);
        }
        c4mv.A0o(this._beanType._class, th);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    @Override // p000X.InterfaceC882849j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        boolean z;
        AbstractC65042x3 abstractC65042x3Ayn;
        C3LL c3llA0M;
        AbstractC38111ku abstractC38111ku;
        C4XP c4xpA06;
        AnonymousClass581 anonymousClass581A02;
        QZZ qzz;
        C54706RJl c54706RJlA00 = this._objectIdReader;
        AbstractC72713Vx abstractC72713VxA02 = c4mv._config.A02();
        if (interfaceC56093Rvi != null) {
            z = abstractC72713VxA02 != null;
        }
        if (z) {
            abstractC65042x3Ayn = interfaceC56093Rvi.Ayn();
            if (abstractC65042x3Ayn != null && (c3llA0M = abstractC72713VxA02.A0M(abstractC65042x3Ayn)) != null) {
                C3LL c3llA0N = abstractC72713VxA02.A0N(abstractC65042x3Ayn, c3llA0M);
                Class cls = c3llA0N.A01;
                InterfaceC55557RkQ interfaceC55557RkQA07 = c4mv.A07(c3llA0N);
                if (cls == AbstractC51866P7h.class) {
                    C38981mM c38981mM = c3llA0N.A00;
                    String str = c38981mM._simpleName;
                    AnonymousClass589 anonymousClass589 = this._beanProperties;
                    if ((anonymousClass589 == null || (anonymousClass581A02 = anonymousClass589.A02(str)) == null) && ((qzz = this._propertyBasedCreator) == null || (anonymousClass581A02 = (AnonymousClass581) qzz.A01.get(str)) == null)) {
                        AbstractC38111ku abstractC38111ku2 = this._beanType;
                        AbstractC50863Ofy.A1M(c4mv, abstractC38111ku2, "Invalid Object Id definition for %s: cannot find property with name %s", new Object[]{C38991mN.A06(abstractC38111ku2._class), C38991mN.A09(c38981mM._simpleName)});
                        throw C0RU.createAndThrow();
                    }
                    abstractC38111ku = anonymousClass581A02._type;
                    c4xpA06 = new C51865P7g(c3llA0N.A03);
                } else {
                    abstractC38111ku = C38101kt.A06(c4mv.A0E(cls), C4XP.class)[0];
                    c4xpA06 = c4mv.A06(c3llA0N);
                    anonymousClass581A02 = null;
                }
                c54706RJlA00 = C54706RJl.A00(c4xpA06, interfaceC55557RkQA07, abstractC38111ku, c4mv.A0J(abstractC38111ku), c3llA0N.A00, anonymousClass581A02);
            }
        } else {
            abstractC65042x3Ayn = null;
        }
        BeanDeserializerBase beanDeserializerBaseA17 = (c54706RJlA00 == null || c54706RJlA00 == this._objectIdReader) ? this : A17(c54706RJlA00);
        if (abstractC65042x3Ayn != null) {
            C83743ui c83743uiA08 = abstractC72713VxA02.A08(abstractC65042x3Ayn);
            if (c83743uiA08._ignoreUnknown && !this._ignoreAllUnknown) {
                beanDeserializerBaseA17 = beanDeserializerBaseA17.A15();
            }
            Set setEmptySet = c83743uiA08._allowSetters ? Collections.emptySet() : c83743uiA08._ignored;
            Set set = beanDeserializerBaseA17._ignorableProps;
            if (setEmptySet.isEmpty()) {
                setEmptySet = set;
            } else if (set != null && !set.isEmpty()) {
                HashSet hashSetA0y = C18N.A0y(set);
                hashSetA0y.addAll(setEmptySet);
                setEmptySet = hashSetA0y;
            }
            Set set2 = beanDeserializerBaseA17._includableProps;
            Set set3 = abstractC72713VxA02.A0A(abstractC65042x3Ayn)._included;
            if (set2 != null) {
                if (set3 == null) {
                    set3 = set2;
                } else {
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    for (Object obj : set3) {
                        if (set2.contains(obj)) {
                            hashSetA0x.add(obj);
                        }
                    }
                    set3 = hashSetA0x;
                }
            }
            if (setEmptySet != set || set3 != set2) {
                beanDeserializerBaseA17 = beanDeserializerBaseA17.A18(setEmptySet, set3);
            }
        }
        Class cls2 = this._beanType._class;
        C38921mD c38921mD = c4mv._config;
        C38801m1 c38801m1AUW = interfaceC56093Rvi != null ? interfaceC56093Rvi.AUW(c38921mD, cls2) : c38921mD.A00(cls2);
        EnumC38811m2 enumC38811m2 = c38801m1AUW._shape;
        EnumC38811m2 enumC38811m22 = enumC38811m2 != EnumC38811m2.ANY ? enumC38811m2 : null;
        Boolean boolA01 = c38801m1AUW.A01(AnonymousClass588.A00);
        if (boolA01 != null) {
            AnonymousClass589 anonymousClass5892 = this._beanProperties;
            boolean zBooleanValue = boolA01.booleanValue();
            AnonymousClass589 anonymousClass5893 = anonymousClass5892._caseInsensitive == zBooleanValue ? anonymousClass5892 : new AnonymousClass589(anonymousClass5892, zBooleanValue);
            if (anonymousClass5893 != anonymousClass5892) {
                beanDeserializerBaseA17 = beanDeserializerBaseA17.A16(anonymousClass5893);
            }
        }
        if (enumC38811m22 == null) {
            enumC38811m22 = this._serializationShape;
        }
        return enumC38811m22 == EnumC38811m2.ARRAY ? beanDeserializerBaseA17.A14() : beanDeserializerBaseA17;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0183, code lost:
    
        if (r14.A01 != false) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0291 A[PHI: r1
      0x0291: PHI (r1v19 X.581) = (r1v18 X.581), (r1v18 X.581), (r1v27 X.581) binds: [B:65:0x0173, B:120:0x0289, B:121:0x028b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x01eb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01e0  */
    @Override // p000X.C45M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CsC(C4MV c4mv) throws SecurityException, C4R5 {
        AnonymousClass581[] anonymousClass581ArrA0X;
        AbstractC50874OgB abstractC50874OgB;
        AbstractC38111ku abstractC38111ku;
        Object[] objArr;
        String strA00;
        AbstractC65042x3 abstractC65042x3Ayn;
        C53856QhQ c53856QhQ;
        InterfaceC89324Ep interfaceC89324EpA0B;
        JsonDeserializer jsonDeserializerA06;
        AnonymousClass581 pjv;
        Class cls;
        Class clsA00;
        QY7 qy7A0S;
        JsonDeserializer jsonDeserializerA0I;
        Object objA0d;
        C53522QMj c53522QMj = null;
        HashMap mapA0w = null;
        ArrayList arrayListA0t = null;
        AbstractC50874OgB abstractC50874OgB2 = this._valueInstantiator;
        boolean z = false;
        boolean z2 = false;
        AbstractC38111ku abstractC38111ku2 = null;
        if (abstractC50874OgB2.A0S()) {
            anonymousClass581ArrA0X = abstractC50874OgB2.A0X(c4mv._config);
            if (this._ignorableProps != null || this._includableProps != null) {
                int length = anonymousClass581ArrA0X.length;
                for (int i = 0; i < length; i++) {
                    if (AnonymousClass583.A01(anonymousClass581ArrA0X[i]._propName._simpleName, this._ignorableProps, this._includableProps)) {
                        anonymousClass581ArrA0X[i].A0K();
                    }
                }
            }
        } else {
            anonymousClass581ArrA0X = null;
        }
        Iterator it = this._beanProperties.iterator();
        while (it.hasNext()) {
            AnonymousClass581 anonymousClass581 = (AnonymousClass581) it.next();
            if (!anonymousClass581.A0Q()) {
                AbstractC72713Vx abstractC72713VxA02 = c4mv._config.A02();
                if (abstractC72713VxA02 == null || (objA0d = abstractC72713VxA02.A0d(anonymousClass581.Ayn())) == null) {
                    jsonDeserializerA0I = c4mv.A0I(anonymousClass581._type);
                } else {
                    InterfaceC55881Rrc interfaceC55881RrcA0A = c4mv.A0A(objA0d);
                    AbstractC38111ku abstractC38111kuAtO = interfaceC55881RrcA0A.AtO(c4mv.A09());
                    jsonDeserializerA0I = new StdDelegatingDeserializer(abstractC38111kuAtO, c4mv.A0I(abstractC38111kuAtO), interfaceC55881RrcA0A);
                }
                A05(anonymousClass581, anonymousClass581.A07(jsonDeserializerA0I), this._beanProperties, anonymousClass581ArrA0X);
            }
        }
        Iterator it2 = this._beanProperties.iterator();
        while (true) {
            if (it2.hasNext()) {
                AnonymousClass581 anonymousClass5812 = (AnonymousClass581) it2.next();
                AnonymousClass581 anonymousClass581A07 = anonymousClass5812.A07(c4mv.A0G(anonymousClass5812, anonymousClass5812._type, anonymousClass5812.A06()));
                String strA0J = anonymousClass581A07.A0J();
                if (strA0J == null) {
                    if (!(anonymousClass581A07 instanceof C58C)) {
                        C3LL c3llA0B = anonymousClass581A07.A0B();
                        JsonDeserializer jsonDeserializerA062 = anonymousClass581A07.A06();
                        C54706RJl c54706RJlA0O = jsonDeserializerA062 == null ? null : jsonDeserializerA062.A0O();
                        if (c3llA0B != null || c54706RJlA0O != null) {
                            anonymousClass581A07 = new PJY(anonymousClass581A07, c3llA0B);
                        }
                    }
                    abstractC65042x3Ayn = anonymousClass581A07.Ayn();
                    if (abstractC65042x3Ayn != null || (qy7A0S = c4mv._config.A02().A0S(abstractC65042x3Ayn)) == null) {
                        C57z c57zB0A = anonymousClass581A07.B0A();
                        c53856QhQ = c57zB0A.A00;
                        if (c53856QhQ == null) {
                            interfaceC89324EpA0B = StdDeserializer.A0B(c57zB0A._valueNulls, anonymousClass581A07, c4mv, anonymousClass581A07.A06());
                            if (interfaceC89324EpA0B != null) {
                                anonymousClass581A07 = anonymousClass581A07.A09(interfaceC89324EpA0B);
                            }
                            jsonDeserializerA06 = anonymousClass581A07.A06();
                            if (!(jsonDeserializerA06 instanceof BeanDeserializerBase) || ((BeanDeserializerBase) jsonDeserializerA06)._valueInstantiator.A0V() || (clsA00 = C38991mN.A00((cls = anonymousClass581A07._type._class))) == null || clsA00 != this._beanType._class) {
                                pjv = anonymousClass581A07;
                                if (pjv != anonymousClass5812) {
                                    A05(anonymousClass5812, pjv, this._beanProperties, anonymousClass581ArrA0X);
                                }
                                if (!pjv.A0R()) {
                                    AbstractC83623uT abstractC83623uTA0C = pjv.A0C();
                                    if (abstractC83623uTA0C.A03() == PeW.EXTERNAL_PROPERTY) {
                                        if (!z2) {
                                            abstractC38111ku2 = this._beanType;
                                            arrayListA0t = AnonymousClass001.A0t();
                                            mapA0w = AnonymousClass001.A0w();
                                            z2 = true;
                                        }
                                        Integer numValueOf = Integer.valueOf(arrayListA0t.size());
                                        arrayListA0t.add(new C53484QJn(pjv, abstractC83623uTA0C));
                                        String str = pjv._propName._simpleName;
                                        Object obj = mapA0w.get(str);
                                        if (obj == null) {
                                            mapA0w.put(str, numValueOf);
                                        } else if (obj instanceof List) {
                                            ((List) obj).add(numValueOf);
                                        } else {
                                            LinkedList linkedListA11 = C18N.A11();
                                            linkedListA11.add(obj);
                                            linkedListA11.add(numValueOf);
                                            mapA0w.put(str, linkedListA11);
                                        }
                                        String str2 = ((PKK) abstractC83623uTA0C)._typePropertyName;
                                        Object obj2 = mapA0w.get(str2);
                                        if (obj2 == null) {
                                            mapA0w.put(str2, numValueOf);
                                        } else if (obj2 instanceof List) {
                                            ((List) obj2).add(numValueOf);
                                        } else {
                                            LinkedList linkedListA112 = C18N.A11();
                                            linkedListA112.add(obj2);
                                            linkedListA112.add(numValueOf);
                                            mapA0w.put(str2, linkedListA112);
                                        }
                                        this._beanProperties.A04(pjv);
                                    }
                                }
                            } else {
                                for (Constructor<?> constructor : cls.getConstructors()) {
                                    if (constructor.getParameterCount() == 1 && clsA00.equals(constructor.getParameterTypes()[0])) {
                                        C38921mD c38921mD = c4mv._config;
                                        if (c38921mD.A07()) {
                                            C38991mN.A0J(constructor, c38921mD.A09(EnumC38841m5.A0L));
                                        }
                                        pjv = new PJV(anonymousClass581A07, constructor);
                                        if (pjv != anonymousClass5812) {
                                        }
                                        if (!pjv.A0R()) {
                                        }
                                    }
                                }
                                pjv = anonymousClass581A07;
                                if (pjv != anonymousClass5812) {
                                }
                                if (!pjv.A0R()) {
                                }
                            }
                        } else {
                            JsonDeserializer jsonDeserializerA063 = anonymousClass581A07.A06();
                            C38921mD c38921mD2 = c4mv._config;
                            Boolean boolA0W = jsonDeserializerA063.A0W(c38921mD2);
                            if (boolA0W != null) {
                                if (!boolA0W.booleanValue()) {
                                    if (!c53856QhQ.A01) {
                                        c4mv.A0d(jsonDeserializerA063);
                                    }
                                    jsonDeserializerA06 = anonymousClass581A07.A06();
                                    if (jsonDeserializerA06 instanceof BeanDeserializerBase) {
                                        pjv = anonymousClass581A07;
                                        if (pjv != anonymousClass5812) {
                                        }
                                        if (!pjv.A0R()) {
                                        }
                                    }
                                }
                                AbstractC65042x3 abstractC65042x3 = c53856QhQ.A00;
                                abstractC65042x3.A0E(c38921mD2.A09(EnumC38841m5.A0L));
                                if (!(anonymousClass581A07 instanceof PJW)) {
                                    anonymousClass581A07 = new PJU(anonymousClass581A07, abstractC65042x3);
                                }
                                interfaceC89324EpA0B = StdDeserializer.A0B(c57zB0A._valueNulls, anonymousClass581A07, c4mv, anonymousClass581A07.A06());
                                if (interfaceC89324EpA0B != null) {
                                }
                                jsonDeserializerA06 = anonymousClass581A07.A06();
                                if (jsonDeserializerA06 instanceof BeanDeserializerBase) {
                                }
                            }
                        }
                    } else {
                        if (anonymousClass581A07 instanceof PJa) {
                            abstractC38111ku = this._beanType;
                            objArr = new Object[]{anonymousClass581A07._propName._simpleName};
                            strA00 = "Cannot define Creator property \"%s\" as `@JsonUnwrapped`: combination not yet supported";
                            break;
                        }
                        JsonDeserializer jsonDeserializerA064 = anonymousClass581A07.A06();
                        JsonDeserializer jsonDeserializerA0N = jsonDeserializerA064.A0N(qy7A0S);
                        if (jsonDeserializerA0N != jsonDeserializerA064 && jsonDeserializerA0N != null) {
                            pjv = anonymousClass581A07.A07(jsonDeserializerA0N);
                            if (c53522QMj == null) {
                                c53522QMj = new C53522QMj();
                            }
                            c53522QMj.A00.add(pjv);
                        }
                        this._beanProperties.A04(pjv);
                    }
                } else {
                    AnonymousClass581 anonymousClass581A0T = anonymousClass581A07.A06().A0T(strA0J);
                    if (anonymousClass581A0T == null) {
                        abstractC38111ku = this._beanType;
                        objArr = new Object[]{C38991mN.A09(strA0J), C38991mN.A04(anonymousClass581A07._type)};
                        strA00 = "Cannot handle managed/back reference %s: no back reference property found from type %s";
                        break;
                    }
                    AbstractC38111ku abstractC38111ku3 = this._beanType;
                    AbstractC38111ku abstractC38111ku4 = anonymousClass581A0T._type;
                    boolean zA0c = anonymousClass581A07._type.A0c();
                    if (!abstractC38111ku4._class.isAssignableFrom(abstractC38111ku3._class)) {
                        abstractC38111ku = this._beanType;
                        objArr = new Object[]{C38991mN.A09(strA0J), C38991mN.A04(abstractC38111ku4), abstractC38111ku3._class.getName()};
                        strA00 = "Cannot handle managed/back reference %s: back reference type (%s) not compatible with managed type (%s)";
                        break;
                    } else {
                        anonymousClass581A07 = new C58C(anonymousClass581A07, anonymousClass581A0T, strA0J, zA0c);
                        if (!(anonymousClass581A07 instanceof C58C)) {
                        }
                        abstractC65042x3Ayn = anonymousClass581A07.Ayn();
                        if (abstractC65042x3Ayn != null) {
                            C57z c57zB0A2 = anonymousClass581A07.B0A();
                            c53856QhQ = c57zB0A2.A00;
                            if (c53856QhQ == null) {
                            }
                        }
                    }
                }
            } else {
                AbstractC54710RJq abstractC54710RJq = this._anySetter;
                if (abstractC54710RJq != null && abstractC54710RJq._valueDeserializer == null) {
                    this._anySetter = abstractC54710RJq.A04(c4mv.A0F(abstractC54710RJq._property, abstractC54710RJq._type));
                }
                AbstractC50874OgB abstractC50874OgB3 = this._valueInstantiator;
                if (!abstractC50874OgB3.A0W()) {
                    abstractC50874OgB = this._valueInstantiator;
                    if (abstractC50874OgB.A0U()) {
                        AbstractC38111ku abstractC38111kuA04 = abstractC50874OgB.A04();
                        if (abstractC38111kuA04 == null) {
                            abstractC38111ku = this._beanType;
                            objArr = new Object[]{C38991mN.A04(abstractC38111ku), C38991mN.A07(this._valueInstantiator)};
                            strA00 = AbstractC76793hO.A00(304);
                        } else {
                            this._arrayDelegateDeserializer = A04(c4mv, abstractC38111kuA04, abstractC50874OgB.A06());
                        }
                    }
                    if (anonymousClass581ArrA0X != null) {
                        AbstractC50874OgB abstractC50874OgB4 = this._valueInstantiator;
                        AnonymousClass589 anonymousClass589 = this._beanProperties;
                        int length2 = anonymousClass581ArrA0X.length;
                        AnonymousClass581[] anonymousClass581Arr = new AnonymousClass581[length2];
                        for (int i2 = 0; i2 < length2; i2++) {
                            AnonymousClass581 anonymousClass581A072 = anonymousClass581ArrA0X[i2];
                            if (!anonymousClass581A072.A0Q() && !anonymousClass581A072.A0U()) {
                                anonymousClass581A072 = anonymousClass581A072.A07(c4mv.A0F(anonymousClass581A072, anonymousClass581A072._type));
                            }
                            anonymousClass581Arr[i2] = anonymousClass581A072;
                        }
                        this._propertyBasedCreator = new QZZ(c4mv, abstractC50874OgB4, anonymousClass581Arr, anonymousClass589._caseInsensitive, true);
                    }
                    if (z2) {
                        AnonymousClass589 anonymousClass5892 = this._beanProperties;
                        int size = arrayListA0t.size();
                        C53484QJn[] c53484QJnArr = new C53484QJn[size];
                        for (int i3 = 0; i3 < size; i3++) {
                            C53484QJn c53484QJn = (C53484QJn) arrayListA0t.get(i3);
                            AnonymousClass581 anonymousClass581A02 = anonymousClass5892.A02(c53484QJn.A03);
                            if (anonymousClass581A02 != null) {
                                c53484QJn.A00 = anonymousClass581A02;
                            }
                            c53484QJnArr[i3] = c53484QJn;
                        }
                        this._externalTypeIdHandler = new C53921Qiw(abstractC38111ku2, mapA0w, c53484QJnArr);
                        this._nonStandardCreation = true;
                    }
                    this._unwrappedPropertyHandler = c53522QMj;
                    if (c53522QMj != null) {
                        this._nonStandardCreation = true;
                    }
                    if (this._vanillaProcessing && !this._nonStandardCreation) {
                        z = true;
                    }
                    this._vanillaProcessing = z;
                    return;
                }
                AbstractC38111ku abstractC38111kuA05 = abstractC50874OgB3.A05();
                if (abstractC38111kuA05 != null) {
                    this._delegateDeserializer = A04(c4mv, abstractC38111kuA05, abstractC50874OgB3.A08());
                    abstractC50874OgB = this._valueInstantiator;
                    if (abstractC50874OgB.A0U()) {
                    }
                    if (anonymousClass581ArrA0X != null) {
                    }
                    if (z2) {
                    }
                    this._unwrappedPropertyHandler = c53522QMj;
                    if (c53522QMj != null) {
                    }
                    if (this._vanillaProcessing) {
                        z = true;
                    }
                    this._vanillaProcessing = z;
                    return;
                }
                abstractC38111ku = this._beanType;
                objArr = new Object[]{C38991mN.A04(abstractC38111ku), C38991mN.A07(this._valueInstantiator)};
                strA00 = AbstractC76793hO.A00(305);
            }
        }
        AbstractC50863Ofy.A1M(c4mv, abstractC38111ku, strA00, objArr);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BeanDeserializerBase(BeanDeserializerBase beanDeserializerBase, Set set, Set set2) {
        AbstractC38111ku abstractC38111ku = beanDeserializerBase._beanType;
        super(abstractC38111ku);
        this._beanType = abstractC38111ku;
        this._valueInstantiator = beanDeserializerBase._valueInstantiator;
        AbstractC50866Og1.A1J(beanDeserializerBase, this);
        this._backRefs = beanDeserializerBase._backRefs;
        this._ignorableProps = set;
        this._ignoreAllUnknown = beanDeserializerBase._ignoreAllUnknown;
        this._includableProps = set2;
        this._anySetter = beanDeserializerBase._anySetter;
        this._injectables = beanDeserializerBase._injectables;
        this._nonStandardCreation = beanDeserializerBase._nonStandardCreation;
        this._unwrappedPropertyHandler = beanDeserializerBase._unwrappedPropertyHandler;
        this._needViewProcesing = beanDeserializerBase._needViewProcesing;
        this._serializationShape = beanDeserializerBase._serializationShape;
        this._vanillaProcessing = beanDeserializerBase._vanillaProcessing;
        this._objectIdReader = beanDeserializerBase._objectIdReader;
        AnonymousClass589 anonymousClass589 = beanDeserializerBase._beanProperties;
        if ((set != null && !set.isEmpty()) || set2 != null) {
            int length = anonymousClass589._propsInOrder.length;
            ArrayList arrayListA0u = AnonymousClass001.A0u(length);
            for (int i = 0; i < length; i++) {
                AnonymousClass581 anonymousClass581 = anonymousClass589._propsInOrder[i];
                if (anonymousClass581 != null && !AnonymousClass583.A01(anonymousClass581._propName._simpleName, set, set2)) {
                    arrayListA0u.add(anonymousClass581);
                }
            }
            boolean z = anonymousClass589._caseInsensitive;
            anonymousClass589 = new AnonymousClass589(arrayListA0u, anonymousClass589._locale, anonymousClass589._aliasDefs, z);
        }
        this._beanProperties = anonymousClass589;
        this._externalTypeIdHandler = beanDeserializerBase._externalTypeIdHandler;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BeanDeserializerBase(BeanDeserializerBase beanDeserializerBase, boolean z) {
        AbstractC38111ku abstractC38111ku = beanDeserializerBase._beanType;
        super(abstractC38111ku);
        this._beanType = abstractC38111ku;
        this._valueInstantiator = beanDeserializerBase._valueInstantiator;
        AbstractC50866Og1.A1J(beanDeserializerBase, this);
        this._beanProperties = beanDeserializerBase._beanProperties;
        this._backRefs = beanDeserializerBase._backRefs;
        this._ignorableProps = beanDeserializerBase._ignorableProps;
        this._ignoreAllUnknown = z;
        this._includableProps = beanDeserializerBase._includableProps;
        this._anySetter = beanDeserializerBase._anySetter;
        this._injectables = beanDeserializerBase._injectables;
        this._objectIdReader = beanDeserializerBase._objectIdReader;
        this._nonStandardCreation = beanDeserializerBase._nonStandardCreation;
        this._unwrappedPropertyHandler = beanDeserializerBase._unwrappedPropertyHandler;
        this._needViewProcesing = beanDeserializerBase._needViewProcesing;
        this._serializationShape = beanDeserializerBase._serializationShape;
        this._vanillaProcessing = beanDeserializerBase._vanillaProcessing;
        this._externalTypeIdHandler = beanDeserializerBase._externalTypeIdHandler;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BeanDeserializerBase(BeanDeserializerBase beanDeserializerBase, QY7 qy7) {
        boolean z;
        AnonymousClass589 anonymousClass589;
        JsonDeserializer jsonDeserializerA06;
        JsonDeserializer jsonDeserializerA0N;
        JsonDeserializer jsonDeserializerA0N2;
        AbstractC38111ku abstractC38111ku = beanDeserializerBase._beanType;
        super(abstractC38111ku);
        this._beanType = abstractC38111ku;
        this._valueInstantiator = beanDeserializerBase._valueInstantiator;
        AbstractC50866Og1.A1J(beanDeserializerBase, this);
        this._backRefs = beanDeserializerBase._backRefs;
        this._ignorableProps = beanDeserializerBase._ignorableProps;
        if (qy7 == null) {
            z = beanDeserializerBase._ignoreAllUnknown;
        }
        this._ignoreAllUnknown = z;
        this._includableProps = beanDeserializerBase._includableProps;
        this._anySetter = beanDeserializerBase._anySetter;
        this._injectables = beanDeserializerBase._injectables;
        this._objectIdReader = beanDeserializerBase._objectIdReader;
        this._nonStandardCreation = beanDeserializerBase._nonStandardCreation;
        C53522QMj c53522QMj = beanDeserializerBase._unwrappedPropertyHandler;
        if (qy7 != null) {
            if (c53522QMj != null) {
                List<AnonymousClass581> list = c53522QMj.A00;
                ArrayList arrayListA0r = C18O.A0r(list);
                for (AnonymousClass581 anonymousClass581 : list) {
                    AnonymousClass581 anonymousClass581A0A = anonymousClass581.A0A(qy7.A00(anonymousClass581._propName._simpleName));
                    JsonDeserializer jsonDeserializerA062 = anonymousClass581A0A.A06();
                    if (jsonDeserializerA062 != null && (jsonDeserializerA0N2 = jsonDeserializerA062.A0N(qy7)) != jsonDeserializerA062) {
                        anonymousClass581A0A = anonymousClass581A0A.A07(jsonDeserializerA0N2);
                    }
                    arrayListA0r.add(anonymousClass581A0A);
                }
                c53522QMj = new C53522QMj();
                c53522QMj.A00 = arrayListA0r;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            anonymousClass589 = beanDeserializerBase._beanProperties;
            if (qy7 != QY7.A00) {
                int length = anonymousClass589._propsInOrder.length;
                ArrayList arrayListA0u = AnonymousClass001.A0u(length);
                for (int i = 0; i < length; i++) {
                    AnonymousClass581 anonymousClass581A0A2 = anonymousClass589._propsInOrder[i];
                    if (anonymousClass581A0A2 != null && (jsonDeserializerA06 = (anonymousClass581A0A2 = anonymousClass581A0A2.A0A(qy7.A00(anonymousClass581A0A2._propName._simpleName))).A06()) != null && (jsonDeserializerA0N = jsonDeserializerA06.A0N(qy7)) != jsonDeserializerA06) {
                        anonymousClass581A0A2 = anonymousClass581A0A2.A07(jsonDeserializerA0N);
                    }
                    arrayListA0u.add(anonymousClass581A0A2);
                }
                anonymousClass589 = new AnonymousClass589(arrayListA0u, anonymousClass589._locale, anonymousClass589._aliasDefs, anonymousClass589._caseInsensitive);
            }
        } else {
            anonymousClass589 = beanDeserializerBase._beanProperties;
        }
        this._beanProperties = anonymousClass589;
        this._unwrappedPropertyHandler = c53522QMj;
        this._needViewProcesing = beanDeserializerBase._needViewProcesing;
        this._serializationShape = beanDeserializerBase._serializationShape;
        this._vanillaProcessing = false;
        this._externalTypeIdHandler = beanDeserializerBase._externalTypeIdHandler;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BeanDeserializerBase(BeanDeserializerBase beanDeserializerBase, C54706RJl c54706RJl) {
        AbstractC38111ku abstractC38111ku = beanDeserializerBase._beanType;
        super(abstractC38111ku);
        this._beanType = abstractC38111ku;
        this._valueInstantiator = beanDeserializerBase._valueInstantiator;
        AbstractC50866Og1.A1J(beanDeserializerBase, this);
        this._backRefs = beanDeserializerBase._backRefs;
        this._ignorableProps = beanDeserializerBase._ignorableProps;
        this._ignoreAllUnknown = beanDeserializerBase._ignoreAllUnknown;
        this._includableProps = beanDeserializerBase._includableProps;
        this._anySetter = beanDeserializerBase._anySetter;
        this._injectables = beanDeserializerBase._injectables;
        this._nonStandardCreation = beanDeserializerBase._nonStandardCreation;
        this._unwrappedPropertyHandler = beanDeserializerBase._unwrappedPropertyHandler;
        this._needViewProcesing = beanDeserializerBase._needViewProcesing;
        this._serializationShape = beanDeserializerBase._serializationShape;
        this._objectIdReader = c54706RJl;
        this._beanProperties = beanDeserializerBase._beanProperties.A03(new PJX(C57z.A02, c54706RJl));
        this._vanillaProcessing = false;
        this._externalTypeIdHandler = beanDeserializerBase._externalTypeIdHandler;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BeanDeserializerBase(BeanDeserializerBase beanDeserializerBase, AnonymousClass589 anonymousClass589) {
        AbstractC38111ku abstractC38111ku = beanDeserializerBase._beanType;
        super(abstractC38111ku);
        this._beanType = abstractC38111ku;
        this._valueInstantiator = beanDeserializerBase._valueInstantiator;
        AbstractC50866Og1.A1J(beanDeserializerBase, this);
        this._beanProperties = anonymousClass589;
        this._backRefs = beanDeserializerBase._backRefs;
        this._ignorableProps = beanDeserializerBase._ignorableProps;
        this._ignoreAllUnknown = beanDeserializerBase._ignoreAllUnknown;
        this._includableProps = beanDeserializerBase._includableProps;
        this._anySetter = beanDeserializerBase._anySetter;
        this._injectables = beanDeserializerBase._injectables;
        this._objectIdReader = beanDeserializerBase._objectIdReader;
        this._nonStandardCreation = beanDeserializerBase._nonStandardCreation;
        this._unwrappedPropertyHandler = beanDeserializerBase._unwrappedPropertyHandler;
        this._needViewProcesing = beanDeserializerBase._needViewProcesing;
        this._serializationShape = beanDeserializerBase._serializationShape;
        this._vanillaProcessing = beanDeserializerBase._vanillaProcessing;
        this._externalTypeIdHandler = beanDeserializerBase._externalTypeIdHandler;
    }
}
