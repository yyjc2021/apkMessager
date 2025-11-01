package p000X;

import com.facebook.messaging.business.montageads.models.SingleMontageAd;
import com.facebook.messaging.montage.model.MontageBirthdayBucketPreview;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageNoteBucketPreview;
import com.facebook.messaging.montage.model.MontageSelfPogIGCrossPostBucketPreview;
import com.google.common.base.MoreObjects;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.EGz */
/* loaded from: classes7.dex */
public final class C30294EGz {
    public final int A00;
    public final SingleMontageAd A01;
    public final MontageBirthdayBucketPreview A02;
    public final MontageBucket A03;
    public final MontageNoteBucketPreview A04;
    public final MontageSelfPogIGCrossPostBucketPreview A05;
    public final int A06;

    @NeverInline
    public C30294EGz(MontageBirthdayBucketPreview montageBirthdayBucketPreview) {
        this.A00 = 9;
        this.A03 = null;
        this.A01 = null;
        this.A04 = null;
        this.A02 = montageBirthdayBucketPreview;
        this.A05 = null;
        this.A06 = 1;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("mode", this.A00);
        stringHelper.add("montage", this.A03);
        stringHelper.add("destination", this.A06);
        stringHelper.add("montageNoteBucketPreview", this.A04);
        stringHelper.add("montageBirthdayBucketPreview", this.A02);
        stringHelper.add("montageSelfPogIGCrossPostBucketPreview", this.A05);
        return stringHelper.toString();
    }

    public C30294EGz(MontageBucket montageBucket, int i) {
        this.A00 = 1;
        this.A03 = montageBucket;
        this.A01 = null;
        this.A04 = null;
        this.A02 = null;
        this.A05 = null;
        this.A06 = i;
    }

    public C30294EGz(int i) {
        this.A00 = i;
        this.A03 = null;
        this.A01 = null;
        this.A04 = null;
        this.A02 = null;
        this.A05 = null;
        this.A06 = 1;
    }

    public C30294EGz(SingleMontageAd singleMontageAd) {
        this.A00 = 2;
        this.A01 = singleMontageAd;
        this.A03 = null;
        this.A04 = null;
        this.A02 = null;
        this.A05 = null;
        this.A06 = 1;
    }

    @NeverInline
    public C30294EGz(MontageSelfPogIGCrossPostBucketPreview montageSelfPogIGCrossPostBucketPreview) {
        this.A00 = 11;
        this.A03 = null;
        this.A01 = null;
        this.A04 = null;
        this.A02 = null;
        this.A05 = montageSelfPogIGCrossPostBucketPreview;
        this.A06 = 1;
    }

    @NeverInline
    public C30294EGz(MontageNoteBucketPreview montageNoteBucketPreview) {
        this.A00 = 7;
        this.A03 = null;
        this.A01 = null;
        this.A04 = montageNoteBucketPreview;
        this.A02 = null;
        this.A05 = null;
        this.A06 = 1;
    }
}
