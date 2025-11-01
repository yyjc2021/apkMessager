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
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B65 extends C62082rd implements InterfaceC36323HNy {
    public static final String __redex_internal_original_name = "ChannelInviteLinkFragment";
    public FbUserSession A00;
    public LithoView A01;
    public C22724AqU A02;
    public CVG A03;
    public Community A04;
    public ThreadKey A05;
    public ThreadSummary A06;
    public InterfaceC30151EAl A07;
    public final C273418w A08 = AbstractC22354AkF.A0V(this);
    public final C273418w A0A = AbstractC165607oQ.A0J();
    public final C273418w A09 = AbstractC165607oQ.A0L();

    public static final void A01(B65 b65) {
        LithoView lithoView = b65.A01;
        if (lithoView == null) {
            AbstractC22352AkD.A12();
            throw C0RU.createAndThrow();
        }
        C0M4 c0m4 = b65.A08.A00;
        MigColorScheme migColorSchemeA0i = AbstractC22354AkF.A0i(c0m4);
        EnumC45781zm enumC45781zm = EnumC45781zm.A0J;
        C29Y c29y = C29X.A02;
        lithoView.A11(new C24981BoY(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(AbstractC22354AkF.A0i(c0m4))), enumC45781zm, migColorSchemeA0i, EnumC49622Gn.CENTER, null));
    }

    public static final boolean A02(B65 b65, boolean z) {
        C182188hi c182188hi = (C182188hi) AbstractC272018e.A05(67832);
        FbUserSession fbUserSession = b65.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        b65.requireContext();
        return z && C182188hi.A00(c182188hi.A01(fbUserSession, b65.A06));
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A07 = interfaceC30151EAl;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-2078384808);
        Parcelable parcelable = requireArguments().getParcelable("THREAD_KEY");
        if (parcelable == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(369488332, iA02);
            throw illegalStateExceptionA0O;
        }
        this.A05 = (ThreadKey) parcelable;
        this.A01 = AbstractC22360AkL.A0Q(this);
        this.A02 = AbstractC165627oS.A0a();
        LithoView lithoView = this.A01;
        if (lithoView == null) {
            AbstractC22352AkD.A12();
            throw C0RU.createAndThrow();
        }
        C0DX.A08(1127101578, iA02);
        return lithoView;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        Resources resources;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        A01(this);
        InterfaceC30151EAl interfaceC30151EAl = this.A07;
        if (interfaceC30151EAl != null) {
            Context context = getContext();
            interfaceC30151EAl.CrA((context == null || (resources = context.getResources()) == null) ? null : resources.getString(2132023345));
        }
        AbstractC272018e.A05(147695);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            ThreadKey threadKey = this.A05;
            if (threadKey == null) {
                str = "threadKey";
            } else {
                Context contextRequireContext = requireContext();
                CVG cvg = new CVG();
                cvg.A05 = AbstractC22354AkF.A0F();
                cvg.A06 = C273518x.A00(65894);
                MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
                cvg.A04 = mutableLiveDataA0A;
                LiveData liveDataSwitchMap = Transformations.switchMap(mutableLiveDataA0A, C29968E3j.A00(cvg, 32));
                cvg.A02 = liveDataSwitchMap;
                cvg.A03 = AbstractC22352AkD.A0A();
                LiveData liveDataDistinctUntilChanged = Transformations.distinctUntilChanged(Transformations.map(liveDataSwitchMap, C29815Dyw.A00));
                cvg.A01 = liveDataDistinctUntilChanged;
                cvg.A00 = Transformations.switchMap(liveDataDistinctUntilChanged, new C22732Aqe(20, fbUserSession, cvg, contextRequireContext));
                AbstractC22360AkL.A13(mutableLiveDataA0A, cvg.A05, threadKey);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A03 = cvg;
                str = "channelInviteLinkViewData";
                DGL.A00(this, cvg.A01, C29968E3j.A00(this, 30), 26);
                CVG cvg2 = this.A03;
                if (cvg2 != null) {
                    DGL.A00(this, cvg2.A00, C29968E3j.A00(this, 31), 26);
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
