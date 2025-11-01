package p000X;

import android.content.DialogInterface;
import android.view.KeyEvent;
import com.facebook.messaging.montage.composer.MontageComposerFragment;

/* renamed from: X.Jva */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnKeyListenerC42107Jva implements DialogInterface.OnKeyListener {

    /* renamed from: $t */
    public final int f2294$t;
    public final Object A00;

    public DialogInterfaceOnKeyListenerC42107Jva(Object obj, int i) {
        this.f2294$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    @Override // android.content.DialogInterface.OnKeyListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        boolean z;
        AbstractC48312Ay abstractC48312Ay;
        switch (this.f2294$t) {
            case 0:
                if (i != 4) {
                    return false;
                }
                z = true;
                if (keyEvent.getAction() != 1) {
                    return false;
                }
                abstractC48312Ay = (AbstractC48312Ay) this.A00;
                if (abstractC48312Ay.Bqr()) {
                    return false;
                }
                return z;
            case 1:
                if (i != 4 || keyEvent == null || keyEvent.getAction() != 1) {
                    return false;
                }
                ((AbstractC48312Ay) this.A00).Bqr();
                return true;
            default:
                MontageComposerFragment montageComposerFragment = (MontageComposerFragment) this.A00;
                z = true;
                if (!montageComposerFragment.A1V(keyEvent)) {
                    if (i != 4) {
                        return false;
                    }
                    abstractC48312Ay = montageComposerFragment;
                    if (keyEvent.getAction() != 1) {
                        return false;
                    }
                    if (abstractC48312Ay.Bqr()) {
                    }
                }
                return z;
        }
    }
}
