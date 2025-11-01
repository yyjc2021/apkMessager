package com.facebook.messaging.montage.audience.picker;

import android.R;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import java.util.concurrent.Executor;
import p000X.AbstractC08940Hq;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C1CI;
import p000X.C23K;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C2TU;
import p000X.C30606EVx;
import p000X.C32743Fag;
import p000X.C33814FwA;
import p000X.C33815FwB;
import p000X.C34581eE;
import p000X.C34640Gcq;
import p000X.C34677GdV;
import p000X.ECF;
import p000X.ECG;
import p000X.ECI;
import p000X.ECr;
import p000X.FKO;
import p000X.FZH;
import p000X.GLL;
import p000X.HTL;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MontageAudiencePickerActivity extends FbFragmentActivity {
    public C30606EVx A00;
    public HTL A01;
    public HTL A02;
    public FZH A03;
    public FKO A04;
    public GLL A05;
    public final C273418w A06 = AbstractC165607oQ.A0O();

    /* JADX WARN: Finally extract failed */
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
        this.A03 = (FZH) AbstractC272018e.A07(this, 100182);
        this.A01 = AbstractC22355AkG.A0H(625);
        this.A02 = AbstractC22355AkG.A0H(626);
        FKO fko = bundle != null ? (FKO) bundle.getSerializable("mode") : null;
        this.A04 = fko;
        if (fko == null) {
            FKO fko2 = (FKO) getIntent().getSerializableExtra("mode");
            this.A04 = fko2;
            if (fko2 == null) {
                throw AnonymousClass001.A0P("Must specify mode to open audience picker");
            }
        }
        C30606EVx c30606EVx = (C30606EVx) BH4().A0a("audence_picker_fragment");
        this.A00 = c30606EVx;
        if (c30606EVx == null) {
            C30606EVx c30606EVx2 = new C30606EVx();
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            c0a7A0F.A0S(c30606EVx2, "audence_picker_fragment", R.id.content);
            c0a7A0F.A06();
            this.A00 = c30606EVx2;
        }
        FZH fzh = this.A03;
        if (fzh != null && (!((C34581eE) C273418w.A0D(fzh.A03)).A00() || ((C34640Gcq) fzh.A00.get()).A00() == C0RG.A00)) {
            C273418w.A06(this.A06).DBR("MontageAudiencePickerActivity", "Should not be showing audience controls");
            finish();
            return;
        }
        HTL htl = this.A01;
        if (htl == null) {
            throw AnonymousClass001.A0O();
        }
        FKO fko3 = this.A04;
        C33814FwA c33814FwA = new C33814FwA(this);
        C33815FwB c33815FwB = new C33815FwB(this);
        C30606EVx c30606EVx3 = this.A00;
        C23K c23k = (C23K) AbstractC29061Hl.A06(fbUserSessionA0B, 66145);
        HTL htl2 = this.A02;
        if (htl2 == null) {
            C24750yX.A0O("montageParticipantMsysControllerProvider");
            throw C0RU.createAndThrow();
        }
        AbstractC272018e.A0F(htl);
        try {
            C24750yX.A0J(fbUserSessionA0B, fko3);
            AbstractC22360AkL.A1P(c30606EVx3, c23k);
            GLL gll = new GLL();
            gll.A00 = this;
            gll.A01 = fbUserSessionA0B;
            gll.A0F = AnonymousClass001.A0x();
            gll.A0G = AnonymousClass001.A0x();
            gll.A0D = AnonymousClass001.A0x();
            gll.A0E = AnonymousClass001.A0x();
            gll.A0C = ECr.A00(gll, 50);
            C273418w c273418wA0O = ECG.A0O(this);
            C32743Fag c32743Fag = (C32743Fag) AbstractC272018e.A07(this, 100183);
            C1CI c1ciA0N = AbstractC165627oS.A0N();
            Executor executorA17 = ECI.A17();
            C34677GdV c34677GdV = (C34677GdV) C272118f.A01(100179);
            gll.A07 = fko3;
            gll.A04 = c273418wA0O;
            gll.A08 = c33814FwA;
            gll.A09 = c33815FwB;
            gll.A0A = c30606EVx3;
            gll.A05 = c32743Fag;
            gll.A02 = c1ciA0N;
            gll.A0H = executorA17;
            gll.A06 = c34677GdV;
            c30606EVx3.A05 = gll;
            String strA0t = C18N.A0t(gll.A00, fko3 == FKO.A02 ? 2132027602 : 2132027608);
            c30606EVx3.A09 = strA0t;
            Toolbar toolbar = c30606EVx3.A04;
            if (toolbar != null) {
                TextView textViewA0D = ECF.A0D(toolbar, com.facebook.orca.R.id._name_removed__res_0x7f0b173c);
                if (textViewA0D == null) {
                    throw AnonymousClass001.A0O();
                }
                textViewA0D.setText(strA0t);
            }
            C2TU c2tu = new C2TU(AbstractC22359AkK.A0l(fbUserSessionA0B));
            if (!C18N.A1X(ECF.A0w(68015), 72341693240253943L)) {
                gll.A0B = htl2.A0l(fbUserSessionA0B, gll.A0C, c2tu, c23k);
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A05 = gll;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C30606EVx c30606EVx = this.A00;
        if (c30606EVx == null || !c30606EVx.Bqr()) {
            super.onBackPressed();
            overridePendingTransition(com.facebook.orca.R.anim._name_removed__res_0x7f010068, com.facebook.orca.R.anim._name_removed__res_0x7f01006c);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putSerializable("mode", this.A04);
    }
}
