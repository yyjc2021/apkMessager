package p000X;

import com.google.common.base.Preconditions;

/* renamed from: X.19h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C274219h {
    public int A00;
    public final int A01;

    public C274219h(int i) {
        if (i > 0) {
            this.A01 = i;
        } else {
            Preconditions.checkArgument(false);
            throw C0RU.createAndThrow();
        }
    }

    public void A00() {
        int i = this.A00;
        if (i < this.A01) {
            this.A00 = i + 1;
        } else {
            Preconditions.checkState(false);
            throw C0RU.createAndThrow();
        }
    }
}
