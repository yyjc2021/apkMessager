package p000X;

import android.os.Handler;
import androidx.media3.common.util.Util;

/* loaded from: classes10.dex */
public final class RHF implements InterfaceC56072RvM {
    public InterfaceC55890Rrr A00;
    public boolean A01;
    public final QRm A02;
    public final /* synthetic */ RHH A03;

    public RHF(RHH rhh, QRm qRm) {
        this.A03 = rhh;
        this.A02 = qRm;
    }

    @Override // p000X.InterfaceC56072RvM
    public void release() {
        Handler handler = this.A03.A02;
        AbstractC116205dI.A01(handler);
        Util.A0O(handler, new Runnable() { // from class: X.ROp
            public static final String __redex_internal_original_name = "DefaultDrmSessionManager$PreacquiredSessionReference$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                RHF rhf = this.A00;
                if (rhf.A01) {
                    return;
                }
                InterfaceC55890Rrr interfaceC55890Rrr = rhf.A00;
                if (interfaceC55890Rrr != null) {
                    interfaceC55890Rrr.Cmk(rhf.A02);
                }
                rhf.A03.A0F.remove(rhf);
                rhf.A01 = true;
            }
        });
    }
}
