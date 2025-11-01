package p000X;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.0QH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0QH {
    public AnonymousClass119 A00;
    public File A01;
    public HashMap A02;

    public File A00() throws IOException {
        File file = this.A01;
        if (file.exists()) {
            if (!file.isDirectory()) {
                throw AbstractC10760Rg.A02("Temporary folder ", file.getAbsolutePath(), " is not a directory.");
            }
            if (!file.canRead()) {
                throw AbstractC10760Rg.A02("No read permissions for temporary directory ", file.getAbsolutePath(), ".");
            }
            if (!file.canWrite()) {
                throw AbstractC10760Rg.A02("No write permissions for temporary directory ", file.getAbsolutePath(), ".");
            }
        } else if (!file.mkdirs()) {
            this.A00.CqP("TempFileDirectoryManager", AbstractC10760Rg.A0k("Could not create temporary directory. ", file.getCanonicalPath(), ""), null);
            return file;
        }
        return file;
    }

    public void A01(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        File[] fileArrListFiles = A00().listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file != null && jCurrentTimeMillis - file.lastModified() >= j) {
                    file.delete();
                }
            }
            Iterator itA11 = AnonymousClass001.A11(this.A02);
            while (itA11.hasNext()) {
                ((C0QH) itA11.next()).A01(j);
            }
        }
    }
}
