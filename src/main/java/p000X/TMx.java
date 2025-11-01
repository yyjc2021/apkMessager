package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TMx {
    public long A00;

    @NeverInline
    public /* synthetic */ TMx(long j) {
        this.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static TMx A00(int i) {
        long j = TVs.A01;
        return new TMx(i << 32);
    }

    public boolean equals(Object obj) {
        long j = this.A00;
        if (!(obj instanceof TMx)) {
            return false;
        }
        long j2 = ((TMx) obj).A00;
        long j3 = TVs.A01;
        return j == j2;
    }

    public int hashCode() {
        long j = this.A00;
        long j2 = TVs.A01;
        return C18O.A00(j);
    }

    public String toString() {
        long j = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MdsColor(value=");
        return AnonymousClass001.A0a(TVs.A07(j), sbA0k);
    }
}
