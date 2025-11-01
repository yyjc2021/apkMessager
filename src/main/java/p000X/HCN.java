package p000X;

import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* loaded from: classes7.dex */
public final class HCN implements Runnable {
    public static final String __redex_internal_original_name = "MontageEndCardWithMediaPickerViewerPageFragment$onViewCreated$2$onItemSingleSelected$1";
    public final /* synthetic */ EW9 A00;
    public final /* synthetic */ MediaResource A01;

    public HCN(EW9 ew9, MediaResource mediaResource) {
        this.A00 = ew9;
        this.A01 = mediaResource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EW9 ew9 = this.A00;
        NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("messenger_montage_end_card");
        MontageComposerFragmentParams montageComposerFragmentParamsA03 = AbstractC147896v0.A03(C6HV.A0S, this.A01, ew9.A0H);
        if (ew9.getContext() != null) {
            AbstractC10200Or.A04(MontageComposerActivity.A1A(ew9.requireContext(), montageComposerFragmentParamsA03, navigationTriggerA03), ew9, 102);
        }
    }
}
