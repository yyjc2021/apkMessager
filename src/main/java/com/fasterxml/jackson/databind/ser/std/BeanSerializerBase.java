package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ser.BeanSerializer;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.impl.BeanAsArraySerializer;
import com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer;
import com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer;
import java.io.IOException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC111145Jc;
import p000X.AbstractC38111ku;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC51866P7h;
import p000X.AbstractC65042x3;
import p000X.AbstractC72713Vx;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.AnonymousClass447;
import p000X.AnonymousClass583;
import p000X.C0RU;
import p000X.C38101kt;
import p000X.C38421lP;
import p000X.C38791m0;
import p000X.C38801m1;
import p000X.C38981mM;
import p000X.C38991mN;
import p000X.C39001mO;
import p000X.C3LL;
import p000X.C4F1;
import p000X.C4MK;
import p000X.C4UL;
import p000X.C4XP;
import p000X.C51864P7f;
import p000X.C51889PKs;
import p000X.C51892PKv;
import p000X.C52610PqH;
import p000X.C52820Ptz;
import p000X.C79333mP;
import p000X.EnumC38811m2;
import p000X.EnumC39391nP;
import p000X.InterfaceC55745Rnp;
import p000X.InterfaceC55881Rrc;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC83163tP;
import p000X.QK1;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class BeanSerializerBase extends StdSerializer implements InterfaceC55745Rnp, InterfaceC83163tP {
    public static final C51892PKv[] A00;
    public final C52610PqH _anyGetterWriter;
    public final AbstractC38111ku _beanType;
    public final C51892PKv[] _filteredProps;
    public final QK1 _objectIdWriter;
    public final Object _propertyFilterId;
    public final C51892PKv[] _props;
    public final EnumC38811m2 _serializationShape;
    public final AbstractC65042x3 _typeId;

    static {
        C38981mM c38981mM = C38981mM.A00;
        C39001mO[] c39001mOArr = C38991mN.A01;
        A00 = new C51892PKv[0];
    }

    public BeanSerializerBase(AbstractC38111ku abstractC38111ku, AbstractC65042x3 abstractC65042x3, C38421lP c38421lP, C52610PqH c52610PqH, QK1 qk1, Object obj, C51892PKv[] c51892PKvArr, C51892PKv[] c51892PKvArr2) {
        super(abstractC38111ku);
        this._beanType = abstractC38111ku;
        this._props = c51892PKvArr;
        this._filteredProps = c51892PKvArr2;
        this._typeId = abstractC65042x3;
        this._anyGetterWriter = c52610PqH;
        this._propertyFilterId = obj;
        this._objectIdWriter = qk1;
        this._serializationShape = c38421lP.A02()._shape;
    }

    public BeanSerializerBase(BeanSerializerBase beanSerializerBase, Set set, Set set2) {
        super(beanSerializerBase._handledType);
        this._beanType = beanSerializerBase._beanType;
        C51892PKv[] c51892PKvArr = beanSerializerBase._props;
        C51892PKv[] c51892PKvArr2 = beanSerializerBase._filteredProps;
        int length = c51892PKvArr.length;
        ArrayList arrayListA0u = AnonymousClass001.A0u(length);
        ArrayList arrayListA0u2 = c51892PKvArr2 == null ? null : AnonymousClass001.A0u(length);
        for (int i = 0; i < length; i++) {
            C51892PKv c51892PKv = c51892PKvArr[i];
            if (!AnonymousClass583.A01(c51892PKv._name._value, set, set2)) {
                arrayListA0u.add(c51892PKv);
                if (c51892PKvArr2 != null) {
                    arrayListA0u2.add(c51892PKvArr2[i]);
                }
            }
        }
        this._props = (C51892PKv[]) arrayListA0u.toArray(new C51892PKv[arrayListA0u.size()]);
        this._filteredProps = arrayListA0u2 != null ? (C51892PKv[]) arrayListA0u2.toArray(new C51892PKv[arrayListA0u2.size()]) : null;
        this._typeId = beanSerializerBase._typeId;
        this._anyGetterWriter = beanSerializerBase._anyGetterWriter;
        this._objectIdWriter = beanSerializerBase._objectIdWriter;
        this._propertyFilterId = beanSerializerBase._propertyFilterId;
        this._serializationShape = beanSerializerBase._serializationShape;
    }

    private BeanSerializerBase A0K(QK1 qk1) {
        if (!(this instanceof UnwrappingBeanSerializer)) {
            return this instanceof BeanAsArraySerializer ? ((BeanAsArraySerializer) this)._defaultSerializer.A0K(qk1) : new BeanSerializer(qk1, this, this._propertyFilterId);
        }
        UnwrappingBeanSerializer unwrappingBeanSerializer = (UnwrappingBeanSerializer) this;
        UnwrappingBeanSerializer unwrappingBeanSerializer2 = new UnwrappingBeanSerializer(qk1, unwrappingBeanSerializer, unwrappingBeanSerializer._propertyFilterId);
        unwrappingBeanSerializer2._nameTransformer = unwrappingBeanSerializer._nameTransformer;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return unwrappingBeanSerializer2;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) throws IOException {
        if (this._objectIdWriter != null) {
            A0L(c4mk, abstractC90784Lo, abstractC111145Jc, obj);
            return;
        }
        C4UL c4ulA0J = A0J(EnumC39391nP.A06, abstractC111145Jc, obj);
        abstractC111145Jc.A01(c4mk, c4ulA0J);
        c4mk.A11(obj);
        Object obj2 = this._propertyFilterId;
        if (obj2 != null) {
            A0I(abstractC90784Lo, obj2);
            throw C0RU.createAndThrow();
        }
        A0M(c4mk, abstractC90784Lo, obj);
        abstractC111145Jc.A02(c4mk, c4ulA0J);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public boolean A0F() {
        return this._objectIdWriter != null;
    }

    public final C4UL A0J(EnumC39391nP enumC39391nP, AbstractC111145Jc abstractC111145Jc, Object obj) {
        AbstractC65042x3 abstractC65042x3 = this._typeId;
        if (abstractC65042x3 == null) {
            return abstractC111145Jc.A03(enumC39391nP, obj);
        }
        Object objA0B = abstractC65042x3.A0B(obj);
        if (objA0B == null) {
            objA0B = "";
        }
        C4UL c4ulA03 = abstractC111145Jc.A03(enumC39391nP, obj);
        c4ulA03.A04 = objA0B;
        return c4ulA03;
    }

    public final void A0L(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) throws IOException {
        QK1 qk1 = this._objectIdWriter;
        C52820Ptz c52820PtzA0U = abstractC90784Lo.A0U(qk1.A00, obj);
        if (c52820PtzA0U.A01(c4mk, abstractC90784Lo, qk1)) {
            return;
        }
        Object objA01 = c52820PtzA0U.A01;
        if (objA01 == null) {
            objA01 = c52820PtzA0U.A00.A01(obj);
            c52820PtzA0U.A01 = objA01;
        }
        if (qk1.A04) {
            qk1.A03.A0D(c4mk, abstractC90784Lo, objA01);
            return;
        }
        QK1 qk12 = this._objectIdWriter;
        C4UL c4ulA0J = A0J(EnumC39391nP.A06, abstractC111145Jc, obj);
        abstractC111145Jc.A01(c4mk, c4ulA0J);
        c4mk.A11(obj);
        c52820PtzA0U.A00(c4mk, abstractC90784Lo, qk12);
        Object obj2 = this._propertyFilterId;
        if (obj2 != null) {
            A0I(abstractC90784Lo, obj2);
            throw C0RU.createAndThrow();
        }
        A0M(c4mk, abstractC90784Lo, obj);
        abstractC111145Jc.A02(c4mk, c4ulA0J);
    }

    public void A0M(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        AbstractC65042x3 abstractC65042x3;
        Object objA0B;
        C51892PKv[] c51892PKvArr = this._filteredProps;
        if (c51892PKvArr == null || abstractC90784Lo._serializationView == null) {
            c51892PKvArr = this._props;
        }
        try {
            for (C51892PKv c51892PKv : c51892PKvArr) {
                if (c51892PKv != null) {
                    c51892PKv.A08(c4mk, abstractC90784Lo, obj);
                }
            }
            C52610PqH c52610PqH = this._anyGetterWriter;
            if (c52610PqH == null || (objA0B = (abstractC65042x3 = c52610PqH.A02).A0B(obj)) == null) {
                return;
            }
            if (!(objA0B instanceof Map)) {
                AbstractC50863Ofy.A1M(abstractC90784Lo, c52610PqH.A00.BLU(), "Value returned by 'any-getter' %s() not java.util.Map but %s", new Object[]{abstractC65042x3.A06(), AnonymousClass001.A0Y(objA0B)});
                throw C0RU.createAndThrow();
            }
            MapSerializer mapSerializer = c52610PqH.A03;
            if (mapSerializer != null) {
                mapSerializer.A0L(c4mk, abstractC90784Lo, (Map) objA0B);
            } else {
                c52610PqH.A01.A0D(c4mk, abstractC90784Lo, objA0B);
            }
        } catch (Exception e) {
            StdSerializer.A03(abstractC90784Lo, obj, 0 != c51892PKvArr.length ? c51892PKvArr[0]._name._value : "[anySetter]", e);
            throw C0RU.createAndThrow();
        } catch (StackOverflowError e2) {
            C79333mP c79333mP = new C79333mP(c4mk, "Infinite recursion (StackOverflowError)", e2);
            c79333mP.A08(obj, 0 != c51892PKvArr.length ? c51892PKvArr[0]._name._value : "[anySetter]");
            throw c79333mP;
        }
    }

    public final void A0N(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj, boolean z) {
        QK1 qk1 = this._objectIdWriter;
        C52820Ptz c52820PtzA0U = abstractC90784Lo.A0U(qk1.A00, obj);
        if (c52820PtzA0U.A01(c4mk, abstractC90784Lo, qk1)) {
            return;
        }
        Object objA01 = c52820PtzA0U.A01;
        if (objA01 == null) {
            objA01 = c52820PtzA0U.A00.A01(obj);
            c52820PtzA0U.A01 = objA01;
        }
        if (qk1.A04) {
            qk1.A03.A0D(c4mk, abstractC90784Lo, objA01);
            return;
        }
        if (z) {
            c4mk.A13(obj);
        }
        c52820PtzA0U.A00(c4mk, abstractC90784Lo, qk1);
        Object obj2 = this._propertyFilterId;
        if (obj2 != null) {
            A0I(abstractC90784Lo, obj2);
            throw C0RU.createAndThrow();
        }
        A0M(c4mk, abstractC90784Lo, obj);
        if (z) {
            c4mk.A0j();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x00f9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0282 A[ADDED_TO_REGION, RETURN] */
    @Override // p000X.InterfaceC55745Rnp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonSerializer AJt(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo) throws C79333mP {
        EnumC38811m2 enumC38811m2;
        Object objA0f;
        Set set;
        Set setA02;
        BeanSerializerBase beanSerializer;
        Object obj;
        BeanAsArraySerializer beanAsArraySerializer;
        BeanAsArraySerializer beanAsArraySerializer2;
        C51892PKv[] c51892PKvArr;
        int i;
        C3LL c3llA0N;
        JsonSerializer jsonSerializerA00;
        C38791m0 c38791m0 = abstractC90784Lo._config;
        AbstractC72713Vx abstractC72713VxA02 = c38791m0.A02();
        AbstractC65042x3 abstractC65042x3Ayn = (interfaceC56093Rvi == null || abstractC72713VxA02 == null) ? null : interfaceC56093Rvi.Ayn();
        C38801m1 c38801m1A02 = StdSerializer.A02(interfaceC56093Rvi, abstractC90784Lo, this._handledType);
        if (c38801m1A02 == null || (enumC38811m2 = c38801m1A02._shape) == EnumC38811m2.ANY) {
            enumC38811m2 = null;
        } else if (enumC38811m2 != this._serializationShape) {
            if (this._beanType.A0a()) {
                int iOrdinal = enumC38811m2.ordinal();
                if (iOrdinal == 8 || iOrdinal == 5 || iOrdinal == 7) {
                    jsonSerializerA00 = EnumSerializer.A00(c38801m1A02, abstractC90784Lo._config, c38791m0.A05(this._beanType), this._beanType._class);
                    return abstractC90784Lo.A0J(interfaceC56093Rvi, jsonSerializerA00);
                }
            } else if (enumC38811m2 == EnumC38811m2.NATURAL && ((!this._beanType.A0Z() || !Map.class.isAssignableFrom(this._handledType)) && Map.Entry.class.isAssignableFrom(this._handledType))) {
                AbstractC38111ku abstractC38111kuA0K = this._beanType.A0K(Map.Entry.class);
                AbstractC38111ku abstractC38111kuA0G = abstractC38111kuA0K.A0G(0);
                if (abstractC38111kuA0G == null) {
                    abstractC38111kuA0G = C38101kt.A05;
                }
                AbstractC38111ku abstractC38111kuA0G2 = abstractC38111kuA0K.A0G(1);
                if (abstractC38111kuA0G2 == null) {
                    abstractC38111kuA0G2 = C38101kt.A05;
                }
                AbstractC38111ku abstractC38111ku = this._beanType;
                MapEntrySerializer mapEntrySerializer = new MapEntrySerializer(abstractC38111ku);
                mapEntrySerializer._entryType = abstractC38111ku;
                mapEntrySerializer._keyType = abstractC38111kuA0G;
                mapEntrySerializer._valueType = abstractC38111kuA0G2;
                mapEntrySerializer._valueTypeIsStatic = false;
                mapEntrySerializer._valueTypeSerializer = null;
                mapEntrySerializer._property = interfaceC56093Rvi;
                mapEntrySerializer._dynamicValueSerializers = C51889PKs.A00;
                mapEntrySerializer._suppressableValue = null;
                mapEntrySerializer._suppressNulls = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                jsonSerializerA00 = mapEntrySerializer;
                return abstractC90784Lo.A0J(interfaceC56093Rvi, jsonSerializerA00);
            }
        }
        QK1 qk1A00 = this._objectIdWriter;
        if (abstractC65042x3Ayn != null) {
            setA02 = abstractC72713VxA02.A08(abstractC65042x3Ayn).A02();
            set = abstractC72713VxA02.A0A(abstractC65042x3Ayn)._included;
            C3LL c3llA0M = abstractC72713VxA02.A0M(abstractC65042x3Ayn);
            if (c3llA0M == null) {
                if (qk1A00 != null && (c3llA0N = abstractC72713VxA02.A0N(abstractC65042x3Ayn, null)) != null) {
                    qk1A00 = this._objectIdWriter;
                    boolean z = c3llA0N.A04;
                    if (z != qk1A00.A04) {
                        AbstractC38111ku abstractC38111ku2 = qk1A00.A02;
                        AnonymousClass447 anonymousClass447 = qk1A00.A01;
                        C4XP c4xp = qk1A00.A00;
                        JsonSerializer jsonSerializer = qk1A00.A03;
                        qk1A00 = new QK1();
                        qk1A00.A02 = abstractC38111ku2;
                        qk1A00.A01 = anonymousClass447;
                        qk1A00.A00 = c4xp;
                        qk1A00.A03 = jsonSerializer;
                        qk1A00.A04 = z;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                }
                c51892PKvArr = null;
            } else {
                C3LL c3llA0N2 = abstractC72713VxA02.A0N(abstractC65042x3Ayn, c3llA0M);
                Class cls = c3llA0N2.A01;
                AbstractC38111ku abstractC38111ku3 = C38101kt.A06(cls == null ? null : abstractC90784Lo.A09().A0A(cls), C4XP.class)[0];
                if (cls == AbstractC51866P7h.class) {
                    String str = c3llA0N2.A00._simpleName;
                    C51892PKv[] c51892PKvArr2 = this._props;
                    int length = c51892PKvArr2.length;
                    i = 0;
                    while (i != length) {
                        C51892PKv c51892PKv = c51892PKvArr2[i];
                        if (str.equals(c51892PKv._name._value)) {
                            AbstractC38111ku abstractC38111ku4 = c51892PKv._declaredType;
                            Class cls2 = c3llA0N2.A03;
                            C51864P7f c51864P7f = new C51864P7f();
                            c51864P7f._scope = cls2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c51864P7f._property = c51892PKv;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c51892PKvArr = null;
                            qk1A00 = QK1.A00(c51864P7f, abstractC38111ku4, null, c3llA0N2.A04);
                            objA0f = abstractC72713VxA02.A0f(abstractC65042x3Ayn);
                            if (objA0f != null || objA0f.equals(this._propertyFilterId)) {
                                objA0f = null;
                            }
                            if (i <= 0) {
                                C51892PKv[] c51892PKvArr3 = this._props;
                                C51892PKv[] c51892PKvArr4 = (C51892PKv[]) Arrays.copyOf(c51892PKvArr3, c51892PKvArr3.length);
                                C51892PKv c51892PKv2 = c51892PKvArr4[i];
                                System.arraycopy(c51892PKvArr4, 0, c51892PKvArr4, 1, i);
                                c51892PKvArr4[0] = c51892PKv2;
                                C51892PKv[] c51892PKvArr5 = this._filteredProps;
                                if (c51892PKvArr5 != null) {
                                    c51892PKvArr = (C51892PKv[]) Arrays.copyOf(c51892PKvArr5, c51892PKvArr5.length);
                                    C51892PKv c51892PKv3 = c51892PKvArr[i];
                                    System.arraycopy(c51892PKvArr, 0, c51892PKvArr, 1, i);
                                    c51892PKvArr[0] = c51892PKv3;
                                }
                                if (this instanceof UnwrappingBeanSerializer) {
                                    UnwrappingBeanSerializer unwrappingBeanSerializer = (UnwrappingBeanSerializer) this;
                                    UnwrappingBeanSerializer unwrappingBeanSerializer2 = new UnwrappingBeanSerializer(unwrappingBeanSerializer, c51892PKvArr4, c51892PKvArr);
                                    unwrappingBeanSerializer2._nameTransformer = unwrappingBeanSerializer._nameTransformer;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    beanSerializer = unwrappingBeanSerializer2;
                                } else {
                                    beanSerializer = this instanceof BeanAsArraySerializer ? this : new BeanSerializer(this, c51892PKvArr4, c51892PKvArr);
                                }
                            }
                            if (qk1A00 != null) {
                                JsonSerializer jsonSerializerA0I = abstractC90784Lo.A0I(interfaceC56093Rvi, qk1A00.A02);
                                AbstractC38111ku abstractC38111ku5 = qk1A00.A02;
                                AnonymousClass447 anonymousClass4472 = qk1A00.A01;
                                C4XP c4xp2 = qk1A00.A00;
                                boolean z2 = qk1A00.A04;
                                QK1 qk1 = new QK1();
                                qk1.A02 = abstractC38111ku5;
                                qk1.A01 = anonymousClass4472;
                                qk1.A00 = c4xp2;
                                qk1.A03 = jsonSerializerA0I;
                                qk1.A04 = z2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (qk1 != this._objectIdWriter) {
                                    beanSerializer = beanSerializer.A0K(qk1);
                                }
                            }
                            if ((setA02 != null && !setA02.isEmpty()) || set != null) {
                                if (beanSerializer instanceof UnwrappingBeanSerializer) {
                                    UnwrappingBeanSerializer unwrappingBeanSerializer3 = (UnwrappingBeanSerializer) beanSerializer;
                                    UnwrappingBeanSerializer unwrappingBeanSerializer4 = new UnwrappingBeanSerializer(unwrappingBeanSerializer3, setA02, set);
                                    unwrappingBeanSerializer4._nameTransformer = unwrappingBeanSerializer3._nameTransformer;
                                    beanAsArraySerializer2 = unwrappingBeanSerializer4;
                                } else if (beanSerializer instanceof BeanAsArraySerializer) {
                                    BeanAsArraySerializer beanAsArraySerializer3 = new BeanAsArraySerializer(beanSerializer, setA02, set);
                                    beanAsArraySerializer3._defaultSerializer = beanSerializer;
                                    beanAsArraySerializer2 = beanAsArraySerializer3;
                                } else {
                                    beanSerializer = new BeanSerializer(beanSerializer, setA02, set);
                                }
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                beanSerializer = beanAsArraySerializer2;
                            }
                            if (objA0f != null) {
                                if (beanSerializer instanceof UnwrappingBeanSerializer) {
                                    UnwrappingBeanSerializer unwrappingBeanSerializer5 = (UnwrappingBeanSerializer) beanSerializer;
                                    UnwrappingBeanSerializer unwrappingBeanSerializer6 = new UnwrappingBeanSerializer(unwrappingBeanSerializer5._objectIdWriter, unwrappingBeanSerializer5, objA0f);
                                    unwrappingBeanSerializer6._nameTransformer = unwrappingBeanSerializer5._nameTransformer;
                                    beanAsArraySerializer = unwrappingBeanSerializer6;
                                } else {
                                    boolean z3 = beanSerializer instanceof BeanAsArraySerializer;
                                    QK1 qk12 = beanSerializer._objectIdWriter;
                                    if (z3) {
                                        BeanAsArraySerializer beanAsArraySerializer4 = new BeanAsArraySerializer(qk12, beanSerializer, objA0f);
                                        beanAsArraySerializer4._defaultSerializer = beanSerializer;
                                        beanAsArraySerializer = beanAsArraySerializer4;
                                    } else {
                                        beanSerializer = new BeanSerializer(qk12, beanSerializer, objA0f);
                                    }
                                }
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                beanSerializer = beanAsArraySerializer;
                            }
                            if (enumC38811m2 == null) {
                                enumC38811m2 = this._serializationShape;
                            }
                            if (enumC38811m2 != EnumC38811m2.ARRAY || (beanSerializer instanceof UnwrappingBeanSerializer) || (beanSerializer instanceof BeanAsArraySerializer) || beanSerializer._objectIdWriter != null || beanSerializer._anyGetterWriter != null || (obj = beanSerializer._propertyFilterId) != null) {
                                return beanSerializer;
                            }
                            BeanAsArraySerializer beanAsArraySerializer5 = new BeanAsArraySerializer(null, beanSerializer, obj);
                            beanAsArraySerializer5._defaultSerializer = beanSerializer;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return beanAsArraySerializer5;
                        }
                        i++;
                    }
                    AbstractC50863Ofy.A1M(abstractC90784Lo, this._beanType, "Invalid Object Id definition for %s: cannot find property with name %s", new Object[]{C38991mN.A06(this._handledType), str == null ? "[null]" : C38991mN.A09(str)});
                    throw C0RU.createAndThrow();
                }
                c51892PKvArr = null;
                qk1A00 = QK1.A00(abstractC90784Lo.A06(c3llA0N2), abstractC38111ku3, c3llA0N2.A00, c3llA0N2.A04);
            }
            i = 0;
            objA0f = abstractC72713VxA02.A0f(abstractC65042x3Ayn);
            if (objA0f != null) {
                objA0f = null;
                if (i <= 0) {
                }
            }
            if (qk1A00 != null) {
            }
            if (setA02 != null) {
                if (beanSerializer instanceof UnwrappingBeanSerializer) {
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                beanSerializer = beanAsArraySerializer2;
            } else {
                if (beanSerializer instanceof UnwrappingBeanSerializer) {
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                beanSerializer = beanAsArraySerializer2;
            }
            if (objA0f != null) {
            }
            if (enumC38811m2 == null) {
            }
            return enumC38811m2 != EnumC38811m2.ARRAY ? beanSerializer : beanSerializer;
        }
        objA0f = null;
        set = null;
        setA02 = null;
        beanSerializer = this;
        if (qk1A00 != null) {
        }
        if (setA02 != null) {
        }
        if (objA0f != null) {
        }
        if (enumC38811m2 == null) {
        }
        if (enumC38811m2 != EnumC38811m2.ARRAY) {
        }
    }

    @Override // p000X.InterfaceC83163tP
    public void CsD(AbstractC90784Lo abstractC90784Lo) throws C79333mP {
        JsonSerializer jsonSerializerA0I;
        AbstractC111145Jc abstractC111145Jc;
        C51892PKv c51892PKv;
        AbstractC65042x3 abstractC65042x3;
        Object objA0i;
        JsonSerializer jsonSerializer;
        C51892PKv c51892PKv2;
        C51892PKv[] c51892PKvArr = this._filteredProps;
        int length = c51892PKvArr == null ? 0 : c51892PKvArr.length;
        int length2 = this._props.length;
        for (int i = 0; i < length2; i++) {
            C51892PKv c51892PKv3 = this._props[i];
            if (!c51892PKv3._suppressNulls && c51892PKv3._nullSerializer == null && (jsonSerializer = abstractC90784Lo._nullValueSerializer) != null) {
                c51892PKv3.A09(jsonSerializer);
                if (i < length && (c51892PKv2 = this._filteredProps[i]) != null) {
                    c51892PKv2.A09(jsonSerializer);
                }
            }
            if (c51892PKv3._serializer == null) {
                AbstractC72713Vx abstractC72713VxA02 = abstractC90784Lo._config.A02();
                if (abstractC72713VxA02 == null || (abstractC65042x3 = c51892PKv3._member) == null || (objA0i = abstractC72713VxA02.A0i(abstractC65042x3)) == null) {
                    AbstractC38111ku abstractC38111ku = c51892PKv3._cfgSerializationType;
                    if (abstractC38111ku == null) {
                        abstractC38111ku = c51892PKv3._declaredType;
                        if (!Modifier.isFinal(abstractC38111ku._class.getModifiers())) {
                            if (abstractC38111ku.A0c() || ((C4F1) abstractC38111ku)._bindings._types.length > 0) {
                                c51892PKv3._nonTrivialBaseType = abstractC38111ku;
                            }
                        }
                    }
                    jsonSerializerA0I = abstractC90784Lo.A0I(c51892PKv3, abstractC38111ku);
                    if (abstractC38111ku.A0c() && (abstractC111145Jc = (AbstractC111145Jc) abstractC38111ku.A0B()._typeHandler) != null && (jsonSerializerA0I instanceof ContainerSerializer)) {
                        jsonSerializerA0I = ((ContainerSerializer) jsonSerializerA0I).A0J(abstractC111145Jc);
                    }
                } else {
                    InterfaceC55881Rrc interfaceC55881RrcA0A = abstractC90784Lo.A0A(objA0i);
                    AbstractC38111ku abstractC38111kuB3r = interfaceC55881RrcA0A.B3r(abstractC90784Lo.A09());
                    jsonSerializerA0I = new StdDelegatingSerializer(abstractC38111kuB3r, abstractC38111kuB3r._class != Object.class ? abstractC90784Lo.A0I(c51892PKv3, abstractC38111kuB3r) : null, interfaceC55881RrcA0A);
                }
                if (i >= length || (c51892PKv = this._filteredProps[i]) == null) {
                    c51892PKv3.A0A(jsonSerializerA0I);
                } else {
                    c51892PKv.A0A(jsonSerializerA0I);
                }
            }
        }
        C52610PqH c52610PqH = this._anyGetterWriter;
        if (c52610PqH != null) {
            JsonSerializer jsonSerializer2 = c52610PqH.A01;
            if (jsonSerializer2 instanceof InterfaceC55745Rnp) {
                JsonSerializer jsonSerializerA0J = abstractC90784Lo.A0J(c52610PqH.A00, jsonSerializer2);
                c52610PqH.A01 = jsonSerializerA0J;
                if (jsonSerializerA0J instanceof MapSerializer) {
                    c52610PqH.A03 = (MapSerializer) jsonSerializerA0J;
                }
            }
        }
    }

    public BeanSerializerBase(QK1 qk1, BeanSerializerBase beanSerializerBase, Object obj) {
        super(beanSerializerBase._handledType);
        this._beanType = beanSerializerBase._beanType;
        this._props = beanSerializerBase._props;
        this._filteredProps = beanSerializerBase._filteredProps;
        this._typeId = beanSerializerBase._typeId;
        this._anyGetterWriter = beanSerializerBase._anyGetterWriter;
        this._objectIdWriter = qk1;
        this._propertyFilterId = obj;
        this._serializationShape = beanSerializerBase._serializationShape;
    }

    public BeanSerializerBase(BeanSerializerBase beanSerializerBase, C51892PKv[] c51892PKvArr, C51892PKv[] c51892PKvArr2) {
        super(beanSerializerBase._handledType);
        this._beanType = beanSerializerBase._beanType;
        this._props = c51892PKvArr;
        this._filteredProps = c51892PKvArr2;
        this._typeId = beanSerializerBase._typeId;
        this._anyGetterWriter = beanSerializerBase._anyGetterWriter;
        this._objectIdWriter = beanSerializerBase._objectIdWriter;
        this._propertyFilterId = beanSerializerBase._propertyFilterId;
        this._serializationShape = beanSerializerBase._serializationShape;
    }
}
