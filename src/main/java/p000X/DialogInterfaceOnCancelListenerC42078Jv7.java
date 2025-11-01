package p000X;

import android.content.DialogInterface;
import android.net.Uri;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;

/* renamed from: X.Jv7 */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnCancelListenerC42078Jv7 implements DialogInterface.OnCancelListener {

    /* renamed from: $t */
    public final int f2284$t;
    public final Object A00;
    public final Object A01;

    public DialogInterfaceOnCancelListenerC42078Jv7(L6X l6x, C42024Ju1 c42024Ju1, int i) {
        this.f2284$t = i;
        this.A00 = c42024Ju1;
        this.A01 = l6x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        C42024Ju1 c42024Ju1;
        JY7 jy7;
        switch (this.f2284$t) {
            case 0:
                C53996QlE.A0A.A05(new C43286KcG((Uri) this.A01, (C41761Jn6) this.A00, "cancel"));
                return;
            case 1:
                ((BaseMigBottomSheetDialogFragment) this.A01).A1X();
                DialogInterface.OnCancelListener onCancelListener = (DialogInterface.OnCancelListener) this.A00;
                if (onCancelListener != null) {
                    onCancelListener.onCancel(dialogInterface);
                    return;
                }
                return;
            case 2:
                C36597Ha8.A0A((L02) this.A01, (C118825ig) this.A00);
                return;
            case 3:
                c42024Ju1 = (C42024Ju1) this.A00;
                InterfaceC44580Kz0 interfaceC44580Kz0 = (InterfaceC44580Kz0) this.A01;
                if (interfaceC44580Kz0 != null) {
                    interfaceC44580Kz0.ARE("interstitial_canceled");
                    break;
                }
                break;
            default:
                L6X l6x = (L6X) this.A01;
                if (l6x != 0) {
                    String strAuF = l6x.AuF();
                    KIL kil = (KIL) l6x;
                    if (kil.A04() && (jy7 = kil.A00) != null) {
                        AbstractC36437HSs.A1S(jy7, strAuF);
                        jy7.A03.markerEnd(jy7.A01, jy7.A00, (short) 4);
                    }
                }
                c42024Ju1 = (C42024Ju1) this.A00;
                break;
        }
        DialogC39079Ifq dialogC39079Ifq = c42024Ju1.A04;
        if (dialogC39079Ifq != null) {
            dialogC39079Ifq.setOnCancelListener(null);
        }
    }

    public DialogInterfaceOnCancelListenerC42078Jv7(Object obj, Object obj2, int i) {
        this.f2284$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }
}
