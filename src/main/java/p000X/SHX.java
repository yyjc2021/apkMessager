package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SHX extends C0JW {
    public long A05 = 0;
    public long A02 = 0;
    public int A00 = 0;
    public long A04 = 0;
    public long A03 = 0;
    public int A01 = 0;

    public SHX() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SHX) {
                SHX shx = (SHX) obj;
                if (this.A05 != shx.A05 || this.A02 != shx.A02 || this.A00 != shx.A00 || this.A04 != shx.A04 || this.A03 != shx.A03 || this.A01 != shx.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A01(this.A03, AnonymousClass002.A01(this.A04, (AnonymousClass002.A01(this.A02, AnonymousClass002.A00(this.A05)) + this.A00) * 31)) + this.A01;
    }
}
