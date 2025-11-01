package p000X;

import com.facebook.messaging.montage.model.MontageBucketPreview;
import java.util.Comparator;

/* renamed from: X.HFy */
/* loaded from: classes7.dex */
public final class C36134HFy implements Comparator {
    public static final C36134HFy A00 = new C36134HFy();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        int iA00 = GHR.A00((MontageBucketPreview) obj);
        int iA002 = GHR.A00((MontageBucketPreview) obj2);
        if (iA00 < iA002) {
            return -1;
        }
        return iA00 > iA002 ? 1 : 0;
    }
}
