package p000X;

import android.app.Application;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import java.util.UUID;

/* renamed from: X.0q9 */
/* loaded from: classes.dex */
public final class C20580q9 {
    public static final Map A05 = AnonymousClass001.A0w();
    public int A00;
    public int A01;
    public File A02;
    public Object A03;
    public String A04;

    public static synchronized C20580q9 A00(String str) {
        C20580q9 c20580q9;
        Map map = A05;
        c20580q9 = (C20580q9) map.get(str);
        if (c20580q9 == null) {
            c20580q9 = new C20580q9();
            c20580q9.A03 = new Object();
            c20580q9.A04 = str;
            map.put(str, c20580q9);
        }
        return c20580q9;
    }

    public void A01() {
        synchronized (this.A03) {
            C18960nH.A0F("lacrima", "FixedLengthFiles.forceDeleteAllFiles");
            File[] fileArrListFiles = this.A02.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    file.delete();
                }
            }
        }
    }

    public void A02() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        long j;
        this.A02.mkdirs();
        File[] fileArrListFiles = this.A02.listFiles();
        int i = this.A00;
        long length = i;
        if (fileArrListFiles != null) {
            length = i - fileArrListFiles.length;
        }
        long jMin = Math.min(C20280pZ.A00() / this.A01, length);
        for (int i2 = 0; i2 < jMin; i2++) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(new File(this.A02, AbstractC10760Rg.A0Z(UUID.randomUUID().toString(), "_prop.txt")), "rw");
                long j2 = 0;
                while (true) {
                    try {
                        j = this.A01;
                        if (j2 >= j) {
                            break;
                        }
                        randomAccessFile.seek(j2);
                        randomAccessFile.writeByte(32);
                        j2 += OdexSchemeArtXdex.STATE_PGO_NEEDED;
                    } finally {
                    }
                }
                randomAccessFile.setLength(j);
                randomAccessFile.close();
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("AddPoolFiles", e, null);
                C18960nH.A0I("lacrima", "Initialization failed.", e);
                return;
            }
        }
    }

    public void A03(Application application, int i, int i2) {
        synchronized (this.A03) {
            if (this.A02 != null) {
                C18960nH.A0F("lacrima", "FixedLengthFiles.init() called twice.");
            } else {
                this.A00 = i;
                this.A01 = i2;
                this.A02 = application.getDir(AbstractC10760Rg.A0Z("file_pool", this.A04), 0);
            }
        }
    }
}
