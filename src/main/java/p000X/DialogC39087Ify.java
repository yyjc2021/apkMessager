package p000X;

import android.content.Context;
import com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment;

/* renamed from: X.Ify */
/* loaded from: classes8.dex */
public final class DialogC39087Ify extends DialogC64822wf {
    public final /* synthetic */ SlidingSheetDialogFragment A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC39087Ify(Context context, SlidingSheetDialogFragment slidingSheetDialogFragment, int i) {
        super(context, slidingSheetDialogFragment, i);
        this.A00 = slidingSheetDialogFragment;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        if (this.A00.A1R()) {
            return;
        }
        super.onBackPressed();
    }
}
