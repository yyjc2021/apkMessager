package com.facebook.quicksilver.shortcut;

import android.content.Context;
import android.content.Intent;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC10200Or;
import p000X.AbstractC41578Jju;
import p000X.AbstractC44813L6s;
import p000X.AbstractC76793hO;
import p000X.AbstractC76803hP;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C18N;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C33651cP;
import p000X.HQV;
import p000X.NPR;

/* loaded from: classes9.dex */
public final class QuicksilverShortcutExternalAction {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(QuicksilverShortcutExternalAction.class, "quicksilverMobileConfig", "getQuicksilverMobileConfig()Lcom/facebook/quicksilver/config/QuicksilverMobileConfig;"), new C072509z(QuicksilverShortcutExternalAction.class, "uriIntentMapper", "getUriIntentMapper()Lcom/facebook/common/uri/UriIntentMapper;")};
    public final Context context;
    public final C273418w quicksilverMobileConfig$delegate;
    public final C273418w uriIntentMapper$delegate;

    public QuicksilverShortcutExternalAction(Context context) {
        C24750yX.A0G(context, 1);
        this.context = context;
        this.quicksilverMobileConfig$delegate = AbstractC44813L6s.A0G();
        this.uriIntentMapper$delegate = C273518x.A00(101306);
    }

    private final NPR getQuicksilverMobileConfig() {
        return (NPR) C273418w.A0D(this.quicksilverMobileConfig$delegate);
    }

    private final HQV getUriIntentMapper() {
        return (HQV) C273418w.A0D(this.uriIntentMapper$delegate);
    }

    public final Context getContext() {
        return this.context;
    }

    public void handle(Intent intent) {
        Intent intentA00;
        C24750yX.A0G(intent, 0);
        getQuicksilverMobileConfig();
        C1BN.A09();
        if (C18N.A1X(C1CO.A08(), 36312002867696013L)) {
            intentA00 = getUriIntentMapper().Au8(this.context, C33651cP.A0F);
            if (intentA00 == null) {
                return;
            }
        } else {
            String stringExtra = intent.getStringExtra("app_id");
            long intExtra = intent.getIntExtra("game_type", -1);
            Intent className = AbstractC76803hP.A03().setClassName(this.context, AbstractC76793hO.A00(421));
            C24750yX.A0C(className);
            className.putExtra("app_id", stringExtra);
            className.putExtra("game_type", intExtra);
            className.putExtra(Property.SYMBOL_Z_ORDER_SOURCE, "home_screen_shortcut");
            className.addFlags(67108864);
            intentA00 = AbstractC41578Jju.A00(className, (AbstractC41578Jju) C273318u.A05(this.context, 98828));
        }
        AbstractC10200Or.A09(this.context, intentA00);
    }
}
