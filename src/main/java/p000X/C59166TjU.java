package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import com.facebook.common.network.FbNetworkManager;

/* renamed from: X.TjU */
/* loaded from: classes11.dex */
public final class C59166TjU implements InterfaceC09450Kv {
    public int A00 = -999;
    public final C4EB A01;
    public final FbNetworkManager A02;
    public final SAE A03;
    public final C0Js A04;
    public final boolean A05;
    public final /* synthetic */ SAD A06;

    public C59166TjU(Handler handler, C49Y c49y, SAE sae, SAD sad, FbNetworkManager fbNetworkManager, C0Js c0Js, boolean z) {
        this.A06 = sad;
        this.A02 = fbNetworkManager;
        this.A04 = c0Js;
        this.A03 = sae;
        this.A05 = z;
        IntentFilter intentFilter = new IntentFilter("android.net.wifi.RSSI_CHANGED");
        String strA00 = AbstractC93724aA.A00(27);
        intentFilter.addAction(strA00);
        C1Dq c1Dq = new C1Dq((C4DX) c49y);
        c1Dq.A05(this, "android.net.wifi.RSSI_CHANGED");
        c1Dq.A05(this, strA00);
        c1Dq.A04(handler);
        C28301Dr c28301DrA02 = c1Dq.A02();
        this.A01 = c28301DrA02;
        c28301DrA02.Cm1();
    }

    public static void A00(C59166TjU c59166TjU, int i) {
        if (i < -126) {
            i = -999;
        }
        int i2 = i - c59166TjU.A00;
        if (i2 < -1 || i2 > 1) {
            c59166TjU.A00 = i;
            long jNow = c59166TjU.A04.now();
            if (c59166TjU.A05) {
                SAE sae = c59166TjU.A03;
                Long lValueOf = Long.valueOf(jNow);
                Float fValueOf = Float.valueOf(i);
                C58440TFn c58440TFn = new C58440TFn();
                c58440TFn.A01 = lValueOf;
                c58440TFn.A02 = "wifi";
                c58440TFn.A00 = fValueOf;
                sae.A06(c58440TFn);
            }
        }
    }

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int iA08;
        int iA00 = C0D8.A00(-1523611701);
        if (!AnonymousClass001.A1W("android.net.wifi.RSSI_CHANGED", intent)) {
            FbNetworkManager fbNetworkManager = this.A02;
            if (fbNetworkManager != null && AnonymousClass001.A1W(AbstractC93724aA.A00(27), intent)) {
                iA08 = intent.getIntExtra(AbstractC76793hO.A00(239), 0) == 3 ? fbNetworkManager.A08() : -999;
            }
            C0D8.A01(30753841, iA00);
        }
        iA08 = intent.getIntExtra("newRssi", 0);
        A00(this, iA08);
        C0D8.A01(30753841, iA00);
    }
}
