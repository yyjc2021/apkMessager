package p000X;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.threadview.messagelist.item.video.ThreadViewVideoDialogFragment;

/* renamed from: X.GuM */
/* loaded from: classes7.dex */
public final class C35559GuM implements InterfaceC164857ms {
    public final /* synthetic */ ThreadViewVideoDialogFragment A00;

    public C35559GuM(ThreadViewVideoDialogFragment threadViewVideoDialogFragment) {
        this.A00 = threadViewVideoDialogFragment;
    }

    @Override // p000X.InterfaceC164857ms
    public void C4Q() {
    }

    @Override // p000X.InterfaceC164857ms
    public void C9Q(Message message, int i) {
    }

    @Override // p000X.InterfaceC164857ms
    public void C9R(Message message) {
    }

    @Override // p000X.InterfaceC164857ms
    public void C9S() {
        ThreadViewVideoDialogFragment.A08(this.A00);
    }

    @Override // p000X.InterfaceC164857ms
    public void C9U(Message message, EnumC105054wK enumC105054wK) {
        ThreadViewVideoDialogFragment.A08(this.A00);
    }

    @Override // p000X.InterfaceC164857ms
    public void C9W(Message message, EnumC105054wK enumC105054wK) {
    }

    @Override // p000X.InterfaceC164857ms
    public void C9X(Message message) {
    }

    @Override // p000X.InterfaceC164857ms
    public void CDT(MotionEvent motionEvent, View view, VideoAttachmentData videoAttachmentData) {
    }
}
