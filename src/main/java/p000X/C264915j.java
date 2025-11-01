package p000X;

import android.content.Context;
import android.content.Intent;
import org.json.JSONObject;

/* renamed from: X.15j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C264915j extends C0NB {
    public Context A00;
    public volatile C07780Cf A01;

    @Override // p000X.C0NB
    public C07780Cf A03() {
        return this.A01;
    }

    @Override // p000X.C0NB
    public void A04() {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        A02(jSONObjectA15);
        this.A01 = AbstractC07790Cg.A00(this.A00, jSONObjectA15);
    }

    @Override // p000X.C0NB
    public void A05() {
        C070909i c070909iA05 = C23940wd.A03().A05();
        Intent intentA08 = AnonymousClass001.A08("com.facebook.rti.mqtt.ACTION_MQTT_CONFIG_CHANGED");
        Context context = this.A00;
        c070909iA05.A0I(context, intentA08.setPackage(context.getPackageName()));
    }
}
