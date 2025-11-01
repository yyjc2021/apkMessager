package com.facebook.msys.mcp.devicebackupplugin;

import android.net.Uri;
import com.facebook.inject.FbInjector;
import com.facebook.msys.mcf.MsysError;
import com.facebook.msys.mci.DeviceBackup;
import p000X.C0M4;
import p000X.C271918d;

/* loaded from: classes5.dex */
public class MsysDeviceBackupPluginSessionless extends Sessionless {
    public static final String TAG = "MsysDeviceBackupPluginSessionless";
    public final C0M4 mDeviceBackup = new C271918d(FbInjector.A00(), 69448);

    @Override // com.facebook.msys.mcp.devicebackupplugin.Sessionless
    public String MsysDeviceBackupImpl_MsysDeviceBackupCreateContentHash(String str) {
        return null;
    }

    @Override // com.facebook.msys.mcp.devicebackupplugin.Sessionless
    public boolean MsysDeviceBackupImpl_MsysDeviceBackupFileToDevice(Uri uri, String str, int i) throws MsysError {
        if (((DeviceBackup) this.mDeviceBackup.get()).backupFile(uri.toString(), str)) {
            return true;
        }
        throw new MsysError(TAG, i, null);
    }
}
