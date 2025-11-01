package p000X;

import android.os.Bundle;
import android.preference.Preference;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class M2V extends LT4 implements InterfaceC50557OYl {
    public static final String __redex_internal_original_name = "P2pPaymentsMessengerPayPreferences";
    public FbUserSession A00;
    public C48277MyU A01;
    public Preference A02;
    public final C0M4 A04 = AbstractC44811L6q.A0E();
    public final C6UO A05 = AbstractC36440HSv.A0Q();
    public final C0M4 A03 = C271918d.A00(68409);

    @Override // p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = ECJ.A09(this);
        Preference preferenceA0J = LT4.A0J(this);
        preferenceA0J.setTitle(2132029985);
        C48772Nah.A01(preferenceA0J, this, 5);
        this.A02 = preferenceA0J;
    }

    @Override // p000X.InterfaceC50557OYl
    public Preference B6q() {
        return this.A02;
    }

    @Override // p000X.InterfaceC50557OYl
    public boolean BaB() {
        return false;
    }

    @Override // p000X.InterfaceC50557OYl
    public ListenableFuture Bdq() {
        return C1FJ.A01;
    }

    @Override // p000X.InterfaceC50557OYl
    public /* bridge */ /* synthetic */ void CCS(Object obj) {
    }

    @Override // p000X.InterfaceC50557OYl
    public void CJY(C46956MYa c46956MYa) {
    }

    @Override // p000X.InterfaceC50557OYl
    public void D0q(C48277MyU c48277MyU) {
        this.A01 = c48277MyU;
    }

    @Override // p000X.InterfaceC50557OYl
    public void D2h(MWZ mwz) {
    }
}
