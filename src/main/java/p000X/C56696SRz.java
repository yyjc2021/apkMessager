package p000X;

import java.util.Arrays;

/* renamed from: X.SRz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56696SRz extends AbstractC56955SbP {
    public boolean A01;
    public Object[] A02 = new Object[4];
    public int A00 = 0;

    public final void A00(Object obj) {
        int iHighestOneBit;
        if (obj == null) {
            throw null;
        }
        int i = this.A00 + 1;
        Object[] objArrCopyOf = this.A02;
        int length = objArrCopyOf.length;
        if (length >= i) {
            if (this.A01) {
                objArrCopyOf = (Object[]) objArrCopyOf.clone();
            }
            int i2 = this.A00;
            this.A00 = i2 + 1;
            objArrCopyOf[i2] = obj;
        }
        int iHighestOneBit2 = length + (length >> 1) + 1;
        if (iHighestOneBit2 < i && (iHighestOneBit2 = (iHighestOneBit = Integer.highestOneBit(i - 1)) + iHighestOneBit) < 0) {
            iHighestOneBit2 = Integer.MAX_VALUE;
        }
        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iHighestOneBit2);
        this.A02 = objArrCopyOf;
        this.A01 = false;
        int i22 = this.A00;
        this.A00 = i22 + 1;
        objArrCopyOf[i22] = obj;
    }
}
