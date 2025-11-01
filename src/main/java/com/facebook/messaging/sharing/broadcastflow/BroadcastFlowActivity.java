package com.facebook.messaging.sharing.broadcastflow;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.sharing.broadcastflow.model.rooms.SpeakeasyRoomShareIntentModel;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Map;
import p000X.AbstractC08940Hq;
import p000X.AbstractC10200Or;
import p000X.AbstractC17160jp;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C0NN;
import p000X.C0X0;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C28231Dh;
import p000X.C34546GbJ;
import p000X.C35459Gsd;
import p000X.C3IP;
import p000X.C41161r5;
import p000X.C51U;
import p000X.ECF;
import p000X.ECH;
import p000X.EW4;
import p000X.G4D;
import p000X.HD2;
import p000X.HPR;
import p000X.InterfaceC83873v4;

/* loaded from: classes7.dex */
public class BroadcastFlowActivity extends FbFragmentActivity implements InterfaceC83873v4 {
    public View A00;
    public EW4 A01;
    public C41161r5 A02;
    public G4D A03;
    public C3IP A04;
    public final C0M4 A06 = C271818c.A00(99991);
    public final HPR A07 = new C35459Gsd(this);
    public final C0NN A05 = new C34546GbJ(this, 5);

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        if (fragment instanceof EW4) {
            ((EW4) fragment).A0I = this.A07;
        }
        super.A2d(fragment);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        G4D g4d = this.A03;
        g4d.A03.postDelayed(new HD2(g4d, g4d.A00), 2000L);
        this.A01.A0I = null;
        C0M4 c0m4 = this.A06;
        if (c0m4.get() != null) {
            C51U c51u = (C51U) c0m4.get();
            if (c51u.A00 == hashCode()) {
                c51u.A02 = false;
            }
        }
        this.A02.A06();
        C0X0 c0x0BH4 = BH4();
        c0x0BH4.A0A.remove(this.A05);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A30(Intent intent) {
        super.A30(intent);
        finish();
        Intent intent2 = new Intent(intent);
        intent2.setComponent(new ComponentName(this, (Class<?>) BroadcastFlowActivity.class));
        intent2.setSelector(null);
        AbstractC10200Or.A09(this, intent2);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A04 = (C3IP) C28231Dh.A01(this, 100036);
        this.A03 = (G4D) C272118f.A01(99797);
        setContentView(C01932._name_removed__res_0x7f1e00ca);
        C18P.A11(A2e(R.id._name_removed__res_0x7f0b02f2), ECH.A0V(this));
        View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b02f2);
        Preconditions.checkNotNull(viewFindViewById);
        this.A00 = viewFindViewById;
        View viewA0B = ECF.A0B(this);
        Preconditions.checkNotNull(viewA0B);
        this.A02 = C41161r5.A03((ViewGroup) viewA0B, BH4(), null, false);
        BH4().A1J(this.A05);
        C3IP c3ip = this.A04;
        A2g();
        C273418w.A0C(c3ip.A02).markerStart(21430273);
        G4D g4d = this.A03;
        g4d.A00 = AbstractC17160jp.A00();
        g4d.A01 = 0;
        g4d.A02 = 0;
        C273418w.A0C(g4d.A04).markerStart(908402127, g4d.A00);
        C51U c51u = (C51U) this.A06.get();
        Intent intent = getIntent();
        int iHashCode = hashCode();
        C24750yX.A0G(intent, 0);
        String stringExtra = intent.getStringExtra("extra_tracking_codes");
        if (stringExtra != null) {
            c51u.A02 = true;
            c51u.A01 = stringExtra;
            c51u.A00 = iHashCode;
        }
        EW4 ew4 = (EW4) BH4().A0a(EW4.__redex_internal_original_name);
        if (ew4 != null) {
            this.A01 = ew4;
            return;
        }
        Intent intent2 = getIntent();
        EW4 ew42 = new EW4();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("fragment_host_intent", intent2);
        ew42.setArguments(bundleA0G);
        this.A01 = ew42;
        this.A02.DA5(ew42, EW4.__redex_internal_original_name);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }

    @Override // p000X.InterfaceC83873v4
    public Map AYu() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("is_meetup", Boolean.valueOf(getIntent().getParcelableExtra("extra_share_model") instanceof SpeakeasyRoomShareIntentModel));
        return mapA0w;
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "messenger_broadcast_flow";
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 100 && i2 == -1) {
            finish();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        if (this.A02.A07()) {
            return;
        }
        super.onBackPressed();
    }
}
