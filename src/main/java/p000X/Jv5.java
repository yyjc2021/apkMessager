package p000X;

import android.content.DialogInterface;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.payments.p2m.attachreceipt.AttachReceiptIntentHandlerActivity;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes8.dex */
public final class Jv5 implements DialogInterface.OnCancelListener {

    /* renamed from: $t */
    public final int f2283$t;
    public final Object A00;

    public Jv5(Object obj, int i) {
        this.f2283$t = i;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        switch (this.f2283$t) {
            case 0:
                KCH kch = (KCH) ((InterfaceC44278Ktz) this.A00);
                KD6 kd6 = kch.A02;
                MediaResource mediaResource = kd6.A0B;
                if (mediaResource != null) {
                    kd6.A07.A00(mediaResource);
                    kd6.A02(kch.A03);
                    kd6.A0B = null;
                    break;
                }
                break;
            case 1:
                AttachReceiptIntentHandlerActivity.A1A((AttachReceiptIntentHandlerActivity) this.A00);
                break;
            case 2:
                C46350Lxg c46350Lxg = (C46350Lxg) this.A00;
                SettableFuture settableFuture = c46350Lxg.A0G;
                if (settableFuture != null) {
                    settableFuture.set(MG4.CANCELLED);
                    c46350Lxg.A0G = null;
                    break;
                }
                break;
            case 3:
                InterfaceC44459Kx1 interfaceC44459Kx1 = ((C48177MvN) this.A00).A01;
                if (interfaceC44459Kx1 != null) {
                    interfaceC44459Kx1.CGx();
                    break;
                }
                break;
            case 4:
                ((C209479xd) this.A00).A00();
                break;
        }
    }
}
