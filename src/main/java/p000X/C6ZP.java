package p000X;

import android.os.Bundle;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;

/* renamed from: X.6ZP, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6ZP {
    public final Bundle A00(EnumC32459FLb enumC32459FLb, CallToAction callToAction, String str) {
        C24750yX.A0G(str, 1);
        Bundle bundleA0G = C18N.A0G();
        String str2 = enumC32459FLb.dbValue;
        Bundle bundleA0G2 = C18N.A0G();
        bundleA0G2.putString("target_id", str);
        bundleA0G2.putString("click_source", str2);
        if (callToAction != null) {
            bundleA0G2.putParcelable("cta", callToAction);
        }
        bundleA0G.putParcelable("extra_cta_clicked", bundleA0G2);
        return bundleA0G;
    }

    public final Bundle A01(CallToAction callToAction, String str, String str2, String str3) {
        Bundle bundleA0G = C18N.A0G();
        Bundle bundleA0G2 = C18N.A0G();
        bundleA0G2.putString("target_id", str);
        bundleA0G2.putString("click_source", str2);
        if (callToAction != null) {
            bundleA0G2.putParcelable("cta", callToAction);
        }
        if (str3 != null) {
            bundleA0G2.putString("device_id", str3);
        }
        bundleA0G.putParcelable("extra_cta_clicked", bundleA0G2);
        return bundleA0G;
    }
}
