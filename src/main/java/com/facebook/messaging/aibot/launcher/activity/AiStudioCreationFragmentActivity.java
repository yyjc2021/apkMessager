package com.facebook.messaging.aibot.launcher.activity;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.aibot.nux.AiBotNuxBottomsheetFragment;
import com.facebook.messaging.aibot.nux.UgcCreationNuxBottomSheetFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import java.io.Serializable;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC26273Cai;
import p000X.AbstractC272018e;
import p000X.B5F;
import p000X.B5P;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C143036mS;
import p000X.C18N;
import p000X.C18O;
import p000X.C1BN;
import p000X.C22367AkT;
import p000X.C22782ArZ;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27641CzB;
import p000X.C29676DwV;
import p000X.C2ON;
import p000X.C33331bj;
import p000X.C41161r5;
import p000X.CKV;
import p000X.InterfaceC09800Mt;
import p000X.InterfaceC90234Iy;

/* loaded from: classes6.dex */
public final class AiStudioCreationFragmentActivity extends FbFragmentActivity {
    public C41161r5 A00;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        c41161r5.A06();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        Fragment b5f;
        Bundle bundleA0G;
        super.A31(bundle);
        this.A00 = C41161r5.A03(AbstractC22357AkI.A0E(this), BH4(), null, false);
        Serializable serializableExtra = getIntent().getSerializableExtra("AiStudioCreationFragmentActivity.entry_point");
        C24750yX.A0K(serializableExtra, "null cannot be cast to non-null type com.facebook.analytics.structuredlogger.enums.AIAgentEntryPoint");
        C2ON c2on = (C2ON) serializableExtra;
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
        C22367AkT c22367AkTA0G = C18O.A0G();
        if (c22367AkTA0G != null) {
            C0X0 c0x0BH4 = BH4();
            C41161r5 c41161r5 = this.A00;
            if (c41161r5 == null) {
                AbstractC22352AkD.A16();
                throw C0RU.createAndThrow();
            }
            C18O.A1M(c0x0BH4, 1, fbUserSessionA0B);
            FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(this, 65552));
            InterfaceC09800Mt[] interfaceC09800MtArr = C22367AkT.A09;
            C273418w c273418w = c22367AkTA0G.A00;
            if (C18N.A1X(AbstractC22359AkK.A0k(AbstractC22357AkI.A0P(c273418w), fbUserSessionA06), 72341650290122120L)) {
                b5f = new B5P();
                bundleA0G = C18N.A0G();
                if (c2on != null) {
                    bundleA0G.putSerializable("UgcCreationInitialDescriptionFragment.entry_point", c2on);
                }
                bundleA0G.putString("UgcCreationInitialDescriptionFragment.creation_type", "CUSTOM_AI");
            } else {
                b5f = new B5F();
                bundleA0G = C18N.A0G();
                if (c2on != null) {
                    bundleA0G.putSerializable("UgcCreationInitialDescriptionFragment.entry_point", c2on);
                }
            }
            b5f.setArguments(bundleA0G);
            c41161r5.DA6(b5f, C0RG.A0Y, B5F.__redex_internal_original_name);
            C143036mS c143036mSA0Y = AbstractC22358AkJ.A0Y(this);
            C273418w c273418w2 = c22367AkTA0G.A06;
            Integer numA00 = ((C27641CzB) C273418w.A0D(c273418w2)).A00(fbUserSessionA0B);
            if (AbstractC22357AkI.A0P(c273418w).A1G(fbUserSessionA0B)) {
                if (AbstractC22357AkI.A0P(c273418w).A12(fbUserSessionA0B)) {
                    if (!c143036mSA0Y.A0U(this, "AI_STUDIO_VOICE_NUX_CONSENT")) {
                        AbstractC26273Cai.A00(c0x0BH4, c2on, c41161r5, new AiBotNuxBottomsheetFragment(), CKV.A0G, null, numA00, "AI_STUDIO_VOICE_NUX_CONSENT", C29676DwV.A00(c22367AkTA0G, this, 29), C22782ArZ.A01(this, 23), false, ((C27641CzB) C273418w.A0D(c273418w2)).A03(fbUserSessionA0B), true);
                    }
                } else if (!c143036mSA0Y.A0U(this, "AI_STUDIO_CREATION_NUX_CONSENT")) {
                    AbstractC26273Cai.A00(c0x0BH4, c2on, c41161r5, new AiBotNuxBottomsheetFragment(), CKV.A0G, null, numA00, "AI_STUDIO_CREATION_NUX_CONSENT", C29676DwV.A00(c22367AkTA0G, this, 30), C22782ArZ.A01(this, 24), false, ((C27641CzB) C273418w.A0D(c273418w2)).A03(fbUserSessionA0B), true);
                }
            } else if (!c143036mSA0Y.A0U(this, "AI_STUDIO_CREATION_NUX_CONSENT")) {
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                C29676DwV c29676DwVA00 = C29676DwV.A00(c22367AkTA0G, this, 31);
                C22782ArZ c22782ArZA01 = C22782ArZ.A01(this, 25);
                C24750yX.A0G(numA00, 2);
                UgcCreationNuxBottomSheetFragment ugcCreationNuxBottomSheetFragment = new UgcCreationNuxBottomSheetFragment();
                Bundle bundleA0G2 = C18N.A0G();
                if (c2on != null) {
                    bundleA0G2.putSerializable("UgcCreationNuxBottomSheetFragment.entry_point", c2on);
                }
                ugcCreationNuxBottomSheetFragment.setArguments(bundleA0G2);
                ugcCreationNuxBottomSheetFragment.A06 = c29676DwVA00;
                ugcCreationNuxBottomSheetFragment.A07 = c22782ArZA01;
                ugcCreationNuxBottomSheetFragment.A04 = numA00;
                ugcCreationNuxBottomSheetFragment.A0x(c0x0BH4, "UgcCreationNuxBottomSheetFragment");
            }
        }
        AbstractC22357AkI.A17(this, fbUserSessionA0B);
        setRequestedOrientation(1);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        if (BH4().A0T() == 1) {
            finish();
        } else if (getFragmentManager().getBackStackEntryCount() > 1) {
            getFragmentManager().popBackStack();
        } else {
            super.onBackPressed();
        }
    }
}
