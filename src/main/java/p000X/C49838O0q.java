package p000X;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.JsonReader;
import android.util.JsonToken;
import com.facebook.common.dextricks.Constants;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* renamed from: X.O0q */
/* loaded from: classes9.dex */
public final class C49838O0q implements C0y2 {
    public Context A00;
    public C60282oO A01;

    public static final void A00(File file) throws IOException {
        if (!file.exists() || file.setWritable(false)) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("App module file util was unable to set file owner only read permission. location:");
        throw AnonymousClass001.A0H(AnonymousClass001.A0b(file.getCanonicalFile(), sbA0k));
    }

    public static final void A01(FileOutputStream fileOutputStream, InputStream inputStream, String str) throws NoSuchAlgorithmException, IOException {
        if (inputStream == null) {
            throw new C0Ej("Stream data is null");
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bArr = new byte[Constants.LOAD_RESULT_PGO];
            while (true) {
                int i = inputStream.read(bArr);
                if (i <= 0) {
                    break;
                }
                messageDigest.update(bArr, 0, i);
                if (fileOutputStream != null) {
                    fileOutputStream.write(bArr, 0, i);
                }
            }
            byte[] bArrDigest = messageDigest.digest();
            C24750yX.A0F(bArrDigest);
            String strA02 = C0DI.A02(bArrDigest);
            if (str.equals(strA02)) {
            } else {
                throw new C0Ej(C18N.A0x(Locale.US, "App module actual hash %s does not match expected hash %s", Arrays.copyOf(new Object[]{strA02, str}, 2)));
            }
        } catch (NoSuchAlgorithmException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    @Override // p000X.C0y2
    public void AT0(Uri uri, File file, String str) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.A00.getContentResolver().openFileDescriptor(uri, "r");
        if (parcelFileDescriptorOpenFileDescriptor == null) {
            throw AnonymousClass001.A0H("file descriptor not found");
        }
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()));
            try {
                File parentFile = file.getParentFile();
                if (parentFile != null && !parentFile.exists()) {
                    parentFile.mkdirs();
                }
                File fileCreateTempFile = File.createTempFile(AbstractC10760Rg.A0Z(str, "_x_"), null, file.getParentFile());
                file.getCanonicalPath();
                fileCreateTempFile.getCanonicalPath();
                try {
                    byte[] bArr = new byte[Constants.LOAD_RESULT_PGO];
                    FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileCreateTempFile);
                    int i = 0;
                    while (true) {
                        try {
                            int i2 = bufferedInputStream.read(bArr);
                            if (i2 <= 0) {
                                break;
                            }
                            i += i2;
                            fileOutputStreamA0b.write(bArr, 0, i2);
                        } finally {
                        }
                    }
                    fileOutputStreamA0b.close();
                    if (i == 0) {
                        C18960nH.A0G("VoltronFileVerifier", "No bytes reads");
                        throw C18O.A0P("No bytes read of file ", fileCreateTempFile.getName());
                    }
                    if (!fileCreateTempFile.canRead()) {
                        throw C18O.A0P("tmpFile not readable: ", fileCreateTempFile.getCanonicalPath());
                    }
                    C60282oO c60282oO = this.A01;
                    ZipFile zipFile = new ZipFile(fileCreateTempFile);
                    File fileCreateTempFile2 = File.createTempFile(str, null);
                    ZipOutputStream zipOutputStream = new ZipOutputStream(AbstractC44810L6p.A0b(fileCreateTempFile2));
                    AssetManager assets = c60282oO.A00.getAssets();
                    String strA0x = C18N.A0x(Locale.US, "app_modules/contents/%s.json", Arrays.copyOf(new Object[]{str}, 1));
                    HashMap mapA0w = AnonymousClass001.A0w();
                    try {
                        InputStream inputStreamOpen = assets.open(strA0x);
                        C24750yX.A0C(inputStreamOpen);
                        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStreamOpen, "UTF-8"));
                        try {
                            jsonReader.beginObject();
                            while (jsonReader.hasNext()) {
                                String strNextName = jsonReader.nextName();
                                JsonToken jsonTokenPeek = jsonReader.peek();
                                if (jsonTokenPeek != JsonToken.STRING) {
                                    throw AnonymousClass001.A0H(AnonymousClass001.A0Z(jsonTokenPeek, "Expected STRING, got ", AnonymousClass001.A0k()));
                                }
                                mapA0w.put(strNextName, jsonReader.nextString());
                            }
                            jsonReader.close();
                            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                            while (enumerationEntries.hasMoreElements()) {
                                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                                if (zipEntryNextElement == null) {
                                    throw AnonymousClass001.A0H("entry is unexpected null, unable to verify split");
                                }
                                String name = zipEntryNextElement.getName();
                                String strA17 = AbstractC93734aB.A17(name, mapA0w);
                                if (strA17 != null) {
                                    mapA0w.remove(name);
                                    A01(null, zipFile.getInputStream(zipEntryNextElement), strA17);
                                    zipOutputStream.putNextEntry(new ZipEntry(zipEntryNextElement.getName()));
                                    InputStream inputStream = zipFile.getInputStream(zipEntryNextElement);
                                    if (inputStream != null) {
                                        try {
                                            AbstractC267816n.A00(inputStream, zipOutputStream);
                                            inputStream.close();
                                        } catch (Throwable th) {
                                            try {
                                                throw th;
                                            } catch (Throwable th2) {
                                                C0GM.A00(inputStream, th);
                                                throw th2;
                                            }
                                        }
                                    }
                                    zipOutputStream.closeEntry();
                                }
                            }
                            if (!mapA0w.isEmpty()) {
                                throw new C0Ej("Unable to verify split contents");
                            }
                            zipOutputStream.close();
                            C24750yX.A0F(fileCreateTempFile2);
                            boolean zRenameTo = fileCreateTempFile2.renameTo(file);
                            fileCreateTempFile2.delete();
                            if (zRenameTo) {
                                A00(file);
                            }
                            bufferedInputStream.close();
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                C0GM.A00(jsonReader, th3);
                                throw th4;
                            }
                        }
                    } catch (FileNotFoundException e) {
                    }
                } finally {
                    AbstractC44812L6r.A1T(fileCreateTempFile);
                }
            } finally {
            }
        } finally {
            parcelFileDescriptorOpenFileDescriptor.close();
        }
    }
}
