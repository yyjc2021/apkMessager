package p000X;

import android.content.Context;
import java.io.File;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class MYJ {
    public long A00;
    public Context A01;
    public C0M4 A02;
    public C0M4 A03;
    public C103354sR A04;
    public String A05;
    public String A06;
    public List A07;
    public Map A08;
    public String[] A09;

    public Map A00() {
        Map map = this.A08;
        if (map.size() == 0) {
            Context context = this.A01;
            File cacheDir = context.getCacheDir();
            if (cacheDir != null) {
                map.put("/", cacheDir.getParentFile());
            }
            try {
                map.put("<external_cache>/", context.getExternalCacheDir());
                map.put("<external_files>/", context.getExternalFilesDir(null));
            } catch (Exception e) {
                AbstractC17300kB.A09("DefaultFileTreeProviderConfig", "Failed to report external dirs", e);
            }
            try {
                File[] externalMediaDirs = context.getExternalMediaDirs();
                int length = externalMediaDirs.length;
                for (int i = 0; i < length; i++) {
                    map.put(AbstractC10760Rg.A0i("<external_media_", ">/", i), externalMediaDirs[i]);
                }
            } catch (Exception unused) {
            }
        }
        return map;
    }
}
