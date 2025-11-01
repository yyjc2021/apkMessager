package p000X;

import java.io.File;
import java.util.Comparator;
import java.util.Map;

/* renamed from: X.17p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C270617p implements Comparator {

    /* renamed from: $t */
    public final int f55$t;

    public C270617p(int i) {
        this.f55$t = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f55$t) {
            case 0:
                return AbstractC11020Sm.A00((THK) obj, (THK) obj2);
            case 1:
                return (int) (((File) obj).lastModified() - ((File) obj2).lastModified());
            case 2:
                File file = (File) obj;
                File file2 = (File) obj2;
                int i = (!file.getName().startsWith("session_") ? 1 : 0) - (!file2.getName().startsWith("session_") ? 1 : 0);
                return i == 0 ? file.getName().compareTo(file2.getName()) : i;
            case 3:
                ExecutorC253910z executorC253910z = C259713h.A09;
                return ((Long) ((Map.Entry) obj).getValue()).compareTo((Long) ((Map.Entry) obj2).getValue());
            default:
                return 0;
        }
    }
}
