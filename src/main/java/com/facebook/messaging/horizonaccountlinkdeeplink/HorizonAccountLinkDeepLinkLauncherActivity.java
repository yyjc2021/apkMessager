package com.facebook.messaging.horizonaccountlinkdeeplink;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import p000X.AbstractC165637oT;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22360AkL;
import p000X.AbstractC44889LAi;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.ECE;
import p000X.LAo;

/* loaded from: classes6.dex */
public final class HorizonAccountLinkDeepLinkLauncherActivity extends FbFragmentActivity {
    public final C273418w A00 = AbstractC22354AkF.A0C();

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        LAo lAoA00 = AbstractC44889LAi.A00(this, AbstractC22360AkL.A0J(this, this.A00));
        Uri data = getIntent().getData();
        if (data == null || data.getQueryParameter("referral_source") == null) {
            return;
        }
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.put("called_from_native_deeplink", "true");
        Set<String> queryParameterNames = data.getQueryParameterNames();
        if (queryParameterNames != null) {
            Iterator<String> it = queryParameterNames.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                if (!C24750yX.areEqual(strA0h, "referral_source") && !C24750yX.areEqual(strA0h, "target_destination")) {
                    linkedHashMapA10.put(strA0h, data.getQueryParameter(strA0h));
                }
            }
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        mapA0w.put("world_id", data.getQueryParameter("world_id"));
        mapA0w.put("referral_source", data.getQueryParameter("referral_source"));
        bitSetA1D.set(0);
        mapA0w.put("intent_id", data.getQueryParameter("intent_id"));
        String strA00 = ECE.A00(539);
        mapA0w.put(strA00, data.getQueryParameter(strA00));
        mapA0w.put("hwsh", data.getQueryParameter("hwsh"));
        mapA0w.put("target_destination", data.getQueryParameter("target_destination"));
        mapA0w.put("custom_deeplink_uri", data.getQueryParameter("custom_deeplink_uri"));
        if (!linkedHashMapA10.isEmpty()) {
            mapA0w.put("optional_params", linkedHashMapA10);
        }
        if (bitSetA1D.nextClearBit(0) < 1) {
            throw AnonymousClass001.A0P("Missing Required Props");
        }
        AbstractC165637oT.A0s(null, "com.bloks.www.bloks.horizon.world_launcher.async_controller", mapA0w, mapA0w2).A00(this, lAoA00);
        finish();
    }
}
