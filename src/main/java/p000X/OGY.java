package p000X;

import java.io.File;
import java.util.Comparator;

/* loaded from: classes9.dex */
public final class OGY implements Comparator {
    public static final OGY A00 = new OGY();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        File file = (File) obj;
        File file2 = (File) obj2;
        C24750yX.A0I(file, file2);
        return C24750yX.A01(file2.lastModified(), file.lastModified());
    }
}
