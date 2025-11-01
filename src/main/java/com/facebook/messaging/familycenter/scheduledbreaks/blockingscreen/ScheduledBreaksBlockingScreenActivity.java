package com.facebook.messaging.familycenter.scheduledbreaks.blockingscreen;

import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC08940Hq;
import p000X.AbstractC10200Or;
import p000X.AnonymousClass000;
import p000X.B46;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C41161r5;
import p000X.InterfaceC78143k6;
import p000X.InterfaceC78293kN;

/* loaded from: classes4.dex */
public final class ScheduledBreaksBlockingScreenActivity extends FbFragmentActivity implements InterfaceC78293kN {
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
        this.A00 = C41161r5.A02((ViewGroup) findViewById(R.id.content), BH4(), new InterfaceC78143k6() { // from class: X.3Pe
            @Override // p000X.InterfaceC78143k6
            public final boolean CHg() {
                this.A00.finish();
                return true;
            }
        });
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 == null) {
            C24750yX.A0O("contentViewManager");
            throw C0RU.createAndThrow();
        }
        c41161r5.Coh(B46.__redex_internal_original_name);
        Intent intent = new Intent();
        intent.setAction(AnonymousClass000.A00(12));
        intent.addCategory("android.intent.category.HOME");
        intent.setFlags(268435456);
        AbstractC10200Or.A0B(this, intent);
        finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(-1877404715);
        super.onStart();
        if (this.A00 != null) {
            B46 b46 = new B46();
            C41161r5 c41161r5 = this.A00;
            if (c41161r5 == null) {
                C24750yX.A0O("contentViewManager");
                throw C0RU.createAndThrow();
            }
            c41161r5.DA5(b46, B46.__redex_internal_original_name);
        }
        C0DX.A07(-1385450165, iA00);
    }
}
