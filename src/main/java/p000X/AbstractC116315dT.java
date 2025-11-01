package p000X;

import java.io.File;

/* renamed from: X.5dT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC116315dT {
    public static final File A00(Integer num, String str) {
        C24750yX.A0G(num, 1);
        int iIntValue = num.intValue();
        return new File(AbstractC10760Rg.A0Z(str, iIntValue != 1 ? iIntValue != 2 ? "/ExoPlayerCacheDir/videocache" : "/ExoPlayerCacheDir/videoprefetchcache" : "/ExoPlayerCacheDir/videocachemetadata"));
    }
}
