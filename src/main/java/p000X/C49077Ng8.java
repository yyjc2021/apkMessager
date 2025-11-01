package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.Ng8, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49077Ng8 implements InterfaceC44638Kzx {
    public OZQ A00;
    public InterfaceC50550OYb A01;
    public boolean A02;

    @Override // p000X.InterfaceC44638Kzx
    public String AkF(Context context) {
        C24750yX.A0G(context, 0);
        return C18N.A0t(context, R.string._name_removed__res_0x7f14002a);
    }

    @Override // p000X.InterfaceC44638Kzx
    public Drawable As5(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC47016Maj.A00(context, C01892.fb_ic_chevron_right_outline_24);
    }

    @Override // p000X.InterfaceC44638Kzx
    public View.OnClickListener B3D() {
        return ViewOnClickListenerC48818NbV.A00(this, 9);
    }

    @Override // p000X.InterfaceC44638Kzx
    public Drawable B3t(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC47016Maj.A00(context, C01892.fb_ic_chevron_right_outline_24);
    }

    @Override // p000X.InterfaceC44638Kzx
    public void CI7(String str) {
        this.A02 = this.A01.ADW();
    }

    @Override // p000X.InterfaceC44638Kzx
    public boolean isEnabled() {
        return this.A02;
    }
}
