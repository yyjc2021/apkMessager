package p000X;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ser.std.ArraySerializerBase;
import com.fasterxml.jackson.databind.ser.std.ByteArraySerializer;
import com.fasterxml.jackson.databind.ser.std.StdArraySerializers$TypedPrimitiveArraySerializer;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.io.IOException;
import java.util.HashMap;
import p000X.AbstractC111145Jc;
import p000X.AbstractC38111ku;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC90784Lo;
import p000X.C38101kt;
import p000X.C4MK;
import p000X.C4UL;
import p000X.EnumC38901mB;
import p000X.EnumC39391nP;

/* renamed from: X.QUl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53641QUl {
    public static final HashMap A00;

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        A00 = mapA0w;
        mapA0w.put(boolean[].class.getName(), new ArraySerializerBase() { // from class: com.fasterxml.jackson.databind.ser.std.StdArraySerializers$BooleanArraySerializer
            public static final AbstractC38111ku A00 = C38101kt.A08.A0E(Boolean.class);

            @Override // com.fasterxml.jackson.databind.JsonSerializer
            public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
                boolean[] zArr = (boolean[]) obj;
                int length = zArr.length;
                if (length == 1) {
                    Boolean bool = this._unwrapSingle;
                    if (bool == null ? JsonSerializer.A08(abstractC90784Lo) : bool.booleanValue()) {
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
            public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
                return ((boolean[]) obj).length == 0;
            }
        });
        mapA0w.put(byte[].class.getName(), new ByteArraySerializer());
        mapA0w.put(char[].class.getName(), new StdSerializer() { // from class: com.fasterxml.jackson.databind.ser.std.StdArraySerializers$CharArraySerializer
            @Override // com.fasterxml.jackson.databind.JsonSerializer
            public /* bridge */ /* synthetic */ void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) throws IOException {
                C4UL c4ulA06;
                char[] cArr = (char[]) obj;
                if (abstractC90784Lo._config.A0I(EnumC38901mB.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS)) {
                    c4ulA06 = JsonSerializer.A06(c4mk, EnumC39391nP.A05, abstractC111145Jc, cArr);
                    int length = cArr.length;
                    for (int i = 0; i < length; i++) {
                        c4mk.A1F(cArr, i, 1);
                    }
                } else {
                    c4ulA06 = JsonSerializer.A06(c4mk, EnumC39391nP.A0C, abstractC111145Jc, cArr);
                    c4mk.A1F(cArr, 0, cArr.length);
                }
                abstractC111145Jc.A02(c4mk, c4ulA06);
            }

            @Override // com.fasterxml.jackson.databind.JsonSerializer
            public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws IOException {
                char[] cArr = (char[]) obj;
                if (!abstractC90784Lo._config.A0I(EnumC38901mB.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS)) {
                    c4mk.A1F(cArr, 0, cArr.length);
                    return;
                }
                int length = cArr.length;
                c4mk.A14(cArr, length);
                for (int i = 0; i < length; i++) {
                    c4mk.A1F(cArr, i, 1);
                }
                c4mk.A0i();
            }

            @Override // com.fasterxml.jackson.databind.JsonSerializer
            public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
                return ((char[]) obj).length == 0;
            }
        });
        mapA0w.put(short[].class.getName(), new StdArraySerializers$TypedPrimitiveArraySerializer() { // from class: com.fasterxml.jackson.databind.ser.std.StdArraySerializers$ShortArraySerializer
            public static final AbstractC38111ku A00 = C38101kt.A08.A0E(Short.TYPE);

            @Override // com.fasterxml.jackson.databind.JsonSerializer
            public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
                short[] sArr = (short[]) obj;
                int length = sArr.length;
                if (length == 1) {
                    Boolean bool = this._unwrapSingle;
                    if (bool == null ? JsonSerializer.A08(abstractC90784Lo) : bool.booleanValue()) {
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
            public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
                return ((short[]) obj).length == 0;
            }
        });
        mapA0w.put(int[].class.getName(), new ArraySerializerBase() { // from class: com.fasterxml.jackson.databind.ser.std.StdArraySerializers$IntArraySerializer
            public static final AbstractC38111ku A00 = C38101kt.A08.A0E(Integer.TYPE);

            @Override // com.fasterxml.jackson.databind.JsonSerializer
            public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
                int[] iArr = (int[]) obj;
                int length = iArr.length;
                if (length == 1) {
                    Boolean bool = this._unwrapSingle;
                    if (bool == null ? JsonSerializer.A08(abstractC90784Lo) : bool.booleanValue()) {
                        c4mk.A0q(AbstractC50863Ofy.A0G(iArr));
                        return;
                    }
                }
                c4mk.A1H(iArr, length);
            }

            @Override // com.fasterxml.jackson.databind.JsonSerializer
            public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
                return ((int[]) obj).length == 0;
            }
        });
        mapA0w.put(long[].class.getName(), new StdArraySerializers$TypedPrimitiveArraySerializer() { // from class: com.fasterxml.jackson.databind.ser.std.StdArraySerializers$LongArraySerializer
            public static final AbstractC38111ku A00 = C38101kt.A08.A0E(Long.TYPE);

            @Override // com.fasterxml.jackson.databind.JsonSerializer
            public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
                long[] jArr = (long[]) obj;
                int length = jArr.length;
                if (length == 1) {
                    Boolean bool = this._unwrapSingle;
                    if (bool == null ? JsonSerializer.A08(abstractC90784Lo) : bool.booleanValue()) {
                        c4mk.A0u(jArr[0]);
                        return;
                    }
                }
                c4mk.A1I(jArr, length);
            }

            @Override // com.fasterxml.jackson.databind.JsonSerializer
            public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
                return ((long[]) obj).length == 0;
            }
        });
        mapA0w.put(float[].class.getName(), new StdArraySerializers$TypedPrimitiveArraySerializer() { // from class: com.fasterxml.jackson.databind.ser.std.StdArraySerializers$FloatArraySerializer
            public static final AbstractC38111ku A00 = C38101kt.A08.A0E(Float.TYPE);

            @Override // com.fasterxml.jackson.databind.JsonSerializer
            public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
                float[] fArr = (float[]) obj;
                int length = fArr.length;
                if (length == 1) {
                    Boolean bool = this._unwrapSingle;
                    if (bool == null ? JsonSerializer.A08(abstractC90784Lo) : bool.booleanValue()) {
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
            public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
                return ((float[]) obj).length == 0;
            }
        });
        mapA0w.put(double[].class.getName(), new ArraySerializerBase() { // from class: com.fasterxml.jackson.databind.ser.std.StdArraySerializers$DoubleArraySerializer
            public static final AbstractC38111ku A00 = C38101kt.A08.A0E(Double.TYPE);

            @Override // com.fasterxml.jackson.databind.JsonSerializer
            public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
                double[] dArr = (double[]) obj;
                int length = dArr.length;
                if (length == 1) {
                    Boolean bool = this._unwrapSingle;
                    if (bool == null ? JsonSerializer.A08(abstractC90784Lo) : bool.booleanValue()) {
                        c4mk.A0o(dArr[0]);
                        return;
                    }
                }
                c4mk.A1G(dArr, length);
            }

            @Override // com.fasterxml.jackson.databind.JsonSerializer
            public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
                return ((double[]) obj).length == 0;
            }
        });
    }
}
