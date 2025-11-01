package p000X;

import android.os.ParcelFileDescriptor;
import android.os.Process;
import com.facebook.secure.fileprovider.common.FileStatHelper;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: X.0aP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC12610aP {
    public static void A01(File file, File file2) throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            fileOutputStream = new FileOutputStream(file2);
            A02(fileInputStream, fileOutputStream);
            try {
                fileInputStream.close();
                return;
            } finally {
                fileOutputStream.close();
            }
        } catch (Throwable th) {
            th = th;
            fileOutputStream = null;
        }
        try {
            fileInputStream.close();
        } catch (Throwable th2) {
            th = th2;
            if (fileOutputStream == null) {
                throw th;
            }
        }
        if (fileOutputStream != null) {
            throw th;
        }
    }

    @NeverInline
    public static void A02(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    @NeverInline
    public static String A00(File file) {
        int iLastIndexOf = file.getName().lastIndexOf(46);
        String name = file.getName();
        return iLastIndexOf != -1 ? AnonymousClass001.A0d(name, iLastIndexOf) : name;
    }

    public static boolean A03(ParcelFileDescriptor parcelFileDescriptor) {
        return Process.myUid() == FileStatHelper.statOpenFile(FileStatHelper.A00(parcelFileDescriptor)).ownerUid;
    }
}
