package p000X;

import android.app.usage.StorageStats;
import android.app.usage.StorageStatsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.facebook.common.dextricks.OdexSchemeArtTurbo;
import com.mapbox.mapboxsdk.BuildConfig;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class O0L implements OX4 {
    public static final String[] A02 = {"base.odex", "base.vdex", "base.art", "base.oat"};
    public static final String[] A03 = {"arm", BuildConfig.CPU_FILTERS, "x86", "x86_64"};
    public Context A00;
    public String[] A01;

    @Override // p000X.OX4
    public String Bcz() {
        return "code";
    }

    @Override // p000X.OX4
    public HashMap CjV() throws IOException {
        File absoluteFile;
        HashMap mapA0w = AnonymousClass001.A0w();
        Context context = this.A00;
        File fileA0G = AnonymousClass001.A0G(context.getPackageCodePath());
        M1X m1x = new M1X(C5PK.A01(fileA0G));
        mapA0w.put("apk", m1x);
        File parentFile = fileA0G.getParentFile();
        if (parentFile != null) {
            try {
                absoluteFile = parentFile.getCanonicalFile();
                if (absoluteFile == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
            } catch (IOException unused) {
                absoluteFile = parentFile.getAbsoluteFile();
                C24750yX.A0F(absoluteFile);
            }
            M1X m1x2 = new M1X(C5PK.A01(absoluteFile));
            C5PR c5pr = new C5PR(0L, 0L, 0L);
            File fileA0F = AnonymousClass001.A0F(absoluteFile, OdexSchemeArtTurbo.OREO_ODEX_DIR);
            String[] strArr = A03;
            for (int i = 0; i < 4; i++) {
                File fileA0F2 = AnonymousClass001.A0F(fileA0F, strArr[i]);
                for (String str : this.A01) {
                    try {
                        int iA01 = ECH.A01(str);
                        int i2 = 0;
                        boolean z = false;
                        while (i2 <= iA01) {
                            int i3 = iA01;
                            if (!z) {
                                i3 = i2;
                            }
                            boolean zA1Z = ECH.A1Z(C24750yX.A00(str.charAt(i3), 32));
                            if (z) {
                                if (!zA1Z) {
                                    break;
                                }
                                iA01--;
                            } else if (zA1Z) {
                                i2++;
                            } else {
                                z = true;
                            }
                        }
                        C5PR c5prA01 = C5PK.A01(AnonymousClass001.A0F(fileA0F2, AbstractC93754aD.A0o(iA01, i2, str)));
                        if (c5prA01.A02 != 0) {
                            c5pr = c5pr.A00(c5prA01);
                            mapA0w.put(AbstractC10760Rg.A0Z("<oat_dir>/", str), new M1X(c5prA01));
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
            M1X m1x3 = new M1X(c5pr);
            mapA0w.put("extra", m1x3);
            m1x = new M1X(m1x2.A00(m1x3));
        }
        long appBytes = -1;
        StorageStatsManager storageStatsManager = (StorageStatsManager) context.getSystemService(StorageStatsManager.class);
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (storageStatsManager != null && applicationInfo != null) {
            try {
                StorageStats storageStatsQueryStatsForUid = storageStatsManager.queryStatsForUid(applicationInfo.storageUuid, applicationInfo.uid);
                C24750yX.A0C(storageStatsQueryStatsForUid);
                appBytes = storageStatsQueryStatsForUid.getAppBytes();
            } catch (IOException | SecurityException | RuntimeException unused3) {
            }
        }
        if (appBytes < 0) {
            mapA0w.put("code", m1x);
            return mapA0w;
        }
        mapA0w.put("bf_measurement", m1x);
        mapA0w.put("code", new M1X(appBytes, appBytes, m1x.A01));
        return mapA0w;
    }
}
