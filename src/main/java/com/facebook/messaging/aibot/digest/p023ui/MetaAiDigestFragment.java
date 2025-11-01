package com.facebook.messaging.aibot.digest.p023ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModel;
import com.facebook.litho.LithoView;
import com.facebook.messaging.fullscreendialog.FullScreenDialogFragment;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.messaging.montage.viewer.util.ScrollPositionAwareViewPager;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.widget.CustomViewPager;
import java.util.ArrayList;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC42681u7;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C18N;
import p000X.C22436Ala;
import p000X.C22782ArZ;
import p000X.C23127Axe;
import p000X.C24102BaN;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28150DOa;
import p000X.C28151DOb;
import p000X.C29026Dlo;
import p000X.C29212Dox;
import p000X.C29676DwV;
import p000X.CG5;
import p000X.K36;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public class MetaAiDigestFragment extends FullScreenDialogFragment {
    public CG5 A00;
    public MontageProgressIndicatorView A01;
    public ScrollPositionAwareViewPager A02;
    public LithoView A03;
    public final C273418w A04;
    public final C0K4 A05;
    public final C0K4 A06;
    public final C0K4 A07;
    public final C0K4 A08;

    public MetaAiDigestFragment() {
        Integer num = C0RG.A0C;
        this.A06 = C22782ArZ.A00(num, this, 3);
        this.A05 = C22782ArZ.A00(num, this, 2);
        this.A07 = C22782ArZ.A00(num, this, 7);
        C29212Dox c29212Dox = C29212Dox.A00;
        C0K4 c0k4A00 = C22782ArZ.A00(num, C22782ArZ.A01(this, 4), 5);
        this.A08 = AbstractC22352AkD.A0C(C22782ArZ.A01(c0k4A00, 6), c29212Dox, C29676DwV.A00(c0k4A00, null, 17), AbstractC93734aB.A1G(C23127Axe.class));
        this.A04 = AbstractC22354AkF.A0W(this);
    }

    public static final void A06(MetaAiDigestFragment metaAiDigestFragment) {
        ScrollPositionAwareViewPager scrollPositionAwareViewPager = metaAiDigestFragment.A02;
        if (scrollPositionAwareViewPager != null) {
            int iA0I = scrollPositionAwareViewPager.A0I();
            ((C23127Axe) metaAiDigestFragment.A08.getValue()).A00 = 0L;
            CG5 cg5 = metaAiDigestFragment.A00;
            if (cg5 != null) {
                if (iA0I >= AnonymousClass001.A05(cg5.A01)) {
                    metaAiDigestFragment.A0z();
                    return;
                }
                ScrollPositionAwareViewPager scrollPositionAwareViewPager2 = metaAiDigestFragment.A02;
                if (scrollPositionAwareViewPager2 != null) {
                    scrollPositionAwareViewPager2.A0S(iA0I + 1, false);
                }
                int i = iA0I + 1;
                CG5 cg52 = metaAiDigestFragment.A00;
                if (cg52 != null) {
                    A09(metaAiDigestFragment, i, cg52.A01.size());
                    return;
                }
            }
            C24750yX.A0O("adapter");
            throw C0RU.createAndThrow();
        }
    }

    public static final void A08(MetaAiDigestFragment metaAiDigestFragment) {
        ScrollPositionAwareViewPager scrollPositionAwareViewPager = metaAiDigestFragment.A02;
        if (scrollPositionAwareViewPager != null) {
            int iA0I = scrollPositionAwareViewPager.A0I();
            CG5 cg5 = metaAiDigestFragment.A00;
            if (cg5 != null) {
                if (cg5.A01.size() <= 0) {
                    return;
                }
                CG5 cg52 = metaAiDigestFragment.A00;
                if (cg52 != null) {
                    A09(metaAiDigestFragment, iA0I, cg52.A01.size());
                    MontageProgressIndicatorView montageProgressIndicatorView = metaAiDigestFragment.A01;
                    if (montageProgressIndicatorView != null) {
                        montageProgressIndicatorView.A03();
                        return;
                    }
                    return;
                }
            }
            C24750yX.A0O("adapter");
            throw C0RU.createAndThrow();
        }
    }

    public static final void A09(MetaAiDigestFragment metaAiDigestFragment, int i, int i2) {
        MontageProgressIndicatorView montageProgressIndicatorView = metaAiDigestFragment.A01;
        if (montageProgressIndicatorView != null) {
            montageProgressIndicatorView.setPosition(i, i2);
        }
        MontageProgressIndicatorView montageProgressIndicatorView2 = metaAiDigestFragment.A01;
        if (montageProgressIndicatorView2 != null) {
            montageProgressIndicatorView2.setVisibility(0);
        }
        MontageProgressIndicatorView montageProgressIndicatorView3 = metaAiDigestFragment.A01;
        if (montageProgressIndicatorView3 != null) {
            montageProgressIndicatorView3.A06(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
        }
        MontageProgressIndicatorView montageProgressIndicatorView4 = metaAiDigestFragment.A01;
        if (montageProgressIndicatorView4 != null) {
            montageProgressIndicatorView4.A07(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT - ((C23127Axe) metaAiDigestFragment.A08.getValue()).A00);
        }
        MontageProgressIndicatorView montageProgressIndicatorView5 = metaAiDigestFragment.A01;
        if (montageProgressIndicatorView5 != null) {
            montageProgressIndicatorView5.A04 = new C28151DOb(metaAiDigestFragment, 0);
            montageProgressIndicatorView5.A03 = new C28150DOa(metaAiDigestFragment);
        }
    }

    public static final void A0A(MetaAiDigestFragment metaAiDigestFragment, boolean z) {
        LithoView lithoView = metaAiDigestFragment.A03;
        if (lithoView != null) {
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(metaAiDigestFragment.A04);
            C24750yX.A0G(migColorSchemeA0o, 2);
            C24102BaN c24102BaN = new C24102BaN();
            c24102BaN.A01 = z;
            c24102BaN.A00 = migColorSchemeA0o;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A10(c24102BaN);
        }
    }

    @Override // com.facebook.messaging.fullscreendialog.FullScreenDialogFragment
    public MigColorScheme A1R() {
        return AbstractC165627oS.A0o(this.A04);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1560963733);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0440, false);
        C0DX.A08(583934089, iA02);
        return viewA0F;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1903004256);
        super.onDestroyView();
        this.A01 = null;
        this.A02 = null;
        this.A03 = null;
        C0DX.A08(-1636517931, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1806907345);
        super.onPause();
        MontageProgressIndicatorView montageProgressIndicatorView = this.A01;
        if (montageProgressIndicatorView != null) {
            montageProgressIndicatorView.A01();
        }
        C0DX.A08(557669919, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1300702675);
        super.onResume();
        A08(this);
        C0DX.A08(439304742, iA02);
    }

    @Override // com.facebook.messaging.fullscreendialog.FullScreenDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A03 = AbstractC22352AkD.A0R(view, R.id._name_removed__res_0x7f0b06c8);
        this.A01 = (MontageProgressIndicatorView) view.findViewById(R.id._name_removed__res_0x7f0b122e);
        this.A02 = (ScrollPositionAwareViewPager) view.findViewById(R.id._name_removed__res_0x7f0b186b);
        C0X0 childFragmentManager = getChildFragmentManager();
        ArrayList arrayListA0y = AbstractC22356AkH.A0y(childFragmentManager);
        long jA0C = AbstractC22358AkJ.A0C(this.A07);
        CG5 cg5 = new CG5(childFragmentManager);
        cg5.A01 = arrayListA0y;
        cg5.A00 = jA0C;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = cg5;
        ScrollPositionAwareViewPager scrollPositionAwareViewPager = this.A02;
        if (scrollPositionAwareViewPager != null) {
            scrollPositionAwareViewPager.A0T(cg5);
        }
        ScrollPositionAwareViewPager scrollPositionAwareViewPager2 = this.A02;
        if (scrollPositionAwareViewPager2 != null) {
            ((CustomViewPager) scrollPositionAwareViewPager2).A02 = false;
            scrollPositionAwareViewPager2.A0U(new K36(this, 0));
        }
        C22436Ala.A03(this, AbstractC22355AkG.A0D(this), 13);
        ViewModel viewModelA0J = AbstractC22353AkE.A0J(this.A08);
        Context contextRequireContext = requireContext();
        Object value = this.A06.getValue();
        String str = (String) this.A05.getValue();
        if (str == null) {
            throw C18N.A0j();
        }
        AbstractC42681u7.A02(null, null, new C29026Dlo(viewModelA0J, value, contextRequireContext, str, null, 5), AbstractC22353AkE.A15(viewModelA0J, value, 1), 3);
    }
}
