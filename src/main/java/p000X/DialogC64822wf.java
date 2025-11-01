package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Message;
import android.view.MotionEvent;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.2wf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class DialogC64822wf extends Dialog {
    public final /* synthetic */ AbstractC48312Ay A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC64822wf(Context context, AbstractC48312Ay abstractC48312Ay, int i) {
        super(context, i);
        this.A00 = abstractC48312Ay;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (AbstractC127575zk.A00) {
            AbstractC127575zk.A00(this);
            AbstractC127575zk.A01(this);
            AbstractC127575zk.A02(this);
        } else {
            setCancelMessage(null);
            setDismissMessage(null);
            setOnShowListener(null);
        }
        AbstractC48312Ay abstractC48312Ay = this.A00;
        for (C42341tX c42341tX : ((C42331tW) abstractC48312Ay.mNavigationObserver.get()).A01) {
            if (C273418w.A0D(c42341tX.A01) == C02P.A0D) {
                ((C1PD) C273418w.A0D(c42341tX.A00)).A07(abstractC48312Ay);
            }
        }
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        C5EW c5ew = (C5EW) this.A00.mDialogFragmentEventListenerDispatcher.get();
        Iterator it = c5ew.A00.iterator();
        while (it.hasNext()) {
            ((C4H4) it.next()).CaY(motionEvent);
        }
        Set set = c5ew.A01;
        synchronized (set) {
            try {
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    ((C4H4) it2.next()).CaY(motionEvent);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (IllegalStateException e) {
            if (!"already recycled once".equals(e.getMessage()) || Build.VERSION.SDK_INT < 35) {
                throw e;
            }
            C18960nH.A0I(AbstractC48312Ay.__redex_internal_original_name, "Maybe attempted to dispatch TouchEvent for already recycled TouchTarget (Android 15 specific for Pixels)", e);
            return false;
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
        getContext();
        try {
            super.show();
        } catch (IllegalStateException e) {
            C18O.A0D().softReport(AbstractC48312Ay.__redex_internal_original_name, "Attempted to show dialog fragment in bad state (already shown)", e);
        }
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
        }
    }
}
