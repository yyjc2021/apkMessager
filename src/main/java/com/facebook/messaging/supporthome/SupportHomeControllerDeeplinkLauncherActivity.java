package com.facebook.messaging.supporthome;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.mapbox.mapboxsdk.style.layers.Property;
import com.meta.foa.cds.CdsOpenScreenCallerDismissCallback;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import kotlin.enums.EnumEntries;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C3K5;
import p000X.C46106LqV;
import p000X.C48198Mvn;
import p000X.C49946O5f;
import p000X.C49950O5l;
import p000X.EnumC44982LFw;
import p000X.HXU;
import p000X.L7U;
import p000X.L7Y;
import p000X.LFq;
import p000X.LG4;
import p000X.MJ6;
import p000X.MJA;
import p000X.N3I;

/* loaded from: classes9.dex */
public final class SupportHomeControllerDeeplinkLauncherActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        HXU.A00(this);
        String stringExtra = getIntent().getStringExtra(Property.SYMBOL_Z_ORDER_SOURCE);
        N3I n3i = new N3I("com.bloks.www.mobile_support_home.base");
        n3i.A02(Property.SYMBOL_Z_ORDER_SOURCE, stringExtra);
        C46106LqV c46106LqVA00 = n3i.A00();
        MJA mja = LG4.A0Y;
        MJ6 mj6 = LG4.A0a;
        Integer num = C0RG.A0C;
        EnumEntries enumEntries = LFq.A01;
        LG4 lg4A02 = L7U.A02(mja, mj6, EnumC44982LFw.A08, new CdsOpenScreenCallerDismissCallback(new C49950O5l(this, 2)), num);
        C48198Mvn c48198Mvn = new C48198Mvn();
        c48198Mvn.A00 = c46106LqVA00.A00;
        c48198Mvn.A07 = lg4A02;
        C49946O5f c49946O5f = new C49946O5f(c48198Mvn);
        HashMap mapA0w = AnonymousClass001.A0w();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        HashMap mapA0w3 = AnonymousClass001.A0w();
        new BitSet(0);
        mapA0w.put(Property.SYMBOL_Z_ORDER_SOURCE, stringExtra);
        HashMap mapA01 = C3K5.A01(mapA0w);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashMap mapA0w4 = AnonymousClass001.A0w();
        mapA0w4.putAll(mapA0w3);
        L7Y.A03(this, c49946O5f, "com.bloks.www.mobile_support_home.base", arrayListA0t, mapA0w4, mapA0w2, mapA01);
    }
}
