package p000X;

import java.io.IOException;

/* loaded from: classes9.dex */
public final class MF1 extends IOException {
    public final int mExcessBytes;

    /* JADX WARN: Illegal instructions before constructor call */
    public MF1(long j, int i) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Exceeded limit of ");
        sbA0k.append(j);
        sbA0k.append(" bytes by ");
        sbA0k.append(i);
        super(AnonymousClass001.A0e(" bytes", sbA0k));
        this.mExcessBytes = i;
    }
}
