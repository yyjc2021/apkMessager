package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class LSp extends C62082rd {
    public static final String __redex_internal_original_name = "PaymentPinSyncControllerFragment";
    public FbUserSession A00;
    public C4EB A01;
    public C28251Dj A02;
    public InterfaceC50423ORz A03;
    public ListenableFuture A04;
    public Executor A05;

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = ECJ.A09(this);
        this.A02 = (C28251Dj) AbstractC22356AkH.A0l(this, 66847);
        this.A05 = ECH.A17();
        this.A01 = AbstractC93734aB.A0N(new C1Dq(this.A02), new LAW(this, 8), "com.facebook.payments.auth.ACTION_PIN_UPDATED");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(419878513);
        super.onDestroy();
        this.A01.DGl();
        C0DX.A08(-1581988809, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1318456528);
        super.onResume();
        this.A01.Cm1();
        C0DX.A08(-1068501879, iA02);
    }
}
