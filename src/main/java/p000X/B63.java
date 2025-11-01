package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.memberlist.model.ParticipantsListSource;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B63 extends C62082rd implements InterfaceC36323HNy {
    public static final String __redex_internal_original_name = "DiscoverableChatsMembersFragment";
    public int A00;
    public FbUserSession A01;
    public InterfaceC875145m A02;
    public LithoView A03;
    public ThreadKey A04;
    public ThreadSummary A05;
    public CXU A06;
    public C134896Ul A07;
    public List A08;
    public boolean A09;
    public InterfaceC30151EAl A0A;
    public final AbstractC89334Eq A0B;
    public final C273418w A0C = AbstractC22354AkF.A0V(this);
    public final C273418w A0D = C273318u.A02(this, 65790);
    public final C273418w A0E = AbstractC22354AkF.A0F();
    public final C273418w A0F = C273518x.A00(65894);
    public final InterfaceC30070E7h A0G;
    public final E9W A0H;
    public final InterfaceC30071E7i A0I;
    public final C45J A0J;
    public final LiveData A0K;
    public final MutableLiveData A0L;
    public final Observer A0M;
    public final Observer A0N;

    public B63() {
        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
        this.A0L = mutableLiveDataA0A;
        this.A0K = Transformations.switchMap(mutableLiveDataA0A, C22404Al4.A0B(this, 29));
        this.A08 = C17700kr.A00;
        this.A09 = true;
        this.A0N = new DGJ(this, 25);
        this.A0M = new DGJ(this, 24);
        this.A0G = new C28129DNe(this);
        this.A0H = new C28132DNh(this, 1);
        this.A0J = DQ5.A00;
        this.A0B = new C37556Hsp(new C22590Ao9(this, 42));
        this.A0I = new C28133DNi();
    }

    public static final void A01(B63 b63, User user) {
        String str;
        C8VI c8vi = (C8VI) C273418w.A0D(b63.A0D);
        FbUserSession fbUserSession = b63.A01;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            Context contextRequireContext = b63.requireContext();
            ThreadKey threadKey = b63.A04;
            if (threadKey != null) {
                C0X0 parentFragmentManager = b63.getParentFragmentManager();
                ImmutableMap immutableMap = RegularImmutableMap.A03;
                ThreadKey threadKey2 = b63.A04;
                if (threadKey2 != null) {
                    C2N6.A07(immutableMap, "metadata");
                    c8vi.A02(contextRequireContext, parentFragmentManager, fbUserSession, EnumC28011By.A0M, threadKey, user, null, new ContextualProfileLoggingData(threadKey2, immutableMap, "user_list_item", "user_list_item", false));
                    return;
                }
            }
            str = "threadKey";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = C18P.A0L(this);
        if (bundle != null) {
            this.A00 = bundle.getInt("selected_tab_index");
        }
        Parcelable parcelableA0B = AbstractC22359AkK.A0B(this);
        if (parcelableA0B == null) {
            throw C18N.A0j();
        }
        this.A04 = (ThreadKey) parcelableA0B;
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        C24750yX.A0G(interfaceC30151EAl, 0);
        this.A0A = interfaceC30151EAl;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1587294822);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A03 = lithoViewA0Q;
        C0DX.A08(-1281187698, iA02);
        return lithoViewA0Q;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        bundle.putInt("selected_tab_index", this.A00);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-1878827373);
        super.onStart();
        CXU cxu = this.A06;
        if (cxu != null) {
            Observer observer = this.A0N;
            C24750yX.A0G(observer, 0);
            AbstractC22353AkE.A0I(cxu.A06).observeForever(observer);
            cxu.A03.observeForever(cxu.A00);
            CXU cxu2 = this.A06;
            if (cxu2 != null) {
                Observer observer2 = this.A0M;
                C24750yX.A0G(observer2, 0);
                AbstractC22353AkE.A0I(cxu2.A05).observeForever(observer2);
                C23115AxR c23115AxR = cxu2.A03;
                C26976Cme c26976Cme = cxu2.A04;
                C24750yX.A0G(c26976Cme, 0);
                c23115AxR.A05 = c26976Cme;
                C0DX.A08(-399495207, iA02);
                return;
            }
        }
        C24750yX.A0O("membersViewData");
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(-1756918505);
        super.onStop();
        CXU cxu = this.A06;
        if (cxu != null) {
            Observer observer = this.A0N;
            C24750yX.A0G(observer, 0);
            AbstractC22353AkE.A0I(cxu.A06).removeObserver(observer);
            cxu.A03.removeObserver(cxu.A00);
            CXU cxu2 = this.A06;
            if (cxu2 != null) {
                Observer observer2 = this.A0M;
                C24750yX.A0G(observer2, 0);
                AbstractC22353AkE.A0I(cxu2.A05).removeObserver(observer2);
                cxu2.A03.A05 = null;
                C0DX.A08(1581688796, iA02);
                return;
            }
        }
        C24750yX.A0O("membersViewData");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A02 = AbstractC44921yC.A00(view);
        AbstractC272018e.A05(147926);
        this.A07 = (C134896Ul) AbstractC165617oR.A0l(this, 67068);
        ThreadKey threadKey = this.A04;
        if (threadKey != null) {
            Context contextRequireContext = requireContext();
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                CXU cxu = new CXU();
                cxu.A02 = threadKey;
                cxu.A06 = AnonymousClass016.A01(C29420DsL.A00);
                cxu.A05 = AnonymousClass016.A01(C29419DsK.A00);
                cxu.A01 = AbstractC22354AkF.A0F();
                C273418w.A0G(C273318u.A01(contextRequireContext, 147925));
                C22G c22gA0G = AbstractC22357AkI.A0G(cxu.A01);
                C24750yX.A0G(c22gA0G, 4);
                C23115AxR c23115AxR = new C23115AxR(C17700kr.A00);
                c23115AxR.A03 = threadKey;
                c23115AxR.A00 = contextRequireContext;
                c23115AxR.A01 = fbUserSession;
                c23115AxR.A02 = c22gA0G;
                c23115AxR.A07 = "";
                c23115AxR.A04 = ParticipantsListSource.A03;
                c23115AxR.A08 = true;
                c23115AxR.A06 = new C22497Amb(c23115AxR, 13);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                cxu.A03 = c23115AxR;
                cxu.A00 = new DGJ(cxu, 26);
                cxu.A04 = new C26976Cme(cxu);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A06 = cxu;
                str = "membersViewData";
                Observer observer = this.A0N;
                C24750yX.A0G(observer, 0);
                AbstractC22353AkE.A0I(cxu.A06).observeForever(observer);
                cxu.A03.observeForever(cxu.A00);
                CXU cxu2 = this.A06;
                if (cxu2 != null) {
                    Observer observer2 = this.A0M;
                    C24750yX.A0G(observer2, 0);
                    AbstractC22353AkE.A0I(cxu2.A05).observeForever(observer2);
                    C23115AxR c23115AxR2 = cxu2.A03;
                    C26976Cme c26976Cme = cxu2.A04;
                    C24750yX.A0G(c26976Cme, 0);
                    c23115AxR2.A05 = c26976Cme;
                    CXU cxu3 = this.A06;
                    if (cxu3 != null) {
                        cxu3.A00(this.A00);
                        InterfaceC30151EAl interfaceC30151EAl = this.A0A;
                        if (interfaceC30151EAl == null) {
                            str = "actionBarTitleDelegate";
                        } else {
                            interfaceC30151EAl.CrA(AbstractC93744aC.A05(this).getString(2132023370));
                            DGL.A00(getViewLifecycleOwner(), this.A0K, C22404Al4.A0B(this, 28), 100);
                            C22G c22gA0G2 = AbstractC22357AkI.A0G(this.A0E);
                            MutableLiveData mutableLiveData = this.A0L;
                            ThreadKey threadKey2 = this.A04;
                            if (threadKey2 != null) {
                                c22gA0G2.A00(mutableLiveData, threadKey2);
                                return;
                            }
                            C24750yX.A0O("threadKey");
                        }
                    }
                }
            }
            C24750yX.A0O(str);
        } else {
            C24750yX.A0O("threadKey");
        }
        throw C0RU.createAndThrow();
    }
}
