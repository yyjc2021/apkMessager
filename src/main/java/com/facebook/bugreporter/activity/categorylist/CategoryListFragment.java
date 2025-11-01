package com.facebook.bugreporter.activity.categorylist;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import androidx.appcompat.widget.Toolbar;
import com.facebook.base.fragment.NavigableFragment;
import com.facebook.bugreporter.ConstBugReporterConfig;
import com.facebook.common.util.TriState;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import p000X.AbstractC17590kg;
import p000X.AbstractC22352AkD;
import p000X.AbstractC272018e;
import p000X.AbstractC76803hP;
import p000X.C0DX;
import p000X.C48844Nbv;
import p000X.C4GG;
import p000X.C62082rd;
import p000X.C678337e;
import p000X.ECF;
import p000X.InterfaceC50504OVv;
import p000X.LJN;
import p000X.NNL;
import p000X.OGV;
import p000X.ViewOnClickListenerC48818NbV;

/* loaded from: classes9.dex */
public final class CategoryListFragment extends C62082rd implements NavigableFragment {
    public InterfaceC50504OVv A00;
    public LJN A01;
    public NNL A02;
    public OGV A03;
    public TriState A04;

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = (LJN) AbstractC272018e.A07(requireContext(), 132442);
        this.A02 = (NNL) AbstractC272018e.A05(132417);
        this.A03 = (OGV) AbstractC272018e.A05(132441);
        this.A04 = (TriState) AbstractC272018e.A05(66263);
    }

    @Override // com.facebook.base.fragment.NavigableFragment
    public void D1j(InterfaceC50504OVv interfaceC50504OVv) {
        this.A00 = interfaceC50504OVv;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(-849331418);
        super.onActivityCreated(bundle);
        Toolbar toolbar = (Toolbar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0333);
        toolbar.A0L(2132019441);
        ViewOnClickListenerC48818NbV.A02(toolbar, this, 41);
        ConstBugReporterConfig constBugReporterConfig = (ConstBugReporterConfig) requireArguments().getParcelable("reporter_config");
        OGV ogv = this.A03;
        Preconditions.checkNotNull(ogv);
        C678337e c678337e = new C678337e(ogv);
        C4GG it = constBugReporterConfig.A00.iterator();
        while (it.hasNext()) {
            CategoryInfo categoryInfo = (CategoryInfo) it.next();
            TriState triState = TriState.YES;
            TriState triState2 = this.A04;
            Preconditions.checkNotNull(triState2);
            if (triState.equals(triState2) || categoryInfo.A05) {
                c678337e.A0B(categoryInfo);
            }
        }
        LJN ljn = this.A01;
        Preconditions.checkNotNull(ljn);
        ljn.A00 = c678337e.build().A00;
        AbstractC17590kg.A00(ljn, 2115796802);
        AbsListView absListView = (AbsListView) AbstractC22352AkD.A07(this, android.R.id.list);
        LJN ljn2 = this.A01;
        Preconditions.checkNotNull(ljn2);
        absListView.setAdapter((ListAdapter) ljn2);
        absListView.setOnItemClickListener(new C48844Nbv(this, 1));
        if (requireArguments().getBoolean("retry", false) && this.A00 != null) {
            Intent intentA03 = AbstractC76803hP.A03();
            intentA03.putExtra("retry", true);
            this.A00.C5p(intentA03, this);
        }
        C0DX.A08(1897240750, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(85093292);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e026b);
        C0DX.A08(-1753220126, iA02);
        return viewA0C;
    }
}
