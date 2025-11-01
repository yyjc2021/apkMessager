package com.facebook.surveyplatform.remix.p113ui;

import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.TranslateAnimation;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import java.util.BitSet;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC36437HSs;
import p000X.AbstractC48312Ay;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.C38356IIf;
import p000X.C38364IIn;
import p000X.C38625ISr;
import p000X.C38632ISy;
import p000X.C41681s6;
import p000X.C44301x5;
import p000X.C5ET;
import p000X.DialogC64822wf;
import p000X.ECJ;
import p000X.HTD;
import p000X.InterfaceC44136Krg;
import p000X.InterfaceC876245z;
import p000X.JSu;
import p000X.JYO;
import p000X.K07;
import p000X.K0A;
import p000X.K18;
import p000X.KH2;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class RemixFooterFragment extends AbstractC48312Ay implements InterfaceC876245z {
    public int A00;
    public FbUserSession A01;
    public C41681s6 A02;
    public LithoView A03;
    public JSu A04;
    public JYO A05;
    public DialogC64822wf A06;
    public C1GB A07;

    private void A06() {
        Window window = this.A06.getWindow();
        C44301x5 c44301x5 = new C44301x5();
        this.A07.measureMightNotCacheInternalNode(this.A02, AbstractC22355AkG.A00(C18O.A08(requireContext()).widthPixels), View.MeasureSpec.makeMeasureSpec(0, 0), c44301x5);
        HTD htd = new HTD(getContext());
        int iA03 = htd.A03() - htd.A05();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        ((ViewGroup.LayoutParams) attributes).height = c44301x5.A00 + iA03;
        ((ViewGroup.LayoutParams) attributes).width = -1;
        window.setAttributes(attributes);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        DialogC64822wf dialogC64822wf = new DialogC64822wf(getContext(), this, A0w());
        this.A06 = dialogC64822wf;
        C5ET.A00(dialogC64822wf);
        A0u(false);
        this.A06.getWindow().setFlags(32, 32);
        return this.A06;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int i;
        C1GB c1gb;
        int iA02 = C0DX.A02(-1491412569);
        super.onActivityCreated(bundle);
        this.A02 = AbstractC36437HSs.A0j(this);
        this.A03 = (LithoView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b12d7);
        JYO jyo = this.A05;
        if (jyo == null) {
            i = 1492124933;
        } else {
            InterfaceC44136Krg interfaceC44136Krg = jyo.A07;
            if (interfaceC44136Krg instanceof KH2) {
                if (this instanceof RemixDismissibleFooterFragment) {
                    RemixDismissibleFooterFragment remixDismissibleFooterFragment = (RemixDismissibleFooterFragment) this;
                    C41681s6 c41681s6A0j = AbstractC36437HSs.A0j(remixDismissibleFooterFragment);
                    int i2 = remixDismissibleFooterFragment.A04.A00;
                    C38625ISr c38625ISr = new C38625ISr();
                    C38356IIf c38356IIf = new C38356IIf(c38625ISr, c41681s6A0j, 0, i2);
                    c38356IIf.A03 = new String[]{"cancelHandler", "fbUserSession", "introPage", "startHandler"};
                    BitSet bitSetA1D = AbstractC93734aB.A1D(4);
                    c38356IIf.A02 = bitSetA1D;
                    c38356IIf.A01 = c38625ISr;
                    c38356IIf.A00 = c41681s6A0j;
                    bitSetA1D.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    FbUserSession fbUserSession = remixDismissibleFooterFragment.A00;
                    AnonymousClass066.A00(fbUserSession);
                    C38625ISr c38625ISr2 = c38356IIf.A01;
                    c38625ISr2.A02 = fbUserSession;
                    BitSet bitSet = c38356IIf.A02;
                    bitSet.set(1);
                    c38625ISr2.A03 = (KH2) interfaceC44136Krg;
                    bitSet.set(2);
                    c38625ISr2.A01 = new K0A(interfaceC44136Krg, remixDismissibleFooterFragment, 77);
                    bitSet.set(3);
                    c38625ISr2.A00 = new K07(remixDismissibleFooterFragment, 60);
                    bitSet.set(0);
                    AbstractC88894Cm.A05(bitSet, c38356IIf.A03, 4);
                    c38356IIf.A0D();
                    c1gb = c38356IIf.A01;
                } else {
                    C41681s6 c41681s6 = this.A02;
                    int i3 = this.A04.A00;
                    C38632ISy c38632ISy = new C38632ISy();
                    C38364IIn c38364IIn = new C38364IIn(c38632ISy, c41681s6, 0, i3);
                    c38364IIn.A03 = new String[]{"fbUserSession", "introPage", "startHandler"};
                    BitSet bitSetA1D2 = AbstractC93734aB.A1D(3);
                    c38364IIn.A02 = bitSetA1D2;
                    c38364IIn.A01 = c38632ISy;
                    c38364IIn.A00 = c41681s6;
                    bitSetA1D2.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    FbUserSession fbUserSession2 = this.A01;
                    AnonymousClass066.A00(fbUserSession2);
                    C38632ISy c38632ISy2 = c38364IIn.A01;
                    c38632ISy2.A02 = fbUserSession2;
                    BitSet bitSet2 = c38364IIn.A02;
                    bitSet2.set(0);
                    c38632ISy2.A03 = (KH2) interfaceC44136Krg;
                    bitSet2.set(1);
                    c38632ISy2.A01 = new K0A(interfaceC44136Krg, this, 78);
                    bitSet2.set(2);
                    AbstractC88894Cm.A05(bitSet2, c38364IIn.A03, 3);
                    c38364IIn.A0D();
                    c1gb = c38364IIn.A01;
                }
                this.A07 = c1gb;
                this.A03.A10(c1gb);
                A06();
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, C18O.A08(getContext()).heightPixels);
                translateAnimation.setDuration(500L);
                translateAnimation.setStartOffset(this.A00);
                translateAnimation.setInterpolator(new AccelerateInterpolator());
                translateAnimation.setFillAfter(true);
                translateAnimation.setAnimationListener(new K18(this, 4));
                this.A03.startAnimation(translateAnimation);
            } else {
                C18960nH.A0P("Survey Remix: ", "%s: Wrong type of Page received. Expecting Intro/Outro. Please Fix", "RemixFooterFragment");
                this.A06.dismiss();
            }
            i = 1426973417;
        }
        C0DX.A08(i, iA02);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        A06();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(726481364);
        super.onCreate(bundle);
        this.A01 = ECJ.A09(this);
        A0q(2, C01942._name_removed__res_0x7f1f051a);
        setRetainInstance(true);
        A0u(false);
        this.mShowsDialog = true;
        C0DX.A08(-925014659, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1507130149);
        DialogC64822wf dialogC64822wf = this.A06;
        C24750yX.A0G(dialogC64822wf, 0);
        for (Context context = dialogC64822wf.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
        }
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e06c8, viewGroup);
        C0DX.A08(1306096602, iA02);
        return viewInflate;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(835286059);
        super.onDestroyView();
        this.A03 = null;
        C0DX.A08(322865837, iA02);
    }
}
