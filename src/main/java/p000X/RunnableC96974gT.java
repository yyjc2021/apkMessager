package p000X;

import com.facebook.presence.DefaultPresenceManager;
import java.util.LinkedHashMap;

/* renamed from: X.4gT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC96974gT implements Runnable {
    public static final String __redex_internal_original_name = "DefaultPresenceManager$addQplLogsForPresenceSetting$1";
    public final /* synthetic */ DefaultPresenceManager A00;

    public RunnableC96974gT(DefaultPresenceManager defaultPresenceManager) {
        this.A00 = defaultPresenceManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            DefaultPresenceManager defaultPresenceManager = this.A00;
            if (defaultPresenceManager.A0z) {
                boolean zA07 = DefaultPresenceManager.A05(defaultPresenceManager).A07();
                InterfaceC55938Rsp interfaceC55938Rsp = defaultPresenceManager.A0n;
                interfaceC55938Rsp.A6e();
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                AbstractC93744aC.A1P("status", zA07, linkedHashMapA10);
                interfaceC55938Rsp.A6d(AbstractC152297Am.A00(C0RG.A03), linkedHashMapA10);
                interfaceC55938Rsp.A6c();
            }
        } catch (Exception e) {
            DefaultPresenceManager.A02(this.A00).A02("DefaultPresenceManager", "Failed to add QPL logs for presence setting", e);
        }
    }
}
