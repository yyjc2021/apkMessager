package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Message;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;

/* renamed from: X.Hgm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogC36997Hgm extends DialogC36869Hee {
    public final /* synthetic */ BaseMigBottomSheetDialogFragment A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC36997Hgm(Context context, BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment, int i) {
        super(context, i);
        this.A00 = baseMigBottomSheetDialogFragment;
    }

    @Override // p000X.AbstractDialogC36569HYz, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.A00.A1Y();
        if (AbstractC127575zk.A00) {
            AbstractC127575zk.A00(this);
            AbstractC127575zk.A01(this);
            AbstractC127575zk.A02(this);
        } else {
            setCancelMessage(null);
            setDismissMessage(null);
            setOnShowListener(null);
        }
    }

    @Override // p000X.C0RW, android.app.Dialog
    public void onBackPressed() {
        BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = this.A00;
        baseMigBottomSheetDialogFragment.A1W();
        if (baseMigBottomSheetDialogFragment.A1a()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void setCancelMessage(Message message) {
        if (AbstractC127575zk.A00) {
            AbstractC127575zk.A00(this);
        }
        super.setCancelMessage(message);
    }

    @Override // android.app.Dialog
    public void setDismissMessage(Message message) {
        if (AbstractC127575zk.A00) {
            AbstractC127575zk.A01(this);
        }
        super.setDismissMessage(message);
    }

    @Override // android.app.Dialog
    public void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        if (AbstractC127575zk.A00) {
            AbstractC127575zk.A00(this);
        }
        super.setOnCancelListener(new DialogInterfaceOnCancelListenerC42078Jv7(onCancelListener, this.A00, 1));
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        if (AbstractC127575zk.A00) {
            AbstractC127575zk.A01(this);
        }
        super.setOnDismissListener(onDismissListener);
    }

    @Override // android.app.Dialog
    public void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        if (AbstractC127575zk.A00) {
            AbstractC127575zk.A02(this);
        }
        super.setOnShowListener(onShowListener);
    }
}
