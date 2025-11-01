package p000X;

import android.content.Context;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.orca.R$layout.C01932;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes9.dex */
public final class M2X extends LT4 implements InterfaceC50557OYl {
    public static final String __redex_internal_original_name = "PaymentAccountEnabledStatusPayPreferences";
    public PreferenceCategory A00;
    public C4EB A01;
    public C28251Dj A02;
    public C44991LIc A03;
    public MWZ A04;
    public FbUserSession A06;
    public final NjN A07 = AbstractC44814L6t.A0b();
    public boolean A05 = true;

    @Override // p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A06 = AbstractC44815L6u.A0B(this);
        this.A02 = (C28251Dj) AbstractC22356AkH.A0l(this, 66847);
        PreferenceCategory preferenceCategoryA0K = LT4.A0K(this);
        this.A00 = preferenceCategoryA0K;
        preferenceCategoryA0K.setLayoutResource(C01932._name_removed__res_0x7f1e0661);
        Context context = getContext();
        C44991LIc c44991LIc = new C44991LIc(context);
        c44991LIc.A00 = (J8T) AbstractC272018e.A07(context, 115242);
        c44991LIc.setLayoutResource(C01932._name_removed__res_0x7f1e05fc);
        this.A03 = c44991LIc;
        this.A01 = AbstractC93734aB.A0N(new C1Dq(this.A02), new LAW(this, 10), "com.facebook.messaging.payment.ACTION_PAYMENT_ACCOUNT_ENABLED_STATUS_UPDATED");
    }

    @Override // p000X.InterfaceC50557OYl
    public Preference B6q() {
        return this.A00;
    }

    @Override // p000X.InterfaceC50557OYl
    public boolean BaB() {
        return !this.A05;
    }

    @Override // p000X.InterfaceC50557OYl
    public ListenableFuture Bdq() {
        NjN njN = this.A07;
        FbUserSession fbUserSession = this.A06;
        AnonymousClass066.A00(fbUserSession);
        return C2AA.A02(new L7T(njN, 42), NjN.A01(C18N.A0G(), fbUserSession, njN, C18M.A00(1311)), njN.A0E);
    }

    @Override // p000X.InterfaceC50557OYl
    public /* bridge */ /* synthetic */ void CCS(Object obj) {
        TreeJNI treeJNI = (TreeJNI) obj;
        this.A05 = treeJNI == null ? true : treeJNI.getBooleanValue(1464876847);
        this.A00.addPreference(this.A03);
        this.A04.A00(this.A05);
    }

    @Override // p000X.InterfaceC50557OYl
    public void CJY(C46956MYa c46956MYa) {
        this.A05 = c46956MYa.A00;
    }

    @Override // p000X.InterfaceC50557OYl
    public void D0q(C48277MyU c48277MyU) {
    }

    @Override // p000X.InterfaceC50557OYl
    public void D2h(MWZ mwz) {
        this.A04 = mwz;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroy() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(-1477358035);
        super.onDestroy();
        this.A01.DGl();
        C0DX.A08(-1214080557, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-96799274);
        super.onResume();
        this.A01.Cm1();
        C0DX.A08(-265605784, iA02);
    }
}
