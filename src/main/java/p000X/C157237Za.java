package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.7Za, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C157237Za {
    public long A01 = 300000;
    public long A02 = 300000;
    public int A00 = 1;
    public Class A03 = null;

    public C157237Za() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        Class cls;
        if (!(obj instanceof C157237Za)) {
            return false;
        }
        C157237Za c157237Za = (C157237Za) obj;
        return this.A01 == c157237Za.A01 && this.A02 == c157237Za.A02 && this.A00 == c157237Za.A00 && (cls = this.A03) != null && cls.equals(c157237Za.A03);
    }

    public int hashCode() {
        return (((((((((int) this.A01) + 31) * 31) + ((int) this.A02)) * 31) + this.A00) * 31) + AnonymousClass001.A00(this.A03)) * 31;
    }
}
