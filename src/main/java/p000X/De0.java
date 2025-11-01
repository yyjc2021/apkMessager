package p000X;

import com.facebook.messaging.nativepagereply.privatereply.commentview.activity.PrivateReplyCommentViewActivity;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;

/* loaded from: classes6.dex */
public final class De0 implements Runnable {
    public static final String __redex_internal_original_name = "PrivateReplyCommentViewActivity$onActivityCreate$1";
    public final /* synthetic */ PrivateReplyCommentViewActivity A00;

    public De0(PrivateReplyCommentViewActivity privateReplyCommentViewActivity) {
        this.A00 = privateReplyCommentViewActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C137236bs c137236bs = this.A00.A06;
        if (c137236bs == null) {
            C24750yX.A0O("composerContext");
            throw C0RU.createAndThrow();
        }
        AbstractC167517se.A02(c137236bs, FocusTextEvent.A03);
    }
}
