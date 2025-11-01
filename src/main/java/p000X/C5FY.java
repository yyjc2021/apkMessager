package p000X;

import com.facebook.mqtt.service.MqttSubscribeListener;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5FY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5FY extends C0JW {
    public final MqttSubscribeListener A00;
    public final EnumC58182j6 A01;
    public final String A02;

    @NeverInline
    public C5FY(MqttSubscribeListener mqttSubscribeListener, EnumC58182j6 enumC58182j6, String str) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(mqttSubscribeListener, 3);
        this.A02 = str;
        this.A01 = enumC58182j6;
        this.A00 = mqttSubscribeListener;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5FY) {
                C5FY c5fy = (C5FY) obj;
                if (!C24750yX.areEqual(this.A02, c5fy.A02) || this.A01 != c5fy.A01 || !C24750yX.areEqual(this.A00, c5fy.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass002.A03(this.A01, AbstractC93734aB.A03(this.A02)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Subscription topic:");
        sbA0k.append(this.A02);
        sbA0k.append(" qos:");
        return AnonymousClass001.A0b(this.A01, sbA0k);
    }
}
