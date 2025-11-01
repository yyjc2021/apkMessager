package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import java.util.ArrayList;

/* renamed from: X.NgH, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49086NgH implements InterfaceC44638Kzx {
    public Bundle A00;
    public Bundle A01;
    public View.OnClickListener A02;
    public NOT A03;
    public OZQ A04;
    public C45156LTw A05;
    public C47664MmA A06;
    public N14 A07;
    public InterfaceC50561OYr A08;
    public ArrayList A09;

    @Override // p000X.InterfaceC44638Kzx
    public String AkF(Context context) {
        C24750yX.A0G(context, 0);
        return C18N.A0t(context, R.string._name_removed__res_0x7f14002b);
    }

    @Override // p000X.InterfaceC44638Kzx
    public Drawable As5(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC47016Maj.A00(context, C01892.fb_ic_info_circle_outline_24);
    }

    @Override // p000X.InterfaceC44638Kzx
    public View.OnClickListener B3D() {
        return this.A02;
    }

    @Override // p000X.InterfaceC44638Kzx
    public Drawable B3t(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC47016Maj.A00(context, C01892.fb_ic_info_circle_filled_24);
    }

    @Override // p000X.InterfaceC44638Kzx
    public void CI7(String str) {
    }

    @Override // p000X.InterfaceC44638Kzx
    public boolean isEnabled() {
        return true;
    }
}
