package com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import com.facebook.litho.LithoView;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C22452Als;
import p000X.C22458Aly;
import p000X.C24750yX;
import p000X.C27613Cyc;
import p000X.C27850D9t;
import p000X.C28110DMh;
import p000X.C29677DwW;
import p000X.C93784aG;
import p000X.Cr2;
import p000X.D0U;
import p000X.DMR;
import p000X.E3Y;
import p000X.EAA;
import p000X.InterfaceC50462OTv;
import p000X.NL1;

/* loaded from: classes6.dex */
public final class EbOneTimeCodeWaitFragment extends BaseFragment implements InterfaceC50462OTv {
    public DMR A00;
    public EAA A01;
    public C27613Cyc A02;
    public Cr2 A03;
    public EbOneTimeCodeRestoreViewModel A04;
    public NL1 A05;
    public boolean A06;
    public C27850D9t A07;
    public D0U A08;
    public C93784aG A09;
    public final AtomicReference A0A = new AtomicReference(null);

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
        this.A09 = AbstractC22358AkJ.A0l();
        EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel = (EbOneTimeCodeRestoreViewModel) AbstractC22358AkJ.A0w(C22452Als.A00(this, 21), C29677DwW.A00(this, A1b(), 37), C29677DwW.A00(this, null, 36), AbstractC93734aB.A1G(EbOneTimeCodeRestoreViewModel.class));
        this.A04 = ebOneTimeCodeRestoreViewModel;
        String str = "viewModel";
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
                        boolean z3 = A1a().getBoolean("is_from_pin_locked", false);
                        EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel5 = this.A04;
                        if (ebOneTimeCodeRestoreViewModel5 != null) {
                            AbstractC22355AkG.A1W(ebOneTimeCodeRestoreViewModel5.A0R, z3);
                            boolean z4 = A1a().getBoolean("is_from_pin_blocked", false);
                            EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel6 = this.A04;
                            if (ebOneTimeCodeRestoreViewModel6 != null) {
                                AbstractC22355AkG.A1W(ebOneTimeCodeRestoreViewModel6.A0Q, z4);
                                this.A05 = AbstractC22359AkK.A0b();
                                C27850D9t c27850D9t = new C27850D9t(BaseFragment.A02(this, 147779));
                                this.A07 = c27850D9t;
                                EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel7 = this.A04;
                                if (ebOneTimeCodeRestoreViewModel7 != null) {
                                    this.A03 = new Cr2(this, ebOneTimeCodeRestoreViewModel7, c27850D9t);
                                    this.A01 = new C28110DMh(this, ebOneTimeCodeRestoreViewModel7);
                                    this.A08 = (D0U) AbstractC272018e.A05(69401);
                                    this.A02 = new C27613Cyc(A1a(), BaseFragment.A02(this, 147768), this.A06, A1n());
                                    this.A00 = AbstractC22359AkK.A0a();
                                    if (bundle != null) {
                                        AtomicReference atomicReference = this.A0A;
                                        Fragment fragmentA0a = getParentFragmentManager().A0a("bottom_sheet");
                                        if (!(fragmentA0a instanceof EbOneTimeCodeVerifiedDevicesBottomSheet)) {
                                            fragmentA0a = null;
                                        }
                                        atomicReference.set(fragmentA0a);
                                    }
                                    DMR dmr = this.A00;
                                    if (dmr != null) {
                                        A1b();
                                        dmr.A08("OTC_DEVICE_LIST_SCREEN_IMPRESSION");
                                        return;
                                    }
                                    str = "restoreFlowLogger";
                                }
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC50462OTv
    public boolean Bqr() {
        return false;
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 1441143712);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        A1c().setImportantForAutofill(8);
        LithoView lithoViewA1c = A1c();
        C0DX.A08(852049293, iA05);
        return lithoViewA1c;
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C22458Aly.A03(view, this, AbstractC22356AkH.A13(this), 13);
        if (A1R().isChangingConfigurations() || this.A06) {
            return;
        }
        EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel = this.A04;
        if (ebOneTimeCodeRestoreViewModel == null) {
            AbstractC22352AkD.A14();
            throw C0RU.createAndThrow();
        }
        SavedStateHandle savedStateHandle = ebOneTimeCodeRestoreViewModel.A02;
        Object obj = savedStateHandle.get("keySentNotificationOnFirstShow");
        Boolean boolA0K = AnonymousClass001.A0K();
        if (C24750yX.areEqual(obj, boolA0K)) {
            return;
        }
        savedStateHandle.set("keySentNotificationOnFirstShow", boolA0K);
        ebOneTimeCodeRestoreViewModel.A08(false);
    }
}
