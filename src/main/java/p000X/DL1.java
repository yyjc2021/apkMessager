package p000X;

import com.facebook.messaging.media.mediapicker.dialog.PickMediaDialogFragment;
import com.facebook.messaging.media.mediapicker.dialog.params.PickMediaDialogParams;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* loaded from: classes6.dex */
public final class DL1 implements E9I {
    public final /* synthetic */ C24591BiG A00;

    public DL1(C24591BiG c24591BiG) {
        this.A00 = c24591BiG;
    }

    @Override // p000X.E9I
    public void C7X(MediaResource mediaResource) {
        C26791Cjc c26791Cjc = this.A00.A04;
        if (c26791Cjc != null) {
            C23339B4j.A02(c26791Cjc.A00, mediaResource);
        }
    }

    @Override // p000X.E9I
    public void CJv(PickMediaDialogParams pickMediaDialogParams) {
        PickMediaDialogFragment.A06(pickMediaDialogParams).A0x(this.A00.A02, "PICK_MEDIA_OPERATION");
    }
}
