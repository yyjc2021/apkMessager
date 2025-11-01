package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.threadview.attachment.video.VideoMessageContainer$VideoState;
import com.facebook.messaging.threadview.messagelist.item.video.ThreadViewVideoDialogFragment;
import com.facebook.messaging.threadview.messagelist.item.video.view.ThreadViewVideoAttachmentRichPlayer;

/* loaded from: classes7.dex */
public final class HBH implements Runnable {
    public static final String __redex_internal_original_name = "ThreadViewVideoDialogFragment$onResume$1";
    public final /* synthetic */ ThreadViewVideoDialogFragment A00;

    public HBH(ThreadViewVideoDialogFragment threadViewVideoDialogFragment) {
        this.A00 = threadViewVideoDialogFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ThreadViewVideoDialogFragment threadViewVideoDialogFragment = this.A00;
        if (threadViewVideoDialogFragment.A01 != null) {
            VideoMessageContainer$VideoState videoMessageContainer$VideoState = threadViewVideoDialogFragment.A00;
            C24750yX.A0F(videoMessageContainer$VideoState);
            boolean z = videoMessageContainer$VideoState.A01;
            C138126dU c138126dU = threadViewVideoDialogFragment.A01;
            C24750yX.A0F(c138126dU);
            VideoMessageContainer$VideoState videoMessageContainer$VideoState2 = threadViewVideoDialogFragment.A00;
            C24750yX.A0F(videoMessageContainer$VideoState2);
            int i = videoMessageContainer$VideoState2.A00;
            Message message = c138126dU.A0Z;
            if (z) {
                String str = message != null ? message.A1q : null;
                c138126dU.A0W();
                if (str == null) {
                    return;
                }
                ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = c138126dU.A0o;
                if (threadViewVideoAttachmentRichPlayer != null) {
                    threadViewVideoAttachmentRichPlayer.A05.Cub(EnumC105054wK.A08, i);
                    C138126dU.A0H(c138126dU);
                    return;
                }
            } else {
                String str2 = message != null ? message.A1q : null;
                C138126dU.A03(c138126dU);
                if (str2 == null) {
                    return;
                }
                ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer2 = c138126dU.A0o;
                if (threadViewVideoAttachmentRichPlayer2 != null) {
                    threadViewVideoAttachmentRichPlayer2.A05.Cub(EnumC105054wK.A08, i);
                    C138126dU.A0H(c138126dU);
                    C138246dg c138246dg = c138126dU.A0d;
                    if (c138246dg != null) {
                        c138246dg.A01.add(str2);
                        if (str2.equals(c138246dg.A00)) {
                            c138246dg.A00 = null;
                        }
                    }
                    C138126dU.A0C(c138126dU);
                    return;
                }
            }
            C24750yX.A0O("threadViewRichPlayer");
            throw C0RU.createAndThrow();
        }
    }
}
