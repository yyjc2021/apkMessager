package p000X;

import com.facebook.zstd.ZstdOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.zip.GZIPOutputStream;

/* renamed from: X.N6d, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48463N6d {
    public static final File A00(File file) throws IOException {
        if (file.length() == 0) {
            file.getPath();
            return file;
        }
        File file2 = new File(file.getParent(), AbstractC10760Rg.A0Z(file.getName(), ".gz"));
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(AbstractC44810L6p.A0b(file2));
            try {
                AbstractC267816n.A00(fileInputStream, gZIPOutputStream);
                gZIPOutputStream.close();
                fileInputStream.close();
                file2.length();
                file2.getName();
                return file2;
            } finally {
            }
        } finally {
        }
    }

    public static final File A01(File file) throws IOException {
        if (file.length() == 0) {
            file.getPath();
            return file;
        }
        File file2 = new File(file.getParent(), AbstractC10760Rg.A0Z(file.getName(), ".zst"));
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            C11430Uh c11430Uh = ZstdOutputStream.Companion;
            ZstdOutputStream zstdOutputStream = new ZstdOutputStream(AbstractC44810L6p.A0b(file2));
            try {
                AbstractC267816n.A00(fileInputStream, zstdOutputStream);
                zstdOutputStream.close();
                fileInputStream.close();
                file2.length();
                file2.getName();
                return file2;
            } finally {
            }
        } finally {
        }
    }
}
