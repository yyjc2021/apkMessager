package com.facebook.messaging.settings.mesettings.surface;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC272018e;
import p000X.AbstractC93944aY;
import p000X.AnonymousClass001;
import p000X.C06D;
import p000X.C0A7;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C141436jZ;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C22947AuK;
import p000X.C24750yX;
import p000X.C26998CnA;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C28260DSg;
import p000X.C30605EVv;
import p000X.C34546GbJ;
import p000X.C34831en;
import p000X.C35301fk;
import p000X.C36453HTn;
import p000X.C41161r5;
import p000X.C41681s6;
import p000X.C45761zk;
import p000X.C4KZ;
import p000X.C57162hE;
import p000X.C93934aX;
import p000X.DI4;
import p000X.DI5;
import p000X.DSI;
import p000X.DSQ;
import p000X.EnumC34131dQ;
import p000X.GRh;
import p000X.InterfaceC877446q;

/* loaded from: classes6.dex */
public class MessengerMePreferenceActivity extends FbFragmentActivity {
    public static final Integer A0B = C0RG.A0Y;
    public ViewGroup A00;
    public FbUserSession A01;
    public C41161r5 A02;
    public C0M4 A03;
    public C30605EVv A04;
    public CustomLinearLayout A05;
    public C0M4 A06;
    public LithoView A07;
    public final C57162hE A09 = AbstractC22352AkD.A0Q();
    public final InterfaceC877446q A08 = new DI5(this, 2);
    public final C4KZ A0A = new DSQ(this, 1);

    public static void A1A(MessengerMePreferenceActivity messengerMePreferenceActivity, MigColorScheme migColorScheme) {
        if (migColorScheme != null) {
            ImmutableList immutableListM410of = ImmutableList.m410of();
            if (!AbstractC22358AkJ.A1Y()) {
                FbUserSession fbUserSession = messengerMePreferenceActivity.A01;
                Preconditions.checkNotNull(fbUserSession);
                if (C18N.A1X(C1CO.A05(fbUserSession), 72339631655487765L)) {
                    C45761zk c45761zk = (C45761zk) AbstractC22354AkF.A0u();
                    int i = AbstractC93944aY.A00;
                    C141436jZ c141436jZ = new C141436jZ("QR Code");
                    c141436jZ.A06 = migColorScheme;
                    c141436jZ.A01 = migColorScheme.B7P();
                    AbstractC22353AkE.A1E(EnumC34131dQ.A6X, c45761zk, c141436jZ);
                    immutableListM410of = ImmutableList.m411of((Object) DSI.A00(c141436jZ, messengerMePreferenceActivity, 86));
                }
            }
            LithoView lithoView = messengerMePreferenceActivity.A07;
            C93934aX c93934aXA0X = AbstractC22355AkG.A0X(lithoView.A0A, false);
            c93934aXA0X.A1m(messengerMePreferenceActivity.A09);
            c93934aXA0X.A2T(migColorScheme);
            c93934aXA0X.A2S(C34831en.A00() ? 2132030888 : 2132030887);
            c93934aXA0X.A2Y(immutableListM410of);
            C28260DSg.A01(c93934aXA0X, messengerMePreferenceActivity, 39);
            AbstractC22355AkG.A1M(lithoView, c93934aXA0X);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        super.A2d(fragment);
        if (fragment instanceof C30605EVv) {
            C30605EVv c30605EVv = (C30605EVv) fragment;
            this.A04 = c30605EVv;
            c30605EVv.A08 = new C26998CnA(this);
            LithoView lithoView = this.A07;
            if (lithoView != null) {
                C57162hE c57162hE = this.A09;
                C24750yX.A0G(c57162hE, 2);
                ComponentTree componentTree = lithoView.A00;
                if (componentTree == null) {
                    throw AnonymousClass001.A0L("Must call LithoView.setComponent() ");
                }
                C41681s6 c41681s6 = componentTree.A0V;
                C24750yX.A0C(c41681s6);
                c30605EVv.A01 = new C22947AuK(c41681s6, c57162hE);
            }
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        ((C35301fk) C1C7.A04(this.A01, 68397)).A01(this.A0A);
        super.A2n();
        C41161r5 c41161r5 = this.A02;
        Preconditions.checkNotNull(c41161r5);
        c41161r5.A06();
        this.A02 = null;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        FbUserSession fbUserSessionA03 = C18O.A0C().A03(this);
        this.A01 = fbUserSessionA03;
        ((C35301fk) C1C7.A04(fbUserSessionA03, 68397)).A00(this.A0A);
        if (bundle == null) {
            C0M4 c0m4 = this.A06;
            C06D.A02(c0m4);
            c0m4.get();
        }
        setContentView(C01932._name_removed__res_0x7f1e059c);
        this.A00 = (ViewGroup) A2e(R.id._name_removed__res_0x7f0b0d69);
        this.A07 = (LithoView) LayoutInflater.from(this).inflate(C01932._name_removed__res_0x7f1e0281, this.A00, false);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(this, 66203);
        C18P.A11(this.A07, (MigColorScheme) AbstractC272018e.A07(this, 66203));
        ((C36453HTn) C1C7.A04(this.A01, 115244)).A01(this);
        A1A(this, migColorScheme);
        this.A00.addView(this.A07);
        CustomLinearLayout customLinearLayout = (CustomLinearLayout) A2e(R.id._name_removed__res_0x7f0b0d66);
        this.A05 = customLinearLayout;
        C18P.A11(customLinearLayout, (MigColorScheme) AbstractC272018e.A07(this, 66203));
        if (BH4().A0X(R.id._name_removed__res_0x7f0b0d67) == null) {
            C30605EVv c30605EVv = new C30605EVv();
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            c0a7A0F.A0T(c30605EVv, "me_preference_fragment", R.id._name_removed__res_0x7f0b0d67);
            c0a7A0F.A0X("me_preference_fragment");
            c0a7A0F.A06();
        }
        this.A02 = C41161r5.A03((ViewGroup) this.A08.AVz(), BH4(), new DI4(this, 6), false);
        BH4().A1J(new C34546GbJ(this, 4));
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A34(Bundle bundle) {
        this.A03 = C271918d.A00(148083);
        this.A06 = C271918d.A00(82416);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        GRh gRh = (GRh) C272118f.A01(101295);
        FbUserSession fbUserSession = this.A01;
        Integer num = C0RG.A05;
        gRh.A05(fbUserSession, num, true);
        C41161r5 c41161r5 = this.A02;
        Preconditions.checkNotNull(c41161r5);
        if (c41161r5.A07()) {
            gRh.A03(this.A01, num);
        } else {
            super.onBackPressed();
        }
    }
}
