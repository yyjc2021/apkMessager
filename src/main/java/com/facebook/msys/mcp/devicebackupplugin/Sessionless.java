package com.facebook.msys.mcp.devicebackupplugin;

import android.net.Uri;

/* loaded from: classes5.dex */
public abstract class Sessionless {
    private String MsysDeviceBackupImpl_MsysDeviceBackupCreateContentHashJNI(String str) {
        return null;
    }

    private boolean MsysDeviceBackupImpl_MsysDeviceBackupFileToDeviceJNI(Uri uri, String str, int i) {
        return MsysDeviceBackupImpl_MsysDeviceBackupFileToDevice(uri, str, i);
    }

    public abstract String MsysDeviceBackupImpl_MsysDeviceBackupCreateContentHash(String str);

    public abstract boolean MsysDeviceBackupImpl_MsysDeviceBackupFileToDevice(Uri uri, String str, int i);
}
