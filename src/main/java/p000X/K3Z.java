package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes8.dex */
public final class K3Z implements InterfaceC44571Kyr {
    public final C41804Jnv A00;
    public final /* synthetic */ Context A01;

    public K3Z(Context context) {
        this.A01 = context;
        this.A00 = new C37893Hzj(context);
    }

    @Override // p000X.InterfaceC44571Kyr
    public Dialog AIm() {
        return this.A00.A00();
    }

    @Override // p000X.InterfaceC44571Kyr
    public void D1J(CharSequence charSequence) {
        this.A00.A0A(charSequence);
    }

    @Override // p000X.InterfaceC44571Kyr
    public void D1l(DialogInterface.OnClickListener onClickListener, CharSequence charSequence) {
    }

    @Override // p000X.InterfaceC44571Kyr
    public void D3E(DialogInterface.OnClickListener onClickListener, CharSequence charSequence) {
        this.A00.A08(onClickListener, charSequence);
    }

    @Override // p000X.InterfaceC44571Kyr
    public void D5b(CharSequence charSequence) {
        this.A00.A0B(charSequence);
    }
}
