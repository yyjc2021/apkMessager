package com.facebook.messaging.livelocation.staticmultilocationmap;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.android.maps.model.LatLng;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.locationsharing.core.models.MultiLocationDirectionViewModel;
import com.facebook.maps.FbMapFragmentDelegate;
import com.facebook.maps.delegate.common.interfaces.MapOptions;
import com.facebook.messaging.fullscreendialog.FullScreenDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.ArrayList;
import java.util.List;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165597oP;
import p000X.AbstractC165627oS;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC36436HSr;
import p000X.AbstractC47207MeG;
import p000X.AbstractC93744aC;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C17700kr;
import p000X.C186188pa;
import p000X.C18N;
import p000X.C18P;
import p000X.C22554AnZ;
import p000X.C23206Ayy;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29996E4l;
import p000X.C2S7;
import p000X.C37499Hru;
import p000X.C41619JkZ;
import p000X.C42507KAf;
import p000X.C51555OvN;
import p000X.C54188Qxu;
import p000X.C93814aK;
import p000X.EnumC39989IyE;
import p000X.InterfaceC44620Kze;
import p000X.N3H;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class LocationMultiLocationMapCardDialogFragment extends FullScreenDialogFragment {
    public RecyclerView A00;
    public FbUserSession A01;
    public InterfaceC44620Kze A02;
    public N3H A03;
    public C93814aK A05;
    public C37499Hru A06;
    public final C273418w A0A = C273318u.A00(65538);
    public final C273418w A08 = C273318u.A00(115410);
    public final C273418w A09 = AbstractC22354AkF.A0V(this);
    public final C273418w A07 = C273518x.A00(101253);
    public List A04 = C17700kr.A00;

    public static final void A06(LatLng latLng, LocationMultiLocationMapCardDialogFragment locationMultiLocationMapCardDialogFragment) {
        LatLng latLng2 = new LatLng(latLng.A00, latLng.A01);
        C42507KAf c42507KAf = new C42507KAf();
        InterfaceC44620Kze interfaceC44620Kze = locationMultiLocationMapCardDialogFragment.A02;
        if (interfaceC44620Kze != null) {
            interfaceC44620Kze.A8J(C41619JkZ.A00(latLng2, 16.0f), c42507KAf, 200);
        }
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Context context = getContext();
        if (context != null) {
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            AbstractC47207MeG.A00(context, intent, fbUserSession, i);
        }
    }

    @Override // com.facebook.messaging.fullscreendialog.FullScreenDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        int iA02 = C0DX.A02(-481560551);
        super.onCreate(bundle);
        this.A01 = C18P.A0L(this);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null) {
            i = 1833609866;
        } else {
            int i2 = Build.VERSION.SDK_INT;
            String strA00 = AbstractC165597oP.A00(420);
            ArrayList parcelableArrayList = i2 >= 33 ? bundle2.getParcelableArrayList(strA00, MultiLocationDirectionViewModel.class) : bundle2.getParcelableArrayList(strA00);
            if (parcelableArrayList != null) {
                this.A04 = AbstractC12100Xa.A0m(parcelableArrayList);
            }
            getChildFragmentManager().A0Z.add(new C54188Qxu(this, 1));
            i = -232965540;
        }
        C0DX.A08(i, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1491748454);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0514, viewGroup, false);
        this.A00 = (RecyclerView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b0f21);
        List list = this.A04;
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A09);
        C29996E4l c29996E4l = new C29996E4l(this, 21);
        C22554AnZ c22554AnZ = new C22554AnZ(this, 13);
        C18P.A1I(list, migColorSchemeA0o);
        C37499Hru c37499Hru = new C37499Hru();
        c37499Hru.A01 = list;
        c37499Hru.A00 = migColorSchemeA0o;
        c37499Hru.A03 = c29996E4l;
        c37499Hru.A02 = c22554AnZ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A06 = c37499Hru;
        C51555OvN c51555OvN = new C51555OvN();
        RecyclerView recyclerView = this.A00;
        if (recyclerView != null) {
            recyclerView.A1G(new LinearLayoutManager(requireContext(), 0, false));
        }
        RecyclerView recyclerView2 = this.A00;
        if (recyclerView2 != null) {
            recyclerView2.A19(this.A06);
        }
        RecyclerView recyclerView3 = this.A00;
        if (recyclerView3 != null) {
            recyclerView3.A1E(new C2S7(AbstractC36436HSr.A0A(AbstractC93744aC.A05(this)), AbstractC165627oS.A02(requireContext()), false, 0));
        }
        RecyclerView recyclerView4 = this.A00;
        if (recyclerView4 != null) {
            recyclerView4.A1J(new C23206Ayy(c51555OvN, this, 0));
        }
        c51555OvN.A04(this.A00);
        C0DX.A08(-69600306, iA02);
        return viewInflate;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(725613590);
        N3H n3h = this.A03;
        if (n3h != null) {
            n3h.A00();
        }
        this.A03 = null;
        super.onDestroy();
        C0DX.A08(526961339, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-799430285);
        super.onDestroyView();
        C93814aK c93814aK = this.A05;
        if (c93814aK == null) {
            C24750yX.A0O("viewOrientationLockHelper");
            throw C0RU.createAndThrow();
        }
        c93814aK.A04();
        this.A00 = null;
        C0DX.A08(-1004401118, iA02);
    }

    @Override // com.facebook.messaging.fullscreendialog.FullScreenDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C93814aK c93814aKA00 = ((C186188pa) C273418w.A0D(this.A0A)).A00(getContext());
        this.A05 = c93814aKA00;
        c93814aKA00.A02();
        if (getChildFragmentManager().A0X(R.id._name_removed__res_0x7f0b0f20) == null) {
            MapOptions mapOptions = new MapOptions();
            mapOptions.A04 = EnumC39989IyE.FACEBOOK;
            mapOptions.A08 = "msgr_android_meta_ai_multilocation";
            mapOptions.A06 = "LocationMultiLocationMapCardDialogFragment";
            FbMapFragmentDelegate fbMapFragmentDelegate = new FbMapFragmentDelegate();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("MAP_OPTIONS", mapOptions);
            fbMapFragmentDelegate.setArguments(bundleA0G);
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
            c0a7A0L.A0O(fbMapFragmentDelegate, R.id._name_removed__res_0x7f0b0f20);
            c0a7A0L.A06();
        }
    }
}
