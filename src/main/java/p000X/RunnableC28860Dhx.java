package p000X;

import android.content.res.Resources;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.viewer.animation.MontageViewerReactionsComposerEmojiView;
import com.facebook.p116ui.emoji.model.Emoji;

/* renamed from: X.Dhx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28860Dhx implements Runnable {
    public static final String __redex_internal_original_name = "MontageViewerReactionsComposerEmojiView$bindAnimatedEmoji$reactionUri$1$1";
    public final /* synthetic */ Uri A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ MontageViewerReactionsComposerEmojiView A02;
    public final /* synthetic */ Emoji A03;

    public RunnableC28860Dhx(Uri uri, FbUserSession fbUserSession, MontageViewerReactionsComposerEmojiView montageViewerReactionsComposerEmojiView, Emoji emoji) {
        this.A02 = montageViewerReactionsComposerEmojiView;
        this.A01 = fbUserSession;
        this.A03 = emoji;
        this.A00 = uri;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        MontageViewerReactionsComposerEmojiView.A00(this.A00, this.A02, this.A03);
    }
}
