package p000X;

import android.content.IntentFilter;
import android.os.Handler;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1Dq */
/* loaded from: classes2.dex */
public final class C1Dq {
    public IntentFilter A00;
    public Handler A01;
    public final Map A02 = new HashMap();
    public final /* synthetic */ C4DX A03;

    public C1Dq(C4DX c4dx) {
        this.A03 = c4dx;
    }

    public static C1Dq A00(Object obj) {
        return new C1Dq((C4DX) ((C49Y) obj));
    }

    @NeverInline
    public static void A01(C1Dq c1Dq, InterfaceC09450Kv interfaceC09450Kv, String str) {
        c1Dq.A05(interfaceC09450Kv, str);
        c1Dq.A02().Cm1();
    }

    public synchronized C28301Dr A02() {
        C28301Dr c28301Dr;
        C4DX c4dx = this.A03;
        Map map = this.A02;
        c28301Dr = new C28301Dr(this.A00, this.A01, c4dx, map);
        for (InterfaceC09450Kv interfaceC09450Kv : map.values()) {
            if (interfaceC09450Kv instanceof AbstractC28321Dt) {
                ((AbstractC28321Dt) interfaceC09450Kv).A00 = c28301Dr;
            }
        }
        return c28301Dr;
    }

    public synchronized void A03(IntentFilter intentFilter) {
        this.A00 = intentFilter;
    }

    public synchronized void A04(Handler handler) {
        this.A01 = handler;
    }

    public synchronized void A05(InterfaceC09450Kv interfaceC09450Kv, String str) {
        this.A02.put(str, interfaceC09450Kv);
    }
}
