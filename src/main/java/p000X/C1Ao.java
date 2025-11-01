package p000X;

import com.facebook.mobileconfig.MobileConfigManagerHolderImpl;
import com.facebook.tigon.tigonhuc.HucClient;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.1Ao */
/* loaded from: classes2.dex */
public final class C1Ao extends AbstractC874345c {
    public InterfaceC76703fo A00 = null;
    public volatile InterfaceC90144Im A01 = new C27681Ap();

    @NeverInline
    public static MobileConfigManagerHolderImpl A00(InterfaceC90144Im interfaceC90144Im) {
        while (interfaceC90144Im instanceof C1Ao) {
            interfaceC90144Im = ((C1Ao) interfaceC90144Im).A01();
        }
        if (!MobileConfigManagerHolderImpl.class.isInstance(interfaceC90144Im)) {
            interfaceC90144Im = null;
        }
        return (MobileConfigManagerHolderImpl) interfaceC90144Im;
    }

    public synchronized InterfaceC90144Im A01() {
        return this.A01;
    }

    @Override // p000X.InterfaceC90144Im
    public void clearOverrides() {
        this.A01.clearOverrides();
    }

    @Override // p000X.InterfaceC90144Im
    public void deleteOldUserData(int i) {
        this.A01.deleteOldUserData(5);
    }

    @Override // p000X.InterfaceC90144Im
    public String getConsistencyLoggingFlagsJSON() {
        return this.A01.getConsistencyLoggingFlagsJSON();
    }

    @Override // p000X.InterfaceC90144Im
    public String getDataDirPath() {
        return this.A01.getDataDirPath();
    }

    @Override // p000X.InterfaceC90144Im
    public String getFrameworkStatus() {
        return this.A01.getFrameworkStatus();
    }

    @Override // p000X.InterfaceC90144Im
    public long getLastNormalUpdateTimestamp() {
        return this.A01.getLastNormalUpdateTimestamp();
    }

    @Override // p000X.InterfaceC90144Im
    public AbstractC68683Cp getLatestHandle() {
        return this.A01.getLatestHandle();
    }

    @Override // p000X.InterfaceC90144Im
    public InterfaceC09560Li getOrCreateOverridesTable() {
        return this.A01.getOrCreateOverridesTable();
    }

    @Override // p000X.InterfaceC90144Im
    public boolean isConsistencyLoggingNeeded(MF6 mf6) {
        return this.A01.isConsistencyLoggingNeeded(mf6);
    }

    @Override // p000X.InterfaceC90144Im
    public boolean isFetchNeeded() {
        return this.A01.isFetchNeeded();
    }

    @Override // p000X.InterfaceC90144Im
    public boolean isValid() {
        return this.A01.isValid();
    }

    @Override // p000X.InterfaceC90144Im
    public void logAccessWithoutExposure(String str, String str2) {
        this.A01.logAccessWithoutExposure(str, str2);
    }

    @Override // p000X.InterfaceC90144Im
    public void logConfigs(String str, MF6 mf6, Map map) {
        this.A01.logConfigs(str, mf6, map);
    }

    @Override // p000X.InterfaceC90144Im
    public void logExposure(String str, long j, String str2, String str3) {
        this.A01.logExposure(str, j, str2, str3);
    }

    @Override // p000X.InterfaceC90144Im
    public void logStorageConsistency() {
        this.A01.logStorageConsistency();
    }

    @Override // p000X.InterfaceC90144Im
    @NeverInline
    public String syncFetchReason() {
        return this.A01.syncFetchReason();
    }

    @Override // p000X.InterfaceC90144Im
    public boolean tryUpdateConfigsSynchronously(int i) {
        return this.A01.tryUpdateConfigsSynchronously(i);
    }

    @Override // p000X.InterfaceC90144Im
    public boolean updateConfigs(C94744c8 c94744c8) {
        return this.A01.updateConfigs(c94744c8);
    }

    @Override // p000X.InterfaceC90144Im
    public boolean updateEmergencyPushConfigs() {
        return this.A01.updateEmergencyPushConfigs();
    }

    @Override // p000X.InterfaceC90144Im
    public boolean updateEmergencyPushConfigsSynchronously(int i) {
        return this.A01.updateEmergencyPushConfigsSynchronously(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
    }
}
