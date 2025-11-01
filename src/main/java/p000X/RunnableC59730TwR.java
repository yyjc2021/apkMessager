package p000X;

import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.TwR, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59730TwR implements Runnable {
    public static final String __redex_internal_original_name = "UserMqttConnection$5";
    public final /* synthetic */ long A00;
    public final /* synthetic */ TMN A01;
    public final /* synthetic */ C254511h A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ byte[] A04;

    public RunnableC59730TwR(TMN tmn, C254511h c254511h, String str, byte[] bArr, long j) {
        this.A01 = tmn;
        this.A03 = str;
        this.A04 = bArr;
        this.A00 = j;
        this.A02 = c254511h;
    }

    @Override // java.lang.Runnable
    public void run() {
        TMN tmn = this.A01;
        C57189SiL c57189SiL = tmn.A0L;
        String str = tmn.A0W;
        String str2 = this.A03;
        byte[] bArr = this.A04;
        long j = this.A00;
        try {
            if (str2.startsWith((String) C0C5.A00.get(116))) {
                try {
                    c57189SiL.A01.A07(null, C0RG.A01, str2, bArr);
                } catch (C14W unused) {
                }
            } else {
                C58527TKy c58527TKy = c57189SiL.A02;
                Intent intentA08 = AnonymousClass001.A08("com.facebook.multiusermqtt.ACTION_MQTT_PUBLISH_ARRIVED");
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("user_id", str);
                bundleA0G.putString(C18M.A00(598), str2);
                bundleA0G.putByteArray("payload", bArr);
                bundleA0G.putLong(C18M.A00(555), j);
                intentA08.putExtras(bundleA0G);
                c58527TKy.A01.Cur(intentA08);
                if (j > 0) {
                    ((AnonymousClass128) c57189SiL.A04.A05(AnonymousClass128.class)).A04(AnonymousClass127.StackReceivingLatencyMs, SystemClock.elapsedRealtime() - j);
                    c57189SiL.A06.A0B(str2, SystemClock.elapsedRealtime() - j);
                }
                Set set = c57189SiL.A05;
                Iterator it = set.iterator();
                if (it.hasNext()) {
                    it.next();
                    throw AnonymousClass001.A0R("onMessage");
                }
                if (0 != set.size()) {
                    return;
                }
            }
            if (str2.startsWith(AnonymousClass000.A00(163))) {
                Map map = tmn.A0D.A00;
                map.get(str2);
                map.size();
            }
        } catch (Throwable th) {
            C18960nH.A09(C57189SiL.class, "Error in onPublishArrived", th, new Object[0]);
        }
    }
}
