package p000X;

import android.content.Context;
import com.facebook.messaging.reactions.MessageReactionsOverlayFragment;

/* renamed from: X.Ifx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogC39086Ifx extends DialogC64822wf {
    public final /* synthetic */ MessageReactionsOverlayFragment A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC39086Ifx(Context context, MessageReactionsOverlayFragment messageReactionsOverlayFragment, int i) {
        super(context, messageReactionsOverlayFragment, i);
        this.A00 = messageReactionsOverlayFragment;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.A00.Bqr();
    }
}
