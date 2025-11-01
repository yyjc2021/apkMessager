package p000X;

import android.app.usage.StorageStats;
import android.app.usage.StorageStatsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class O0J implements OX4 {
    public Context A00;

    @Override // p000X.OX4
    public String Bcz() {
        return "sm";
    }

    @Override // p000X.OX4
    public HashMap CjV() throws IOException {
        ApplicationInfo applicationInfo;
        HashMap mapA0w = AnonymousClass001.A0w();
        Context context = this.A00;
        StorageStatsManager storageStatsManager = (StorageStatsManager) context.getSystemService(StorageStatsManager.class);
        if (storageStatsManager == null || (applicationInfo = context.getApplicationInfo()) == null) {
            return null;
        }
        try {
            StorageStats storageStatsQueryStatsForUid = storageStatsManager.queryStatsForUid(applicationInfo.storageUuid, applicationInfo.uid);
            C24750yX.A0C(storageStatsQueryStatsForUid);
            mapA0w.put("ustats", new O0H(this, storageStatsQueryStatsForUid.getAppBytes(), storageStatsQueryStatsForUid.getDataBytes(), storageStatsQueryStatsForUid.getCacheBytes()));
        } catch (IOException unused) {
        }
        return mapA0w;
    }
}
