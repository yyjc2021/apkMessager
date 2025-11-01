package p000X;

import java.util.Arrays;

/* renamed from: X.S3t, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56374S3t extends Skw {
    public C56374S3t() {
        this.A01 = new long[16];
    }

    public final void A00(long j) {
        int i = this.A00 + 1;
        long[] jArrCopyOf = this.A01;
        int length = jArrCopyOf.length;
        if (length < i) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, Math.max(i, (length * 3) / 2));
            C24750yX.A0C(jArrCopyOf);
            this.A01 = jArrCopyOf;
        }
        int i2 = this.A00;
        jArrCopyOf[i2] = j;
        this.A00 = i2 + 1;
    }
}
