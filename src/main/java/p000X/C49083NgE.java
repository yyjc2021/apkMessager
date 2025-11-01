package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.NgE, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49083NgE implements InterfaceC44638Kzx {
    public Context A00;
    public Bundle A01;
    public NOT A02;
    public C48333MzT A03;
    public InterfaceC50550OYb A04;
    public String A05;
    public boolean A06;

    @Override // p000X.InterfaceC44638Kzx
    public String AkF(Context context) {
        C24750yX.A0G(context, 0);
        return C18N.A0t(context, R.string._name_removed__res_0x7f14002c);
    }

    @Override // p000X.InterfaceC44638Kzx
    public Drawable As5(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC47016Maj.A00(context, C01892.fb_ic_on_this_day_outline_24);
    }

    @Override // p000X.InterfaceC44638Kzx
    public View.OnClickListener B3D() {
        return ViewOnClickListenerC48818NbV.A00(this, 16);
    }

    @Override // p000X.InterfaceC44638Kzx
    public Drawable B3t(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC47016Maj.A00(context, C01892.fb_ic_on_this_day_outline_24);
    }

    @Override // p000X.InterfaceC44638Kzx
    public void CI7(String str) {
    }

    @Override // p000X.InterfaceC44638Kzx
    public boolean isEnabled() {
        return true;
    }
}
