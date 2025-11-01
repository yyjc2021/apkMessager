package p000X;

import com.google.common.base.Supplier;

/* renamed from: X.Ohp, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50969Ohp implements Supplier {

    /* renamed from: $t */
    public final int f3073$t;
    public final long A00;

    public C50969Ohp(long j, int i) {
        this.f3073$t = i;
        if (i != 0) {
            this.A00 = j;
        } else {
            this.A00 = j;
        }
    }

    @Override // com.google.common.base.Supplier
    public /* bridge */ /* synthetic */ Object get() {
        return Long.valueOf(this.A00);
    }
}
