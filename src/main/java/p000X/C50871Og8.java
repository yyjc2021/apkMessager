package p000X;

import java.io.File;
import java.io.FileFilter;

/* renamed from: X.Og8, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50871Og8 implements FileFilter {

    /* renamed from: $t */
    public final int f3059$t;

    public C50871Og8(int i) {
        this.f3059$t = i;
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        switch (this.f3059$t) {
            case 0:
                if (!file.isFile()) {
                    return false;
                }
                String name = file.getName();
                return name.startsWith("batch-") && name.endsWith(".json");
            case 1:
                return file.isDirectory();
            default:
                return false;
        }
    }
}
