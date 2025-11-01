package p000X;

import java.util.concurrent.TimeUnit;

/* renamed from: X.P6d */
/* loaded from: classes10.dex */
public final class C51846P6d extends AbstractC52295Pk9 {
    public final EnumC52205Pft errorType;
    public final int segmentId;
    public final int trackId;

    /* JADX WARN: Illegal instructions before constructor call */
    public C51846P6d(C51764P1g c51764P1g, C51764P1g c51764P1g2, int i, int i2) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Upload spec trim start ");
        sbA0k.append(c51764P1g != null ? Long.valueOf(c51764P1g.A02(TimeUnit.MILLISECONDS)) : null);
        sbA0k.append("ms and duration ");
        sbA0k.append(c51764P1g != null ? Long.valueOf(c51764P1g.A00(TimeUnit.MILLISECONDS)) : null);
        sbA0k.append("ms does not match preview spec trim start ");
        sbA0k.append(c51764P1g2 != null ? Long.valueOf(c51764P1g2.A02(TimeUnit.MILLISECONDS)) : null);
        sbA0k.append("ms and duration ");
        sbA0k.append(c51764P1g2 != null ? Long.valueOf(c51764P1g2.A00(TimeUnit.MILLISECONDS)) : null);
        sbA0k.append("ms for track ");
        sbA0k.append(i);
        sbA0k.append(" and segment ");
        String strA1A = AbstractC93734aB.A1A(sbA0k, i2);
        C24750yX.A0G(strA1A, 1);
        super(strA1A);
        this.trackId = i;
        this.segmentId = i2;
        this.errorType = EnumC52205Pft.A0F;
    }
}
