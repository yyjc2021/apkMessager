package p000X;

import com.facebook.widget.popover.SimplePopoverFragment;

/* renamed from: X.Ifz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogC39088Ifz extends DialogC64822wf {
    public final /* synthetic */ SimplePopoverFragment A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC39088Ifz(SimplePopoverFragment simplePopoverFragment) {
        super(simplePopoverFragment.getContext(), simplePopoverFragment, simplePopoverFragment.A0w());
        this.A00 = simplePopoverFragment;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        SimplePopoverFragment simplePopoverFragment = this.A00;
        if (simplePopoverFragment.A1M()) {
            AbstractC1072652a.A01(simplePopoverFragment.mView);
        }
        super.cancel();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.A00.Bqr();
    }
}
