package p000X;

import com.facebook.messaging.attribution.InlineReplyFragment;

/* loaded from: classes7.dex */
public final class G7Z {
    public final /* synthetic */ InlineReplyFragment A00;

    public G7Z(InlineReplyFragment inlineReplyFragment) {
        this.A00 = inlineReplyFragment;
    }

    public final void A00() {
        InlineReplyFragment inlineReplyFragment = this.A00;
        inlineReplyFragment.A10();
        if (inlineReplyFragment.A0E) {
            C136166Zx c136166Zx = inlineReplyFragment.A0K;
            if (inlineReplyFragment.A01 == null) {
                throw AnonymousClass001.A0O();
            }
            C136166Zx.A00(c136166Zx, "cancel_inline_reply_dialog_event", inlineReplyFragment.A0C);
        }
    }
}
