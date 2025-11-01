package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserFragment;
import com.mapbox.mapboxsdk.style.layers.Property;

/* loaded from: classes7.dex */
public final class EWH extends C62082rd implements InterfaceC36323HNy {
    public static final int A08 = View.generateViewId();
    public static final String __redex_internal_original_name = "BlockUserLoaderWrapperFragment";
    public FbUserSession A00;
    public HPU A01;
    public InterfaceC30151EAl A02;
    public final C0K4 A04 = C30379EKm.A00(this, 38);
    public final C0K4 A07 = C30379EKm.A00(this, 41);
    public final C0K4 A03 = C30379EKm.A00(this, 37);
    public final C0K4 A06 = C30379EKm.A00(this, 40);
    public final C0K4 A05 = C30379EKm.A00(this, 39);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        C24750yX.A0G(interfaceC30151EAl, 0);
        BlockUserFragment blockUserFragment = (BlockUserFragment) getChildFragmentManager().A0X(A08);
        if (blockUserFragment != null) {
            blockUserFragment.A05 = interfaceC30151EAl;
        }
        this.A02 = interfaceC30151EAl;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        BlockUserFragment blockUserFragment;
        BlockUserFragment blockUserFragment2;
        C24750yX.A0G(fragment, 0);
        super.onAttachFragment(fragment);
        InterfaceC30151EAl interfaceC30151EAl = this.A02;
        if (interfaceC30151EAl != null && (fragment instanceof BlockUserFragment) && (blockUserFragment2 = (BlockUserFragment) fragment) != null) {
            blockUserFragment2.A05 = interfaceC30151EAl;
        }
        if (!(fragment instanceof BlockUserFragment) || (blockUserFragment = (BlockUserFragment) fragment) == null) {
            return;
        }
        blockUserFragment.A06 = this.A01;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1734602153);
        FrameLayout frameLayoutA0K = AbstractC22358AkJ.A0K(this);
        frameLayoutA0K.setId(A08);
        C0DX.A08(-2005717711, iA02);
        return frameLayoutA0K;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C23112AxO c23112AxO;
        Observer c34559GbW;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (getChildFragmentManager().A0X(A08) == null) {
            Object value = this.A04.getValue();
            if (C24750yX.areEqual(value, "thread")) {
                AbstractC272018e.A05(101331);
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession != null) {
                    c23112AxO = new C23112AxO(requireContext(), fbUserSession, (ThreadKey) this.A07.getValue(), C0RG.A01);
                    c34559GbW = new C34570Gbh(this, 10);
                    c23112AxO.observe(getViewLifecycleOwner(), new C48897Nct((LiveData) c23112AxO, c34559GbW, 4));
                    return;
                }
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            if (C24750yX.areEqual(value, Property.SYMBOL_Z_ORDER_SOURCE)) {
                AbstractC272018e.A05(101331);
                C273418w c273418wA01 = C273318u.A01(requireContext(), 99573);
                FbUserSession fbUserSession2 = this.A00;
                if (fbUserSession2 != null) {
                    c23112AxO = new C23112AxO(requireContext(), fbUserSession2, (ThreadKey) this.A07.getValue(), C0RG.A01);
                    c34559GbW = new C34559GbW(c273418wA01, this, 18);
                    c23112AxO.observe(getViewLifecycleOwner(), new C48897Nct((LiveData) c23112AxO, c34559GbW, 4));
                    return;
                }
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
        }
    }
}
