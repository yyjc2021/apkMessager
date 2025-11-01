package p000X;

import java.io.IOException;

/* renamed from: X.Osd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51406Osd extends PdD {
    public void A01(long j) throws IOException {
        long j2 = this.A01;
        if (j2 > j) {
            this.A01 = 0;
            this.A04.reset();
        } else {
            j -= j2;
        }
        A00((int) j);
    }
}
