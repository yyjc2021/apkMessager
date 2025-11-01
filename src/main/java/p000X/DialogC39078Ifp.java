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
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Ifp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogC39078Ifp extends AbstractDialogC37895Hzl {
    public double A00;
    public C0NH A01;
    public L0J A02;
    public Object A03;
    public ProgressBar A04;

    @Override // p000X.AbstractDialogC37895Hzl, android.app.Dialog, android.content.DialogInterface
    @NeverInline
    public void dismiss() {
        L0J l0j = this.A02;
        if (l0j != null) {
            l0j.Bt5();
        }
        super.dismiss();
    }

    @Override // p000X.DialogC37024HhJ, android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        View viewInflate = getLayoutInflater().inflate(C01932._name_removed__res_0x7f1e0827, (ViewGroup) null, false);
        View viewFindViewById = viewInflate.findViewById(R.id._name_removed__res_0x7f0b0268);
        C24750yX.A0K(viewFindViewById, "null cannot be cast to non-null type android.widget.ProgressBar");
        ProgressBar progressBar = (ProgressBar) viewFindViewById;
        this.A04 = progressBar;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        C41642Jky c41642Jky = super.A00;
        c41642Jky.A0F = viewInflate;
        c41642Jky.A0V = false;
        super.onCreate(bundle);
    }

    @Override // p000X.AbstractDialogC37895Hzl, android.app.Dialog
    public void show() {
        try {
            super.show();
            int i = (int) (C18O.A08(getContext()).widthPixels * this.A00);
            Window window = getWindow();
            if (window != null) {
                window.setLayout(i, -2);
            }
        } catch (WindowManager.BadTokenException e) {
            L0J l0j = this.A02;
            if (l0j != null) {
                l0j.BxF(this.A03);
            }
            C09D c09dA0J = AbstractC36439HSu.A0J("ZeroMessengerBloksDialog", "ZeroMessengerDialog throw BadTokenException", e);
            C0NH c0nh = this.A01;
            if (c0nh != null) {
                c0nh.DBH(c09dA0J);
            }
        }
    }
}
