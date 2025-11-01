package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.CwQ */
/* loaded from: classes6.dex */
public final class C27509CwQ {
    public int A00;
    public final C273418w A01 = C273318u.A00(83023);

    /* JADX WARN: Multi-variable type inference failed */
    public final void A00(S3Y s3y) {
        if (s3y.A04()) {
            return;
        }
        ImmutableList immutableList = (ImmutableList) C18N.A0q(((D8Y) C273418w.A0D(this.A01)).A08);
        int i = 0;
        do {
            s3y.A02((C59124Tic) immutableList.get(this.A00));
            this.A00 = (this.A00 + 1) % immutableList.size();
            i++;
        } while (i < 50);
    }
}
