package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4kc */
/* loaded from: classes4.dex */
public final class C99394kc extends C0JW {
    public final long A00;
    public final long A01;
    public final boolean A02;

    @NeverInline
    public C99394kc(long j, long j2, boolean z) {
        this.A02 = z;
        this.A01 = j;
        this.A00 = j2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C99394kc) {
                C99394kc c99394kc = (C99394kc) obj;
                if (this.A02 != c99394kc.A02 || this.A01 != c99394kc.A01 || this.A00 != c99394kc.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.A00, AnonymousClass002.A01(this.A01, AbstractC93734aB.A06(this.A02)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("\n             isMediaTruncationEnabled: ");
        sbA0k.append(this.A02);
        sbA0k.append("\n             mediaBankTruncationThresholdMB: ");
        sbA0k.append(this.A01);
        sbA0k.append("\n             cacheEvictionBackoffInterval: ");
        sbA0k.append(this.A00);
        return AbstractC18280lx.A0m(AnonymousClass001.A0e("\n           ", sbA0k));
    }
}
