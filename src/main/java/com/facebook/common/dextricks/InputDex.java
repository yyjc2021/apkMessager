package com.facebook.common.dextricks;

import com.facebook.common.dextricks.DexManifest;
import com.facebook.xzdecoder.XzInputStream;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.channels.FileChannel;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import p000X.AbstractC10760Rg;
import p000X.AbstractC17090jc;
import p000X.AnonymousClass001;

/* loaded from: classes.dex */
public final class InputDex implements Closeable {
    public static final byte STATE_RAW = 0;
    public static final byte STATE_USED = 2;
    public static final byte STATE_ZIPPED = 1;
    public static final String XZS_ASSET_SUFFIX = ".xzs.tmp~";
    public final DexManifest.Dex dex;
    public final String filePath;
    public InputStream mContents;
    public byte mState;
    public int sizeHint;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.Closeable, java.io.InputStream, java.util.zip.CheckedInputStream] */
    private void synthesizeDexJarFile(OutputStream outputStream) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        InputStream inputStream = this.mContents;
        ZipOutputStream zipOutputStream = new ZipOutputStream(outputStream);
        try {
            ZipEntry zipEntry = new ZipEntry("classes.dex");
            if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                FileChannel channel = fileInputStream.getChannel();
                if (channel.position() == 0) {
                    ?? fileInputStream2 = new FileInputStream(fileInputStream.getFD());
                    try {
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream2);
                        try {
                            fileInputStream2 = new CheckedInputStream(bufferedInputStream, new CRC32());
                            zipEntry.setSize(fileInputStream2.skip(Long.MAX_VALUE));
                            zipEntry.setCrc(fileInputStream2.getChecksum().getValue());
                            zipEntry.setMethod(0);
                            zipEntry.getSize();
                            zipEntry.getCrc();
                            C0096Fs.safeClose((Closeable) fileInputStream2);
                            channel.position(0L);
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream2 = bufferedInputStream;
                            C0096Fs.safeClose((Closeable) fileInputStream2);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            }
            zipOutputStream.putNextEntry(zipEntry);
            AbstractC17090jc.A00(inputStream, zipOutputStream, Integer.MAX_VALUE);
            zipOutputStream.finish();
            zipOutputStream.close();
        } catch (Throwable th3) {
            try {
                zipOutputStream.close();
                throw th3;
            } catch (Throwable th4) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                throw th3;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        C0096Fs.safeClose(this.mContents);
    }

    public void extract(File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        InputStream dexContents;
        byte b = this.mState;
        this.mState = (byte) 2;
        if (b != 0 && b != 1) {
            throw AnonymousClass001.A0T("InputDex already used");
        }
        String name = file.getName();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            if (name.endsWith(".dex.jar")) {
                if (b != 1) {
                    synthesizeDexJarFile(fileOutputStream);
                    fileOutputStream.close();
                }
                dexContents = this.mContents;
            } else {
                if (!name.endsWith(DexManifest.DEX_EXT)) {
                    throw AbstractC10760Rg.A06("don't know how to make this kind of file: ", name);
                }
                this.mState = b;
                dexContents = getDexContents();
            }
            AbstractC17090jc.A00(dexContents, fileOutputStream, Integer.MAX_VALUE);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    public InputStream getDexContents() throws IOException {
        ZipEntry nextEntry;
        byte b = this.mState;
        this.mState = (byte) 2;
        if (b == 1) {
            ZipInputStream zipInputStream = new ZipInputStream(this.mContents);
            this.mContents = zipInputStream;
            do {
                nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    throw AnonymousClass001.A0H(String.format("zip file %s did not contain a classes.dex", this.dex));
                }
            } while (!nextEntry.getName().equals("classes.dex"));
            long size = nextEntry.getSize();
            this.sizeHint = size > 2147483647L ? Integer.MAX_VALUE : (int) size;
        } else if (b != 0) {
            throw AnonymousClass001.A0T("InputDex already used");
        }
        return this.mContents;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public int getSizeHint(InputStream inputStream) throws IOException {
        int i = this.sizeHint;
        if (i > 0) {
            return i;
        }
        int iAvailable = inputStream.available();
        if (iAvailable <= 1) {
            return -1;
        }
        return iAvailable;
    }

    public String toString() {
        return String.format("InputDex:[%s]", this.dex.assetName);
    }

    public InputDex(DexManifest.Dex dex, InputStream inputStream) throws IOException {
        this.dex = dex;
        String strSubstring = dex.assetName;
        this.filePath = null;
        try {
            try {
                strSubstring = strSubstring.endsWith(XZS_ASSET_SUFFIX) ? strSubstring.substring(0, strSubstring.length() - 9) : strSubstring;
                if (strSubstring.endsWith(".xz")) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 3);
                    inputStream = new XzInputStream(inputStream);
                }
                if (strSubstring.endsWith(".jar")) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 4);
                    this.mState = (byte) 1;
                }
                if (!strSubstring.endsWith(DexManifest.DEX_EXT)) {
                    throw AbstractC10760Rg.A06("malformed dex asset name: ", dex.assetName);
                }
                this.mContents = inputStream;
            } catch (IOException e) {
                throw AnonymousClass001.A0U(e);
            }
        } catch (Throwable th) {
            C0096Fs.safeClose(inputStream);
            throw th;
        }
    }

    public InputDex(DexManifest.Dex dex, String str) {
        this.dex = dex;
        this.filePath = str;
        this.mContents = new ByteArrayInputStream(new byte[0]);
    }
}
