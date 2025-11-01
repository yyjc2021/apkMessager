package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes6.dex */
public final class C76 extends AbstractC25831CFz implements InterfaceC36323HNy {
    public static final String __redex_internal_original_name = "MessageExpirationFragment";
    public FbUserSession A03;
    public InterfaceC30151EAl A04;
    public Integer A05;
    public Integer A06;
    public boolean A07;
    public MXJ A08;
    public final C273418w A0A = AbstractC22354AkF.A0V(this);
    public final C273418w A0C = AbstractC165607oQ.A0K();
    public final C273418w A09 = C273318u.A00(67734);
    public final C273418w A0B = C273318u.A00(68481);
    public long A02 = -1;
    public int A01 = -1;
    public int A00 = -1;
    public final InterfaceC30080E7r A0D = new C28155DOf(this);

    public static final ThreadKey A01(C76 c76) {
        long j = c76.A02;
        if (j < 0) {
            return null;
        }
        return c76.A07 ? ThreadKey.A01(j) : ThreadKey.A02(j);
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A03 = fbUserSessionA0L;
        if (fbUserSessionA0L == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        this.A08 = (MXJ) C1C7.A05(fbUserSessionA0L, 131547);
        if (bundle != null) {
            this.A02 = bundle.getLong("msys_thread_pk");
            this.A07 = bundle.getBoolean("is_group_thread");
        }
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A04 = interfaceC30151EAl;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 89890225);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        Bundle bundleRequireArguments = requireArguments();
        this.A02 = bundleRequireArguments.getLong("msys_thread_pk");
        this.A07 = bundleRequireArguments.getBoolean("is_group_thread");
        ThreadKey threadKeyA01 = A01(this);
        if (threadKeyA01 != null) {
            E9N e9nA0Z = AbstractC22359AkK.A0Z();
            FbUserSession fbUserSession = this.A03;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            DGL.A00(getViewLifecycleOwner(), Transformations.distinctUntilChanged(Transformations.map(e9nA0Z.AU8(fbUserSession, threadKeyA01), E0K.A00)), new C29959E3a(this, 39), 94);
        }
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(-2130463831, iA05);
        return lithoViewA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        String str;
        int iA02 = C0DX.A02(-1269140434);
        C273418w.A0G(this.A09);
        if (this.A03 != null) {
            boolean zA1X = C18N.A1X(C1CO.A08(), 36325609324173978L);
            int i = this.A01;
            int i2 = this.A00;
            if (!zA1X ? i != i2 : !(i == i2 && C24750yX.areEqual(this.A05, this.A06))) {
                ThreadKey threadKeyA01 = A01(this);
                if (threadKeyA01 != null) {
                    MXJ mxj = this.A08;
                    if (mxj == null) {
                        str = "messageExpirationHelper";
                    } else {
                        requireContext();
                        ListenableFuture listenableFutureA09 = C1E6.A09(mxj.A00(threadKeyA01, this.A05, this.A01, 2L));
                        C273418w.A0J(this.A0C, C28534DcO.A00(this, 53), listenableFutureA09);
                    }
                }
            }
            super.onPause();
            C0DX.A08(1246013913, iA02);
            return;
        }
        str = "fbUserSession";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1042216163);
        super.onResume();
        A1d();
        C0DX.A08(923726297, iA02);
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) throws NoSuchMethodException, SecurityException {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        long j = this.A02;
        boolean z = this.A07;
        bundle.putLong("msys_thread_pk", j);
        bundle.putBoolean("is_group_thread", z);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(2063272992);
        super.onStart();
        InterfaceC30151EAl interfaceC30151EAl = this.A04;
        if (interfaceC30151EAl != null) {
            interfaceC30151EAl.Cr9(2132025804);
        }
        C0DX.A08(-1518679347, iA02);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onStop() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(1857489223);
        LithoView lithoView = ((AbstractC25831CFz) this).A01;
        if (lithoView != null) {
            lithoView.A0m();
        }
        super.onStop();
        C0DX.A08(-1120507673, iA02);
    }
}
