package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.impl.StringArraySerializer;
import p000X.AbstractC111145Jc;
import p000X.AbstractC38111ku;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC57752iI;
import p000X.AbstractC65042x3;
import p000X.AbstractC72713Vx;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass588;
import p000X.C38101kt;
import p000X.C38801m1;
import p000X.C38991mN;
import p000X.C4MK;
import p000X.C4UL;
import p000X.C51889PKs;
import p000X.EnumC39391nP;
import p000X.InterfaceC55745Rnp;
import p000X.InterfaceC56093Rvi;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class ArraySerializerBase extends ContainerSerializer implements InterfaceC55745Rnp {
    public final InterfaceC56093Rvi _property;
    public final Boolean _unwrapSingle;

    public ArraySerializerBase(Class cls) {
        super(cls);
        this._property = null;
        this._unwrapSingle = null;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public final void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) throws Throwable {
        C4UL c4ulA06 = JsonSerializer.A06(c4mk, EnumC39391nP.A05, abstractC111145Jc, obj);
        c4mk.A11(obj);
        if (this instanceof StdArraySerializers$IntArraySerializer) {
            for (int i : (int[]) obj) {
                c4mk.A0q(i);
            }
        } else if (this instanceof StdArraySerializers$ShortArraySerializer) {
            for (short s : (short[]) obj) {
                c4mk.A0q(s);
            }
        } else if (this instanceof StdArraySerializers$LongArraySerializer) {
            for (long j : (long[]) obj) {
                c4mk.A0u(j);
            }
        } else if (this instanceof StdArraySerializers$FloatArraySerializer) {
            for (float f : (float[]) obj) {
                c4mk.A0p(f);
            }
        } else if (this instanceof StdArraySerializers$DoubleArraySerializer) {
            for (double d : (double[]) obj) {
                c4mk.A0o(d);
            }
        } else if (this instanceof StdArraySerializers$BooleanArraySerializer) {
            for (boolean z : (boolean[]) obj) {
                c4mk.A1D(z);
            }
        } else if (this instanceof ObjectArraySerializer) {
            ObjectArraySerializer.A00(c4mk, abstractC90784Lo, (ObjectArraySerializer) this, (Object[]) obj);
        } else {
            StringArraySerializer.A00(c4mk, abstractC90784Lo, (StringArraySerializer) this, (String[]) obj);
        }
        abstractC111145Jc.A02(c4mk, c4ulA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d6  */
    @Override // p000X.InterfaceC55745Rnp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonSerializer AJt(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo) {
        JsonSerializer jsonSerializerA0Q;
        Object objA0c;
        JsonSerializer jsonSerializerA0Q2;
        AbstractC38111ku abstractC38111ku;
        Object objA0c2;
        if (this instanceof ObjectArraySerializer) {
            ObjectArraySerializer objectArraySerializer = (ObjectArraySerializer) this;
            AbstractC111145Jc abstractC111145JcA04 = objectArraySerializer._valueTypeSerializer;
            if (abstractC111145JcA04 != null) {
                abstractC111145JcA04 = abstractC111145JcA04.A04(interfaceC56093Rvi);
            }
            if (interfaceC56093Rvi != null) {
                AbstractC65042x3 abstractC65042x3Ayn = interfaceC56093Rvi.Ayn();
                jsonSerializerA0Q2 = (abstractC65042x3Ayn == null || (objA0c2 = abstractC90784Lo._config.A02().A0c(abstractC65042x3Ayn)) == null) ? null : abstractC90784Lo.A0Q(abstractC65042x3Ayn, objA0c2);
            }
            C38801m1 c38801m1A02 = StdSerializer.A02(interfaceC56093Rvi, abstractC90784Lo, objectArraySerializer._handledType);
            Boolean boolA01 = c38801m1A02 != null ? c38801m1A02.A01(AnonymousClass588.A04) : null;
            if (jsonSerializerA0Q2 == null) {
                jsonSerializerA0Q2 = objectArraySerializer._elementSerializer;
            }
            JsonSerializer jsonSerializerA0H = objectArraySerializer.A0H(interfaceC56093Rvi, jsonSerializerA0Q2, abstractC90784Lo);
            if (jsonSerializerA0H == null && (abstractC38111ku = objectArraySerializer._elementType) != null && objectArraySerializer._staticTyping && abstractC38111ku._class != Object.class) {
                jsonSerializerA0H = abstractC90784Lo.A0F(interfaceC56093Rvi, abstractC38111ku);
            }
            if (objectArraySerializer._property == interfaceC56093Rvi && jsonSerializerA0H == objectArraySerializer._elementSerializer && objectArraySerializer._valueTypeSerializer == abstractC111145JcA04 && AbstractC57752iI.A00(objectArraySerializer._unwrapSingle, boolA01)) {
                return objectArraySerializer;
            }
            ObjectArraySerializer objectArraySerializer2 = new ObjectArraySerializer(interfaceC56093Rvi, objectArraySerializer, boolA01);
            objectArraySerializer2._elementType = objectArraySerializer._elementType;
            objectArraySerializer2._valueTypeSerializer = abstractC111145JcA04;
            objectArraySerializer2._staticTyping = objectArraySerializer._staticTyping;
            objectArraySerializer2._dynamicSerializers = C51889PKs.A00;
            objectArraySerializer2._elementSerializer = jsonSerializerA0H;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return objectArraySerializer2;
        }
        if (this instanceof StringArraySerializer) {
            StringArraySerializer stringArraySerializer = (StringArraySerializer) this;
            if (interfaceC56093Rvi != null) {
                AbstractC72713Vx abstractC72713VxA02 = abstractC90784Lo._config.A02();
                AbstractC65042x3 abstractC65042x3Ayn2 = interfaceC56093Rvi.Ayn();
                jsonSerializerA0Q = (abstractC65042x3Ayn2 == null || (objA0c = abstractC72713VxA02.A0c(abstractC65042x3Ayn2)) == null) ? null : abstractC90784Lo.A0Q(abstractC65042x3Ayn2, objA0c);
            }
            AnonymousClass588 anonymousClass588 = AnonymousClass588.A04;
            C38801m1 c38801m1A022 = StdSerializer.A02(interfaceC56093Rvi, abstractC90784Lo, String[].class);
            Boolean boolA012 = c38801m1A022 != null ? c38801m1A022.A01(anonymousClass588) : null;
            if (jsonSerializerA0Q == null) {
                jsonSerializerA0Q = stringArraySerializer._elementSerializer;
            }
            JsonSerializer jsonSerializerA0H2 = stringArraySerializer.A0H(interfaceC56093Rvi, jsonSerializerA0Q, abstractC90784Lo);
            if (jsonSerializerA0H2 == null) {
                jsonSerializerA0H2 = abstractC90784Lo.A0L(interfaceC56093Rvi, String.class);
            }
            JsonSerializer jsonSerializer = C38991mN.A0N(jsonSerializerA0H2) ? null : jsonSerializerA0H2;
            if (jsonSerializer == stringArraySerializer._elementSerializer && AbstractC57752iI.A00(boolA012, stringArraySerializer._unwrapSingle)) {
                return stringArraySerializer;
            }
            StringArraySerializer stringArraySerializer2 = new StringArraySerializer(interfaceC56093Rvi, stringArraySerializer, boolA012);
            stringArraySerializer2._elementSerializer = jsonSerializer;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return stringArraySerializer2;
        }
        if (interfaceC56093Rvi != null) {
            Boolean boolA013 = interfaceC56093Rvi.AUW(abstractC90784Lo._config, this._handledType).A01(AnonymousClass588.A04);
            if (!AbstractC57752iI.A00(boolA013, this._unwrapSingle)) {
                if (this instanceof StdArraySerializers$IntArraySerializer) {
                    return new ArraySerializerBase(interfaceC56093Rvi, this, boolA013) { // from class: com.fasterxml.jackson.databind.ser.std.StdArraySerializers$IntArraySerializer
                        public static final AbstractC38111ku A00 = C38101kt.A08.A0E(Integer.TYPE);

                        @Override // com.fasterxml.jackson.databind.JsonSerializer
                        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo2, Object obj) {
                            int[] iArr = (int[]) obj;
                            int length = iArr.length;
                            if (length == 1) {
                                Boolean bool = this._unwrapSingle;
                                if (bool == null ? JsonSerializer.A08(abstractC90784Lo2) : bool.booleanValue()) {
                                    c4mk.A0q(AbstractC50863Ofy.A0G(iArr));
                                    return;
                                }
                            }
                            c4mk.A1H(iArr, length);
                        }

                        @Override // com.fasterxml.jackson.databind.JsonSerializer
                        public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo2, Object obj) {
                            return ((int[]) obj).length == 0;
                        }
                    };
                }
                if (this instanceof StdArraySerializers$ShortArraySerializer) {
                    return new StdArraySerializers$TypedPrimitiveArraySerializer(interfaceC56093Rvi, this, boolA013) { // from class: com.fasterxml.jackson.databind.ser.std.StdArraySerializers$ShortArraySerializer
                        public static final AbstractC38111ku A00 = C38101kt.A08.A0E(Short.TYPE);

                        @Override // com.fasterxml.jackson.databind.JsonSerializer
                        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo2, Object obj) {
                            short[] sArr = (short[]) obj;
                            int length = sArr.length;
                            if (length == 1) {
                                Boolean bool = this._unwrapSingle;
                                if (bool == null ? JsonSerializer.A08(abstractC90784Lo2) : bool.booleanValue()) {
                                    c4mk.A0q(sArr[0]);
                                    return;
                                }
                            }
                            c4mk.A14(sArr, length);
                            for (short s : sArr) {
                                c4mk.A0q(s);
                            }
                            c4mk.A0i();
                        }

                        @Override // com.fasterxml.jackson.databind.JsonSerializer
                        public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo2, Object obj) {
                            return ((short[]) obj).length == 0;
                        }
                    };
                }
                if (this instanceof StdArraySerializers$LongArraySerializer) {
                    return new StdArraySerializers$TypedPrimitiveArraySerializer(interfaceC56093Rvi, this, boolA013) { // from class: com.fasterxml.jackson.databind.ser.std.StdArraySerializers$LongArraySerializer
                        public static final AbstractC38111ku A00 = C38101kt.A08.A0E(Long.TYPE);

                        @Override // com.fasterxml.jackson.databind.JsonSerializer
                        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo2, Object obj) {
                            long[] jArr = (long[]) obj;
                            int length = jArr.length;
                            if (length == 1) {
                                Boolean bool = this._unwrapSingle;
                                if (bool == null ? JsonSerializer.A08(abstractC90784Lo2) : bool.booleanValue()) {
                                    c4mk.A0u(jArr[0]);
                                    return;
                                }
                            }
                            c4mk.A1I(jArr, length);
                        }

                        @Override // com.fasterxml.jackson.databind.JsonSerializer
                        public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo2, Object obj) {
                            return ((long[]) obj).length == 0;
                        }
                    };
                }
                if (this instanceof StdArraySerializers$FloatArraySerializer) {
                    return new StdArraySerializers$TypedPrimitiveArraySerializer(interfaceC56093Rvi, this, boolA013) { // from class: com.fasterxml.jackson.databind.ser.std.StdArraySerializers$FloatArraySerializer
                        public static final AbstractC38111ku A00 = C38101kt.A08.A0E(Float.TYPE);

                        @Override // com.fasterxml.jackson.databind.JsonSerializer
                        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo2, Object obj) {
                            float[] fArr = (float[]) obj;
                            int length = fArr.length;
                            if (length == 1) {
                                Boolean bool = this._unwrapSingle;
                                if (bool == null ? JsonSerializer.A08(abstractC90784Lo2) : bool.booleanValue()) {
                                    c4mk.A0p(fArr[0]);
                                    return;
                                }
                            }
                            c4mk.A14(fArr, length);
                            for (float f : fArr) {
                                c4mk.A0p(f);
                            }
                            c4mk.A0i();
                        }

                        @Override // com.fasterxml.jackson.databind.JsonSerializer
                        public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo2, Object obj) {
                            return ((float[]) obj).length == 0;
                        }
                    };
                }
                if (this instanceof StdArraySerializers$DoubleArraySerializer) {
                    return new ArraySerializerBase(interfaceC56093Rvi, this, boolA013) { // from class: com.fasterxml.jackson.databind.ser.std.StdArraySerializers$DoubleArraySerializer
                        public static final AbstractC38111ku A00 = C38101kt.A08.A0E(Double.TYPE);

                        @Override // com.fasterxml.jackson.databind.JsonSerializer
                        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo2, Object obj) {
                            double[] dArr = (double[]) obj;
                            int length = dArr.length;
                            if (length == 1) {
                                Boolean bool = this._unwrapSingle;
                                if (bool == null ? JsonSerializer.A08(abstractC90784Lo2) : bool.booleanValue()) {
                                    c4mk.A0o(dArr[0]);
                                    return;
                                }
                            }
                            c4mk.A1G(dArr, length);
                        }

                        @Override // com.fasterxml.jackson.databind.JsonSerializer
                        public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo2, Object obj) {
                            return ((double[]) obj).length == 0;
                        }
                    };
                }
                if (this instanceof StdArraySerializers$BooleanArraySerializer) {
                    return new ArraySerializerBase(interfaceC56093Rvi, this, boolA013) { // from class: com.fasterxml.jackson.databind.ser.std.StdArraySerializers$BooleanArraySerializer
                        public static final AbstractC38111ku A00 = C38101kt.A08.A0E(Boolean.class);

                        @Override // com.fasterxml.jackson.databind.JsonSerializer
                        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo2, Object obj) {
                            boolean[] zArr = (boolean[]) obj;
                            int length = zArr.length;
                            if (length == 1) {
                                Boolean bool = this._unwrapSingle;
                                if (bool == null ? JsonSerializer.A08(abstractC90784Lo2) : bool.booleanValue()) {
                                    c4mk.A1D(zArr[0]);
                                    return;
                                }
                            }
                            c4mk.A14(zArr, length);
                            for (boolean z : zArr) {
                                c4mk.A1D(z);
                            }
                            c4mk.A0i();
                        }

                        @Override // com.fasterxml.jackson.databind.JsonSerializer
                        public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo2, Object obj) {
                            return ((boolean[]) obj).length == 0;
                        }
                    };
                }
                StringArraySerializer stringArraySerializer3 = (StringArraySerializer) this;
                JsonSerializer jsonSerializer2 = stringArraySerializer3._elementSerializer;
                StringArraySerializer stringArraySerializer4 = new StringArraySerializer(interfaceC56093Rvi, stringArraySerializer3, boolA013);
                stringArraySerializer4._elementSerializer = jsonSerializer2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return stringArraySerializer4;
            }
        }
        return this;
    }

    public ArraySerializerBase(InterfaceC56093Rvi interfaceC56093Rvi, ArraySerializerBase this, Boolean boolA013) {
        super(this._handledType, false);
        this._property = interfaceC56093Rvi;
        this._unwrapSingle = boolA013;
    }
}
