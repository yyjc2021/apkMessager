package p000X;

import com.facebook.messaging.montage.viewer.swipeablemediapicker.MontageViewerSwipeableMediaPickerContainerView;
import com.facebook.messaging.montage.viewer.swipeablemediapicker.MontageViewerSwipeableMediaPickerView;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class HAV implements Runnable {
    public static final String __redex_internal_original_name = "MontageMetaGalleryFragment$loadMoreInstagramArchivedStories$1$onSuccess$1";
    public final /* synthetic */ EW7 A00;

    public HAV(EW7 ew7) {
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
                ImmutableList.Builder builder = ImmutableList.builder();
                builder.addAll(montageViewerSwipeableMediaPickerContainerView.A05);
                ImmutableList immutableListA022 = C1C4.A02(builder, immutableListA02);
                montageViewerSwipeableMediaPickerContainerView.A05 = immutableListA022;
                c37520HsF.A0K(immutableListA022);
            }
        }
    }
}
