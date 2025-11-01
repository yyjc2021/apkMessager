package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.customthreads.threadsettings.nicknames.SetNicknameLiveDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EVc extends C62082rd {
    public static final C33063FjK A07 = new C33063FjK();
    public static final String __redex_internal_original_name = "ThreadNicknamesFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public LithoView A02;
    public SetNicknameLiveDialogFragment A03;
    public C32805FcN A04;
    public final C273418w A06 = C273318u.A00(99939);
    public final C273418w A05 = C273518x.A00(100075);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        if (fragment instanceof SetNicknameLiveDialogFragment) {
            SetNicknameLiveDialogFragment setNicknameLiveDialogFragment = (SetNicknameLiveDialogFragment) fragment;
            setNicknameLiveDialogFragment.A03 = new C35061Gjs(this);
            setNicknameLiveDialogFragment.A02 = new C35059Gjq(this);
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-110632872);
        LithoView lithoViewA0J = ECI.A0J(this);
        this.A02 = lithoViewA0J;
        lithoViewA0J.setId(R.id._name_removed__res_0x7f0b0f6d);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        C4MP c4mp = (C4MP) AbstractC272018e.A05(487);
        Context contextRequireContext = requireContext();
        ThreadKey threadKey = (ThreadKey) AbstractC22359AkK.A0B(this);
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC272018e.A0F(c4mp);
        try {
            C24750yX.A0G(fbUserSessionA0L, 2);
            C32805FcN c32805FcN = new C32805FcN();
            c32805FcN.A04 = C273318u.A00(147738);
            c32805FcN.A03 = AbstractC22354AkF.A0F();
            c32805FcN.A05 = C273518x.A00(65894);
            c32805FcN.A00 = contextRequireContext;
            c32805FcN.A02 = fbUserSessionA0L;
            c32805FcN.A06 = threadKey;
            MediatorLiveData mediatorLiveData = new MediatorLiveData();
            c32805FcN.A01 = mediatorLiveData;
            c32805FcN.A07 = C36142HGg.A00;
            mediatorLiveData.setValue(G4Q.A05);
            LiveData liveDataAU7 = ((E9N) C273418w.A0D(c32805FcN.A05)).AU7(threadKey);
            C24750yX.A0G(liveDataAU7, 0);
            MediatorLiveData mediatorLiveData2 = c32805FcN.A01;
            mediatorLiveData2.removeSource(liveDataAU7);
            mediatorLiveData2.addSource(liveDataAU7, new C34570Gbh(c32805FcN, 1));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A04 = c32805FcN;
            c32805FcN.A01.observe(this, new C34559GbW(fbUserSessionA0L, this, 2));
            LithoView lithoView = this.A02;
            C0DX.A08(-1024478349, iA02);
            return lithoView;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(91591087);
        super.onDestroy();
        C0DX.A08(-2044121167, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
    }
}
