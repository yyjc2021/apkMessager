package p000X;

import com.facebook.acra.util.JavaProcFileReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.15m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC265215m extends AnonymousClass169 {
    public static final void A04(final File file, final File file2, boolean z) throws IOException {
        if (!file.exists()) {
            final File file3 = null;
            final String str = "The source file doesn't exist.";
            throw new C15X(file, file3, str);
        }
        if (file2.exists()) {
            if (!z) {
                final String str2 = "The destination file already exists.";
                throw new C267116g(file, file2, str2);
            }
            if (!file2.delete()) {
                final String str3 = "Tried to overwrite the destination, but failed to delete it.";
                throw new C267116g(file, file2, str3);
            }
        }
        if (file.isDirectory()) {
            if (file2.mkdirs()) {
                return;
            }
            final String str4 = "Failed to create target directory.";
            throw new IOException(file, file2, str4) { // from class: X.16p
                public final File file;
                public final File other;
                public final String reason;

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    StringBuilder sbA0o = AnonymousClass001.A0o(file.toString());
                    if (file2 != null) {
                        sbA0o.append(AnonymousClass001.A0Z(file2, JavaProcFileReader.LS_SYMLINK_ARROW, AnonymousClass001.A0k()));
                    }
                    String strA0e = AnonymousClass001.A0e(AbstractC10760Rg.A0Z(": ", str4), sbA0o);
                    C24750yX.A0C(strA0e);
                    super(strA0e);
                    this.file = file;
                    this.other = file2;
                    this.reason = str4;
                }
            };
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                AbstractC267816n.A00(fileInputStream, fileOutputStream);
                fileOutputStream.close();
                fileInputStream.close();
            } finally {
            }
        } finally {
        }
    }
}
