package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/* renamed from: X.8ML */
/* loaded from: classes5.dex */
public final class C8ML {
    public int A00;
    public long A01;
    public C9HS A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final C273418w A0A = C273518x.A00(131091);
    public final Context A0B;
    public final C8MK A0C;
    public final String A0D;
    public final /* synthetic */ C8MG A0E;

    public C8ML(Context context, C8MG c8mg, C8MK c8mk, String str) {
        this.A0E = c8mg;
        this.A0B = context;
        this.A0C = c8mk;
        this.A0D = str;
    }

    public Intent A00() {
        C78353kW c78353kW = C78343kV.A03;
        C8MK c8mk = this.A0C;
        c78353kW.A05("InCallActivityIntentBuilderFactoryImpl", "Building Fragment Intent with action %s", c8mk);
        Intent intent = new Intent(this.A0B, (Class<?>) this.A0E.A01());
        if (c8mk.ordinal() != 0) {
            intent.setAction("com.facebook.rtc.fbwebrtc.intent.action.HOSTED_FRAGMENT_INCOMING_CALL");
        } else {
            C24750yX.A0C(intent.setAction("com.facebook.rtc.fbwebrtc.intent.action.HOSTED_FRAGMENT_SHOW_UI"));
        }
        long j = this.A01;
        if (j != 0) {
            intent.putExtra("CONTACT_ID", j);
        }
        String str = this.A0D;
        if (str != null) {
            intent.putExtra("LOCAL_CALL_ID", str);
        } else if (c8mk != C8MK.A03) {
            c78353kW.A09("InCallActivityIntentBuilderFactoryImpl", "localCallId == null when building call Activity Intent", new Object[0]);
            if (C18N.A1X(AbstractC93744aC.A0L(this.A0A), 36318952124594932L)) {
                throw AnonymousClass001.A0P("Attempted to create InCallActivity without localCallId");
            }
        }
        if (this.A07) {
            intent.putExtra("END_CALL", true);
        }
        if (this.A04) {
            intent.putExtra(AbstractC76793hO.A00(252), true);
        }
        if (this.A06) {
            intent.putExtra("AUTO_ACCEPT", true);
        }
        if (this.A05) {
            intent.putExtra(AbstractC76793hO.A00(253), true);
        }
        if (this.A09) {
            intent.putExtra(AbstractC76793hO.A00(341), true);
        }
        if (this.A08) {
            C24750yX.A0F(intent.putExtra("SHOULD_LAUNCH_IN_PICTURE_IN_PICTURE", true));
        } else {
            this.A00 |= 65536;
        }
        String str2 = this.A03;
        if (str2 != null) {
            intent.putExtra("INTENT_SOURCE", str2);
        }
        C9HS c9hs = this.A02;
        if (c9hs != null) {
            intent.putExtra("multi_call_bundle", (Bundle) c9hs.A02.getValue());
        }
        intent.addFlags(this.A00);
        return intent;
    }
}
