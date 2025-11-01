package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes7.dex */
public final class EO7 extends Handler {
    public final /* synthetic */ AbstractC35871H5j A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EO7(AbstractC35871H5j abstractC35871H5j) {
        super(Looper.getMainLooper());
        this.A00 = abstractC35871H5j;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        G3Y g3y = (G3Y) message.obj;
        AbstractC35871H5j abstractC35871H5j = this.A00;
        CharSequence charSequence = g3y.A03;
        C34040G1i c34040G1i = g3y.A02;
        FFw fFw = (FFw) abstractC35871H5j;
        if (c34040G1i == null) {
            C18960nH.A0N("AbstractContactPickerListFilter", "Received null results in publishResults()! Class name: %s", fFw.getClass().getCanonicalName());
        } else {
            Object obj = c34040G1i.A01;
            if (obj != null) {
                C34381GKv c34381GKv = (C34381GKv) obj;
                HMO hmo = fFw.A01;
                if (hmo != null) {
                    hmo.ClI(c34381GKv, charSequence);
                }
            }
        }
        InterfaceC36365HPq interfaceC36365HPq = g3y.A01;
        if (interfaceC36365HPq != null) {
            C34040G1i c34040G1i2 = g3y.A02;
            interfaceC36365HPq.C5c(c34040G1i2 != null ? c34040G1i2.A00 : -1);
        }
        if (g3y.A00 == abstractC35871H5j.A00) {
            Integer num = abstractC35871H5j.A04;
            Integer num2 = C0RG.A01;
            if (num != num2) {
                abstractC35871H5j.A04 = num2;
                InterfaceC36365HPq interfaceC36365HPq2 = g3y.A01;
                if (interfaceC36365HPq2 != null) {
                    interfaceC36365HPq2.CWG(num2);
                }
            }
        }
    }
}
