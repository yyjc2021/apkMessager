package p000X;

import java.io.File;
import java.io.FileFilter;

/* renamed from: X.182, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass182 implements FileFilter {

    /* renamed from: $t */
    public final int f68$t;

    public AnonymousClass182(int i) {
        this.f68$t = i;
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        switch (this.f68$t) {
            case 0:
                String name = file.getName();
                if (!name.startsWith("cpu")) {
                    return false;
                }
                for (int i = 3; i < name.length(); i++) {
                    if (!Character.isDigit(name.charAt(i))) {
                        return false;
                    }
                }
                return true;
            case 1:
                return file.getName().endsWith(".dmp");
            default:
                return false;
        }
    }
}
