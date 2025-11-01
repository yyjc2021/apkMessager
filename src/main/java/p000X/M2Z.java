package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.auth.model.NuxFollowUpAction;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class M2Z extends LT4 implements InterfaceC50557OYl {
    public static final String __redex_internal_original_name = "RequestHistoryMessengerPayPreferences";
    public PreferenceCategory A00;
    public C4EB A01;
    public C28251Dj A02;
    public C1A9 A03;
    public C48277MyU A04;
    public J78 A05;
    public MZF A06;
    public MFS A07;
    public C186188pa A09;
    public Executor A0A;
    public final NjN A0B = AbstractC44814L6t.A0b();
    public boolean A08 = false;

    @Override // p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A0A = ECH.A17();
        this.A05 = (J78) AbstractC165617oR.A0l(this, 115217);
        this.A03 = (C1A9) C272118f.A01(66220);
        this.A06 = (MZF) AbstractC165617oR.A0l(this, 132091);
        this.A09 = (C186188pa) AbstractC272018e.A05(65545);
        this.A02 = (C28251Dj) AbstractC22356AkH.A0l(this, 66847);
        MFS mfs = (MFS) this.mArguments.getSerializable("payment_request_query_type");
        this.A07 = mfs;
        Preconditions.checkNotNull(mfs);
        PreferenceCategory preferenceCategoryA0K = LT4.A0K(this);
        this.A00 = preferenceCategoryA0K;
        preferenceCategoryA0K.setLayoutResource(C01932._name_removed__res_0x7f1e065f);
        this.A00.setTitle(this.A07 == MFS.INCOMING ? 2132023832 : 2132029929);
        this.A01 = AbstractC93734aB.A0N(new C1Dq(this.A02), new LAW(this, 13), "com.facebook.messaging.payment.ACTION_PAYMENT_REQUEST_CACHE_UPDATED");
    }

    @Override // p000X.InterfaceC50557OYl
    public Preference B6q() {
        return this.A00;
    }

    @Override // p000X.InterfaceC50557OYl
    public boolean BaB() {
        return this.A03.A06(32, false) && this.A08;
    }

    @Override // p000X.InterfaceC50557OYl
    public ListenableFuture Bdq() {
        if (!this.A03.A06(32, false)) {
            return C1FJ.A01;
        }
        return C2AA.A02(new L7T(this, 28), this.A0B.A06(AbstractC22358AkJ.A0N(requireContext()), this.A07), this.A0A);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    @Override // p000X.InterfaceC50557OYl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void CCS(Object obj) {
        boolean z;
        ImmutableList immutableList = (ImmutableList) obj;
        this.A00.removeAll();
        if (immutableList != null) {
            z = immutableList.isEmpty() ? false : true;
        }
        this.A08 = z;
        if (z) {
            for (int i = 0; i < Math.min(2, immutableList.size()); i++) {
                E e = immutableList.get(i);
                FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(requireContext());
                Context context = getContext();
                C44992LId c44992LId = new C44992LId(context);
                c44992LId.A00 = fbUserSessionA0N;
                c44992LId.A02 = e;
                c44992LId.A01 = (C49722Nvg) AbstractC272018e.A07(context, 132188);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C48773Nai.A01(c44992LId, e, this, 6);
                this.A00.addPreference(c44992LId);
            }
            if (immutableList.size() > 2) {
                Preference preferenceA0J = LT4.A0J(this);
                preferenceA0J.setTitle(2132032963);
                C48772Nah.A01(preferenceA0J, this, 9);
                this.A00.addPreference(preferenceA0J);
            }
        }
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

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(requireContext());
        if (i != 1) {
            super.onActivityResult(i, i2, intent);
        } else {
            if (i2 != -1 || intent == null) {
                return;
            }
            C48108Mts.A00(fbUserSessionA0N, (NuxFollowUpAction) intent.getParcelableExtra("nux_follow_up_action"), this.A09.A0A(getContext(), this.mFragmentManager, fbUserSessionA0N), 2132032859, 2132032858);
        }
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroy() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(1171617974);
        super.onDestroy();
        this.A01.DGl();
        C0DX.A08(-791046331, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1758997594);
        super.onResume();
        this.A01.Cm1();
        C0DX.A08(-1766189928, iA02);
    }
}
