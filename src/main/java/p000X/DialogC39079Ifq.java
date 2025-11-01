package p000X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ProgressBar;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.lang.ref.WeakReference;

/* renamed from: X.Ifq */
/* loaded from: classes8.dex */
public final class DialogC39079Ifq extends AbstractDialogC37895Hzl {
    public C0NH A00;
    public Object A01;
    public WeakReference A02;
    public ProgressBar A03;

    public boolean A05(boolean z) {
        boolean zIsShowing = super.isShowing();
        if (!z) {
            return zIsShowing;
        }
        if (!zIsShowing) {
            return false;
        }
        Window window = getWindow();
        window.getClass();
        return window.getDecorView().getWindowToken() != null;
    }

    @Override // p000X.AbstractDialogC37895Hzl, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (isShowing()) {
            WeakReference weakReference = this.A02;
            if (weakReference != null && weakReference.get() != null) {
                ((L0J) weakReference.get()).Bt5();
            }
            try {
                super.dismiss();
            } catch (IllegalArgumentException e) {
                C18960nH.A0H("ZeroNativeTemplateDialog", "IllegalArgumentException caught on dismiss()", e);
                this.A00.DBH(AbstractC36439HSu.A0J("ZeroNativeTemplateDialog", "IllegalArgumentException caught on dismiss()", e));
            }
        }
    }

    @Override // p000X.DialogC37024HhJ, android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        View viewInflate = getLayoutInflater().inflate(C01932._name_removed__res_0x7f1e082d, (ViewGroup) null, false);
        ProgressBar progressBar = (ProgressBar) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b06a9);
        this.A03 = progressBar;
        progressBar.setVisibility(0);
        C41642Jky c41642Jky = super.A00;
        c41642Jky.A0F = viewInflate;
        c41642Jky.A0V = false;
        super.onCreate(bundle);
    }

    @Override // p000X.AbstractDialogC37895Hzl, android.app.Dialog
    public void show() {
        try {
            super.show();
            getWindow().setLayout((int) (C18O.A08(getContext()).widthPixels * 0.9d), -2);
        } catch (WindowManager.BadTokenException e) {
            WeakReference weakReference = this.A02;
            if (weakReference != null && weakReference.get() != null) {
                ((L0J) weakReference.get()).BxF(this.A01);
            }
            C18960nH.A0H("ZeroNativeTemplateDialog", "ZeroNativeTemplateDialog caught BadTokenException on show()", e);
            this.A00.DBH(AbstractC36439HSu.A0J("ZeroNativeTemplateDialog", "ZeroNativeTemplateDialog caught BadTokenException on show()", e));
        }
    }
}
