package p000X;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class RKQ implements Iterable, Serializable {
    public static final RKQ A00 = new PMI(AbstractC53327QCj.A01);
    public int zza = 0;

    public static int A00(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            throw AbstractC50865Og0.A0k(i);
        }
        if (i2 < i) {
            throw AbstractC50864Ofz.A0r("Beginning index larger than ending index: ", ", ", i, i2);
        }
        throw AbstractC50864Ofz.A0r("End index: ", " >= ", i2, i3);
    }

    public int A01() {
        PMI pmi = (PMI) this;
        return pmi instanceof PML ? ((PML) pmi).zzc : pmi.zza.length;
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iA01 = A01();
        byte[] bArr = ((PMI) this).zza;
        int i2 = iA01;
        Charset charset = AbstractC53327QCj.A00;
        for (int i3 = 0; i3 < iA01; i3++) {
            i2 = (i2 * 31) + bArr[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.zza = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new RXN(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.RKQ] */
    public final String toString() {
        PML pml;
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iA01 = A01();
        Integer numValueOf = Integer.valueOf(iA01);
        if (iA01 <= 50) {
            strConcat = AbstractC53268Q9u.A00(this);
        } else {
            PMI pmi = (PMI) this;
            int iA00 = A00(0, 47, pmi.A01());
            if (iA00 == 0) {
                pml = A00;
            } else {
                byte[] bArr = pmi.zza;
                PML pml2 = new PML(bArr);
                A00(0, iA00, bArr.length);
                pml2.zzc = iA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                pml = pml2;
            }
            strConcat = AbstractC53268Q9u.A00(pml).concat("...");
        }
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", hexString, numValueOf, strConcat);
    }
}
