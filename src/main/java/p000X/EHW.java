package p000X;

import com.facebook.messaging.montage.viewer.viewcontroller.model.MontageViewerPageFragmentModel;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class EHW {
    public final ArrayList A01 = AnonymousClass001.A0t();
    public MontageViewerPageFragmentModel A00 = new MontageViewerPageFragmentModel(new EHX());

    public static void A00(EHX ehx, EHW ehw) {
        ehw.A03(new MontageViewerPageFragmentModel(ehx));
    }

    @NeverInline
    public final synchronized EHX A01() {
        return new EHX(this.A00);
    }

    public final synchronized MontageViewerPageFragmentModel A02() {
        return this.A00;
    }

    public final synchronized void A03(MontageViewerPageFragmentModel montageViewerPageFragmentModel) {
        if (!C24750yX.areEqual(this.A00, montageViewerPageFragmentModel)) {
            MontageViewerPageFragmentModel montageViewerPageFragmentModel2 = this.A00;
            this.A00 = montageViewerPageFragmentModel;
            Iterator itA0z = C18N.A0z(this.A01);
            while (itA0z.hasNext()) {
                ((HN9) C18N.A0o(itA0z)).CFd(montageViewerPageFragmentModel2, this.A00);
            }
        }
    }
}
