package p000X;

import android.content.Context;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p2p.service.model.transactions.FetchTransactionListParams;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class M2Y extends LT4 implements InterfaceC50557OYl {
    public static final String __redex_internal_original_name = "TransactionHistoryMessengerPayPreferences";
    public PreferenceCategory A00;
    public FbUserSession A01;
    public C4EB A02;
    public C28251Dj A03;
    public C48277MyU A04;
    public J78 A05;
    public MZF A06;
    public Executor A07;
    public final NjN A09 = AbstractC44814L6t.A0b();
    public final C0M4 A08 = AbstractC44814L6t.A0I();

    @Override // p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A01 = AbstractC44815L6u.A0B(this);
        this.A07 = ECH.A17();
        this.A06 = (MZF) AbstractC165617oR.A0l(this, 132091);
        this.A05 = (J78) AbstractC165617oR.A0l(this, 115217);
        this.A03 = (C28251Dj) AbstractC22356AkH.A0l(this, 66847);
        PreferenceCategory preferenceCategoryA0K = LT4.A0K(this);
        this.A00 = preferenceCategoryA0K;
        preferenceCategoryA0K.setLayoutResource(C01932._name_removed__res_0x7f1e065f);
        this.A00.setTitle(2132032954);
        LAW law = new LAW(this, 15);
        LAW law2 = new LAW(this, 16);
        C1Dq c1Dq = new C1Dq(this.A03);
        c1Dq.A05(law, "com.facebook.messaging.payment.ACTION_PAYMENT_TRANSACTION_CACHE_UPDATED");
        this.A02 = AbstractC93734aB.A0N(c1Dq, law2, "com.facebook.messaging.payment.ACTION_NEW_TRANSFER");
    }

    @Override // p000X.InterfaceC50557OYl
    public Preference B6q() {
        return this.A00;
    }

    @Override // p000X.InterfaceC50557OYl
    public boolean BaB() {
        return true;
    }

    @Override // p000X.InterfaceC50557OYl
    public ListenableFuture Bdq() {
        NjN njN = this.A09;
        FbUserSession fbUserSession = this.A01;
        AnonymousClass066.A00(fbUserSession);
        MJ0 mj0 = MJ0.ALL;
        FetchTransactionListParams fetchTransactionListParams = new FetchTransactionListParams();
        fetchTransactionListParams.A01 = mj0;
        fetchTransactionListParams.A00 = 3;
        Bundle bundleA07 = ECG.A07();
        bundleA07.putParcelable("fetchTransactionListParams", fetchTransactionListParams);
        return C2AA.A02(new L7T(this, 29), L7T.A00(NjN.A01(bundleA07, fbUserSession, njN, C18M.A00(426)), njN, 37), this.A07);
    }

    @Override // p000X.InterfaceC50557OYl
    public /* bridge */ /* synthetic */ void CCS(Object obj) {
        Preference preference;
        ImmutableList immutableList = (ImmutableList) obj;
        this.A00.removeAll();
        if (immutableList == null || immutableList.isEmpty()) {
            preference = new Preference(getContext());
            preference.setLayoutResource(C01932._name_removed__res_0x7f1e0601);
            preference.setTitle(2132032940);
        } else {
            for (int i = 0; i < Math.min(2, immutableList.size()); i++) {
                E e = immutableList.get(i);
                FbUserSession fbUserSession = this.A01;
                Context contextA04 = AbstractC44810L6p.A04(this, fbUserSession);
                C44992LId c44992LId = new C44992LId(contextA04);
                c44992LId.A00 = fbUserSession;
                c44992LId.A02 = e;
                c44992LId.A01 = (C49722Nvg) AbstractC272018e.A07(contextA04, 132188);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C48773Nai.A01(c44992LId, e, this, 8);
                this.A00.addPreference(c44992LId);
            }
            if (immutableList.size() <= 2 && !NOr.A04(this.A08)) {
                return;
            }
            preference = LT4.A0J(this);
            preference.setTitle(2132032963);
            C48772Nah.A01(preference, this, 11);
        }
        this.A00.addPreference(preference);
    }

    @Override // p000X.InterfaceC50557OYl
    public void CJY(C46956MYa c46956MYa) {
    }

    @Override // p000X.InterfaceC50557OYl
    public void D0q(C48277MyU c48277MyU) {
        this.A04 = c48277MyU;
    }

    @Override // p000X.InterfaceC50557OYl
    public void D2h(MWZ mwz) {
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroy() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(807316104);
        super.onDestroy();
        this.A02.DGl();
        C0DX.A08(-709059640, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(352406373);
        super.onResume();
        this.A02.Cm1();
        C0DX.A08(-1822533613, iA02);
    }
}
