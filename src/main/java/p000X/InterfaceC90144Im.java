package p000X;

import java.util.Map;

/* renamed from: X.4Im, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public interface InterfaceC90144Im {
    void clearOverrides();

    void deleteOldUserData(int i);

    String getConsistencyLoggingFlagsJSON();

    String getDataDirPath();

    String getFrameworkStatus();

    long getLastNormalUpdateTimestamp();

    AbstractC68683Cp getLatestHandle();

    InterfaceC09560Li getOrCreateOverridesTable();

    boolean isConsistencyLoggingNeeded(MF6 mf6);

    boolean isFetchNeeded();

    boolean isValid();

    void logAccessWithoutExposure(String str, String str2);

    void logConfigs(String str, MF6 mf6, Map map);

    void logExposure(String str, long j, String str2, String str3);

    void logStorageConsistency();

    String syncFetchReason();

    boolean tryUpdateConfigsSynchronously(int i);

    boolean updateConfigs(C94744c8 c94744c8);

    boolean updateEmergencyPushConfigs();

    boolean updateEmergencyPushConfigsSynchronously(int i);
}
