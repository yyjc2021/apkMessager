package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.chatheads.view.bubble.BubbleView;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes11.dex */
public final class SLi extends HU3 {
    public final FbUserSession A00;
    public final /* synthetic */ BubbleView A01;

    public SLi(FbUserSession fbUserSession, BubbleView bubbleView) {
        this.A01 = bubbleView;
        this.A00 = fbUserSession;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVU(C113475Ty c113475Ty) {
        BubbleView.A0B(this.A01);
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVW(C113475Ty c113475Ty) {
        BubbleView bubbleView = this.A01;
        AbstractC186008pI.A00(bubbleView);
        BubbleView.A0B(bubbleView);
        SettableFuture settableFuture = bubbleView.A0G;
        if (settableFuture != null) {
            settableFuture.set(null);
            bubbleView.A0G = null;
        }
        if (bubbleView.A0I) {
            BubbleView.A09(bubbleView);
        } else {
            BubbleView.A08(bubbleView);
        }
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        BubbleView bubbleView = this.A01;
        AbstractC186008pI.A00(bubbleView);
        BubbleView.A0A(bubbleView);
    }
}
