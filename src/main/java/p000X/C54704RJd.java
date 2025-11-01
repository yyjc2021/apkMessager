package p000X;

import java.io.File;
import java.io.FilenameFilter;

/* renamed from: X.RJd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54704RJd implements FilenameFilter {
    public static final C54704RJd A00 = new C54704RJd();

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        C24750yX.A0G(str, 1);
        return C24750yX.A0W("media_accuracy_tags_", 1, str);
    }
}
