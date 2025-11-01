package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.datatype.guava.ser.GuavaOptionalSerializer;
import com.google.common.base.Optional;
import java.lang.reflect.Modifier;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC111145Jc;
import p000X.AbstractC38111ku;
import p000X.AbstractC52808Ptk;
import p000X.AbstractC65042x3;
import p000X.AbstractC72713Vx;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.AnonymousClass372;
import p000X.C38661ln;
import p000X.C4MK;
import p000X.C4R5;
import p000X.C51889PKs;
import p000X.C55168Rbh;
import p000X.C79333mP;
import p000X.EnumC38671lo;
import p000X.EnumC38841m5;
import p000X.EnumC680138c;
import p000X.InterfaceC55745Rnp;
import p000X.InterfaceC56093Rvi;
import p000X.PLa;
import p000X.QY7;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class ReferenceTypeSerializer extends StdSerializer implements InterfaceC55745Rnp {
    public static final Object A01 = EnumC38671lo.NON_EMPTY;
    public static final long serialVersionUID = 1;
    public transient AbstractC52808Ptk A00;
    public final InterfaceC56093Rvi _property;
    public final AbstractC38111ku _referredType;
    public final boolean _suppressNulls;
    public final Object _suppressableValue;
    public final QY7 _unwrapper;
    public final JsonSerializer _valueSerializer;
    public final AbstractC111145Jc _valueTypeSerializer;

    public ReferenceTypeSerializer(InterfaceC56093Rvi interfaceC56093Rvi, JsonSerializer jsonSerializer, AbstractC111145Jc abstractC111145Jc, ReferenceTypeSerializer referenceTypeSerializer, QY7 qy7, Object obj, boolean z) {
        super(referenceTypeSerializer);
        this._referredType = referenceTypeSerializer._referredType;
        this.A00 = C51889PKs.A00;
        this._property = interfaceC56093Rvi;
        this._valueTypeSerializer = abstractC111145Jc;
        this._valueSerializer = jsonSerializer;
        this._unwrapper = qy7;
        this._suppressableValue = obj;
        this._suppressNulls = z;
    }

    private final JsonSerializer A00(AbstractC90784Lo abstractC90784Lo, Class cls) {
        JsonSerializer jsonSerializerA0M;
        JsonSerializer jsonSerializerA00 = this.A00.A00(cls);
        if (jsonSerializerA00 != null) {
            return jsonSerializerA00;
        }
        AbstractC38111ku abstractC38111ku = this._referredType;
        if (abstractC38111ku.A0T()) {
            jsonSerializerA0M = abstractC90784Lo.A0H(this._property, abstractC90784Lo.A0E(abstractC38111ku, cls));
        } else {
            jsonSerializerA0M = abstractC90784Lo.A0M(this._property, cls);
        }
        QY7 qy7 = this._unwrapper;
        if (qy7 != null) {
            jsonSerializerA0M = jsonSerializerA0M.A09(qy7);
        }
        this.A00 = this.A00.A01(jsonSerializerA0M, cls);
        return jsonSerializerA0M;
    }

    private ReferenceTypeSerializer A0J(InterfaceC56093Rvi interfaceC56093Rvi, JsonSerializer jsonSerializer, AbstractC111145Jc abstractC111145Jc, QY7 qy7) {
        return this instanceof GuavaOptionalSerializer ? (this._property == interfaceC56093Rvi && this._valueTypeSerializer == abstractC111145Jc && this._valueSerializer == jsonSerializer && this._unwrapper == qy7) ? this : new GuavaOptionalSerializer(interfaceC56093Rvi, jsonSerializer, abstractC111145Jc, this, qy7, this._suppressableValue, this._suppressNulls) : new AtomicReferenceSerializer(interfaceC56093Rvi, jsonSerializer, abstractC111145Jc, this, qy7, this._suppressableValue, this._suppressNulls);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public JsonSerializer A09(QY7 qy7) {
        JsonSerializer jsonSerializerA09 = this._valueSerializer;
        JsonSerializer jsonSerializer = jsonSerializerA09;
        if (jsonSerializerA09 != null && (jsonSerializerA09 = jsonSerializerA09.A09(qy7)) == (jsonSerializer = this._valueSerializer)) {
            return this;
        }
        QY7 qy72 = this._unwrapper;
        if (qy72 != null) {
            PLa pLa = new PLa();
            pLa._t1 = qy7;
            pLa._t2 = qy72;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            qy7 = pLa;
        }
        return (jsonSerializer == jsonSerializerA09 && qy72 == qy7) ? this : A0J(this._property, jsonSerializerA09, this._valueTypeSerializer, qy7);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) {
        Object obj2;
        if (this instanceof GuavaOptionalSerializer) {
            Optional optional = (Optional) obj;
            if (optional.isPresent()) {
                obj2 = optional.get();
            }
            if (this._unwrapper != null) {
                abstractC90784Lo.A0W(c4mk);
                return;
            }
            return;
        }
        obj2 = ((AtomicReference) obj).get();
        if (obj2 != null) {
            JsonSerializer jsonSerializerA00 = this._valueSerializer;
            if (jsonSerializerA00 == null) {
                jsonSerializerA00 = A00(abstractC90784Lo, obj2.getClass());
            }
            jsonSerializerA00.A0C(c4mk, abstractC90784Lo, abstractC111145Jc, obj2);
            return;
        }
        if (this._unwrapper != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        Object obj2;
        if (this instanceof GuavaOptionalSerializer) {
            Optional optional = (Optional) obj;
            if (optional.isPresent()) {
                obj2 = optional.get();
            }
            if (this._unwrapper != null) {
                abstractC90784Lo.A0W(c4mk);
                return;
            }
            return;
        }
        obj2 = ((AtomicReference) obj).get();
        if (obj2 != null) {
            JsonSerializer jsonSerializerA00 = this._valueSerializer;
            if (jsonSerializerA00 == null) {
                jsonSerializerA00 = A00(abstractC90784Lo, obj2.getClass());
            }
            AbstractC111145Jc abstractC111145Jc = this._valueTypeSerializer;
            if (abstractC111145Jc != null) {
                jsonSerializerA00.A0C(c4mk, abstractC90784Lo, abstractC111145Jc, obj2);
                return;
            } else {
                jsonSerializerA00.A0D(c4mk, abstractC90784Lo, obj2);
                return;
            }
        }
        if (this._unwrapper != null) {
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public boolean A0E() {
        return this._unwrapper != null;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
        boolean z = this instanceof GuavaOptionalSerializer;
        if (!(z ? ((Optional) obj).isPresent() : AnonymousClass001.A1S(((AtomicReference) obj).get()))) {
            return true;
        }
        Object obj2 = z ? ((Optional) obj).get() : ((AtomicReference) obj).get();
        if (obj2 == null) {
            return this._suppressNulls;
        }
        if (this._suppressableValue == null) {
            return false;
        }
        JsonSerializer jsonSerializerA00 = this._valueSerializer;
        if (jsonSerializerA00 == null) {
            try {
                jsonSerializerA00 = A00(abstractC90784Lo, obj2.getClass());
            } catch (C79333mP e) {
                throw new C55168Rbh(e);
            }
        }
        Object obj3 = this._suppressableValue;
        return obj3 == A01 ? jsonSerializerA00.A0G(abstractC90784Lo, obj2) : obj3.equals(obj2);
    }

    public ReferenceTypeSerializer A0K(Object obj, boolean z) {
        boolean z2 = this instanceof GuavaOptionalSerializer;
        InterfaceC56093Rvi interfaceC56093Rvi = this._property;
        AbstractC111145Jc abstractC111145Jc = this._valueTypeSerializer;
        JsonSerializer jsonSerializer = this._valueSerializer;
        QY7 qy7 = this._unwrapper;
        return z2 ? new GuavaOptionalSerializer(interfaceC56093Rvi, jsonSerializer, abstractC111145Jc, this, qy7, obj, z) : new AtomicReferenceSerializer(interfaceC56093Rvi, jsonSerializer, abstractC111145Jc, this, qy7, obj, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cd  */
    @Override // p000X.InterfaceC55745Rnp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonSerializer AJt(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo) throws C4R5 {
        JsonSerializer jsonSerializerA0J;
        AbstractC65042x3 abstractC65042x3Ayn;
        C38661ln c38661lnAUX;
        EnumC38671lo enumC38671lo;
        Object objA07;
        Object objA0c;
        AbstractC111145Jc abstractC111145JcA04 = this._valueTypeSerializer;
        if (abstractC111145JcA04 != null) {
            abstractC111145JcA04 = abstractC111145JcA04.A04(interfaceC56093Rvi);
        }
        if (interfaceC56093Rvi != null) {
            AbstractC65042x3 abstractC65042x3Ayn2 = interfaceC56093Rvi.Ayn();
            AbstractC72713Vx abstractC72713VxA02 = abstractC90784Lo._config.A02();
            if (abstractC65042x3Ayn2 == null || (objA0c = abstractC72713VxA02.A0c(abstractC65042x3Ayn2)) == null || (jsonSerializerA0J = abstractC90784Lo.A0Q(abstractC65042x3Ayn2, objA0c)) == null) {
                jsonSerializerA0J = this._valueSerializer;
                if (jsonSerializerA0J == null) {
                    AbstractC38111ku abstractC38111ku = this._referredType;
                    Class cls = abstractC38111ku._class;
                    if (cls != Object.class) {
                        if (Modifier.isFinal(cls.getModifiers()) || abstractC38111ku._asStatic) {
                            jsonSerializerA0J = abstractC90784Lo.A0H(interfaceC56093Rvi, this._referredType);
                        } else {
                            AbstractC72713Vx abstractC72713VxA022 = abstractC90784Lo._config.A02();
                            if (abstractC72713VxA022 != null && interfaceC56093Rvi != null && (abstractC65042x3Ayn = interfaceC56093Rvi.Ayn()) != null) {
                                EnumC680138c enumC680138cA0K = abstractC72713VxA022.A0K(abstractC65042x3Ayn);
                                if (enumC680138cA0K != EnumC680138c.STATIC) {
                                    if (enumC680138cA0K != EnumC680138c.DYNAMIC) {
                                    }
                                }
                            } else if (abstractC90784Lo._config.A09(EnumC38841m5.A0V)) {
                            }
                        }
                    }
                } else {
                    jsonSerializerA0J = abstractC90784Lo.A0J(interfaceC56093Rvi, jsonSerializerA0J);
                }
            }
        }
        JsonSerializer jsonSerializerA0H = A0H(interfaceC56093Rvi, jsonSerializerA0J, abstractC90784Lo);
        ReferenceTypeSerializer referenceTypeSerializerA0J = (this._property == interfaceC56093Rvi && this._valueTypeSerializer == abstractC111145JcA04 && this._valueSerializer == jsonSerializerA0H) ? this : A0J(interfaceC56093Rvi, jsonSerializerA0H, abstractC111145JcA04, this._unwrapper);
        if (interfaceC56093Rvi != null && (c38661lnAUX = interfaceC56093Rvi.AUX(abstractC90784Lo._config, this._handledType)) != null && (enumC38671lo = c38661lnAUX._contentInclusion) != EnumC38671lo.USE_DEFAULTS) {
            int iOrdinal = enumC38671lo.ordinal();
            boolean zA0b = true;
            if (iOrdinal != 4) {
                objA07 = null;
                if (iOrdinal != 2) {
                    if (iOrdinal == 3) {
                        objA07 = A01;
                    } else if (iOrdinal == 5) {
                        objA07 = abstractC90784Lo.A0V(c38661lnAUX._contentFilter);
                        if (objA07 != null) {
                            zA0b = abstractC90784Lo.A0b(objA07);
                        }
                    } else if (iOrdinal != 1) {
                        zA0b = false;
                    }
                } else if (this._referredType.A0A()) {
                }
            } else {
                objA07 = JsonSerializer.A07(this._referredType);
            }
            if (this._suppressableValue != objA07 || this._suppressNulls != zA0b) {
                return referenceTypeSerializerA0J.A0K(objA07, zA0b);
            }
        }
        return referenceTypeSerializerA0J;
    }

    public ReferenceTypeSerializer(JsonSerializer jsonSerializer, AbstractC111145Jc abstractC111145Jc, AnonymousClass372 anonymousClass372) {
        super(anonymousClass372);
        this._referredType = anonymousClass372._referencedType;
        this._property = null;
        this._valueTypeSerializer = abstractC111145Jc;
        this._valueSerializer = jsonSerializer;
        this._unwrapper = null;
        this._suppressableValue = null;
        this._suppressNulls = false;
        this.A00 = C51889PKs.A00;
    }
}
