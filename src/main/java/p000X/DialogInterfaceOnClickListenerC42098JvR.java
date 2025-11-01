package p000X;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import android.widget.ListView;

/* renamed from: X.JvR */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnClickListenerC42098JvR implements DialogInterface.OnClickListener, L01 {
    public DialogInterfaceC37358Hog A00;
    public CharSequence A01;
    public ListAdapter A02;
    public final /* synthetic */ C37347HoQ A03;

    public DialogInterfaceOnClickListenerC42098JvR(C37347HoQ c37347HoQ) {
        this.A03 = c37347HoQ;
    }

    @Override // p000X.L01
    public Drawable Aao() {
        return null;
    }

    @Override // p000X.L01
    public CharSequence Arl() {
        return this.A01;
    }

    @Override // p000X.L01
    public int Arp() {
        return 0;
    }

    @Override // p000X.L01
    public int BN4() {
        return 0;
    }

    @Override // p000X.L01
    public boolean BbF() {
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog = this.A00;
        if (dialogInterfaceC37358Hog != null) {
            return dialogInterfaceC37358Hog.isShowing();
        }
        return false;
    }

    @Override // p000X.L01
    public void Cw0(ListAdapter listAdapter) {
        this.A02 = listAdapter;
    }

    @Override // p000X.L01
    public void Cwb(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // p000X.L01
    public void Czn(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // p000X.L01
    public void Czo(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // p000X.L01
    public void D3f(CharSequence charSequence) {
        this.A01 = charSequence;
    }

    @Override // p000X.L01
    public void D66(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // p000X.L01
    public void D9N(int i, int i2) {
        if (this.A02 != null) {
            C37347HoQ c37347HoQ = this.A03;
            HT8 ht8 = new HT8(c37347HoQ.A01);
            CharSequence charSequence = this.A01;
            if (charSequence != null) {
                ht8.A0P(charSequence);
            }
            ListAdapter listAdapter = this.A02;
            int selectedItemPosition = c37347HoQ.getSelectedItemPosition();
            C40243J6g c40243J6g = ht8.A00;
            c40243J6g.A0G = listAdapter;
            c40243J6g.A07 = this;
            c40243J6g.A00 = selectedItemPosition;
            c40243J6g.A0O = true;
            DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = ht8.A0L();
            this.A00 = dialogInterfaceC37358HogA0L;
            ListView listView = dialogInterfaceC37358HogA0L.A00.A0N;
            listView.setTextDirection(i);
            listView.setTextAlignment(i2);
            this.A00.show();
        }
    }

    @Override // p000X.L01
    public void dismiss() {
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog = this.A00;
        if (dialogInterfaceC37358Hog != null) {
            dialogInterfaceC37358Hog.dismiss();
            this.A00 = null;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        C37347HoQ c37347HoQ = this.A03;
        c37347HoQ.setSelection(i);
        if (c37347HoQ.getOnItemClickListener() != null) {
            c37347HoQ.performItemClick(null, i, this.A02.getItemId(i));
        }
        dismiss();
    }
}
