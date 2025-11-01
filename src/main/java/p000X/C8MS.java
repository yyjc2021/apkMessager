package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.8MS, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8MS {
    public String A00;
    public boolean A01;
    public boolean A02;

    public C8MS(int i) {
    }

    public void A00(InterfaceC14920eO interfaceC14920eO) {
        if (this.A01) {
            interfaceC14920eO.A55("session_tag", "rtc");
            interfaceC14920eO.A55("call_type", this.A02 ? "meetup" : XplatRemoteAsset.UNKNOWN);
            String str = this.A00;
            if (str != null) {
                interfaceC14920eO.A55("local_call_id", str);
            }
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BatteryMetricsEventCallMetaData(isCallActive=");
        sbA0k.append(this.A01);
        sbA0k.append(" isMeetupCall=");
        sbA0k.append(this.A02);
        sbA0k.append(" localCallId=");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e(")", sbA0k);
    }

    public C8MS() {
        this.A01 = false;
        this.A02 = false;
    }
}
