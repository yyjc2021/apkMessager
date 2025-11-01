package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mqtt.service.MqttSubscribeListener;
import com.facebook.mqtt.service.XplatServiceDelegate;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.2iu */
/* loaded from: classes2.dex */
public final class C58092iu implements MqttSubscribeListener {
    public C2NU A00;
    public Set A01;
    public final Context A02;
    public final C0M4 A03;
    public final C0M4 A04;

    public C58092iu() {
        this.A02 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A03 = new C271818c(65750);
        this.A04 = new C271818c(16837);
        this.A01 = null;
    }

    @NeverInline
    private void A00(Set set) {
        Set set2;
        if (C0DB.A00(set)) {
            for (Object obj : set) {
                if (obj != null && (set2 = this.A01) != null) {
                    set2.add(obj);
                }
            }
        }
    }

    @Override // com.facebook.mqtt.service.MqttSubscribeListener
    public void onData(String str, byte[] bArr, long j) {
        Set<InterfaceC76233en> set;
        long jNow = ((C0Js) this.A03.get()).now();
        synchronized (this) {
            if (C0DB.A01(this.A01)) {
                this.A01 = new HashSet();
                A00(C272118f.A02(230));
                A00(AbstractC272018e.A0A(16945));
            }
            set = this.A01;
        }
        if (C0DB.A00(set)) {
            for (InterfaceC76233en interfaceC76233en : set) {
                if (interfaceC76233en instanceof C5G9) {
                    C5G9 c5g9 = (C5G9) interfaceC76233en;
                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                    FbUserSession fbUserSession = C19p.A07;
                    FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                    c5g9.A0D.get();
                    C5G9.A02(fbUserSessionA06, c5g9, null, str, bArr, jNow, (j < -99 || j > 500000) ? -99L : j);
                } else {
                    interfaceC76233en.onMessage(str, bArr, 0, jNow, null);
                }
            }
        }
        C58212jB c58212jB = (C58212jB) this.A04.get();
        Intent intent = new Intent("com.facebook.push.mqtt.ACTION_MQTT_PUBLISH_ARRIVED");
        Bundle bundle = new Bundle();
        bundle.putString("topic_name", str);
        bundle.putByteArray("payload", bArr);
        bundle.putLong("received_time_ms", jNow);
        intent.putExtras(bundle);
        c58212jB.A01.Cur(intent);
        InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession2 = C19p.A07;
        FbUserSession fbUserSessionA062 = C1BN.A06(interfaceC90234Iy2);
        if (this.A00 != null) {
            if ("/t_region_hint".equals(str)) {
                final String strA02 = ((C54492bp) C272118f.A01(66076)).A02(fbUserSessionA062);
                if (AbstractC29281Ij.A0A(strA02)) {
                    return;
                }
                C24750yX.A0G(strA02, 0);
                XplatServiceDelegate.A01.A02(new Runnable() { // from class: X.3X2
                    public static final String __redex_internal_original_name = "XplatServiceDelegate$LocalClient$updateRegionPreference$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC76563fY interfaceC76563fY = XplatServiceDelegate.A08;
                        if (interfaceC76563fY != null) {
                            interfaceC76563fY.updateRegionPreference(strA02);
                        }
                    }
                });
                return;
            }
            if (str == null || !str.startsWith("/t_ec")) {
                return;
            }
            EnumC58182j6 enumC58182j6 = EnumC58182j6.A03;
            C18P.A1I(bArr, enumC58182j6);
            XplatServiceDelegate.A02.A00(null, enumC58182j6, str, null, bArr);
        }
    }

    @Override // com.facebook.mqtt.service.MqttSubscribeListener
    public void onSubscriptionResponse(String str, boolean z, int i) {
    }
}
