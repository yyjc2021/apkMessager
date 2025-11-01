package com.facebook.payments.p2m.attachreceipt;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Map;
import p000X.A53;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22361AkM;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.C06T;
import p000X.C0A7;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C36453HTn;
import p000X.C37747Hwn;
import p000X.C37783HxP;
import p000X.C53C;
import p000X.C53E;
import p000X.C5LL;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.C93784aG;
import p000X.DialogInterfaceOnDismissListenerC42103JvW;
import p000X.ECG;
import p000X.EnumC39891Iwa;
import p000X.I83;
import p000X.InterfaceC44114KrK;
import p000X.InterfaceC44315Kua;
import p000X.J4V;
import p000X.KJJ;
import p000X.ViewOnClickListenerC37775HxG;

/* loaded from: classes8.dex */
public final class AttachReceiptActivity extends FbFragmentActivity implements InterfaceC44315Kua, InterfaceC44114KrK {
    public FbUserSession A00;
    public C0M4 A01;
    public C93784aG A02;
    public MigColorScheme A03;
    public final C273418w A04 = C273518x.A00(132004);

    public static final void A1A(AttachReceiptActivity attachReceiptActivity) {
        if (attachReceiptActivity.isFinishing()) {
            return;
        }
        A53 a53 = (A53) C273418w.A0D(attachReceiptActivity.A04);
        if (attachReceiptActivity.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        EnumC39891Iwa enumC39891Iwa = EnumC39891Iwa.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL;
        Map map = a53.A02;
        A53.A01(a53, (Long) map.get(enumC39891Iwa), null, null);
        map.remove(enumC39891Iwa);
        attachReceiptActivity.finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        String str;
        super.A31(bundle);
        this.A00 = AbstractC22361AkM.A0B(this);
        setContentView(C01932._name_removed__res_0x7f1e007c);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            ((C36453HTn) C1C7.A02(null, fbUserSession, 115244)).A01(this);
            View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b0d2a);
            if (viewFindViewById != null) {
                MigColorScheme migColorSchemeA0Y = this.A03;
                if (migColorSchemeA0Y == null) {
                    migColorSchemeA0Y = AbstractC93754aD.A0Y(this);
                }
                this.A03 = migColorSchemeA0Y;
                C18P.A11(viewFindViewById, migColorSchemeA0Y);
            }
            String stringExtra = getIntent().getStringExtra("invoice_id");
            String stringExtra2 = getIntent().getStringExtra("page_id");
            String stringExtra3 = getIntent().getStringExtra("entry_point");
            if (stringExtra3 == null) {
                stringExtra3 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            }
            A53 a53 = (A53) C273418w.A0D(this.A04);
            str = "fbUserSession";
            if (this.A00 != null) {
                EnumC39891Iwa enumC39891Iwa = EnumC39891Iwa.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL;
                a53.A04(enumC39891Iwa, stringExtra3);
                if (stringExtra2 != null) {
                    ((A53) C273418w.A0D(this.A04)).A05(enumC39891Iwa, "seller_id", stringExtra2);
                }
                if (stringExtra != null) {
                    ((A53) C273418w.A0D(this.A04)).A05(enumC39891Iwa, "invoice_id", stringExtra);
                    if (stringExtra.length() != 0 && stringExtra2 != null && stringExtra2.length() != 0) {
                        View viewRequireViewById = requireViewById(R.id._name_removed__res_0x7f0b0162);
                        C24750yX.A0C(viewRequireViewById);
                        MigColorScheme migColorSchemeA0Y2 = this.A03;
                        if (migColorSchemeA0Y2 == null) {
                            migColorSchemeA0Y2 = AbstractC93754aD.A0Y(this);
                        }
                        this.A03 = migColorSchemeA0Y2;
                        C18P.A11(viewRequireViewById, migColorSchemeA0Y2);
                        C0M4 c0m4A01 = this.A01;
                        if (c0m4A01 == null) {
                            c0m4A01 = C273318u.A01(this, 115145);
                        }
                        this.A01 = c0m4A01;
                        J4V j4v = (J4V) ECG.A0s(c0m4A01);
                        FbUserSession fbUserSession2 = this.A00;
                        if (fbUserSession2 != null) {
                            A53 a532 = (A53) C273418w.A0D(this.A04);
                            if (this.A00 != null) {
                                a532.A03(enumC39891Iwa, "load_start");
                                C37747Hwn c37747Hwn = new C37747Hwn();
                                C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
                                c0a7A0F.A0T(c37747Hwn, "attach_receipt_loading_fragment", R.id._name_removed__res_0x7f0b0cc6);
                                c0a7A0F.A06();
                                C06T c06tA02 = GraphQlCallInput.A02.A02();
                                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, stringExtra, "invoice_id");
                                GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "input");
                                C84793wt c84793wtA00 = C84793wt.A00(C18O.A0F(graphQlQueryParamSetA0E, new C84783ws(I83.class, null, "MCOMOffsiteBankDetailsScreenRootCall", null, "fbandroid", null, 1368404509, 0, 2083093256L, 2083093256L, false, true)).A03());
                                C273418w.A0G(j4v.A01);
                                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession2, c84793wtA00);
                                C273418w.A0J(j4v.A02, new KJJ(stringExtra, this, 1), settableFutureA0T);
                                return;
                            }
                        }
                    }
                }
                A1A(this);
                return;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44315Kua
    public void BzM() {
        A53 a53 = (A53) C273418w.A0D(this.A04);
        if (this.A00 != null) {
            EnumC39891Iwa enumC39891Iwa = EnumC39891Iwa.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL;
            a53.A03(enumC39891Iwa, "load_failure");
            A53 a532 = (A53) C273418w.A0D(this.A04);
            if (this.A00 != null) {
                Map map = a532.A02;
                A53.A01(a532, (Long) map.get(enumC39891Iwa), "Data fetch failed", null);
                map.remove(enumC39891Iwa);
                C93784aG c93784aGA0l = this.A02;
                if (c93784aGA0l == null) {
                    c93784aGA0l = AbstractC22358AkJ.A0l();
                }
                this.A02 = c93784aGA0l;
                MigColorScheme migColorSchemeA0Y = this.A03;
                if (migColorSchemeA0Y == null) {
                    migColorSchemeA0Y = AbstractC93754aD.A0Y(this);
                }
                this.A03 = migColorSchemeA0Y;
                C24750yX.A0I(this, migColorSchemeA0Y);
                C23061AwO c23061AwO = new C23061AwO(this, migColorSchemeA0Y);
                c23061AwO.A0M(2132023193);
                c23061AwO.A05(2132023214);
                c23061AwO.A0D(null, 2132029486);
                c23061AwO.A0H(new DialogInterfaceOnDismissListenerC42103JvW(this, 6));
                c23061AwO.A03();
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        String stringExtra;
        ViewOnClickListenerC37775HxG viewOnClickListenerC37775HxG;
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            A53 a53 = (A53) C273418w.A0D(this.A04);
            if (this.A00 != null) {
                EnumC39891Iwa enumC39891Iwa = EnumC39891Iwa.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL;
                a53.A03(enumC39891Iwa, "photo_picker_closed");
                if (i2 != -1 || intent == null || (stringExtra = intent.getStringExtra("selected_photo_uri")) == null || stringExtra.length() == 0) {
                    return;
                }
                A53 a532 = (A53) C273418w.A0D(this.A04);
                if (this.A00 != null) {
                    a532.A03(enumC39891Iwa, "image_selected");
                    C37783HxP c37783HxP = (C37783HxP) BH4().A0a(C37783HxP.__redex_internal_original_name);
                    if (c37783HxP != null) {
                        C37783HxP.A01(c37783HxP, false);
                        try {
                            Uri uriA0F = AbstractC93734aB.A0F(stringExtra);
                            LithoView lithoView = c37783HxP.A00;
                            if (lithoView != null) {
                                C53E c53eA06 = C53C.A06(lithoView.A0A);
                                c53eA06.A2S(C5LL.A01(uriA0F, null));
                                c53eA06.A2R(C37783HxP.A08);
                                c53eA06.A2T(C37783HxP.A07);
                                c53eA06.A0D();
                                lithoView.A10(c53eA06.A00);
                                Object obj = c37783HxP.A01;
                                if (obj == null || (viewOnClickListenerC37775HxG = (ViewOnClickListenerC37775HxG) ((FragmentActivity) obj).BH4().A0a(ViewOnClickListenerC37775HxG.__redex_internal_original_name)) == null) {
                                    return;
                                }
                                viewOnClickListenerC37775HxG.A00 = uriA0F;
                                if (viewOnClickListenerC37775HxG.A02 != null) {
                                    viewOnClickListenerC37775HxG.A07 = true;
                                    ViewOnClickListenerC37775HxG.A01(viewOnClickListenerC37775HxG);
                                    return;
                                }
                                return;
                            }
                            return;
                        } catch (SecurityException e) {
                            C37783HxP.A01(c37783HxP, true);
                            C18960nH.A0H(C37783HxP.__redex_internal_original_name, "Cannot parse image uri", e);
                            return;
                        }
                    }
                    return;
                }
            }
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        A1A(this);
    }
}
