package p000X;

import java.io.File;
import java.io.FileNotFoundException;

/* renamed from: X.5P2, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5P2 {
    public static void A00(File file) throws C155087Md {
        if (file.exists()) {
            if (file.isDirectory()) {
                return;
            }
            if (!file.delete()) {
                String absolutePath = file.getAbsolutePath();
                C155097Me c155097Me = new C155097Me(file.getAbsolutePath());
                C155087Md c155087Md = new C155087Md(absolutePath);
                c155087Md.initCause(c155097Me);
                throw c155087Md;
            }
        }
        if (!file.mkdirs() && !file.isDirectory()) {
            throw new C155087Md(file.getAbsolutePath());
        }
    }

    public static void A01(File file, File file2) throws C46546MEw {
        if (file == null) {
            C0CO.A02(file);
            throw C0RU.createAndThrow();
        }
        file2.delete();
        if (file.renameTo(file2)) {
            return;
        }
        Throwable fileNotFoundException = !file2.exists() ? file.getParentFile().exists() ? !file.exists() ? new FileNotFoundException(file.getAbsolutePath()) : null : new C46539MEl(file.getAbsolutePath()) : new C155097Me(file2.getAbsolutePath());
        C46546MEw c46546MEw = new C46546MEw(AbstractC10760Rg.A0x("Unknown error renaming ", file.getAbsolutePath(), " to ", file2.getAbsolutePath()));
        c46546MEw.initCause(fileNotFoundException);
        throw c46546MEw;
    }
}
