package p000X;

import com.google.common.base.Preconditions;
import java.io.File;
import java.io.IOException;

@Deprecated
/* loaded from: classes9.dex */
public final class NGM {
    public final C46434M0u A00;
    public final File A01;
    public final C48222MwI A02;

    public NGM(C48222MwI c48222MwI, File file) {
        Preconditions.checkNotNull(file);
        this.A01 = file;
        this.A02 = c48222MwI;
        try {
            this.A00 = new C46434M0u(file.getCanonicalPath());
        } catch (IOException e) {
            C18960nH.A08(NGM.class, "Error occurred when querying the canonical path of mDir: %s.", e, this.A01.getName());
            throw AnonymousClass001.A0P("Error occurred when querying the canonical path of TempFileDirectory. This only occurs if the directory path does not exist on device.");
        }
    }

    public static boolean A00(NGM ngm) throws IOException {
        File file = ngm.A01;
        if (file.exists()) {
            if (file.isDirectory() && file.canRead() && file.canWrite()) {
                return true;
            }
        } else {
            if (file.mkdirs()) {
                try {
                    AnonymousClass001.A0F(file, ".nomedia").createNewFile();
                    return true;
                } catch (IOException e) {
                    C18960nH.A05(NGM.class, "error in temp file manager", e);
                    return false;
                }
            }
            C18960nH.A02(NGM.class, "Unable to create a directory");
        }
        return false;
    }

    public void A01(String str) {
        File[] fileArrListFiles = this.A01.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.getName().startsWith(str)) {
                    this.A02.A00(file);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A02(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        File[] fileArrListFiles = this.A01.listFiles(new O68());
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = false;
        for (File file : fileArrListFiles) {
            if (jCurrentTimeMillis - file.lastModified() >= j) {
                file.getName();
                if (!this.A02.A00(file)) {
                    z = true;
                }
            }
        }
        return z;
    }

    public boolean A03(File file) {
        try {
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                if (this.A01.getCanonicalFile().equals(parentFile.getCanonicalFile())) {
                    return file.exists();
                }
            }
            return false;
        } catch (IOException e) {
            C18960nH.A08(NGM.class, "Error occurred when querying the canonical path of mDir: %s and %s file's parent.", e, file.getName(), this.A01.getName());
            return false;
        }
    }
}
