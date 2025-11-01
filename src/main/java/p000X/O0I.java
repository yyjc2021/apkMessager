package p000X;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class O0I implements OX4 {
    public Context A00;

    @Override // p000X.OX4
    public String Bcz() {
        return "fs";
    }

    @Override // p000X.OX4
    public HashMap CjV() {
        HashMap mapA0w = AnonymousClass001.A0w();
        AbstractC47385MhG.A00(Environment.getDataDirectory(), "device", mapA0w);
        try {
            C09U c09uA00 = C09T.A00(this.A00.getExternalFilesDirs(null));
            while (c09uA00.hasNext()) {
                File file = (File) c09uA00.next();
                if (file != null) {
                    String externalStorageState = Environment.getExternalStorageState(file);
                    if (AbstractC36434HSp.A00(121).equals(externalStorageState) || AbstractC36434HSp.A00(122).equals(externalStorageState)) {
                        AbstractC47385MhG.A00(file, Environment.isExternalStorageRemovable() ? "sd" : "external", mapA0w);
                    }
                }
            }
            return mapA0w;
        } catch (Exception e) {
            AbstractC17300kB.A09("FsInfoDataProvider", "Failed to measure external fs information", e);
            return mapA0w;
        }
    }
}
