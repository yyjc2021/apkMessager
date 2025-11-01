package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.0rl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C21500rl extends AbstractC21530ro implements InterfaceC09590Lo {
    public C21500rl(long j, long j2) {
        this.A00 = j;
        if (j < j2) {
            long j3 = j2 % 1;
            long j4 = j % 1;
            long j5 = ((j3 < 0 ? j3 + 1 : j3) - (j4 < 0 ? j4 + 1 : j4)) % 1;
            j2 -= j5 < 0 ? j5 + 1 : j5;
        }
        this.A01 = j2;
        this.A02 = 1L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC09590Lo
    public /* bridge */ /* synthetic */ Comparable AmC() {
        return Long.valueOf(this.A01);
    }

    @Override // p000X.InterfaceC09590Lo
    public /* bridge */ /* synthetic */ Comparable BF9() {
        return Long.valueOf(this.A00);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C21500rl)) {
            return false;
        }
        if (isEmpty() && ((C21500rl) obj).isEmpty()) {
            return true;
        }
        AbstractC21530ro abstractC21530ro = (AbstractC21530ro) obj;
        return this.A00 == abstractC21530ro.A00 && this.A01 == abstractC21530ro.A01;
    }

    @Override // p000X.InterfaceC09590Lo
    public boolean isEmpty() {
        return this.A00 > this.A01;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j = this.A00;
        long j2 = 31 * (j ^ (j >>> 32));
        long j3 = this.A01;
        return (int) (j2 + (j3 ^ (j3 >>> 32)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A00);
        sbA0k.append("..");
        sbA0k.append(this.A01);
        return sbA0k.toString();
    }
}
