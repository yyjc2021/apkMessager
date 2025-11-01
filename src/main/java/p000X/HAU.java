package p000X;

import com.facebook.messaging.montage.viewer.swipeablemediapicker.MontageViewerSwipeableMediaPickerContainerView;
import com.facebook.messaging.montage.viewer.swipeablemediapicker.MontageViewerSwipeableMediaPickerView;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class HAU implements Runnable {
    public static final String __redex_internal_original_name = "MontageMetaGalleryFragment$loadInstagramArchivedStories$2$onSuccess$1";
    public final /* synthetic */ EW7 A00;

    public HAU(EW7 ew7) {
        this.A00 = ew7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EW7 ew7 = this.A00;
        MontageViewerSwipeableMediaPickerView montageViewerSwipeableMediaPickerView = ew7.A06;
        if (montageViewerSwipeableMediaPickerView != null) {
            ImmutableList immutableListA02 = EW7.A02(ew7);
            MontageViewerSwipeableMediaPickerContainerView montageViewerSwipeableMediaPickerContainerView = montageViewerSwipeableMediaPickerView.A04;
            C37520HsF c37520HsF = montageViewerSwipeableMediaPickerContainerView.A03;
            if (c37520HsF != null) {
                c37520HsF.A0K(immutableListA02);
            }
            montageViewerSwipeableMediaPickerContainerView.A05 = immutableListA02;
        }
    }
}
