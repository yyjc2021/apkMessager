package p000X;

import android.content.DialogInterface;
import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.payments.p2m.attachreceipt.AttachReceiptActivity;
import com.facebook.payments.p2m.attachreceipt.AttachReceiptIntentHandlerActivity;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.JvW */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnDismissListenerC42103JvW implements DialogInterface.OnDismissListener {

    /* renamed from: $t */
    public final int f2293$t;
    public final Object A00;

    @NeverInline
    public DialogInterfaceOnDismissListenerC42103JvW(Object obj, int i) {
        this.f2293$t = i;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.f2293$t) {
            case 0:
            case 1:
            case 2:
            case 3:
                AbstractC22352AkD.A1R(this.A00);
                break;
            case 4:
                K4W k4w = (K4W) this.A00;
                CallerContext callerContext = K4W.A0B;
                k4w.A0A = null;
                break;
            case 5:
                AbstractC1072652a.A01((View) this.A00);
                break;
            case 6:
                AttachReceiptActivity.A1A((AttachReceiptActivity) this.A00);
                break;
            case 7:
                AttachReceiptIntentHandlerActivity.A1A((AttachReceiptIntentHandlerActivity) this.A00);
                break;
            case 8:
                ((AbstractViewOnFocusChangeListenerC38968IdE) this.A00).DKE();
                break;
            case 9:
                ((C09Z) this.A00).A0z();
                break;
            case 10:
                C42024Ju1 c42024Ju1 = (C42024Ju1) this.A00;
                c42024Ju1.A01 = null;
                c42024Ju1.A06 = null;
                c42024Ju1.A08 = null;
                c42024Ju1.A07 = null;
                DialogC39079Ifq dialogC39079Ifq = c42024Ju1.A04;
                if (dialogC39079Ifq != null) {
                    dialogC39079Ifq.setOnDismissListener(null);
                    break;
                }
                break;
            case 11:
                ((C40202J4q) this.A00).A02.invoke(C39552Iqt.A00);
                break;
        }
    }
}
