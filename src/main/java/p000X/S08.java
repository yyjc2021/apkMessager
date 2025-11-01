package p000X;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes11.dex */
public final class S08 {
    public long A00;
    public final int A01;
    public final STU[] A02;

    public S08(int i, ThreadFactory threadFactory) {
        this.A01 = i;
        this.A02 = new STU[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.A02[i2] = new STU(threadFactory);
        }
    }
}
