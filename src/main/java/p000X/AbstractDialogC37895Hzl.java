package p000X;

import android.content.DialogInterface;
import android.os.Message;

/* renamed from: X.Hzl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractDialogC37895Hzl extends DialogC37024HhJ {
    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (AbstractC127575zk.A00) {
            AbstractC127575zk.A00(this);
            AbstractC127575zk.A01(this);
            AbstractC127575zk.A02(this);
        }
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
        super.setOnCancelListener(onCancelListener);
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

    @Override // android.app.Dialog
    public void show() {
        C5ET.A00(this);
        super.show();
    }
}
