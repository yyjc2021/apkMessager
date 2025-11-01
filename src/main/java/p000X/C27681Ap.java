package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUpdateConfigsCallback;
import java.io.File;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1Ap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C27681Ap extends AbstractC874345c {
    public AtomicReference A00;
    public InterfaceC12750aj A01;
    public final int A02;
    public final String A03;

    public C27681Ap(File file, InterfaceC12750aj interfaceC12750aj, int i) {
        this.A00 = new AtomicReference("");
        this.A02 = i;
        this.A03 = AbstractC10760Rg.A0Z(file.getAbsolutePath(), "/mobileconfig/");
        this.A01 = interfaceC12750aj;
    }

    @Override // p000X.InterfaceC90144Im
    public void clearOverrides() {
    }

    @Override // p000X.InterfaceC90144Im
    public void deleteOldUserData(int i) {
    }

    @Override // p000X.InterfaceC90144Im
    public String getConsistencyLoggingFlagsJSON() {
        return "MobileConfigManagerHolderNoop: MobileConfig manager not yet initialized";
    }

    @Override // p000X.InterfaceC90144Im
    public String getDataDirPath() {
        return "";
    }

    @Override // p000X.InterfaceC90144Im
    public String getFrameworkStatus() {
        return "UNINITIALIZED";
    }

    @Override // p000X.InterfaceC90144Im
    public long getLastNormalUpdateTimestamp() {
        return 0L;
    }

    @Override // p000X.InterfaceC90144Im
    public /* bridge */ /* synthetic */ AbstractC68683Cp getLatestHandle() {
        return null;
    }

    @Override // p000X.InterfaceC90144Im
    public InterfaceC09560Li getOrCreateOverridesTable() {
        InterfaceC12750aj interfaceC12750aj;
        String str = this.A03;
        File file = new File(AbstractC10760Rg.A0Z(str, "mc_overrides.json"));
        C1B4 c1b4A01 = C1B4.A01(file);
        if (str != null && (interfaceC12750aj = this.A01) != null && file.exists()) {
            c1b4A01.A04(interfaceC12750aj, null, this.A02);
        }
        return c1b4A01;
    }

    @Override // p000X.InterfaceC90144Im
    public boolean isConsistencyLoggingNeeded(MF6 mf6) {
        return false;
    }

    @Override // p000X.InterfaceC90144Im
    public boolean isFetchNeeded() {
        return false;
    }

    @Override // p000X.InterfaceC90144Im
    public boolean isValid() {
        return false;
    }

    @Override // p000X.InterfaceC90144Im
    public void logAccessWithoutExposure(String str, String str2) {
    }

    @Override // p000X.InterfaceC90144Im
    public void logConfigs(String str, MF6 mf6, Map map) {
    }

    @Override // p000X.InterfaceC90144Im
    public void logExposure(String str, long j, String str2, String str3) {
    }

    @Override // p000X.InterfaceC90144Im
    public void logStorageConsistency() {
    }

    @Override // p000X.InterfaceC90144Im
    public String syncFetchReason() {
        return AbstractC10760Rg.A0Z("MobileConfigManagerHolderNoop: ", (String) this.A00.get());
    }

    @Override // p000X.InterfaceC90144Im
    public boolean tryUpdateConfigsSynchronously(int i) {
        return false;
    }

    @Override // p000X.InterfaceC90144Im
    public boolean updateConfigs(C94744c8 c94744c8) {
        MobileConfigUpdateConfigsCallback mobileConfigUpdateConfigsCallback = c94744c8.A01;
        if (mobileConfigUpdateConfigsCallback != null) {
            mobileConfigUpdateConfigsCallback.onNetworkComplete(false);
        }
        return false;
    }

    @Override // p000X.InterfaceC90144Im
    public boolean updateEmergencyPushConfigs() {
        return false;
    }

    @Override // p000X.InterfaceC90144Im
    public boolean updateEmergencyPushConfigsSynchronously(int i) {
        return false;
    }

    public C27681Ap() {
        this.A00 = new AtomicReference("");
        this.A03 = null;
        this.A02 = 0;
        this.A01 = null;
    }
}
