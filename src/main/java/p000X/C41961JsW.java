package p000X;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.google.common.collect.ImmutableList;

/* renamed from: X.JsW */
/* loaded from: classes8.dex */
public final class C41961JsW {
    public final C273418w A00 = C273518x.A00(101306);

    public static Intent A00(Context context, C41961JsW c41961JsW, ImmutableList immutableList, String str, String str2, String str3, String str4) {
        String strA00 = AbstractC93724aA.A00(336);
        Intent intentAu8 = ((HQV) C273418w.A0D(c41961JsW.A00)).Au8(context, "fbinternal://avatar");
        if (intentAu8 == null) {
            return null;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("surface", str4);
        bundleA0G.putString("mechanism", strA00);
        bundleA0G.putString("referrer_surface", str3);
        bundleA0G.putString("referrer_mechanism", XplatRemoteAsset.UNKNOWN);
        bundleA0G.putString("destination", "editor");
        bundleA0G.putString(AbstractC76793hO.A00(84), str2);
        bundleA0G.putLong(AbstractC76793hO.A00(208), 0L);
        bundleA0G.putStringArrayList("new_stickers_template_ids", AnonymousClass001.A0v(immutableList));
        bundleA0G.putString("initial_category_id={?initial_category_id}", "");
        bundleA0G.putString("deeplink_url", str);
        intentAu8.putExtras(bundleA0G);
        return intentAu8;
    }

    public static final void A01(Context context) {
        C24750yX.A0G(context, 0);
        AbstractC93754aD.A13(context);
        C273418w.A0G(((C49312Nlr) C28231Dh.A01(context, 132829)).A05);
    }

    public static final void A02(Context context) {
        C1BN.A0A();
        HT8 ht8 = new HT8(context);
        ht8.A0J(C18N.A0v(C1CO.A03(), 72902053328912386L));
        ht8.A0D(DialogInterfaceOnClickListenerC42088JvH.A00, 2132023188);
        AbstractC22355AkG.A17(ht8);
    }

    public final void A03(Context context, JYF jyf) {
        C24750yX.A0G(context, 0);
        AbstractC93754aD.A13(context);
        if (C18N.A1X(C1CO.A03(), 72339103375425609L)) {
            A02(context);
            return;
        }
        Intent intentAu8 = ((HQV) C273418w.A0D(this.A00)).Au8(context, "fbinternal://avatar");
        if (intentAu8 != null) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("surface", jyf.A07);
            bundleA0G.putString("mechanism", jyf.A04);
            bundleA0G.putString("referrer_surface", jyf.A06);
            bundleA0G.putString("referrer_mechanism", XplatRemoteAsset.UNKNOWN);
            bundleA0G.putString("destination", jyf.A03);
            bundleA0G.putString(AbstractC76793hO.A00(84), jyf.A05);
            bundleA0G.putLong(AbstractC76793hO.A00(208), 0L);
            bundleA0G.putStringArrayList("new_stickers_template_ids", AnonymousClass001.A0v(jyf.A01));
            bundleA0G.putString("initial_category_id={?initial_category_id}", "");
            bundleA0G.putString("deeplink_url", jyf.A02);
            intentAu8.putExtras(bundleA0G);
            C24750yX.areEqual(context.getPackageName(), "com.facebook.orca");
            if (AnonymousClass039.A00(context, Service.class) == null) {
                C24750yX.areEqual(context.getPackageName(), AnonymousClass000.A00(224));
                AbstractC22359AkK.A16(context, intentAu8);
            } else {
                FiV.A00(context, intentAu8, jyf.A00, AnonymousClass000.A00(7), "from_airbender");
                AbstractC10200Or.A09(context, intentAu8);
            }
        }
    }
}
