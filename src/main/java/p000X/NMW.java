package p000X;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: classes9.dex */
public final class NMW {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.BufferedOutputStream, java.io.Closeable, java.io.OutputStream] */
    public static final int A00(InputStream inputStream, String str) throws Throwable {
        ZipInputStream zipInputStream;
        FileOutputStream fileOutputStream;
        BufferedInputStream bufferedInputStream = null;
        try {
            zipInputStream = new ZipInputStream(inputStream);
            try {
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(zipInputStream);
                try {
                    A02(str, "");
                    byte[] bArr = new byte[4096];
                    int i = 0;
                    while (true) {
                        ZipEntry nextEntry = zipInputStream.getNextEntry();
                        if (nextEntry == null) {
                            A01(bufferedInputStream2);
                            A01(zipInputStream);
                            return i;
                        }
                        String name = nextEntry.getName();
                        C24750yX.A0F(name);
                        String str2 = File.separator;
                        if (AbstractC18130li.A0V(name, AbstractC10760Rg.A0Z("..", str2), false)) {
                            throw AnonymousClass001.A0H("zipEntryName contains ../");
                        }
                        if (nextEntry.isDirectory()) {
                            A02(str, name);
                        } else {
                            C24750yX.A0D(str2);
                            int iA07 = AbstractC18130li.A07(name, str2, AbstractC44810L6p.A02(name, 0) - 1);
                            if (iA07 != -1) {
                                AnonymousClass001.A0G(AbstractC10760Rg.A0k(str, str2, C24750yX.A05(name, 0, iA07))).mkdirs();
                            }
                            if (!AbstractC44811L6q.A0e(new File(str, name)).startsWith(AbstractC44811L6q.A0e(AnonymousClass001.A0G(str)))) {
                                throw C18O.A0P("ZIP input flows into path traversal sink. The generated file doesn't start with ", str);
                            }
                            try {
                                fileOutputStream = new FileOutputStream(AbstractC10760Rg.A0k(str, str2, name));
                                try {
                                    ?? bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                                    while (true) {
                                        try {
                                            int i2 = bufferedInputStream2.read(bArr);
                                            if (i2 == -1) {
                                                break;
                                            }
                                            bufferedOutputStream.write(bArr, 0, i2);
                                            i += i2;
                                        } catch (Throwable th) {
                                            th = th;
                                            bufferedInputStream = bufferedOutputStream;
                                            zipInputStream.closeEntry();
                                            A01(bufferedInputStream);
                                            A01(fileOutputStream);
                                            throw th;
                                        }
                                    }
                                    bufferedOutputStream.flush();
                                    zipInputStream.closeEntry();
                                    A01(bufferedOutputStream);
                                    A01(fileOutputStream);
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                fileOutputStream = null;
                            }
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    bufferedInputStream = bufferedInputStream2;
                    A01(bufferedInputStream);
                    A01(zipInputStream);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            zipInputStream = null;
        }
    }

    public static final void A01(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                C18960nH.A0H("AssetFileUtil", "unable to close stream", e);
            }
        }
    }

    public static final void A02(String str, String str2) {
        File fileA0G = AnonymousClass001.A0G(AbstractC10760Rg.A0k(str, File.separator, str2));
        if (fileA0G.isDirectory()) {
            return;
        }
        fileA0G.mkdirs();
    }
}
