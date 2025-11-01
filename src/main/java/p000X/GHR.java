package p000X;

import com.facebook.messaging.montage.model.MontageBucketPreview;
import java.util.Comparator;

/* loaded from: classes7.dex */
public abstract class GHR {
    public static final Comparator A03 = HG0.A00;
    public static final Comparator A01 = C36134HFy.A00;
    public static final Comparator A04 = C36133HFx.A00;
    public static final Comparator A00 = C36132HFw.A00;
    public static final Comparator A02 = C36135HFz.A00;

    public static final int A00(MontageBucketPreview montageBucketPreview) {
        if (montageBucketPreview == null) {
            return 1003;
        }
        if (montageBucketPreview.A0D) {
            return 0;
        }
        boolean z = montageBucketPreview.A0B;
        int i = montageBucketPreview.A00 * 10;
        return z ? i + 1 : i + 2;
    }
}
