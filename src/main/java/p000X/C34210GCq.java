package p000X;

import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.user.model.UserKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.GCq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34210GCq {
    public long A00;
    public MontageBucketInfo A01;
    public MontageBucketPreview A02;
    public UserKey A03;
    public Boolean A04;

    public final C32746Faj A00() {
        MontageBucketInfo montageBucketInfo = this.A01;
        if (montageBucketInfo == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        UserKey userKey = this.A03;
        if (userKey == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        boolean zA1X = AbstractC22359AkK.A1X(this.A04);
        long j = this.A00;
        MontageBucketPreview montageBucketPreview = this.A02;
        C32746Faj c32746Faj = new C32746Faj();
        c32746Faj.A04 = zA1X;
        c32746Faj.A01 = montageBucketInfo;
        c32746Faj.A03 = userKey;
        c32746Faj.A00 = j;
        c32746Faj.A02 = montageBucketPreview;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32746Faj;
    }

    public final void A01(C32746Faj c32746Faj) {
        this.A01 = c32746Faj.A01;
        this.A03 = c32746Faj.A03;
        this.A04 = Boolean.valueOf(c32746Faj.A04);
        this.A00 = c32746Faj.A00;
        this.A02 = c32746Faj.A02;
    }
}
