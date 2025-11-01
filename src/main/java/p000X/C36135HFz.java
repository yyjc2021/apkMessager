package p000X;

import com.facebook.messaging.montage.model.MontageBucketPreview;
import java.util.Comparator;

/* renamed from: X.HFz */
/* loaded from: classes7.dex */
public final class C36135HFz implements Comparator {
    public static final C36135HFz A00 = new C36135HFz();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        C03R c03r = (C03R) obj;
        C03R c03r2 = (C03R) obj2;
        C24750yX.A0F(c03r);
        int iA00 = GHR.A00((MontageBucketPreview) c03r.first);
        C24750yX.A0F(c03r2);
        int iA002 = GHR.A00((MontageBucketPreview) c03r2.first);
        if (iA00 < iA002) {
            return -1;
        }
        return iA00 > iA002 ? 1 : 0;
    }
}
