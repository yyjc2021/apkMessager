package p000X;

import android.content.Context;
import com.facebook.messaging.highlightstab.xsharelibraries.composer.common.BaseHTBottomSheetDialogFragment;

/* renamed from: X.Ime, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogC39306Ime extends DialogC36869Hee {
    public final /* synthetic */ BaseHTBottomSheetDialogFragment A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC39306Ime(Context context, BaseHTBottomSheetDialogFragment baseHTBottomSheetDialogFragment, int i) {
        super(context, i);
        this.A00 = baseHTBottomSheetDialogFragment;
    }

    @Override // p000X.AbstractDialogC36569HYz, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (AbstractC127575zk.A00) {
            return;
        }
        setCancelMessage(null);
        setDismissMessage(null);
        setOnShowListener(null);
    }

    @Override // p000X.C0RW, android.app.Dialog
    public void onBackPressed() {
        C33331bj c33331bj = BaseHTBottomSheetDialogFragment.A05;
        super.onBackPressed();
    }
}
