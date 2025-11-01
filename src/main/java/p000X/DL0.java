package p000X;

import com.facebook.messaging.media.mediapicker.dialog.PickMediaDialogFragment;
import com.facebook.messaging.media.mediapicker.dialog.params.PickMediaDialogParams;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* loaded from: classes6.dex */
public final class DL0 implements E9I {
    public final /* synthetic */ C24831Bm8 A00;

    public DL0(C24831Bm8 c24831Bm8) {
        this.A00 = c24831Bm8;
    }

    @Override // p000X.E9I
    public void C7X(MediaResource mediaResource) {
        C23334B4e.A03(this.A00.A03.A00, mediaResource);
    }

    @Override // p000X.E9I
    public void CJv(PickMediaDialogParams pickMediaDialogParams) {
        PickMediaDialogFragment.A06(pickMediaDialogParams).A0x(this.A00.A01, "PICK_MEDIA_OPERATION");
    }
}
