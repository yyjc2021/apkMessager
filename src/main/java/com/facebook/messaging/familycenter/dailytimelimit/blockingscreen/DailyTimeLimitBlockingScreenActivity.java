package com.facebook.messaging.familycenter.dailytimelimit.blockingscreen;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22357AkI;
import p000X.AbstractC272018e;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C23320B3p;
import p000X.C27427Cuu;
import p000X.C41161r5;
import p000X.DI4;
import p000X.InterfaceC78293kN;

/* loaded from: classes6.dex */
public final class DailyTimeLimitBlockingScreenActivity extends FbFragmentActivity implements InterfaceC78293kN {
    public C41161r5 A00;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 != null) {
            c41161r5.A06();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = C41161r5.A03(AbstractC22357AkI.A0E(this), BH4(), new DI4(this, 3), false);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        c41161r5.Coh(C23320B3p.__redex_internal_original_name);
        C27427Cuu c27427Cuu = (C27427Cuu) AbstractC272018e.A05(82421);
        A2g();
        c27427Cuu.A00(this);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(598820083);
        super.onStart();
        if (this.A00 != null) {
            C23320B3p c23320B3p = new C23320B3p();
            C41161r5 c41161r5 = this.A00;
            if (c41161r5 == null) {
                AbstractC22352AkD.A16();
                throw C0RU.createAndThrow();
            }
            c41161r5.DA5(c23320B3p, C23320B3p.__redex_internal_original_name);
        }
        C0DX.A07(378050641, iA00);
    }
}
