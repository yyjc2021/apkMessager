package com.facebook.common.dextricks;

import android.content.pm.ApplicationInfo;
import com.mapbox.mapboxsdk.BuildConfig;
import java.io.File;
import java.util.Random;
import p000X.AbstractC10760Rg;
import p000X.AbstractC16560id;
import p000X.AnonymousClass001;

/* loaded from: classes.dex */
public class ClassLoadsRecordsManager {
    public static final String DIR = "class_loads_records";
    public static final String RECORD_FILE_PATH = "recording.txt";
    public static final String TAG = "ClassLoadsRecordsManager";
    public static final Random mRandom = new Random();
    public final ApplicationInfo mApplicationInfo;
    public final int mCoinflipRate;
    public final boolean mIsDebugMode;

    private String getAppVersionName() {
        return BuildConfig.VERSION_NAME;
    }

    public String getRecordDirPath() {
        return AbstractC10760Rg.A0k(this.mApplicationInfo.dataDir, "/", DIR);
    }

    public boolean shouldRecord() {
        boolean z = this.mIsDebugMode;
        boolean zRecordFileExist = recordFileExist();
        if (z) {
            return !zRecordFileExist;
        }
        if (!zRecordFileExist) {
            clean();
        } else if (mRandom.nextInt(this.mCoinflipRate) != 0) {
            return false;
        }
        return true;
    }

    public ClassLoadsRecordsManager(ApplicationInfo applicationInfo, int i, boolean z) {
        this.mApplicationInfo = applicationInfo;
        this.mCoinflipRate = i;
        this.mIsDebugMode = z;
        File fileA0G = AnonymousClass001.A0G(AbstractC10760Rg.A0k(applicationInfo.dataDir, "/", DIR));
        if (fileA0G.exists()) {
            return;
        }
        fileA0G.mkdirs();
    }

    private void clean() {
        File fileA0G = AnonymousClass001.A0G(getRecordDirPath());
        if (!fileA0G.exists() || !fileA0G.isDirectory()) {
            AbstractC16560id.A03(TAG, "The specified directory does not exist.", new Object[0]);
            return;
        }
        File[] fileArrListFiles = fileA0G.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    file.delete();
                    System.out.println(AbstractC10760Rg.A0Z("Deleted file: ", file.getName()));
                }
            }
        }
    }

    public boolean deleteRecordFile() {
        String recordFilePath = getRecordFilePath();
        boolean zDelete = false;
        if (recordFilePath == null) {
            return false;
        }
        try {
            zDelete = AnonymousClass001.A0G(recordFilePath).delete();
            return zDelete;
        } catch (Exception e) {
            AbstractC16560id.A02(TAG, "Failed to delete class loads record file", e);
            return zDelete;
        }
    }

    public String getRecordFilePath() {
        return AbstractC10760Rg.A0x(getRecordDirPath(), "/", BuildConfig.VERSION_NAME, RECORD_FILE_PATH);
    }

    public boolean recordFileExist() {
        String recordFilePath = getRecordFilePath();
        if (recordFilePath == null) {
            return false;
        }
        return AnonymousClass001.A1V(recordFilePath);
    }
}
