package com.facebook.messaging.montage.blocking;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.widget.recyclerview.BetterLinearLayoutManager;
import com.facebook.widget.recyclerview.BetterRecyclerView;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C30469EOt;
import p000X.C32818Fcf;
import p000X.C33160Fkx;
import p000X.C33816FwC;
import p000X.C33817FwD;
import p000X.C34078G3q;
import p000X.C4MP;
import p000X.C5Z2;
import p000X.C62082rd;
import p000X.C93774aF;
import p000X.ECF;
import p000X.ECI;
import p000X.HAA;
import p000X.ViewOnClickListenerC34510Gai;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MontageHiddenUsersFragment extends C62082rd {
    public TextView A00;
    public Toolbar A01;
    public C33817FwD A02;
    public C32818Fcf A03;
    public C33160Fkx A04;

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A04 = (C33160Fkx) AbstractC272018e.A05(99683);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(939470859);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e044e, viewGroup, false);
        C0DX.A08(635600298, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(1771444516);
        super.onStart();
        C32818Fcf c32818Fcf = this.A03;
        if (c32818Fcf == null) {
            C24750yX.A0O("hiddenUsersFragmentController");
            throw C0RU.createAndThrow();
        }
        C273418w.A0E(c32818Fcf.A05).execute(new HAA(c32818Fcf));
        C0DX.A08(-121826301, iA02);
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Drawable drawableA0E;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(this);
        Toolbar toolbar = (Toolbar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b09d9);
        this.A01 = toolbar;
        TextView textViewA0D = toolbar != null ? ECF.A0D(toolbar, R.id._name_removed__res_0x7f0b173c) : null;
        this.A00 = textViewA0D;
        if (textViewA0D != null) {
            textViewA0D.setText(2132027306);
        }
        C93774aF c93774aF = (C93774aF) AbstractC272018e.A05(49152);
        Activity activityA1Q = A1Q();
        if (activityA1Q != null) {
            c93774aF.A02(activityA1Q.getWindow(), migColorSchemeA0V);
        }
        Toolbar toolbar2 = this.A01;
        if (toolbar2 != null) {
            C18P.A11(toolbar2, migColorSchemeA0V);
        }
        Toolbar toolbar3 = this.A01;
        if (toolbar3 != null && (drawableA0E = toolbar3.A0E()) != null) {
            drawableA0E.setColorFilter(migColorSchemeA0V.B7P(), PorterDuff.Mode.MULTIPLY);
        }
        TextView textView = this.A00;
        if (textView != null) {
            AbstractC22355AkG.A16(textView, migColorSchemeA0V);
        }
        Toolbar toolbar4 = this.A01;
        if (toolbar4 != null) {
            toolbar4.A0K(2132019039);
        }
        Toolbar toolbar5 = this.A01;
        if (toolbar5 != null) {
            toolbar5.A0P(ViewOnClickListenerC34510Gai.A00(this, 61));
        }
        C24750yX.A0F(this.A04);
        C24750yX.A0J(fbUserSessionA0L, migColorSchemeA0V);
        C32818Fcf c32818Fcf = new C32818Fcf();
        c32818Fcf.A02 = this;
        c32818Fcf.A01 = fbUserSessionA0L;
        c32818Fcf.A08 = migColorSchemeA0V;
        Context contextRequireContext = requireContext();
        c32818Fcf.A00 = contextRequireContext;
        c32818Fcf.A05 = ECF.A0Y();
        c32818Fcf.A06 = C273318u.A01(contextRequireContext, 82799);
        c32818Fcf.A03 = AbstractC165627oS.A0N();
        c32818Fcf.A04 = AbstractC22354AkF.A0O();
        AbstractC272018e.A0F((C4MP) AbstractC272018e.A07(contextRequireContext, 457));
        try {
            C30469EOt c30469EOt = new C30469EOt();
            c30469EOt.A02 = contextRequireContext;
            c30469EOt.A07 = migColorSchemeA0V;
            c30469EOt.A04 = fbUserSessionA0L;
            c30469EOt.A05 = (C34078G3q) AbstractC272018e.A07(contextRequireContext, 99398);
            c30469EOt.A09 = AnonymousClass001.A0t();
            C5Z2 c5z2 = new C5Z2(contextRequireContext, C01942._name_removed__res_0x7f1f035a);
            c30469EOt.A03 = c5z2;
            c30469EOt.A08 = c5z2.getString(2132034829);
            c30469EOt.A01 = ECI.A00(c5z2, R.attr._name_removed__res_0x7f040a24);
            c30469EOt.A00 = c5z2.getColor(android.R.color.transparent);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c32818Fcf.A07 = c30469EOt;
            View view2 = this.mView;
            View viewFindViewById = view2 != null ? view2.findViewById(R.id._name_removed__res_0x7f0b09d8) : null;
            C24750yX.A0K(viewFindViewById, "null cannot be cast to non-null type com.facebook.widget.recyclerview.BetterRecyclerView");
            BetterRecyclerView betterRecyclerView = (BetterRecyclerView) viewFindViewById;
            c32818Fcf.A09 = betterRecyclerView;
            betterRecyclerView.A1G(new BetterLinearLayoutManager(getContext()));
            betterRecyclerView.A19(c30469EOt);
            C18P.A11(betterRecyclerView, migColorSchemeA0V);
            c30469EOt.A06 = new C33816FwC(c32818Fcf);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A03 = c32818Fcf;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}
