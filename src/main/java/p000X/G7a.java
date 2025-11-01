package p000X;

import com.facebook.messaging.attribution.InlineReplyFragment;

/* loaded from: classes7.dex */
public final class G7a {
    public final /* synthetic */ InlineReplyFragment A00;

    public G7a(InlineReplyFragment inlineReplyFragment) {
        this.A00 = inlineReplyFragment;
    }

    public void A00() {
        InlineReplyFragment inlineReplyFragment = this.A00;
        C37246Hlg c37246Hlg = inlineReplyFragment.A0A;
        if (c37246Hlg == null) {
            C24750yX.A0O("slideUpDialogView");
            throw C0RU.createAndThrow();
        }
        if (inlineReplyFragment.A01 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c37246Hlg.A01();
        if (inlineReplyFragment.A0E) {
            C136166Zx c136166Zx = inlineReplyFragment.A0K;
            if (inlineReplyFragment.A01 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C136166Zx.A00(c136166Zx, "cancel_inline_reply_dialog_event", inlineReplyFragment.A0C);
        }
    }
}
