package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class FfD {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public boolean A05;

    public final void A00(FbUserSession fbUserSession, String str) {
        if (str.equals("call_start")) {
            C273418w.A0G(this.A02);
        }
        if (this.A05) {
            return;
        }
        C118295hQ.A00(fbUserSession, (C118295hQ) C273418w.A0D(this.A03), "amd_prefetch_init");
        Context context = this.A00;
        C118295hQ.A01(fbUserSession, (C118295hQ) C273418w.A0D(this.A03), "amd_bloks_install", C18M.A00(465), String.valueOf(C18O.A1W(HXU.A00(context), C0RG.A01)), null);
        this.A05 = true;
        String strA0k = C18O.A0k(C177168Rh.A00((C177168Rh) C273418w.A0D(this.A02)), 36878934255666083L);
        new LGO(null, null, null, null, null, strA0k, "amd_bloks_cache_key", null, C3K5.A01(G23.A00(fbUserSession, (G23) C273418w.A0D(this.A04))), AnonymousClass001.A0t(), null, null, null, -1, 38220833, -1L, -1L, false, false);
        HashMap mapA01 = C3K5.A01(G23.A00(fbUserSession, (G23) C273418w.A0D(this.A04)));
        long jA08 = C18N.A08(C177168Rh.A00((C177168Rh) C273418w.A0D(this.A02)), 36597459279679314L);
        C273418w.A0G(((G23) C273418w.A0D(this.A04)).A01);
        AbstractC48679NHa.A02(context, strA0k, "amd_bloks_cache_key", mapA01, jA08);
    }
}
