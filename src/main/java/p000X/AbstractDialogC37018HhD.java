package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.os.Message;

/* renamed from: X.HhD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractDialogC37018HhD extends Dialog {
    public boolean A00;
    public boolean A01;
    public boolean A02;

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (!this.A02 && this.A01) {
            getContext();
            this.A02 = true;
            super.dismiss();
        }
        if (AbstractC127575zk.A00) {
            AbstractC127575zk.A00(this);
            AbstractC127575zk.A01(this);
            AbstractC127575zk.A02(this);
        } else {
            setCancelMessage(null);
            setDismissMessage(null);
            setOnShowListener(null);
        }
        for (Context context = getContext(); context instanceof ContextWrapper; context = AbstractC36435HSq.A0R(context)) {
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A01 = true;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A01 = false;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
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
        getContext();
        if (this.A00) {
            C5ET.A00(this);
            for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            }
        }
        this.A02 = false;
        super.show();
        for (Context context2 = getContext(); context2 instanceof ContextWrapper; context2 = AbstractC36435HSq.A0R(context2)) {
        }
    }
}
