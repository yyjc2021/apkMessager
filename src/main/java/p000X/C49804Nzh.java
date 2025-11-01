package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.orca.R;

/* renamed from: X.Nzh */
/* loaded from: classes9.dex */
public final class C49804Nzh implements InterfaceC55810Rq4 {
    public final /* synthetic */ C46893MVa A00;

    public C49804Nzh(C46893MVa c46893MVa) {
        this.A00 = c46893MVa;
    }

    @Override // p000X.InterfaceC55810Rq4
    public void C4v() {
        ECH.A1T(ECH.A0e(this.A00.A05), R.string._name_removed__res_0x7f1400b9);
    }

    @Override // p000X.InterfaceC55810Rq4
    public void onSuccess() {
        C46893MVa c46893MVa = this.A00;
        C273418w.A0G(c46893MVa.A03);
        Context context = (Context) C273418w.A0D(c46893MVa.A04);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean(AbstractC36434HSp.A00(206), true);
        N4N.A00(context, bundleA0G, AbstractC36434HSp.A00(174), false);
    }
}
