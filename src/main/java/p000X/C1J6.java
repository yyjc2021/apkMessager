package p000X;

import java.io.File;
import java.util.Comparator;

/* renamed from: X.1J6, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1J6 implements Comparator {
    public static final C1J6 A00 = new C1J6();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        long jLastModified = ((File) obj).lastModified();
        long jLastModified2 = ((File) obj2).lastModified();
        if (jLastModified < jLastModified2) {
            return -1;
        }
        return jLastModified == jLastModified2 ? 0 : 1;
    }
}
