package p000X;

import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import java.util.Comparator;

/* renamed from: X.HFw */
/* loaded from: classes7.dex */
public final class C36132HFw implements Comparator {
    public static final C36132HFw A00 = new C36132HFw();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        MontageMetadata montageMetadata;
        Float f;
        MontageMetadata montageMetadata2;
        Float f2;
        MontageBucketPreview montageBucketPreview = (MontageBucketPreview) obj;
        MontageBucketPreview montageBucketPreview2 = (MontageBucketPreview) obj2;
        float fFloatValue = (montageBucketPreview == null || (montageMetadata2 = montageBucketPreview.A04.A0A) == null || (f2 = montageMetadata2.A0C) == null) ? -1.0f : f2.floatValue();
        float fFloatValue2 = (montageBucketPreview2 == null || (montageMetadata = montageBucketPreview2.A04.A0A) == null || (f = montageMetadata.A0C) == null) ? -1.0f : f.floatValue();
        if (fFloatValue < fFloatValue2) {
            return 1;
        }
        if (fFloatValue > fFloatValue2) {
            return -1;
        }
        return GHR.A03.compare(montageBucketPreview, montageBucketPreview2);
    }
}
