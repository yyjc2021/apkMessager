package p000X;

import java.io.File;
import java.io.FilenameFilter;

/* loaded from: classes9.dex */
public final class O68 implements FilenameFilter {
    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return !".nomedia".equals(str);
    }
}
