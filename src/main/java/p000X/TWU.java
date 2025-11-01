package p000X;

import android.content.DialogInterface;
import androidx.biometric.FingerprintDialogFragment;

/* loaded from: classes11.dex */
public final class TWU implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f3334$t;
    public final Object A00;

    public TWU(Object obj, int i) {
        this.f3334$t = i;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        InterfaceC44599KzJ interfaceC44599KzJ;
        switch (this.f3334$t) {
            case 0:
                ((FingerprintDialogFragment) this.A00).A04.A03(true);
                break;
            case 1:
                C18N.A1I(((TCW) this.A00).A01.edit(), C24N.A03, false);
                break;
            case 2:
                if (i == 0) {
                    CxN.A00((CxN) this.A00, true);
                    break;
                } else if (i == 1) {
                    CxN.A00((CxN) this.A00, false);
                    break;
                }
                break;
            case 3:
                dialogInterface.dismiss();
                C58346TAu c58346TAu = (C58346TAu) this.A00;
                if (c58346TAu != null && (interfaceC44599KzJ = c58346TAu.A00.A02) != null) {
                    interfaceC44599KzJ.AOh(null, C0RG.A15);
                    break;
                }
                break;
            default:
                dialogInterface.dismiss();
                break;
        }
    }
}
