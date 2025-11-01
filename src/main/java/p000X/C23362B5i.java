package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.polling.PollingInputParams;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.orca.R$layout.C01932;
import java.util.Iterator;

/* renamed from: X.B5i, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23362B5i extends C62082rd implements InterfaceC44573Kyt, InterfaceC30064E7b, InterfaceC30063E7a {
    public static final String __redex_internal_original_name = "PollExtensionFragment";
    public FbUserSession A00;
    public ThreadSummary A01;
    public PollingInputParams A02;
    public String A03;
    public boolean A04;
    public InterfaceC44599KzJ A05;
    public ThreadViewColorScheme A06;
    public final C273418w A07 = C273518x.A00(82426);
    public final C273418w A08 = C273318u.A00(163932);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // p000X.InterfaceC44573Kyt
    public void Boa() {
    }

    @Override // p000X.InterfaceC44573Kyt
    public void Bob() {
    }

    @Override // p000X.InterfaceC44573Kyt
    public boolean Bqr() {
        if (!"voting".equals(this.A03) || getChildFragmentManager().A0T() <= 1) {
            return false;
        }
        getChildFragmentManager().A0v();
        return true;
    }

    @Override // p000X.InterfaceC44573Kyt
    public void BrT() {
    }

    @Override // p000X.InterfaceC30064E7b
    public void Ca3(ThreadViewColorScheme threadViewColorScheme) {
        this.A06 = threadViewColorScheme;
        Iterator itA00 = C07L.A00(getChildFragmentManager());
        while (itA00.hasNext()) {
            LifecycleOwner lifecycleOwner = (Fragment) itA00.next();
            if (lifecycleOwner instanceof InterfaceC30064E7b) {
                ((InterfaceC30064E7b) lifecycleOwner).Ca3(threadViewColorScheme);
            }
        }
    }

    @Override // p000X.InterfaceC44573Kyt
    public void CcE() {
        Bqr();
    }

    @Override // p000X.InterfaceC30063E7a
    public void Cwr(InterfaceC44599KzJ interfaceC44599KzJ) {
        C24750yX.A0G(interfaceC44599KzJ, 0);
        this.A05 = interfaceC44599KzJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        ThreadViewColorScheme threadViewColorScheme;
        C24750yX.A0G(fragment, 0);
        super.onAttachFragment(fragment);
        if (fragment instanceof InterfaceC30063E7a) {
            InterfaceC30063E7a interfaceC30063E7a = (InterfaceC30063E7a) fragment;
            InterfaceC44599KzJ interfaceC44599KzJ = this.A05;
            if (interfaceC44599KzJ == null) {
                throw AnonymousClass001.A0O();
            }
            interfaceC30063E7a.Cwr(interfaceC44599KzJ);
        }
        if ((fragment instanceof InterfaceC30064E7b) && (threadViewColorScheme = this.A06) != null) {
            ((InterfaceC30064E7b) fragment).Ca3(threadViewColorScheme);
        }
        if (fragment instanceof C56483S9v) {
            ((C56483S9v) fragment).A03 = new C26966CmU(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1905522287);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0242, viewGroup, false);
        C0DX.A08(49872084, iA02);
        return viewInflate;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putString("active_poll_fragment", this.A03);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009b  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        PollingInputParams pollingInputParams;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Parcelable parcelable = bundle2.getParcelable("polling_params");
        if (parcelable == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A02 = (PollingInputParams) parcelable;
        this.A03 = bundle != null ? bundle.getString("active_poll_fragment") : null;
        PollingInputParams pollingInputParams2 = this.A02;
        String str = "pollingInputParams";
        if (pollingInputParams2 != null) {
            String str2 = pollingInputParams2.A04;
            if (str2 == null || str2.length() == 0) {
                TTy tTy = (TTy) C273418w.A0D(this.A08);
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    PollingInputParams pollingInputParams3 = this.A02;
                    if (pollingInputParams3 != null) {
                        EnumC198449Za enumC198449Za = pollingInputParams3.A00;
                        ThreadKey threadKey = pollingInputParams3.A01;
                        C24750yX.A0C(threadKey);
                        C56332fO c56332fO = new C56332fO(C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(2135)), 212);
                        if (C0JZ.A00(c56332fO)) {
                            EnumC56823SXl enumC56823SXl = EnumC56823SXl.TEXT_POLL;
                            EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00(threadKey);
                            if (enumC198449Za == null) {
                                enumC198449Za = EnumC198449Za.UNKNOWN;
                            }
                            if (threadKey.A15()) {
                                C24750yX.A0F(AbstractC22359AkK.A0r(fbUserSession).A01(new C28289DTj(3, enumC198449Za, c56332fO, tTy, enumC56823SXl, enumC77263iLA00), threadKey.A01));
                            } else {
                                TTy.A01(c56332fO, enumC77263iLA00, enumC198449Za, enumC56823SXl, TTy.A00(tTy, C18O.A0g(threadKey)));
                            }
                        }
                        E9N e9nA0Z = AbstractC22359AkK.A0Z();
                        pollingInputParams = this.A02;
                        if (pollingInputParams != null) {
                            ThreadKey threadKey2 = pollingInputParams.A01;
                            C24750yX.A0C(threadKey2);
                            DGL.A00(this, e9nA0Z.AU7(threadKey2), C22597AoG.A00(this, 48), 98);
                            return;
                        }
                    }
                }
            } else {
                E9N e9nA0Z2 = AbstractC22359AkK.A0Z();
                pollingInputParams = this.A02;
                if (pollingInputParams != null) {
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
