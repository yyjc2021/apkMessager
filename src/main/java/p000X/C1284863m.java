package p000X;

import com.google.common.base.Objects;

/* renamed from: X.63m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1284863m extends QRh {
    public int A00;
    public final Object A01;
    public final /* synthetic */ C1284763i A02;

    public C1284863m(final C1284763i this$0, int index) {
        this.A02 = this$0;
        this.A01 = this$0.A05[index];
        this.A00 = index;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    @Override // p000X.QRh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A00() {
        C1284763i c1284763i;
        int i = this.A00;
        if (i != -1) {
            c1284763i = this.A02;
            if (i >= c1284763i.A01 || !Objects.equal(this.A01, c1284763i.A05[i])) {
                c1284763i = this.A02;
                this.A00 = c1284763i.A06(this.A01);
            }
        }
        int i2 = this.A00;
        if (i2 == -1) {
            return 0;
        }
        return c1284763i.A03[i2];
    }

    @Override // p000X.QRh
    public Object A01() {
        return this.A01;
    }
}
