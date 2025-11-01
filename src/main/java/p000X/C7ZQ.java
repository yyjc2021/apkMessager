package p000X;

import com.google.common.base.MoreObjects;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.7ZQ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7ZQ {
    public int A00;
    public int A01;
    public long A02;
    public String A03;
    public boolean A04 = true;

    @NeverInline
    public C7ZQ(int i, int i2, String str, long j) {
        this.A03 = str;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("messageId", this.A03);
        stringHelper.add("position", this.A00);
        stringHelper.add("totalItemCount", this.A01);
        stringHelper.add("isScrolling", this.A04);
        stringHelper.add(C18M.A00(2176), this.A02);
        return stringHelper.toString();
    }
}
