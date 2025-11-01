package com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC93734aB;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18P;
import p000X.C22452Als;
import p000X.C22458Aly;
import p000X.C24750yX;
import p000X.C27134CpQ;
import p000X.C27613Cyc;
import p000X.C27801Bb;
import p000X.C29677DwW;
import p000X.C57162hE;
import p000X.C93784aG;
import p000X.DJE;
import p000X.DMR;
import p000X.DMg;
import p000X.E3Y;
import p000X.EAA;
import p000X.InterfaceC50462OTv;

/* loaded from: classes6.dex */
public final class EbOneTimeCodeRestoreFragment extends BaseFragment implements InterfaceC50462OTv {
    public DMR A00;
    public EAA A01;
    public C27613Cyc A02;
    public C27134CpQ A03;
    public EbOneTimeCodeRestoreViewModel A04;
    public C93784aG A05;
    public boolean A06;
    public final C57162hE A07 = AbstractC22352AkD.A0Q();
    public final AtomicReference A08 = new AtomicReference(null);

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1A() {
        super.A1A();
        C27801Bb c27801Bb = new C27801Bb(requireContext(), 131209);
        View viewFindViewWithTag = A1c().findViewWithTag("EbOneTimeCodeRestoreComponent-input");
        if (viewFindViewWithTag != null) {
            ((InputMethodManager) c27801Bb.get()).showSoftInput(viewFindViewWithTag, 1);
        }
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1B() {
        EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel = this.A04;
        if (ebOneTimeCodeRestoreViewModel == null) {
            AbstractC22352AkD.A14();
            throw C0RU.createAndThrow();
        }
        EbOneTimeCodeRestoreViewModel.A02(ebOneTimeCodeRestoreViewModel, C22452Als.A00(ebOneTimeCodeRestoreViewModel, 22), E3Y.A00(ebOneTimeCodeRestoreViewModel, 10));
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        requireContext();
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A05 = AbstractC22358AkJ.A0l();
        C24750yX.A0G(fbUserSessionA0L, 0);
        EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel = (EbOneTimeCodeRestoreViewModel) AbstractC22358AkJ.A0w(C22452Als.A00(this, 20), C29677DwW.A00(this, fbUserSessionA0L, 35), C29677DwW.A00(this, null, 34), AbstractC93734aB.A1G(EbOneTimeCodeRestoreViewModel.class));
        this.A04 = ebOneTimeCodeRestoreViewModel;
        if (ebOneTimeCodeRestoreViewModel != null) {
            ebOneTimeCodeRestoreViewModel.A0E = AbstractC93734aB.A1C(this);
            EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel2 = this.A04;
            if (ebOneTimeCodeRestoreViewModel2 != null) {
                AbstractC22355AkG.A1W(ebOneTimeCodeRestoreViewModel2.A0P, AbstractC22361AkM.A1W(this));
                boolean z = A1a().getBoolean("is_eotr_flow", false);
                this.A06 = z;
                EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel3 = this.A04;
                if (ebOneTimeCodeRestoreViewModel3 != null) {
                    ebOneTimeCodeRestoreViewModel3.A0Y = z;
                    boolean z2 = A1a().getBoolean("is_from_evergreen_nux", false);
                    EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel4 = this.A04;
                    if (ebOneTimeCodeRestoreViewModel4 != null) {
                        AbstractC22355AkG.A1W(ebOneTimeCodeRestoreViewModel4.A0O, z2);
                        EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel5 = this.A04;
                        if (ebOneTimeCodeRestoreViewModel5 != null) {
                            this.A03 = new C27134CpQ(this, ebOneTimeCodeRestoreViewModel5);
                            this.A01 = new DMg(this, ebOneTimeCodeRestoreViewModel5);
                            this.A02 = new C27613Cyc(A1a(), BaseFragment.A02(this, 147768), this.A06, A1n());
                            this.A00 = AbstractC22359AkK.A0a();
                            if (bundle != null) {
                                AtomicReference atomicReference = this.A08;
                                Fragment fragmentA0a = getParentFragmentManager().A0a("bottom_sheet");
                                atomicReference.set(fragmentA0a instanceof EbOneTimeCodeVerifiedDevicesBottomSheet ? fragmentA0a : null);
                                return;
                            }
                            return;
                        }
                    }
                }
            }
        }
        C24750yX.A0O("viewModel");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC50462OTv
    public boolean Bqr() {
        return false;
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 1045895082);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        A1c().setImportantForAutofill(8);
        LithoView lithoViewA1c = A1c();
        C0DX.A08(-1094738446, iA05);
        return lithoViewA1c;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-490007325);
        EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel = this.A04;
        if (ebOneTimeCodeRestoreViewModel == null) {
            AbstractC22352AkD.A14();
            throw C0RU.createAndThrow();
        }
        WeakReference weakReference = ebOneTimeCodeRestoreViewModel.A0E;
        if (weakReference != null) {
            weakReference.clear();
        }
        A1i();
        super.onDestroy();
        C0DX.A08(1006331061, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0041  */
    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C22458Aly.A03(view, this, AbstractC22356AkH.A13(this), 12);
        A1c().A03 = new DJE(this, 3);
        if (bundle != null || A1R().isChangingConfigurations() || this.A06 || A1e().A0H()) {
            ebOneTimeCodeRestoreViewModel = this.A04;
            if (ebOneTimeCodeRestoreViewModel != null) {
                AbstractC22356AkH.A0T(ebOneTimeCodeRestoreViewModel.A09).A08("OTC_RESTORE_SCREEN");
                return;
            }
        } else {
            EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel2 = this.A04;
            if (ebOneTimeCodeRestoreViewModel2 != null) {
                ebOneTimeCodeRestoreViewModel2.A08(false);
                ebOneTimeCodeRestoreViewModel = this.A04;
                if (ebOneTimeCodeRestoreViewModel != null) {
                }
            }
        }
        AbstractC22352AkD.A14();
        throw C0RU.createAndThrow();
    }
}
