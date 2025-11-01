package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.Ng1, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49071Ng1 implements InterfaceC44638Kzx {
    public InterfaceC50561OYr A00;

    @Override // p000X.InterfaceC44638Kzx
    public String AkF(Context context) {
        return "minimize the view";
    }

    @Override // p000X.InterfaceC44638Kzx
    public Drawable As5(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC47016Maj.A00(context, C01892.fb_ic_chevron_down_filled_24);
    }

    @Override // p000X.InterfaceC44638Kzx
    public View.OnClickListener B3D() {
        return ViewOnClickListenerC48818NbV.A00(this, 10);
    }

    @Override // p000X.InterfaceC44638Kzx
    public Drawable B3t(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC47016Maj.A00(context, C01892.fb_ic_chevron_down_filled_24);
    }

    @Override // p000X.InterfaceC44638Kzx
    public void CI7(String str) {
    }

    @Override // p000X.InterfaceC44638Kzx
    public boolean isEnabled() {
        return true;
    }
}
