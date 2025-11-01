package p000X;

import com.facebook.messaging.notify.analytics.qpl.sync.OpenMessagingSyncPathHybrid;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.4bD */
/* loaded from: classes4.dex */
public final class C94334bD {
    public final boolean A01 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) C273518x.A00(131091).A00.get())).Ac4(36322130400528980L);
    public final OpenMessagingSyncPathHybrid A00 = new OpenMessagingSyncPathHybrid();

    public final void A00(C23941BRs c23941BRs, String str, String str2, boolean z) {
        Integer numValueOf = null;
        try {
            numValueOf = Integer.valueOf(Integer.parseInt(str2));
        } catch (NumberFormatException unused) {
        }
        if (!this.A01 || c23941BRs == null || str == null || str.length() == 0 || numValueOf == null) {
            return;
        }
        this.A00.markRender(str, numValueOf.intValue(), z, c23941BRs.A00);
    }
}
