package p000X;

import java.io.File;
import java.io.FileFilter;

/* loaded from: classes9.dex */
public final class O67 implements FileFilter {
    public static final O67 A00 = new O67();

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        String name = file.getName();
        C24750yX.A0C(name);
        return C24750yX.A0W("cpu", 1, name) && file.getName().length() >= 4 && Character.isDigit(file.getName().charAt(3));
    }
}
