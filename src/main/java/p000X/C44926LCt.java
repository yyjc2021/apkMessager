package p000X;

import android.os.SystemClock;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import java.security.MessageDigest;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.LCt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44926LCt {
    public long A00;
    public final File A01;
    public final InputStream A02;
    public final String A03;
    public final String A04;
    public final Map A05;

    public C44926LCt(File file, String str) {
        C24750yX.A0G(file, 1);
        this.A05 = AnonymousClass001.A0w();
        this.A01 = file;
        this.A02 = null;
        String absolutePath = file.getAbsolutePath();
        this.A00 = file.length();
        this.A04 = str;
        this.A03 = AbstractC44927LCu.A00(absolutePath, str, A00(file), this.A00);
    }

    private final String A00(File file) throws IOException {
        long millis;
        BasicFileAttributes attributes;
        try {
            Path path = file.toPath();
            C24750yX.A0C(path);
            attributes = Files.readAttributes(path, (Class<BasicFileAttributes>) BasicFileAttributes.class, new LinkOption[0]);
        } catch (Exception unused) {
            millis = 0;
        }
        if (attributes == null) {
            throw AnonymousClass001.A0O();
        }
        FileTime fileTimeCreationTime = attributes.creationTime();
        if (fileTimeCreationTime == null) {
            throw AnonymousClass001.A0O();
        }
        millis = fileTimeCreationTime.toMillis();
        String strValueOf = String.valueOf(millis);
        File file2 = this.A01;
        if (file2 == null) {
            throw AnonymousClass001.A0O();
        }
        long jLastModified = file2.lastModified();
        StringBuilder sbA0n = AnonymousClass001.A0n(strValueOf);
        sbA0n.append('-');
        sbA0n.append(jLastModified);
        return sbA0n.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        r8 = r9.digest();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MQR A01(int i) throws IOException {
        MQR mqr;
        Map map = this.A05;
        if (map.containsKey("SHA-256")) {
            return (MQR) map.get("SHA-256");
        }
        MQR mqr2 = null;
        try {
            File file = this.A01;
            if (file == null) {
                throw AnonymousClass001.A0O();
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                try {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    long j = this.A00;
                    byte[] bArrDigest = null;
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                        C24750yX.A0C(messageDigest);
                        byte[] bArr = new byte[i];
                        fileInputStream.skip(0L);
                        long j2 = 0;
                        while (true) {
                            if (j2 >= j) {
                                break;
                            }
                            long j3 = i;
                            long j4 = j - j2;
                            if (j3 > j4) {
                                j3 = j4;
                            }
                            int i2 = fileInputStream.read(bArr, 0, (int) j3);
                            if (i2 <= 0) {
                                break;
                            }
                            messageDigest.update(bArr, 0, i2);
                            j2 += i2;
                        }
                    } catch (IOException unused) {
                    }
                    long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                    if (bArrDigest != null) {
                        mqr = new MQR();
                        mqr.A01 = bArrDigest;
                        mqr.A00 = jUptimeMillis2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        try {
                            map.put("SHA-256", mqr);
                            mqr2 = mqr;
                        } catch (FileNotFoundException unused2) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused3) {
                            }
                            return mqr;
                        }
                    }
                    fileInputStream.close();
                    return mqr2;
                } catch (FileNotFoundException unused4) {
                    mqr = null;
                }
            } finally {
            }
        } catch (FileNotFoundException | IOException unused5) {
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public C44926LCt(String str, String str2, InputStream inputStream) {
        this.A05 = AnonymousClass001.A0w();
        this.A01 = null;
        this.A02 = inputStream;
        String strA0V = AbstractC10760Rg.A0V("stream-", inputStream.hashCode());
        this.A00 = -1L;
        this.A04 = str;
        this.A03 = AbstractC44927LCu.A00(AbstractC10760Rg.A0Z(strA0V, str2 == null ? "" : str2), str, "stream", -1L);
    }

    public C44926LCt(File file, String str, long j) throws IOException {
        this.A05 = AnonymousClass001.A0w();
        this.A01 = file;
        this.A02 = null;
        String absolutePath = file.getAbsolutePath();
        String strA00 = A00(file);
        this.A00 = j;
        this.A04 = str;
        this.A03 = AbstractC44927LCu.A00(AbstractC10760Rg.A0Z(absolutePath, ""), str, strA00, j);
    }

    public C44926LCt(File file, String str, String str2) {
        C24750yX.A0G(file, 1);
        this.A05 = AnonymousClass001.A0w();
        this.A01 = file;
        this.A02 = null;
        file.getAbsolutePath();
        this.A00 = file.length();
        this.A04 = str;
        this.A03 = str2;
    }
}
