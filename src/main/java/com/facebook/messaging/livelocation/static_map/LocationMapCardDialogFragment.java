package com.facebook.messaging.livelocation.static_map;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.maps.FbMapFragmentDelegate;
import com.facebook.maps.delegate.common.interfaces.MapOptions;
import com.facebook.messaging.fullscreendialog.FullScreenDialogFragment;
import com.facebook.messaging.livelocation.bindings.usernotice.LocationSharingUserNoticeBottomSheetFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import java.io.Serializable;
import java.util.ArrayList;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165627oS;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC26431CdM;
import p000X.AbstractC47207MeG;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C186188pa;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C42519KAr;
import p000X.C93814aK;
import p000X.C9YT;
import p000X.CHG;
import p000X.EnumC39989IyE;
import p000X.G6d;
import p000X.K09;
import p000X.N3H;
import p000X.ViewOnClickListenerC42196JzF;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class LocationMapCardDialogFragment extends FullScreenDialogFragment {
    public static final G6d A0F = new G6d();
    public FbUserSession A00;
    public C9YT A01;
    public N3H A02;
    public ThreadKey A03;
    public CustomFrameLayout A04;
    public String A05;
    public String A06;
    public C93814aK A0A;
    public final C273418w A0B = C273518x.A00(101253);
    public final C273418w A0E = C273318u.A00(65538);
    public final C273418w A0C = C273318u.A00(115410);
    public final C273418w A0D = AbstractC22354AkF.A0V(this);
    public String A07 = "";
    public ArrayList A08 = AnonymousClass001.A0t();
    public ArrayList A09 = AnonymousClass001.A0t();

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Context context = getContext();
        if (context != null) {
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            AbstractC47207MeG.A00(context, intent, fbUserSession, i);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        if (fragment instanceof FbMapFragmentDelegate) {
            ((FbMapFragmentDelegate) fragment).A1Q(new C42519KAr(this));
        }
    }

    @Override // com.facebook.messaging.fullscreendialog.FullScreenDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        int iA02 = C0DX.A02(-2078266274);
        super.onCreate(bundle);
        this.A00 = C18P.A0L(this);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null) {
            i = 1700364057;
        } else {
            this.A07 = "";
            this.A06 = bundle2.getString("placeId", "");
            String string = bundle2.getString("title", "");
            if (string != null) {
                this.A07 = string;
            }
            this.A05 = bundle2.getString("description");
            ArrayList<String> stringArrayList = bundle2.getStringArrayList("places");
            if (stringArrayList != null) {
                this.A09 = stringArrayList;
            }
            ArrayList parcelableArrayList = bundle2.getParcelableArrayList("coordinates");
            if (parcelableArrayList != null) {
                this.A08 = parcelableArrayList;
            }
            Serializable serializable = bundle2.getSerializable("locationMapEntryPoint");
            C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.messaging.livelocation.static_map.LocationMapCardEntryPoint");
            this.A01 = (C9YT) serializable;
            ThreadKey threadKey = (ThreadKey) bundle2.getParcelable("threadKey");
            if (threadKey != null) {
                this.A03 = threadKey;
            }
            if (this.A01 == C9YT.A05 && getContext() != null) {
                CHG chg = MigBottomSheetDialogFragment.A00;
                C0X0 childFragmentManager = getChildFragmentManager();
                C24750yX.A0C(childFragmentManager);
                if (AbstractC26431CdM.A00(childFragmentManager)) {
                    new LocationSharingUserNoticeBottomSheetFragment().A0x(getChildFragmentManager(), "LocationSharingUserNoticeBottomSheetFragment");
                }
            }
            i = 299405084;
        }
        C0DX.A08(i, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a1  */
    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        boolean z;
        String str;
        TextView textView;
        int i2;
        TextView textView2;
        C9YT c9yt;
        int iA02 = C0DX.A02(-348618329);
        C24750yX.A0G(layoutInflater, 0);
        int i3 = 0;
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e024d, viewGroup, false);
        Toolbar toolbar = (Toolbar) viewInflate.findViewById(R.id._name_removed__res_0x7f0b1731);
        LocationMapCardView locationMapCardView = (LocationMapCardView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b1534);
        if (this.A09.isEmpty() || (c9yt = this.A01) == null || c9yt != C9YT.A04) {
            i = 2132024850;
            z = true;
        } else {
            i = 2132024841;
            i3 = 8;
            z = false;
        }
        if (locationMapCardView != null) {
            locationMapCardView.setVisibility(i3);
            if (z) {
                String str2 = this.A07;
                String str3 = this.A05;
                if (this.A06 != null) {
                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A0D);
                    C24750yX.A0G(migColorSchemeA0o, 3);
                    TextView textView3 = locationMapCardView.A02;
                    str = "title";
                    if (textView3 != null) {
                        textView3.setText(str2);
                        TextView textView4 = locationMapCardView.A00;
                        if (textView4 == null) {
                            str = "directionLabel";
                        } else {
                            textView4.setText(2132024740);
                            if (str3 == null || str3.length() == 0) {
                                textView = locationMapCardView.A01;
                                if (textView != null) {
                                    i2 = 8;
                                    textView.setVisibility(i2);
                                    ((CardView) AbstractC07540Bh.A02(locationMapCardView, R.id._name_removed__res_0x7f0b0ce3)).A02(migColorSchemeA0o.AeB());
                                    textView2 = locationMapCardView.A02;
                                    if (textView2 != null) {
                                        AbstractC22355AkG.A16(textView2, migColorSchemeA0o);
                                        TextView textView5 = locationMapCardView.A01;
                                        if (textView5 != null) {
                                            AbstractC22355AkG.A16(textView5, migColorSchemeA0o);
                                            locationMapCardView.setOnClickListener(new ViewOnClickListenerC42196JzF(this));
                                        }
                                    }
                                }
                                C24750yX.A0O("subtitle");
                            } else {
                                TextView textView6 = locationMapCardView.A01;
                                if (textView6 != null) {
                                    textView6.setText(str3);
                                    textView = locationMapCardView.A01;
                                    if (textView != null) {
                                        i2 = 0;
                                        textView.setVisibility(i2);
                                        ((CardView) AbstractC07540Bh.A02(locationMapCardView, R.id._name_removed__res_0x7f0b0ce3)).A02(migColorSchemeA0o.AeB());
                                        textView2 = locationMapCardView.A02;
                                        if (textView2 != null) {
                                        }
                                    }
                                }
                                C24750yX.A0O("subtitle");
                            }
                        }
                    }
                    throw C0RU.createAndThrow();
                }
                str = "placeId";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
        }
        if (toolbar != null) {
            toolbar.A0L(i);
            toolbar.A0P(K09.A00(this, 70));
        }
        this.A04 = locationMapCardView;
        C0DX.A08(1475544534, iA02);
        return viewInflate;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1391850512);
        N3H n3h = this.A02;
        if (n3h != null) {
            n3h.A00();
        }
        this.A02 = null;
        super.onDestroy();
        C0DX.A08(-782032439, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1001727974);
        super.onDestroyView();
        C93814aK c93814aK = this.A0A;
        if (c93814aK == null) {
            C24750yX.A0O("viewOrientationLockHelper");
            throw C0RU.createAndThrow();
        }
        c93814aK.A04();
        this.A04 = null;
        C0DX.A08(653036633, iA02);
    }

    @Override // com.facebook.messaging.fullscreendialog.FullScreenDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C93814aK c93814aKA00 = ((C186188pa) C273418w.A0D(this.A0E)).A00(getContext());
        this.A0A = c93814aKA00;
        c93814aKA00.A02();
        if (getChildFragmentManager().A0X(R.id._name_removed__res_0x7f0b0d3c) == null) {
            MapOptions mapOptions = new MapOptions();
            mapOptions.A04 = EnumC39989IyE.FACEBOOK;
            mapOptions.A05 = C0RG.A00;
            mapOptions.A08 = "msgr_android_location_sharing";
            mapOptions.A06 = "LocationMapCardDialogFragment";
            FbMapFragmentDelegate fbMapFragmentDelegate = new FbMapFragmentDelegate();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("MAP_OPTIONS", mapOptions);
            fbMapFragmentDelegate.setArguments(bundleA0G);
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
            c0a7A0L.A0O(fbMapFragmentDelegate, R.id._name_removed__res_0x7f0b0d3c);
            c0a7A0L.A06();
        }
    }
}
