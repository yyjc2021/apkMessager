package p000X;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class O0K implements OX4 {
    public Context A00;
    public Map A01;

    public static final void A00(File file, Map map) {
        StatFs statFs = new StatFs(C1SX.A00(file));
        map.put("block_size", Long.valueOf(statFs.getBlockSizeLong()));
        map.put("block_count", Long.valueOf(statFs.getBlockCountLong()));
        map.put(AbstractC93724aA.A00(209), Long.valueOf(statFs.getTotalBytes()));
        map.put("available_bytes", Long.valueOf(statFs.getAvailableBytes()));
        map.put("available_blocks", Long.valueOf(statFs.getAvailableBlocksLong()));
    }

    @Override // p000X.OX4
    public String Bcz() {
        return "volumes";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0120 A[Catch: Exception -> 0x0150, TryCatch #0 {Exception -> 0x0150, blocks: (B:14:0x009d, B:16:0x00a9, B:18:0x00b6, B:19:0x00c1, B:21:0x00c9, B:26:0x00f3, B:31:0x0106, B:33:0x0125, B:34:0x014d, B:32:0x0120), top: B:39:0x009d }] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.AbstractMap, java.util.HashMap] */
    @Override // p000X.OX4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HashMap CjV() {
        C08540Fu c08540FuA0E;
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA12 = AnonymousClass001.A12(this.A01);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Object key = entryA13.getKey();
            File file = (File) entryA13.getValue();
            try {
                HashMap mapA0w2 = AnonymousClass001.A0w();
                mapA0w2.put("path", C1SX.A00(file));
                String externalStorageState = Environment.getExternalStorageState(file);
                mapA0w2.put("state", externalStorageState);
                if (!XplatRemoteAsset.UNKNOWN.equals(externalStorageState)) {
                    mapA0w2.put("emulated", Boolean.valueOf(Environment.isExternalStorageEmulated(file)));
                    mapA0w2.put("removable", Boolean.valueOf(Environment.isExternalStorageRemovable(file)));
                }
                A00(file, mapA0w2);
                mapA0w.put(key, new O0G(this, mapA0w2));
            } catch (Exception unused) {
            }
        }
        try {
            HashMap mapA0w3 = AnonymousClass001.A0w();
            synchronized (C0RC.class) {
            }
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            C24750yX.A0C(externalStorageDirectory);
            mapA0w3.put("path", externalStorageDirectory);
            mapA0w3.put("state", Environment.getExternalStorageState());
            AbstractC93734aB.A1U("emulated", mapA0w3, Environment.isExternalStorageEmulated());
            AbstractC93734aB.A1U("removable", mapA0w3, Environment.isExternalStorageRemovable());
            A00(externalStorageDirectory, mapA0w3);
            mapA0w.put("<external_storage>/", new O0G(this, mapA0w3));
        } catch (Exception unused2) {
        }
        try {
            StorageManager storageManager = (StorageManager) this.A00.getSystemService("storage");
            if (storageManager != null) {
                List<StorageVolume> storageVolumes = storageManager.getStorageVolumes();
                C24750yX.A0C(storageVolumes);
                if (storageVolumes.isEmpty()) {
                    c08540FuA0E = C05A.A0E();
                } else {
                    ?? A0w = AnonymousClass001.A0w();
                    int i = 0;
                    boolean z = false;
                    boolean z2 = false;
                    for (StorageVolume storageVolume : storageVolumes) {
                        HashMap mapA0w4 = AnonymousClass001.A0w();
                        mapA0w4.put("primary", Boolean.valueOf(storageVolume.isPrimary()));
                        mapA0w4.put("state", storageVolume.getState());
                        boolean zIsEmulated = storageVolume.isEmulated();
                        if (!z2) {
                            z2 = zIsEmulated ? false : true;
                        }
                        mapA0w4.put("emulated", Boolean.valueOf(zIsEmulated));
                        boolean zIsRemovable = storageVolume.isRemovable();
                        if (!z) {
                            z = false;
                            if (zIsRemovable) {
                                z = true;
                            }
                        }
                        mapA0w4.put("removable", Boolean.valueOf(zIsRemovable));
                        A0w.put(AbstractC10760Rg.A0R("<storage_manager>/", '/', i), new O0G(this, mapA0w4));
                        i++;
                    }
                    HashMap mapA0w5 = AnonymousClass001.A0w();
                    mapA0w5.put("volumes", Integer.valueOf(i));
                    mapA0w5.put("has_removable", Boolean.valueOf(z));
                    mapA0w5.put("has_non_emulated", Boolean.valueOf(z2));
                    A0w.put("<storage_manager>/", new O0G(this, mapA0w5));
                    c08540FuA0E = A0w;
                }
                mapA0w.putAll(c08540FuA0E);
            }
        } catch (Exception unused3) {
        }
        return mapA0w;
    }
}
