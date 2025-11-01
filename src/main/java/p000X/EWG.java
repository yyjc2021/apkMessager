package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EWG extends C62082rd implements InterfaceC36323HNy {
    public static final String __redex_internal_original_name = "GroupInviteLinkSettingsFragment";
    public FbUserSession A00;
    public LithoView A01;
    public C32775FbW A02;
    public ThreadKey A03;
    public InterfaceC30151EAl A04;
    public final C273418w A05 = AbstractC22354AkF.A0V(this);
    public final C273418w A08 = C27791Ba.A01(this, 83093);
    public final C273418w A07 = C27791Ba.A01(this, 164038);
    public final C273418w A06 = ECG.A0N();
    public final C273418w A0A = AbstractC22354AkF.A0J();
    public final C273418w A09 = C273518x.A00(148153);

    public static final void A01(EWG ewg) {
        LithoView lithoView = ewg.A01;
        if (lithoView == null) {
            C24750yX.A0O("lithoView");
            throw C0RU.createAndThrow();
        }
        C0M4 c0m4 = ewg.A05.A00;
        MigColorScheme migColorSchemeA0i = AbstractC22354AkF.A0i(c0m4);
        EnumC45781zm enumC45781zm = EnumC45781zm.A0J;
        C29Y c29y = C29X.A02;
        lithoView.A11(new C24981BoY(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(AbstractC22354AkF.A0i(c0m4))), enumC45781zm, migColorSchemeA0i, EnumC49622Gn.CENTER, null));
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A04 = interfaceC30151EAl;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1468595730);
        Parcelable parcelableA0B = AbstractC22359AkK.A0B(this);
        if (parcelableA0B == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(798810653, iA02);
            throw illegalStateExceptionA0O;
        }
        this.A03 = (ThreadKey) parcelableA0B;
        this.A00 = C18P.A0L(this);
        LithoView lithoViewA0J = ECI.A0J(this);
        this.A01 = lithoViewA0J;
        lithoViewA0J.setId(R.id._name_removed__res_0x7f0b0996);
        LithoView lithoView = this.A01;
        if (lithoView == null) {
            C24750yX.A0O("lithoView");
            throw C0RU.createAndThrow();
        }
        C0DX.A08(-845446012, iA02);
        return lithoView;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        Resources resources;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        A01(this);
        InterfaceC30151EAl interfaceC30151EAl = this.A04;
        if (interfaceC30151EAl != null) {
            Context context = getContext();
            interfaceC30151EAl.CrA((context == null || (resources = context.getResources()) == null) ? null : resources.getString(2132023345));
        }
        AbstractC272018e.A05(147740);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            ThreadKey threadKey = this.A03;
            if (threadKey != null) {
                requireContext();
                C32775FbW c32775FbW = new C32775FbW();
                c32775FbW.A03 = fbUserSession;
                c32775FbW.A04 = AbstractC22354AkF.A0F();
                c32775FbW.A05 = C273518x.A00(65894);
                MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
                c32775FbW.A02 = mutableLiveDataA0A;
                LiveData liveDataSwitchMap = Transformations.switchMap(mutableLiveDataA0A, new C22395Akv(c32775FbW, 25));
                c32775FbW.A01 = liveDataSwitchMap;
                c32775FbW.A00 = Transformations.map(liveDataSwitchMap, HKV.A00);
                AbstractC22360AkL.A13(mutableLiveDataA0A, c32775FbW.A04, threadKey);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A02 = c32775FbW;
                c32775FbW.A00.observe(this, new C34570Gbh(this, 3));
                return;
            }
            str = "threadKey";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
