package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import java.util.List;

/* renamed from: X.NgK */
/* loaded from: classes9.dex */
public final class C49088NgK implements InterfaceC44638Kzx {
    public final /* synthetic */ InterfaceC44638Kzx A00;
    public final /* synthetic */ C49119Ngq A01;
    public final /* synthetic */ List A02;
    public final /* synthetic */ List A03;
    public final /* synthetic */ List A04;

    public C49088NgK(InterfaceC44638Kzx interfaceC44638Kzx, C49119Ngq c49119Ngq, List list, List list2, List list3) {
        this.A01 = c49119Ngq;
        this.A04 = list;
        this.A03 = list2;
        this.A02 = list3;
        this.A00 = interfaceC44638Kzx;
    }

    @Override // p000X.InterfaceC44638Kzx
    public String AkF(Context context) {
        C24750yX.A0G(context, 0);
        return C18N.A0t(context, R.string._name_removed__res_0x7f140021);
    }

    @Override // p000X.InterfaceC44638Kzx
    public Drawable As5(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC47016Maj.A00(context, C01892.fb_ic_dots_3_vertical_outline_16);
    }

    @Override // p000X.InterfaceC44638Kzx
    public View.OnClickListener B3D() {
        C49119Ngq c49119Ngq = this.A01;
        List list = this.A04;
        return new ViewOnClickListenerC48805NbI(0, this.A03, this.A00, list, this.A02, c49119Ngq);
    }

    @Override // p000X.InterfaceC44638Kzx
    public Drawable B3t(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC47016Maj.A00(context, C01892.fb_ic_dots_3_vertical_outline_16);
    }

    @Override // p000X.InterfaceC44638Kzx
    public void CI7(String str) {
    }

    @Override // p000X.InterfaceC44638Kzx
    public boolean isEnabled() {
        return true;
    }
}
