package com.facebook.quickpromotion.p100ui;

import android.R;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.model.CustomRenderType;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import p000X.AbstractC22357AkI;
import p000X.AbstractC43401vU;
import p000X.AbstractC44812L6r;
import p000X.AnonymousClass016;
import p000X.C0A7;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C22464Am4;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28231Dh;
import p000X.C43411vV;
import p000X.C48261MyD;
import p000X.HTL;
import p000X.InterfaceC50470OUh;
import p000X.LT0;
import p000X.NF0;
import p000X.NM5;

/* loaded from: classes9.dex */
public class QuickPromotionInterstitialActivity extends FbFragmentActivity implements InterfaceC50470OUh {
    public final C273418w A00 = C273518x.A00(131680);
    public final C0K4 A01 = AnonymousClass016.A00(C0RG.A0C, new C22464Am4(this, 43));

    private final NM5 A1A(QuickPromotionDefinition quickPromotionDefinition) {
        HTL htlA0X = AbstractC44812L6r.A0X();
        String stringExtra = getIntent().getStringExtra("qp_controller_id");
        return htlA0X.A1H(this, A2g(), (InterstitialTrigger) this.A01.getValue(), quickPromotionDefinition.A05(), quickPromotionDefinition, stringExtra);
    }

    private final void A1B() {
        LT0 lt0A01 = ((NF0) C273418w.A0D(this.A00)).A01(getIntent(), A2g());
        if (lt0A01 == null) {
            finish();
            return;
        }
        lt0A01.setRetainInstance(true);
        C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
        c0a7A0F.A0P(lt0A01, R.id.content);
        c0a7A0F.A06();
    }

    private final boolean A1C() {
        QuickPromotionDefinition quickPromotionDefinition = (QuickPromotionDefinition) getIntent().getParcelableExtra("qp_definition");
        if (quickPromotionDefinition != null) {
            if (((C48261MyD) C28231Dh.A01(this, 114747)).A00(A2g(), quickPromotionDefinition)) {
                NM5.A02(A1A(quickPromotionDefinition), null, null);
                return true;
            }
            if (quickPromotionDefinition.template == QuickPromotionDefinition.TemplateType.A0L && quickPromotionDefinition.customRenderType == CustomRenderType.A0W) {
                NM5 nm5A1A = A1A(quickPromotionDefinition);
                nm5A1A.A04(null);
                NM5.A02(nm5A1A, null, null);
                finish();
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A30(Intent intent) {
        QuickPromotionDefinition quickPromotionDefinition;
        C24750yX.A0G(intent, 0);
        super.A30(intent);
        QuickPromotionDefinition quickPromotionDefinition2 = (QuickPromotionDefinition) getIntent().getParcelableExtra("qp_definition");
        if (quickPromotionDefinition2 == null || (quickPromotionDefinition = (QuickPromotionDefinition) intent.getParcelableExtra("qp_definition")) == null || !C24750yX.areEqual(quickPromotionDefinition2._promotionId, quickPromotionDefinition._promotionId)) {
            setIntent(intent);
            if (A1C()) {
                return;
            }
            A1B();
        }
    }

    public void A3F(Bundle bundle) {
        if (A1C() || bundle != null) {
            return;
        }
        A1B();
    }

    @Override // p000X.InterfaceC50470OUh
    public void CNi() {
        finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        Window window;
        super.onPostCreate(bundle);
        A3F(bundle);
        overridePendingTransition(0, 0);
        if (Build.VERSION.SDK_INT < 35 || getApplicationInfo().targetSdkVersion < 35 || (window = getWindow()) == null) {
            return;
        }
        C43411vV.A02(window, 0);
        AbstractC43401vU.A03(window, 0);
    }
}
