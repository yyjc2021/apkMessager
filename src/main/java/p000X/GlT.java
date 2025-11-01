package p000X;

import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class GlT implements U9Y {
    public final /* synthetic */ long A00;
    public final /* synthetic */ MontageViewerFragment A01;

    public GlT(MontageViewerFragment montageViewerFragment, long j) {
        this.A01 = montageViewerFragment;
        this.A00 = j;
    }

    @Override // p000X.U9Y
    public void CFm(AnonymousClass644 anonymousClass644) {
        C4GG it = anonymousClass644.A00.A00.iterator();
        while (it.hasNext()) {
            MontageBucketPreview montageBucketPreview = (MontageBucketPreview) it.next();
            if (montageBucketPreview.A03.A00 != this.A00 && !montageBucketPreview.A0D) {
                this.A01.A1c.add((Object) montageBucketPreview);
            }
        }
        MontageViewerFragment montageViewerFragment = this.A01;
        ImmutableList immutableListBuild = montageViewerFragment.A1c.build();
        if (immutableListBuild.isEmpty() || montageViewerFragment.A0M == null) {
            return;
        }
        if (!montageViewerFragment.A0m) {
            MontageViewerFragment.A0P(montageViewerFragment);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG it2 = immutableListBuild.iterator();
        while (it2.hasNext()) {
            C18N.A1R(arrayListA0t, ((MontageBucketPreview) it2.next()).A03.A00);
        }
        montageViewerFragment.A0M.A0D(arrayListA0t);
        montageViewerFragment.A0r = false;
        FGB fgb = montageViewerFragment.A0I;
        if (fgb != null) {
            fgb.A06();
        }
        F1Y f1y = montageViewerFragment.A0H;
        if (f1y != null) {
            f1y.A1h(immutableListBuild);
        }
    }

    @Override // p000X.U9Y
    public void CFo(AnonymousClass644 anonymousClass644) {
    }
}
