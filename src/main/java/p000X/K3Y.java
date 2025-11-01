package p000X;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes8.dex */
public final class K3Y implements InterfaceC44571Kyr {
    public final AlertDialog.Builder A00;
    public final /* synthetic */ Context A01;

    public K3Y(Context context) {
        this.A01 = context;
        this.A00 = new AlertDialog.Builder(context);
    }

    @Override // p000X.InterfaceC44571Kyr
    public Dialog AIm() {
        return this.A00.create();
    }

    @Override // p000X.InterfaceC44571Kyr
    public void D1J(CharSequence charSequence) {
        this.A00.setMessage(charSequence);
    }

    @Override // p000X.InterfaceC44571Kyr
    public void D1l(DialogInterface.OnClickListener onClickListener, CharSequence charSequence) {
        this.A00.setNegativeButton(charSequence, onClickListener);
    }

    @Override // p000X.InterfaceC44571Kyr
    public void D3E(DialogInterface.OnClickListener onClickListener, CharSequence charSequence) {
        this.A00.setPositiveButton(charSequence, onClickListener);
    }

    @Override // p000X.InterfaceC44571Kyr
    public void D5b(CharSequence charSequence) {
        this.A00.setTitle(charSequence);
    }
}
