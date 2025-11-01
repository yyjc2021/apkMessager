package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;

/* renamed from: X.8LL */
/* loaded from: classes5.dex */
public final class C8LL {
    public final boolean A03 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) C273518x.A00(131091).A00.get())).Ac4(36313570530827616L);
    public final HashMap A02 = new HashMap();
    public final C273418w A00 = C273518x.A00(65750);
    public final C273418w A01 = C273318u.A00(69058);

    @NeverInline
    public void A00(String str) {
        if (!this.A03 || str.length() == 0) {
            return;
        }
        HashMap map = this.A02;
        synchronized (map) {
            map.remove(str);
        }
    }
}
