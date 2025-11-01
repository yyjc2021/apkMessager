package p000X;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;

/* renamed from: X.JvQ */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnClickListenerC42097JvQ implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener, InterfaceC44406KwA, DialogInterface.OnKeyListener {
    public DialogInterfaceC37358Hog A00;
    public K21 A01;
    public K2O A02;

    @Override // p000X.InterfaceC44406KwA
    public void Bvy(K2O k2o, boolean z) {
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog;
        if ((z || k2o == this.A02) && (dialogInterfaceC37358Hog = this.A00) != null) {
            dialogInterfaceC37358Hog.dismiss();
        }
    }

    @Override // p000X.InterfaceC44406KwA
    public boolean CIQ(K2O k2o) {
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        K2O k2o = this.A02;
        K21 k21 = this.A01;
        C37279HmK c37279HmK = k21.A04;
        if (c37279HmK == null) {
            c37279HmK = new C37279HmK(k21);
            k21.A04 = c37279HmK;
        }
        k2o.A0I((K2Q) c37279HmK.getItem(i), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.A01.Bvy(this.A02, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.A00.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.A00.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.A02.A0D(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.A02.performShortcut(i, keyEvent, 0);
    }
}
