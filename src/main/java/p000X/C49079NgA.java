package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.NgA, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49079NgA implements InterfaceC44638Kzx {
    public C47661Mm7 A00;
    public String A01;
    public boolean A02;

    @Override // p000X.InterfaceC44638Kzx
    public String AkF(Context context) {
        C24750yX.A0G(context, 0);
        String string = this.A02 ? context.getString(R.string._name_removed__res_0x7f140034) : C18O.A0f(context, "Unknown", R.string._name_removed__res_0x7f140033);
        C24750yX.A0C(string);
        return string;
    }

    @Override // p000X.InterfaceC44638Kzx
    public Drawable As5(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC47016Maj.A00(context, C01892.fb_ic_gen_ai_translate_outline_24);
    }

    @Override // p000X.InterfaceC44638Kzx
    public View.OnClickListener B3D() {
        return ViewOnClickListenerC48818NbV.A00(this, 22);
    }

    @Override // p000X.InterfaceC44638Kzx
    public Drawable B3t(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC47016Maj.A00(context, C01892.fb_ic_gen_ai_translate_outline_24);
    }

    @Override // p000X.InterfaceC44638Kzx
    public void CI7(String str) {
    }

    @Override // p000X.InterfaceC44638Kzx
    public boolean isEnabled() {
        return false;
    }
}
