package p000X;

import com.facebook.messaging.montage.model.MontageBucketPreview;
import java.util.Comparator;

/* loaded from: classes7.dex */
public final class HG0 implements Comparator {
    public static final HG0 A00 = new HG0();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        MontageBucketPreview montageBucketPreview = (MontageBucketPreview) obj;
        MontageBucketPreview montageBucketPreview2 = (MontageBucketPreview) obj2;
        long j = montageBucketPreview != null ? montageBucketPreview.A04.A05 : -1L;
        long j2 = montageBucketPreview2 != null ? montageBucketPreview2.A04.A05 : -1L;
        if (j < j2) {
            return 1;
        }
        return j > j2 ? -1 : 0;
    }
}
