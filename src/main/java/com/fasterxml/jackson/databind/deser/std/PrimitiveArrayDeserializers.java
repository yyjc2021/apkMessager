package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import java.lang.reflect.Array;
import java.util.Arrays;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import p000X.AbstractC38111ku;
import p000X.AbstractC51869P7k;
import p000X.AbstractC57752iI;
import p000X.AbstractC78133k5;
import p000X.AbstractC79493mh;
import p000X.AbstractC83623uT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass588;
import p000X.C0RU;
import p000X.C38291lC;
import p000X.C38921mD;
import p000X.C38981mM;
import p000X.C39201n4;
import p000X.C4MV;
import p000X.C4R4;
import p000X.C79333mP;
import p000X.C83723uf;
import p000X.EnumC38691lq;
import p000X.EnumC38931mE;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.EnumC83733ug;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC882849j;
import p000X.InterfaceC89324Ep;
import p000X.PLc;
import p000X.PLd;
import p000X.PLe;
import p000X.PLf;
import p000X.PLg;
import p000X.PLh;
import p000X.PLi;
import p000X.RDE;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class PrimitiveArrayDeserializers extends StdDeserializer implements InterfaceC882849j {
    public transient Object A00;
    public final InterfaceC89324Ep _nuller;
    public final Boolean _unwrapSingle;

    @JacksonStdImpl
    public final class BooleanDeser extends PrimitiveArrayDeserializers {
        public static final long serialVersionUID = 1;

        public BooleanDeser() {
            super(boolean[].class);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* renamed from: A00, reason: merged with bridge method [inline-methods] */
        public boolean[] A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C79333mP {
            Object objA02;
            boolean zA12;
            int i;
            if (abstractC78133k5.A1W()) {
                C39201n4 c39201n4A0S = c4mv.A0S();
                PLc pLc = c39201n4A0S.A00;
                if (pLc == null) {
                    pLc = new PLc();
                    c39201n4A0S.A00 = pLc;
                }
                boolean[] zArr = (boolean[]) pLc.A00();
                int i2 = 0;
                while (true) {
                    try {
                        EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                        if (enumC39391nPA22 == EnumC39391nP.A01) {
                            break;
                        }
                        try {
                            if (enumC39391nPA22 == EnumC39391nP.A0D) {
                                zA12 = true;
                            } else {
                                if (enumC39391nPA22 != EnumC39391nP.A08) {
                                    if (enumC39391nPA22 == EnumC39391nP.A09) {
                                        InterfaceC89324Ep interfaceC89324Ep = this._nuller;
                                        if (interfaceC89324Ep != null) {
                                            interfaceC89324Ep.B2d(c4mv);
                                        } else {
                                            A10(c4mv);
                                        }
                                    } else {
                                        zA12 = A12(abstractC78133k5, c4mv);
                                    }
                                }
                                zA12 = false;
                            }
                            zArr[i2] = zA12;
                            i2 = i;
                        } catch (Exception e) {
                            e = e;
                            i2 = i;
                            throw C79333mP.A03(zArr, e, pLc.A00 + i2);
                        }
                        if (i2 >= zArr.length) {
                            zArr = (boolean[]) pLc.A03(zArr, i2);
                            i2 = 0;
                        }
                        i = i2 + 1;
                    } catch (Exception e2) {
                        e = e2;
                    }
                }
                objA02 = pLc.A02(zArr, i2);
            } else {
                objA02 = A17(abstractC78133k5, c4mv);
            }
            return (boolean[]) objA02;
        }
    }

    @JacksonStdImpl
    public final class ByteDeser extends PrimitiveArrayDeserializers {
        public static final long serialVersionUID = 1;

        public ByteDeser() {
            super(byte[].class);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v3, types: [byte[]] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* renamed from: A00, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public byte[] A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C79333mP {
            Object objA02;
            byte bA11;
            int i;
            EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
            int iA29 = 0;
            if (enumC39391nPA2C == EnumC39391nP.A0C) {
                try {
                    iA29 = abstractC78133k5.A29(c4mv._config._base._defaultBase64);
                    return iA29;
                } catch (AbstractC79493mh | AbstractC51869P7k e) {
                    String strA05 = e.A05();
                    if (strA05.contains("base64")) {
                        c4mv.A0m(byte[].class, abstractC78133k5.A24(), strA05, new Object[iA29]);
                        throw C0RU.createAndThrow();
                    }
                }
            }
            if (enumC39391nPA2C == EnumC39391nP.A07) {
                Object objA1o = abstractC78133k5.A1o();
                if (objA1o == null) {
                    return null;
                }
                if (objA1o instanceof byte[]) {
                    objA02 = (byte[]) objA1o;
                }
            } else if (abstractC78133k5.A1W()) {
                C39201n4 c39201n4A0S = c4mv.A0S();
                PLd pLd = c39201n4A0S.A01;
                if (pLd == null) {
                    pLd = new PLd();
                    c39201n4A0S.A01 = pLd;
                }
                byte[] bArr = (byte[]) pLd.A00();
                int i2 = 0;
                while (true) {
                    try {
                        EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                        if (enumC39391nPA22 == EnumC39391nP.A01) {
                            break;
                        }
                        try {
                            if (enumC39391nPA22 == EnumC39391nP.A0B) {
                                bA11 = abstractC78133k5.A11();
                            } else if (enumC39391nPA22 == EnumC39391nP.A09) {
                                InterfaceC89324Ep interfaceC89324Ep = this._nuller;
                                if (interfaceC89324Ep != null) {
                                    interfaceC89324Ep.B2d(c4mv);
                                } else {
                                    A10(c4mv);
                                    bA11 = 0;
                                }
                            } else {
                                bA11 = A0Z(abstractC78133k5, c4mv);
                            }
                            bArr[i2] = bA11;
                            i2 = i;
                        } catch (Exception e2) {
                            e = e2;
                            i2 = i;
                            throw C79333mP.A03(bArr, e, pLd.A00 + i2);
                        }
                        if (i2 >= bArr.length) {
                            bArr = (byte[]) pLd.A03(bArr, i2);
                            i2 = 0;
                        }
                        i = i2 + 1;
                    } catch (Exception e3) {
                        e = e3;
                    }
                }
                objA02 = pLd.A02(bArr, i2);
            } else {
                objA02 = A17(abstractC78133k5, c4mv);
            }
            return (byte[]) objA02;
        }
    }

    @JacksonStdImpl
    /* loaded from: classes3.dex */
    public final class CharDeser extends PrimitiveArrayDeserializers {
        public static final long serialVersionUID = 1;

        public CharDeser() {
            super(char[].class);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* renamed from: A00, reason: merged with bridge method [inline-methods] */
        public char[] A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
            Class cls;
            String strA06;
            String strA24;
            EnumC39391nP enumC39391nP = EnumC39391nP.A0C;
            if (abstractC78133k5.A1b(enumC39391nP)) {
                char[] cArrA2A = abstractC78133k5.A2A();
                int iA1x = abstractC78133k5.A1x();
                int iA1w = abstractC78133k5.A1w();
                char[] cArr = new char[iA1w];
                System.arraycopy(cArrA2A, iA1x, cArr, 0, iA1w);
                return cArr;
            }
            if (abstractC78133k5.A1W()) {
                StringBuilder sbA0l = AnonymousClass001.A0l(64);
                while (true) {
                    EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                    if (enumC39391nPA22 == EnumC39391nP.A01) {
                        strA06 = sbA0l.toString();
                        break;
                    }
                    if (enumC39391nPA22 != enumC39391nP) {
                        if (enumC39391nPA22 != EnumC39391nP.A09) {
                            cls = Character.TYPE;
                            break;
                        }
                        InterfaceC89324Ep interfaceC89324Ep = this._nuller;
                        if (interfaceC89324Ep != null) {
                            interfaceC89324Ep.B2d(c4mv);
                        } else {
                            A10(c4mv);
                            strA24 = WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR;
                        }
                    } else {
                        strA24 = abstractC78133k5.A24();
                    }
                    int length = strA24.length();
                    if (length != 1) {
                        c4mv.A0e(this, "Cannot convert a JSON String of length %d into a char element of char array", AnonymousClass001.A1Z(length));
                        break;
                    }
                    sbA0l.append(strA24.charAt(0));
                }
                c4mv.A0Y(abstractC78133k5, cls);
            } else {
                if (abstractC78133k5.A1b(EnumC39391nP.A07)) {
                    Object objA1o = abstractC78133k5.A1o();
                    if (objA1o == null) {
                        return null;
                    }
                    if (objA1o instanceof char[]) {
                        return (char[]) objA1o;
                    }
                    if (objA1o instanceof String) {
                        strA06 = (String) objA1o;
                    } else if (objA1o instanceof byte[]) {
                        strA06 = C38291lC.A01.A06((byte[]) objA1o);
                    }
                    return strA06.toCharArray();
                }
                cls = this._valueClass;
                c4mv.A0Y(abstractC78133k5, cls);
            }
            throw C0RU.createAndThrow();
        }

        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        public PrimitiveArrayDeserializers A14(InterfaceC89324Ep interfaceC89324Ep, Boolean bool) {
            return this;
        }

        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        public /* bridge */ /* synthetic */ Object A15() {
            return new char[0];
        }

        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        public /* bridge */ /* synthetic */ Object A16(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
            c4mv.A0Y(abstractC78133k5, this._valueClass);
            throw C0RU.createAndThrow();
        }

        @Override // com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers
        public /* bridge */ /* synthetic */ Object A18(Object obj, Object obj2) {
            char[] cArr = (char[]) obj;
            char[] cArr2 = (char[]) obj2;
            int length = cArr.length;
            int length2 = cArr2.length;
            char[] cArrCopyOf = Arrays.copyOf(cArr, length + length2);
            System.arraycopy(cArr2, 0, cArrCopyOf, length, length2);
            return cArrCopyOf;
        }
    }

    @JacksonStdImpl
    public final class DoubleDeser extends PrimitiveArrayDeserializers {
        public static final long serialVersionUID = 1;

        public DoubleDeser() {
            super(double[].class);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* renamed from: A00, reason: merged with bridge method [inline-methods] */
        public double[] A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C79333mP {
            Object objA02;
            InterfaceC89324Ep interfaceC89324Ep;
            if (abstractC78133k5.A1W()) {
                C39201n4 c39201n4A0S = c4mv.A0S();
                PLe pLe = c39201n4A0S.A02;
                if (pLe == null) {
                    pLe = new PLe();
                    c39201n4A0S.A02 = pLe;
                }
                double[] dArr = (double[]) pLe.A00();
                int i = 0;
                while (true) {
                    try {
                        EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                        if (enumC39391nPA22 == EnumC39391nP.A01) {
                            break;
                        }
                        if (enumC39391nPA22 != EnumC39391nP.A09 || (interfaceC89324Ep = this._nuller) == null) {
                            double dA0a = A0a(abstractC78133k5, c4mv);
                            if (i >= dArr.length) {
                                dArr = (double[]) pLe.A03(dArr, i);
                                i = 0;
                            }
                            int i2 = i + 1;
                            try {
                                dArr[i] = dA0a;
                                i = i2;
                            } catch (Exception e) {
                                e = e;
                                i = i2;
                                throw C79333mP.A03(dArr, e, pLe.A00 + i);
                            }
                        } else {
                            interfaceC89324Ep.B2d(c4mv);
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                }
                objA02 = pLe.A02(dArr, i);
            } else {
                objA02 = A17(abstractC78133k5, c4mv);
            }
            return (double[]) objA02;
        }
    }

    @JacksonStdImpl
    public final class FloatDeser extends PrimitiveArrayDeserializers {
        public static final long serialVersionUID = 1;

        public FloatDeser() {
            super(float[].class);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* renamed from: A00, reason: merged with bridge method [inline-methods] */
        public float[] A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C79333mP {
            Object objA02;
            InterfaceC89324Ep interfaceC89324Ep;
            if (abstractC78133k5.A1W()) {
                C39201n4 c39201n4A0S = c4mv.A0S();
                PLf pLf = c39201n4A0S.A03;
                if (pLf == null) {
                    pLf = new PLf();
                    c39201n4A0S.A03 = pLf;
                }
                float[] fArr = (float[]) pLf.A00();
                int i = 0;
                while (true) {
                    try {
                        EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                        if (enumC39391nPA22 == EnumC39391nP.A01) {
                            break;
                        }
                        if (enumC39391nPA22 != EnumC39391nP.A09 || (interfaceC89324Ep = this._nuller) == null) {
                            float fA0b = A0b(abstractC78133k5, c4mv);
                            if (i >= fArr.length) {
                                fArr = (float[]) pLf.A03(fArr, i);
                                i = 0;
                            }
                            int i2 = i + 1;
                            try {
                                fArr[i] = fA0b;
                                i = i2;
                            } catch (Exception e) {
                                e = e;
                                i = i2;
                                throw C79333mP.A03(fArr, e, pLf.A00 + i);
                            }
                        } else {
                            interfaceC89324Ep.B2d(c4mv);
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                }
                objA02 = pLf.A02(fArr, i);
            } else {
                objA02 = A17(abstractC78133k5, c4mv);
            }
            return (float[]) objA02;
        }
    }

    @JacksonStdImpl
    public final class IntDeser extends PrimitiveArrayDeserializers {
        public static final IntDeser A00 = new IntDeser();
        public static final long serialVersionUID = 1;

        public IntDeser() {
            super(int[].class);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* renamed from: A00, reason: merged with bridge method [inline-methods] */
        public int[] A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C79333mP {
            Object objA02;
            int iA1f;
            int i;
            if (abstractC78133k5.A1W()) {
                C39201n4 c39201n4A0S = c4mv.A0S();
                PLg pLg = c39201n4A0S.A04;
                if (pLg == null) {
                    pLg = new PLg();
                    c39201n4A0S.A04 = pLg;
                }
                int[] iArr = (int[]) pLg.A00();
                int i2 = 0;
                while (true) {
                    try {
                        EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                        if (enumC39391nPA22 == EnumC39391nP.A01) {
                            break;
                        }
                        try {
                            if (enumC39391nPA22 == EnumC39391nP.A0B) {
                                iA1f = abstractC78133k5.A1f();
                            } else if (enumC39391nPA22 == EnumC39391nP.A09) {
                                InterfaceC89324Ep interfaceC89324Ep = this._nuller;
                                if (interfaceC89324Ep != null) {
                                    interfaceC89324Ep.B2d(c4mv);
                                } else {
                                    A10(c4mv);
                                    iA1f = 0;
                                }
                            } else {
                                iA1f = A0c(abstractC78133k5, c4mv);
                            }
                            iArr[i2] = iA1f;
                            i2 = i;
                        } catch (Exception e) {
                            e = e;
                            i2 = i;
                            throw C79333mP.A03(iArr, e, pLg.A00 + i2);
                        }
                        if (i2 >= iArr.length) {
                            iArr = (int[]) pLg.A03(iArr, i2);
                            i2 = 0;
                        }
                        i = i2 + 1;
                    } catch (Exception e2) {
                        e = e2;
                    }
                }
                objA02 = pLg.A02(iArr, i2);
            } else {
                objA02 = A17(abstractC78133k5, c4mv);
            }
            return (int[]) objA02;
        }
    }

    @JacksonStdImpl
    public final class LongDeser extends PrimitiveArrayDeserializers {
        public static final LongDeser A00 = new LongDeser();
        public static final long serialVersionUID = 1;

        public LongDeser() {
            super(long[].class);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* renamed from: A00, reason: merged with bridge method [inline-methods] */
        public long[] A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C79333mP {
            Object objA02;
            long jA1g;
            int i;
            if (abstractC78133k5.A1W()) {
                C39201n4 c39201n4A0S = c4mv.A0S();
                PLh pLh = c39201n4A0S.A05;
                if (pLh == null) {
                    pLh = new PLh();
                    c39201n4A0S.A05 = pLh;
                }
                long[] jArr = (long[]) pLh.A00();
                int i2 = 0;
                while (true) {
                    try {
                        EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                        if (enumC39391nPA22 == EnumC39391nP.A01) {
                            break;
                        }
                        try {
                            if (enumC39391nPA22 == EnumC39391nP.A0B) {
                                jA1g = abstractC78133k5.A1g();
                            } else if (enumC39391nPA22 == EnumC39391nP.A09) {
                                InterfaceC89324Ep interfaceC89324Ep = this._nuller;
                                if (interfaceC89324Ep != null) {
                                    interfaceC89324Ep.B2d(c4mv);
                                } else {
                                    A10(c4mv);
                                    jA1g = 0;
                                }
                            } else {
                                jA1g = A0d(abstractC78133k5, c4mv);
                            }
                            jArr[i2] = jA1g;
                            i2 = i;
                        } catch (Exception e) {
                            e = e;
                            i2 = i;
                            throw C79333mP.A03(jArr, e, pLh.A00 + i2);
                        }
                        if (i2 >= jArr.length) {
                            jArr = (long[]) pLh.A03(jArr, i2);
                            i2 = 0;
                        }
                        i = i2 + 1;
                    } catch (Exception e2) {
                        e = e2;
                    }
                }
                objA02 = pLh.A02(jArr, i2);
            } else {
                objA02 = A17(abstractC78133k5, c4mv);
            }
            return (long[]) objA02;
        }
    }

    @JacksonStdImpl
    public final class ShortDeser extends PrimitiveArrayDeserializers {
        public static final long serialVersionUID = 1;

        public ShortDeser() {
            super(short[].class);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* renamed from: A00, reason: merged with bridge method [inline-methods] */
        public short[] A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C79333mP {
            Object objA02;
            short sA0y;
            int i;
            if (abstractC78133k5.A1W()) {
                C39201n4 c39201n4A0S = c4mv.A0S();
                PLi pLi = c39201n4A0S.A06;
                if (pLi == null) {
                    pLi = new PLi();
                    c39201n4A0S.A06 = pLi;
                }
                short[] sArr = (short[]) pLi.A00();
                int i2 = 0;
                while (true) {
                    try {
                        EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
                        if (enumC39391nPA22 == EnumC39391nP.A01) {
                            break;
                        }
                        try {
                            if (enumC39391nPA22 == EnumC39391nP.A09) {
                                InterfaceC89324Ep interfaceC89324Ep = this._nuller;
                                if (interfaceC89324Ep != null) {
                                    interfaceC89324Ep.B2d(c4mv);
                                } else {
                                    A10(c4mv);
                                    sA0y = 0;
                                }
                            } else {
                                sA0y = A0y(abstractC78133k5, c4mv);
                            }
                            sArr[i2] = sA0y;
                            i2 = i;
                        } catch (Exception e) {
                            e = e;
                            i2 = i;
                            throw C79333mP.A03(sArr, e, pLi.A00 + i2);
                        }
                        if (i2 >= sArr.length) {
                            sArr = (short[]) pLi.A03(sArr, i2);
                            i2 = 0;
                        }
                        i = i2 + 1;
                    } catch (Exception e2) {
                        e = e2;
                    }
                }
                objA02 = pLi.A02(sArr, i2);
            } else {
                objA02 = A17(abstractC78133k5, c4mv);
            }
            return (short[]) objA02;
        }
    }

    public PrimitiveArrayDeserializers(Class cls) {
        super(cls);
        this._unwrapSingle = null;
        this._nuller = null;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC83733ug A0M() {
        return EnumC83733ug.CONSTANT;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) {
        return abstractC83623uT.A06(abstractC78133k5, c4mv);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0R(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) {
        Object objA0P = A0P(abstractC78133k5, c4mv);
        return (obj == null || Array.getLength(obj) == 0) ? objA0P : A18(obj, objA0P);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0U(C4MV c4mv) {
        Object obj = this.A00;
        if (obj != null) {
            return obj;
        }
        Object objA15 = A15();
        this.A00 = objA15;
        return objA15;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return this instanceof ByteDeser ? EnumC39421nW.Binary : EnumC39421nW.Array;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean A0W(C38921mD c38921mD) {
        return Boolean.TRUE;
    }

    public PrimitiveArrayDeserializers A14(InterfaceC89324Ep interfaceC89324Ep, Boolean bool) {
        return this instanceof ShortDeser ? new ShortDeser(interfaceC89324Ep, this, bool) : this instanceof LongDeser ? new LongDeser(interfaceC89324Ep, this, bool) : this instanceof IntDeser ? new IntDeser(interfaceC89324Ep, this, bool) : this instanceof FloatDeser ? new FloatDeser(interfaceC89324Ep, this, bool) : this instanceof DoubleDeser ? new DoubleDeser(interfaceC89324Ep, this, bool) : this instanceof ByteDeser ? new ByteDeser(interfaceC89324Ep, this, bool) : new BooleanDeser(interfaceC89324Ep, this, bool);
    }

    public Object A15() {
        return this instanceof ShortDeser ? new short[0] : this instanceof LongDeser ? new long[0] : this instanceof IntDeser ? new int[0] : this instanceof FloatDeser ? new float[0] : this instanceof DoubleDeser ? new double[0] : this instanceof ByteDeser ? new byte[0] : new boolean[0];
    }

    public Object A16(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        if (this instanceof ShortDeser) {
            return new short[]{A0y(abstractC78133k5, c4mv)};
        }
        if (this instanceof LongDeser) {
            return new long[]{A0d(abstractC78133k5, c4mv)};
        }
        if (this instanceof IntDeser) {
            return new int[]{A0c(abstractC78133k5, c4mv)};
        }
        if (this instanceof FloatDeser) {
            return new float[]{A0b(abstractC78133k5, c4mv)};
        }
        if (this instanceof DoubleDeser) {
            return new double[]{A0a(abstractC78133k5, c4mv)};
        }
        if (!(this instanceof ByteDeser)) {
            return new boolean[]{A12(abstractC78133k5, c4mv)};
        }
        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
        if (enumC39391nPA2C == EnumC39391nP.A0B) {
            return new byte[]{abstractC78133k5.A11()};
        }
        if (enumC39391nPA2C != EnumC39391nP.A09) {
            c4mv.A0Y(abstractC78133k5, this._valueClass.getComponentType());
            throw C0RU.createAndThrow();
        }
        InterfaceC89324Ep interfaceC89324Ep = this._nuller;
        if (interfaceC89324Ep != null) {
            interfaceC89324Ep.B2d(c4mv);
            return A0U(c4mv);
        }
        A10(c4mv);
        return null;
    }

    public Object A17(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        if (abstractC78133k5.A1b(EnumC39391nP.A0C)) {
            return A0t(abstractC78133k5, c4mv);
        }
        Boolean bool = this._unwrapSingle;
        if (bool == Boolean.TRUE || (bool == null && c4mv.A0r(EnumC38931mE.A04))) {
            return A16(abstractC78133k5, c4mv);
        }
        c4mv.A0Y(abstractC78133k5, this._valueClass);
        throw C0RU.createAndThrow();
    }

    public Object A18(Object obj, Object obj2) {
        if (this instanceof ShortDeser) {
            short[] sArr = (short[]) obj;
            short[] sArr2 = (short[]) obj2;
            int length = sArr.length;
            int length2 = sArr2.length;
            short[] sArrCopyOf = Arrays.copyOf(sArr, length + length2);
            System.arraycopy(sArr2, 0, sArrCopyOf, length, length2);
            return sArrCopyOf;
        }
        if (this instanceof LongDeser) {
            long[] jArr = (long[]) obj;
            long[] jArr2 = (long[]) obj2;
            int length3 = jArr.length;
            int length4 = jArr2.length;
            long[] jArrCopyOf = Arrays.copyOf(jArr, length3 + length4);
            System.arraycopy(jArr2, 0, jArrCopyOf, length3, length4);
            return jArrCopyOf;
        }
        if (this instanceof IntDeser) {
            int[] iArr = (int[]) obj;
            int[] iArr2 = (int[]) obj2;
            int length5 = iArr.length;
            int length6 = iArr2.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr, length5 + length6);
            System.arraycopy(iArr2, 0, iArrCopyOf, length5, length6);
            return iArrCopyOf;
        }
        if (this instanceof FloatDeser) {
            float[] fArr = (float[]) obj;
            float[] fArr2 = (float[]) obj2;
            int length7 = fArr.length;
            int length8 = fArr2.length;
            float[] fArrCopyOf = Arrays.copyOf(fArr, length7 + length8);
            System.arraycopy(fArr2, 0, fArrCopyOf, length7, length8);
            return fArrCopyOf;
        }
        if (this instanceof DoubleDeser) {
            double[] dArr = (double[]) obj;
            double[] dArr2 = (double[]) obj2;
            int length9 = dArr.length;
            int length10 = dArr2.length;
            double[] dArrCopyOf = Arrays.copyOf(dArr, length9 + length10);
            System.arraycopy(dArr2, 0, dArrCopyOf, length9, length10);
            return dArrCopyOf;
        }
        if (this instanceof ByteDeser) {
            byte[] bArr = (byte[]) obj;
            byte[] bArr2 = (byte[]) obj2;
            int length11 = bArr.length;
            int length12 = bArr2.length;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, length11 + length12);
            System.arraycopy(bArr2, 0, bArrCopyOf, length11, length12);
            return bArrCopyOf;
        }
        boolean[] zArr = (boolean[]) obj;
        boolean[] zArr2 = (boolean[]) obj2;
        int length13 = zArr.length;
        int length14 = zArr2.length;
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, length13 + length14);
        System.arraycopy(zArr2, 0, zArrCopyOf, length13, length14);
        return zArrCopyOf;
    }

    @Override // p000X.InterfaceC882849j
    public JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        InterfaceC89324Ep interfaceC89324Ep;
        AbstractC38111ku abstractC38111kuA0B;
        C38981mM c38981mMAq1;
        Boolean boolA0m = A0m(AnonymousClass588.A01, interfaceC56093Rvi, c4mv, this._valueClass);
        EnumC38691lq enumC38691lq = interfaceC56093Rvi != null ? interfaceC56093Rvi.B0A()._contentNulls : c4mv._config._configOverrides._defaultSetterInfo._contentNulls;
        if (enumC38691lq == EnumC38691lq.SKIP) {
            interfaceC89324Ep = C83723uf.A01;
        } else if (enumC38691lq == EnumC38691lq.FAIL) {
            if (interfaceC56093Rvi == null) {
                abstractC38111kuA0B = c4mv.A0E(this._valueClass.getComponentType());
                c38981mMAq1 = null;
            } else {
                abstractC38111kuA0B = interfaceC56093Rvi.BLU().A0B();
                c38981mMAq1 = interfaceC56093Rvi.Aq1();
            }
            RDE rde = new RDE();
            rde._name = c38981mMAq1;
            rde._type = abstractC38111kuA0B;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC89324Ep = rde;
        } else {
            interfaceC89324Ep = null;
        }
        return (AbstractC57752iI.A00(boolA0m, this._unwrapSingle) && interfaceC89324Ep == this._nuller) ? this : A14(interfaceC89324Ep, boolA0m);
    }

    public PrimitiveArrayDeserializers(InterfaceC89324Ep interfaceC89324Ep, PrimitiveArrayDeserializers primitiveArrayDeserializers, Boolean bool) {
        super(primitiveArrayDeserializers._valueClass);
        this._unwrapSingle = bool;
        this._nuller = interfaceC89324Ep;
    }
}
