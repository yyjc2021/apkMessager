package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.NgB, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49080NgB implements InterfaceC44638Kzx {
    public OZQ A00;
    public InterfaceC50561OYr A01;
    public Integer A02;

    @Override // p000X.InterfaceC44638Kzx
    public String AkF(Context context) {
        C24750yX.A0G(context, 0);
        return C18N.A0t(context, R.string._name_removed__res_0x7f140036);
    }

    @Override // p000X.InterfaceC44638Kzx
    public Drawable As5(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC47016Maj.A00(context, C01892.fb_ic_privacy_filled_24);
    }

    @Override // p000X.InterfaceC44638Kzx
    public View.OnClickListener B3D() {
        return ViewOnClickListenerC48818NbV.A00(this, 23);
    }

    @Override // p000X.InterfaceC44638Kzx
    public Drawable B3t(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC47016Maj.A00(context, C01892.fb_ic_privacy_filled_24);
    }

    @Override // p000X.InterfaceC44638Kzx
    public void CI7(String str) {
        Uri uriA0D;
        this.A02 = (str == null || (uriA0D = AbstractC44812L6r.A0D(str)) == null || !AnonymousClass001.A1Q(uriA0D, "https")) ? C0RG.A0N : C0RG.A01;
    }

    @Override // p000X.InterfaceC44638Kzx
    public boolean isEnabled() {
        return true;
    }
}
