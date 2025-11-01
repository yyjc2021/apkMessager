package com.facebook.secure.intentswitchoff;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.AnonymousClass089;
import p000X.AnonymousClass114;
import p000X.C08800Hc;
import p000X.C0D4;
import p000X.C0HZ;
import p000X.C0Ha;
import p000X.C0JZ;
import p000X.C0M4;
import p000X.C0NH;
import p000X.C0RG;
import p000X.C17I;
import p000X.C19p;
import p000X.C1NF;
import p000X.C1OD;
import p000X.C272118f;
import p000X.C56332fO;
import p000X.FhI;
import p000X.InterfaceC12540aG;
import p000X.InterfaceC90234Iy;

/* loaded from: classes.dex */
public final class ActivityIntentSwitchOffDI extends AnonymousClass114 {
    public final C0M4 A00;
    public final C0M4 A01;

    public ActivityIntentSwitchOffDI() {
        super((C17I) C272118f.A01(7));
        this.A00 = C272118f.A00(16518);
        this.A01 = C272118f.A00(65727);
    }

    public static C56332fO A00(InterfaceC12540aG interfaceC12540aG) {
        return new C56332fO(C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, "android_security_fb4a_killed_intent_logging"), 7);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A01(Activity activity, Intent intent) {
        Uri data;
        Integer numA01;
        C17I c17i = super.A00;
        if (!c17i.D7W() || intent == null || (data = intent.getData()) == null) {
            return;
        }
        Map mapAj4 = c17i.Aj4();
        if (mapAj4 == null || mapAj4.isEmpty()) {
            numA01 = C0RG.A00;
        } else {
            String name = activity.getClass().getName();
            if (mapAj4.containsKey(name)) {
                numA01 = ((C0D4) mapAj4.get(name)).A01(data.getScheme(), data.getAuthority());
            }
        }
        if (numA01 != C0RG.A00) {
            C56332fO c56332fOA00 = FhI.A00((InterfaceC12540aG) this.A00.get());
            if (C0JZ.A00(c56332fOA00)) {
                c56332fOA00.A0C("app_name", String.format("%s/%s", activity.getPackageName(), AnonymousClass001.A0Y(activity)));
                c56332fOA00.A0C("scheme", data.getScheme());
                c56332fOA00.A0C("authority", data.getAuthority());
                c56332fOA00.A0C("path", new C0Ha().A03(data, AnonymousClass089.A04).A00);
                c56332fOA00.Beo();
            }
            if (numA01 == C0RG.A0C) {
                A05(activity, intent);
            }
        }
    }

    private void A02(Activity activity, Intent intent) {
        JSONObject jSONObject;
        C56332fO c56332fOA00 = A00((InterfaceC12540aG) this.A00.get());
        if (C0JZ.A00(c56332fOA00)) {
            try {
                C08800Hc c08800HcA00 = C0HZ.A00(intent, null, null);
                if (c08800HcA00 == null || (jSONObject = c08800HcA00.A01) == null) {
                    return;
                }
                c56332fOA00.A0C("activity", String.format("%s/%s", activity.getPackageName(), AnonymousClass001.A0Y(activity)));
                c56332fOA00.A0C("intent", jSONObject.toString());
                c56332fOA00.Beo();
            } catch (JSONException e) {
                ((C0NH) this.A01.get()).softReport("com.facebook.secure.intentswitchoff.ActivityIntentSwitchOffDI", "Error parsing killed intent.", e);
            }
        }
    }

    @Override // p000X.AnonymousClass114
    @NeverInline
    /* renamed from: A06, reason: merged with bridge method [inline-methods] */
    public void A05(Activity activity, Intent intent) {
        C19p.A00((InterfaceC90234Iy) AbstractC272018e.A07(activity, 65552));
        A02(activity, intent);
        activity.finish();
    }

    public void A07(Activity activity, Intent intent) {
        C19p.A00((InterfaceC90234Iy) AbstractC272018e.A07(activity, 65552));
        A01(activity, intent);
        A03(activity, intent, null, activity);
    }

    public void A08(Activity activity, C08800Hc c08800Hc) throws JSONException {
        Intent intent = activity.getIntent();
        A01(activity, intent);
        A03(activity, intent, c08800Hc, activity);
    }
}
