package com.facebook.messaging.memories.consent;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22356AkH;
import p000X.B4P;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C41161r5;
import p000X.DI4;
import p000X.DI5;
import p000X.InterfaceC877446q;

/* loaded from: classes6.dex */
public final class MemoriesConsentActivity extends FbFragmentActivity {
    public C41161r5 A00;
    public final InterfaceC877446q A01 = new DI5(this, 0);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        InterfaceC877446q interfaceC877446q = this.A01;
        View viewAVz = interfaceC877446q.AVz();
        C24750yX.A0K(viewAVz, "null cannot be cast to non-null type android.view.ViewGroup");
        this.A00 = C41161r5.A03((ViewGroup) viewAVz, BH4(), new DI4(this, 4), false);
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        long j = bundleA0B != null ? bundleA0B.getLong("consent_entrypoint") : 6L;
        A2g();
        C24750yX.A0C(interfaceC877446q.AVz().getContext());
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        if (c41161r5.Baj()) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putLong("consent_entrypoint", j);
            B4P b4p = new B4P();
            b4p.setArguments(bundleA0G);
            c41161r5.DA6(b4p, C0RG.A0j, B4P.__redex_internal_original_name);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }
}
