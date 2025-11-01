package p000X;

import java.util.Arrays;
import java.util.Iterator;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

/* renamed from: X.Rhb */
/* loaded from: classes10.dex */
public abstract class AbstractC55421Rhb extends C4F7 {
    public final SerialDescriptor A00;

    public AbstractC55421Rhb(C47R c47r) {
        super(c47r);
        SerialDescriptor descriptor = c47r.getDescriptor();
        C24750yX.A0G(descriptor, 1);
        C55429Rhj c55429Rhj = new C55429Rhj(descriptor);
        c55429Rhj.A00 = AbstractC10760Rg.A0Z(descriptor.BD6(), "Array");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c55429Rhj;
    }

    public static int A00(int i) {
        int i2 = i * 2;
        if (10 < i2) {
            return i2;
        }
        return 10;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ int A04(Object obj) {
        AbstractC52737PsV abstractC52737PsV = (AbstractC52737PsV) obj;
        C24750yX.A0G(abstractC52737PsV, 0);
        return abstractC52737PsV.A00();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A05() {
        Object obj;
        C14720e4 c14720e4;
        if (this instanceof C55457RiB) {
            C13740cL c13740cL = new C13740cL();
            c13740cL.A00 = new short[0];
            c14720e4 = c13740cL;
        } else if (this instanceof C55456RiA) {
            C11840Vy c11840Vy = new C11840Vy();
            c11840Vy.A00 = new long[0];
            c14720e4 = c11840Vy;
        } else if (this instanceof C55455Ri9) {
            C10920Sc c10920Sc = new C10920Sc();
            c10920Sc.A00 = new int[0];
            c14720e4 = c10920Sc;
        } else {
            if (!(this instanceof C55454Ri8)) {
                obj = this instanceof C55453Ri7 ? new short[0] : this instanceof C55452Ri6 ? new long[0] : this instanceof C55451Ri5 ? new int[0] : this instanceof C55450Ri4 ? new float[0] : this instanceof C55449Ri3 ? new double[0] : this instanceof C55448Ri2 ? new char[0] : this instanceof C55447Ri1 ? new byte[0] : new boolean[0];
                return A02(obj);
            }
            C14720e4 c14720e42 = new C14720e4();
            c14720e42.A00 = new byte[0];
            c14720e4 = c14720e42;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        obj = c14720e4;
        return A02(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A06(Object obj) {
        Object objCopyOf;
        C14720e4 c14720e4;
        AbstractC52737PsV abstractC52737PsV = (AbstractC52737PsV) obj;
        C24750yX.A0G(abstractC52737PsV, 0);
        if (abstractC52737PsV instanceof C55445Rhz) {
            C55445Rhz c55445Rhz = (C55445Rhz) abstractC52737PsV;
            short[] sArrCopyOf = Arrays.copyOf(c55445Rhz.A01, c55445Rhz.A00);
            C24750yX.A0C(sArrCopyOf);
            C13740cL c13740cL = new C13740cL();
            c13740cL.A00 = sArrCopyOf;
            c14720e4 = c13740cL;
        } else if (abstractC52737PsV instanceof C55444Rhy) {
            C55444Rhy c55444Rhy = (C55444Rhy) abstractC52737PsV;
            long[] jArrCopyOf = Arrays.copyOf(c55444Rhy.A01, c55444Rhy.A00);
            C24750yX.A0C(jArrCopyOf);
            C11840Vy c11840Vy = new C11840Vy();
            c11840Vy.A00 = jArrCopyOf;
            c14720e4 = c11840Vy;
        } else if (abstractC52737PsV instanceof C55443Rhx) {
            C55443Rhx c55443Rhx = (C55443Rhx) abstractC52737PsV;
            int[] iArrCopyOf = Arrays.copyOf(c55443Rhx.A01, c55443Rhx.A00);
            C24750yX.A0C(iArrCopyOf);
            C10920Sc c10920Sc = new C10920Sc();
            c10920Sc.A00 = iArrCopyOf;
            c14720e4 = c10920Sc;
        } else {
            if (!(abstractC52737PsV instanceof C55442Rhw)) {
                if (abstractC52737PsV instanceof C55441Rhv) {
                    C55441Rhv c55441Rhv = (C55441Rhv) abstractC52737PsV;
                    objCopyOf = Arrays.copyOf(c55441Rhv.A01, c55441Rhv.A00);
                } else if (abstractC52737PsV instanceof C55440Rhu) {
                    C55440Rhu c55440Rhu = (C55440Rhu) abstractC52737PsV;
                    objCopyOf = Arrays.copyOf(c55440Rhu.A01, c55440Rhu.A00);
                } else if (abstractC52737PsV instanceof C55439Rht) {
                    C55439Rht c55439Rht = (C55439Rht) abstractC52737PsV;
                    objCopyOf = Arrays.copyOf(c55439Rht.A01, c55439Rht.A00);
                } else if (abstractC52737PsV instanceof C55438Rhs) {
                    C55438Rhs c55438Rhs = (C55438Rhs) abstractC52737PsV;
                    objCopyOf = Arrays.copyOf(c55438Rhs.A01, c55438Rhs.A00);
                } else if (abstractC52737PsV instanceof C55437Rhr) {
                    C55437Rhr c55437Rhr = (C55437Rhr) abstractC52737PsV;
                    objCopyOf = Arrays.copyOf(c55437Rhr.A01, c55437Rhr.A00);
                } else if (abstractC52737PsV instanceof C55436Rhq) {
                    C55436Rhq c55436Rhq = (C55436Rhq) abstractC52737PsV;
                    objCopyOf = Arrays.copyOf(c55436Rhq.A01, c55436Rhq.A00);
                } else if (abstractC52737PsV instanceof C55435Rhp) {
                    C55435Rhp c55435Rhp = (C55435Rhp) abstractC52737PsV;
                    objCopyOf = Arrays.copyOf(c55435Rhp.A01, c55435Rhp.A00);
                } else {
                    C55434Rho c55434Rho = (C55434Rho) abstractC52737PsV;
                    objCopyOf = Arrays.copyOf(c55434Rho.A01, c55434Rho.A00);
                }
                C24750yX.A0C(objCopyOf);
                return objCopyOf;
            }
            C55442Rhw c55442Rhw = (C55442Rhw) abstractC52737PsV;
            byte[] bArrCopyOf = Arrays.copyOf(c55442Rhw.A01, c55442Rhw.A00);
            C24750yX.A0C(bArrCopyOf);
            C14720e4 c14720e42 = new C14720e4();
            c14720e42.A00 = bArrCopyOf;
            c14720e4 = c14720e42;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c14720e4;
    }

    @Override // p000X.AbstractC872043v
    public final Iterator A07(Object obj) {
        throw AnonymousClass001.A0P("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // p000X.C4F7
    public /* bridge */ /* synthetic */ void A08(Object obj, int i, Object obj2) {
        throw AnonymousClass001.A0P("This method lead to boxing and must not be used, use Builder.append instead");
    }

    @Override // p000X.C4F7, p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return this.A00;
    }

    @Override // p000X.C4F7, p000X.InterfaceC874545e
    public final void serialize(Encoder encoder, Object obj) {
        C24750yX.A0G(encoder, 0);
        int iA01 = A01(obj);
        SerialDescriptor serialDescriptor = this.A00;
        C24750yX.A0G(serialDescriptor, 1);
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        if (this instanceof C55457RiB) {
            short[] sArr = ((C13740cL) obj).A00;
            C24750yX.A0I(oz0ABO, sArr);
            for (int i = 0; i < iA01; i++) {
                SerialDescriptor serialDescriptor2 = this.A00;
                AbstractC50881OgI abstractC50881OgI = (AbstractC50881OgI) oz0ABO;
                AbstractC50881OgI.A00(serialDescriptor2, abstractC50881OgI, i);
                abstractC50881OgI.AQz(serialDescriptor2.AlL(i)).AR8(sArr[i]);
            }
        } else if (this instanceof C55456RiA) {
            long[] jArr = ((C11840Vy) obj).A00;
            C24750yX.A0I(oz0ABO, jArr);
            for (int i2 = 0; i2 < iA01; i2++) {
                SerialDescriptor serialDescriptor3 = this.A00;
                AbstractC50881OgI abstractC50881OgI2 = (AbstractC50881OgI) oz0ABO;
                AbstractC50881OgI.A00(serialDescriptor3, abstractC50881OgI2, i2);
                abstractC50881OgI2.AQz(serialDescriptor3.AlL(i2)).AR2(jArr[i2]);
            }
        } else if (this instanceof C55455Ri9) {
            int[] iArr = ((C10920Sc) obj).A00;
            C24750yX.A0I(oz0ABO, iArr);
            for (int i3 = 0; i3 < iA01; i3++) {
                SerialDescriptor serialDescriptor4 = this.A00;
                AbstractC50881OgI abstractC50881OgI3 = (AbstractC50881OgI) oz0ABO;
                AbstractC50881OgI.A00(serialDescriptor4, abstractC50881OgI3, i3);
                abstractC50881OgI3.AQz(serialDescriptor4.AlL(i3)).AR0(iArr[i3]);
            }
        } else if (this instanceof C55454Ri8) {
            byte[] bArr = ((C14720e4) obj).A00;
            C24750yX.A0I(oz0ABO, bArr);
            for (int i4 = 0; i4 < iA01; i4++) {
                SerialDescriptor serialDescriptor5 = this.A00;
                AbstractC50881OgI abstractC50881OgI4 = (AbstractC50881OgI) oz0ABO;
                AbstractC50881OgI.A00(serialDescriptor5, abstractC50881OgI4, i4);
                abstractC50881OgI4.AQz(serialDescriptor5.AlL(i4)).AQt(bArr[i4]);
            }
        } else if (this instanceof C55453Ri7) {
            short[] sArr2 = (short[]) obj;
            C24750yX.A0I(oz0ABO, sArr2);
            for (int i5 = 0; i5 < iA01; i5++) {
                SerialDescriptor serialDescriptor6 = this.A00;
                short s = sArr2[i5];
                AbstractC50881OgI abstractC50881OgI5 = (AbstractC50881OgI) oz0ABO;
                AbstractC50881OgI.A00(serialDescriptor6, abstractC50881OgI5, i5);
                abstractC50881OgI5.AR8(s);
            }
        } else if (this instanceof C55452Ri6) {
            long[] jArr2 = (long[]) obj;
            C24750yX.A0I(oz0ABO, jArr2);
            for (int i6 = 0; i6 < iA01; i6++) {
                oz0ABO.AR3(this.A00, i6, jArr2[i6]);
            }
        } else if (this instanceof C55451Ri5) {
            int[] iArr2 = (int[]) obj;
            C24750yX.A0I(oz0ABO, iArr2);
            for (int i7 = 0; i7 < iA01; i7++) {
                oz0ABO.AR1(this.A00, i7, iArr2[i7]);
            }
        } else if (this instanceof C55450Ri4) {
            float[] fArr = (float[]) obj;
            C24750yX.A0I(oz0ABO, fArr);
            for (int i8 = 0; i8 < iA01; i8++) {
                oz0ABO.AQy(this.A00, fArr[i8], i8);
            }
        } else if (this instanceof C55449Ri3) {
            double[] dArr = (double[]) obj;
            C24750yX.A0I(oz0ABO, dArr);
            for (int i9 = 0; i9 < iA01; i9++) {
                oz0ABO.AQv(this.A00, dArr[i9], i9);
            }
        } else if (this instanceof C55448Ri2) {
            char[] cArr = (char[]) obj;
            C24750yX.A0I(oz0ABO, cArr);
            for (int i10 = 0; i10 < iA01; i10++) {
                SerialDescriptor serialDescriptor7 = this.A00;
                char c = cArr[i10];
                AbstractC50881OgI abstractC50881OgI6 = (AbstractC50881OgI) oz0ABO;
                AbstractC50881OgI.A00(serialDescriptor7, abstractC50881OgI6, i10);
                abstractC50881OgI6.AR9(String.valueOf(c));
            }
        } else if (this instanceof C55447Ri1) {
            byte[] bArr2 = (byte[]) obj;
            C24750yX.A0I(oz0ABO, bArr2);
            for (int i11 = 0; i11 < iA01; i11++) {
                SerialDescriptor serialDescriptor8 = this.A00;
                byte b = bArr2[i11];
                AbstractC50881OgI abstractC50881OgI7 = (AbstractC50881OgI) oz0ABO;
                AbstractC50881OgI.A00(serialDescriptor8, abstractC50881OgI7, i11);
                abstractC50881OgI7.AQt(b);
            }
        } else {
            boolean[] zArr = (boolean[]) obj;
            C24750yX.A0I(oz0ABO, zArr);
            for (int i12 = 0; i12 < iA01; i12++) {
                oz0ABO.AQs(this.A00, i12, zArr[i12]);
            }
        }
        oz0ABO.ARW();
    }
}
