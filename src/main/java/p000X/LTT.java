package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LTT extends C62082rd implements InterfaceC36323HNy {
    public static final String __redex_internal_original_name = "GroupProactiveMetaAiResponseSettingsFragment";
    public FbUserSession A01;
    public LithoView A02;
    public ThreadKey A03;
    public InterfaceC30151EAl A04;
    public boolean A05;
    public boolean A06;
    public final C273418w A07 = C273318u.A02(this, 66203);
    public long A00 = -1;

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = C18P.A0L(this);
    }

    public final void A1X(boolean z) {
        this.A06 = z;
        LithoView lithoView = this.A02;
        if (lithoView != null) {
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A07);
            boolean z2 = this.A06;
            C47759Mni c47759Mni = new C47759Mni(this);
            C24750yX.A0G(migColorSchemeA0o, 1);
            C24237BcY c24237BcY = new C24237BcY();
            c24237BcY.A01 = migColorSchemeA0o;
            c24237BcY.A02 = z2;
            c24237BcY.A00 = c47759Mni;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (this.A05) {
                lithoView.A11(c24237BcY);
            } else {
                ECI.A1N(c24237BcY, lithoView.A0A, lithoView);
                this.A05 = true;
            }
        }
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A04 = interfaceC30151EAl;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(974835918);
        Bundle bundle2 = this.mArguments;
        Parcelable parcelable = bundle2 != null ? bundle2.getParcelable("thread_key") : null;
        Parcelable.Creator creator = ThreadKey.CREATOR;
        C24750yX.A0D(creator);
        this.A03 = (ThreadKey) AbstractC08260Ek.A01(creator, parcelable, ThreadKey.class);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayout = new FrameLayout(contextRequireContext);
        frameLayout.setClickable(true);
        LithoView lithoView = new LithoView(contextRequireContext);
        this.A02 = lithoView;
        frameLayout.addView(lithoView);
        C0DX.A08(-1937503608, iA02);
        return frameLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1040663677);
        this.A02 = null;
        super.onDestroyView();
        C0DX.A08(328568645, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        ThreadKey threadKey = this.A03;
        if (threadKey != null) {
            bundle.putParcelable("thread_key", new OpaqueParcelable(threadKey));
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        ThreadKey threadKey = this.A03;
        if (threadKey != null) {
            AbstractC272018e.A05(147736);
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            MV3 mv3 = new MV3();
            mv3.A03 = fbUserSession;
            mv3.A04 = C273518x.A00(67682);
            mv3.A05 = C273518x.A00(65894);
            MutableLiveData mutableLiveData = new MutableLiveData();
            mv3.A02 = mutableLiveData;
            LiveData liveDataSwitchMap = Transformations.switchMap(mutableLiveData, new C22395Akv(mv3, 33));
            mv3.A01 = liveDataSwitchMap;
            mv3.A00 = Transformations.map(liveDataSwitchMap, OPf.A00);
            ((C22G) C273418w.A0D(mv3.A04)).A00(mutableLiveData, threadKey);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            mv3.A00.observe(this, new C48897Nct(this, threadKey, 2));
        }
        InterfaceC30151EAl interfaceC30151EAl = this.A04;
        if (interfaceC30151EAl != null) {
            interfaceC30151EAl.CrB(requireContext().getString(2132023389), null);
        }
    }
}
