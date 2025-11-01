package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.stash.core.FileStash;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Set;

/* renamed from: X.2OY */
/* loaded from: classes2.dex */
public final class C2OY extends AbstractC89994Hs {
    public final int A00;
    public final LightweightQuickPerformanceLogger A01;
    public final FileStash A02;
    public final String A03;
    public final boolean A04;
    public final String A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2OY(LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, FileStash fileStash, String str, String str2, boolean z) {
        super(fileStash);
        C24750yX.A0G(str, 1);
        C24750yX.A0G(lightweightQuickPerformanceLogger, 3);
        this.A03 = str;
        this.A02 = fileStash;
        this.A01 = lightweightQuickPerformanceLogger;
        this.A05 = str2;
        this.A04 = z;
        this.A00 = str.hashCode();
    }

    public static LightweightQuickPerformanceLogger A00(C2OY c2oy, int i, int i2) {
        c2oy.A01(i, i2);
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c2oy.A01;
        lightweightQuickPerformanceLogger.markerStart(i2, i, "stash_name", c2oy.A03);
        return lightweightQuickPerformanceLogger;
    }

    private final void A01(int i, int i2) {
        String str = this.A05;
        if (str != null) {
            this.A01.markerLinkPivot(i2, i, str);
        }
    }

    @Override // p000X.AbstractC89994Hs
    public File A03(String str) {
        int iHashCode = ((this.A00 + 527) * 31) + str.hashCode();
        A01(iHashCode, 42991629);
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A01;
        lightweightQuickPerformanceLogger.markerStart(42991629, iHashCode, "stash_name", this.A03);
        short s = 3;
        short s2 = 2;
        try {
            FileStash fileStash = this.A02;
            File fileA03 = fileStash instanceof AbstractC89994Hs ? ((AbstractC89994Hs) fileStash).A03(str) : fileStash.insertFile(str);
            if (lightweightQuickPerformanceLogger.isMarkerOn(42991629, iHashCode, true)) {
                File parentFile = fileStash.getFilePath("insertFile").getParentFile();
                if (parentFile != null && parentFile.isDirectory()) {
                    s = 2;
                }
                s2 = s;
            }
            lightweightQuickPerformanceLogger.markerEnd(42991629, iHashCode, s2);
            return fileA03;
        } catch (Throwable th) {
            if (lightweightQuickPerformanceLogger.isMarkerOn(42991629, iHashCode, true)) {
                File parentFile2 = this.A02.getFilePath("insertFile").getParentFile();
                if (parentFile2 != null && parentFile2.isDirectory()) {
                    s = 2;
                }
                s2 = s;
            }
            lightweightQuickPerformanceLogger.markerEnd(42991629, iHashCode, s2);
            throw th;
        }
    }

    @Override // p000X.AbstractC89994Hs
    public InputStream A04(String str) {
        int iHashCode = ((this.A00 + 527) * 31) + str.hashCode();
        A01(iHashCode, 42991628);
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A01;
        String str2 = this.A03;
        lightweightQuickPerformanceLogger.markerStart(42991628, iHashCode, "stash_name", str2);
        FileStash fileStash = this.A02;
        if (fileStash.hasKey(str)) {
            A01(iHashCode, 42991645);
            lightweightQuickPerformanceLogger.markerStart(42991645, iHashCode, "stash_name", str2);
            InputStream inputStreamA04 = fileStash instanceof AbstractC89994Hs ? ((AbstractC89994Hs) fileStash).A04(str) : fileStash.read(str);
            if (inputStreamA04 != null) {
                if (this.A04) {
                    fileStash.getFilePath(str).setExecutable(true);
                }
                if (lightweightQuickPerformanceLogger.isMarkerOn(42991645, iHashCode, true)) {
                    inputStreamA04 = new C676635b(this, inputStreamA04, iHashCode);
                }
                lightweightQuickPerformanceLogger.markerEnd(42991628, iHashCode, (short) 2);
                return inputStreamA04;
            }
            lightweightQuickPerformanceLogger.markerEnd(42991645, iHashCode, (short) 3);
        }
        lightweightQuickPerformanceLogger.markerEnd(42991628, iHashCode, (short) 3);
        return null;
    }

    @Override // p000X.AbstractC89994Hs
    public OutputStream A05(String str) throws IOException {
        final int iHashCode = ((this.A00 + 527) * 31) + str.hashCode();
        A01(iHashCode, 42991629);
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A01;
        String str2 = this.A03;
        lightweightQuickPerformanceLogger.markerStart(42991629, iHashCode, "stash_name", str2);
        A01(iHashCode, 42991646);
        lightweightQuickPerformanceLogger.markerStart(42991646, iHashCode, "stash_name", str2);
        try {
            FileStash fileStash = this.A02;
            final OutputStream outputStreamA05 = fileStash instanceof AbstractC89994Hs ? ((AbstractC89994Hs) fileStash).A05(str) : fileStash.write(str);
            if (lightweightQuickPerformanceLogger.isMarkerOn(42991646, iHashCode, true)) {
                outputStreamA05 = new AbstractC44885LAd(this, outputStreamA05, iHashCode) { // from class: X.5Gu
                    public boolean A00;
                    public final int A01;
                    public final /* synthetic */ C2OY A02;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(outputStreamA05);
                        C24750yX.A0G(outputStreamA05, 2);
                        this.A02 = this;
                        this.A01 = iHashCode;
                    }

                    @Override // p000X.AbstractC44885LAd
                    public void A01(IOException iOException) throws IOException {
                        this.A00 = true;
                        this.A02.A01.markerEnd(42991646, this.A01, (short) 3);
                        throw iOException;
                    }

                    @Override // p000X.AbstractC44885LAd, p000X.LAB, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                    public void close() {
                        int i;
                        if (!this.A00 && (i = this.A01) != 0) {
                            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = this.A02.A01;
                            lightweightQuickPerformanceLogger2.markerAnnotate(42991646, i, "written_bytes", ((AbstractC44885LAd) this).A00);
                            lightweightQuickPerformanceLogger2.markerEnd(42991646, i, (short) 2);
                        }
                        super.close();
                    }
                };
            }
            lightweightQuickPerformanceLogger.markerEnd(42991629, iHashCode, (short) 2);
            return outputStreamA05;
        } catch (IOException e) {
            lightweightQuickPerformanceLogger.markerEnd(42991629, iHashCode, (short) 3);
            throw e;
        }
    }

    @Override // p000X.AbstractC89994Hs
    public boolean A08(String str, int i) {
        int iHashCode = ((this.A00 + 527) * 31) + str.hashCode();
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA00 = A00(this, iHashCode, 42991635);
        lightweightQuickPerformanceLoggerA00.markerAnnotate(42991635, iHashCode, "reason", i);
        try {
            FileStash fileStash = this.A02;
            return fileStash instanceof AbstractC89994Hs ? ((AbstractC89994Hs) fileStash).A08(str, i) : fileStash.remove(str, i);
        } finally {
            lightweightQuickPerformanceLoggerA00.markerEnd(42991635, iHashCode, (short) 2);
        }
    }

    @Override // p000X.AbstractC89994Hs
    public byte[] A09(String str) {
        short s;
        int iHashCode = ((this.A00 + 527) * 31) + str.hashCode();
        A01(iHashCode, 42991628);
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A01;
        String str2 = this.A03;
        lightweightQuickPerformanceLogger.markerStart(42991628, iHashCode, "stash_name", str2);
        A01(iHashCode, 42991645);
        lightweightQuickPerformanceLogger.markerStart(42991645, iHashCode, "stash_name", str2);
        int length = -1;
        try {
            FileStash fileStash = this.A02;
            byte[] bArrA09 = fileStash instanceof AbstractC89994Hs ? ((AbstractC89994Hs) fileStash).A09(str) : fileStash.readResourceToMemory(str);
            if (bArrA09 != null) {
                length = bArrA09.length;
                s = 2;
            } else {
                s = 3;
            }
            lightweightQuickPerformanceLogger.markerAnnotate(42991645, iHashCode, "read_bytes", length);
            lightweightQuickPerformanceLogger.markerEnd(42991645, iHashCode, s);
            lightweightQuickPerformanceLogger.markerEnd(42991628, iHashCode, s);
            return bArrA09;
        } catch (Throwable th) {
            lightweightQuickPerformanceLogger.markerAnnotate(42991645, iHashCode, "read_bytes", length);
            lightweightQuickPerformanceLogger.markerEnd(42991645, iHashCode, (short) 87);
            lightweightQuickPerformanceLogger.markerEnd(42991628, iHashCode, (short) 87);
            throw th;
        }
    }

    @Override // p000X.AbstractC89994Hs, com.facebook.stash.core.Stash
    public Set getAllKeys() {
        int i = this.A00;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA00 = A00(this, i, 42991637);
        try {
            return this.A02.getAllKeys();
        } finally {
            lightweightQuickPerformanceLoggerA00.markerEnd(42991637, i, (short) 2);
        }
    }

    @Override // p000X.AbstractC89994Hs, com.facebook.stash.core.FileStash
    public File getFile(String str) {
        C24750yX.A0G(str, 0);
        int iHashCode = ((this.A00 + 527) * 31) + str.hashCode();
        A01(iHashCode, 42991628);
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A01;
        lightweightQuickPerformanceLogger.markerStart(42991628, iHashCode, "stash_name", this.A03);
        short s = 3;
        try {
            FileStash fileStash = this.A02;
            File file = fileStash.getFile(str);
            if (file != null) {
                if (this.A04) {
                    fileStash.getFilePath(str).setExecutable(true);
                }
                s = 2;
            }
            return file;
        } finally {
            lightweightQuickPerformanceLogger.markerEnd(42991628, iHashCode, (short) 3);
        }
    }

    @Override // p000X.AbstractC89994Hs, com.facebook.stash.core.Stash
    public int getItemCount() {
        int i = this.A00;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA00 = A00(this, i, 42991649);
        try {
            return this.A02.getItemCount();
        } finally {
            lightweightQuickPerformanceLoggerA00.markerEnd(42991649, i, (short) 2);
        }
    }

    @Override // p000X.AbstractC89994Hs, com.facebook.stash.core.Stash
    public long getSizeBytes() {
        int i = this.A00;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA00 = A00(this, i, 42991638);
        try {
            return this.A02.getSizeBytes();
        } finally {
            lightweightQuickPerformanceLoggerA00.markerEnd(42991638, i, (short) 2);
        }
    }

    @Override // p000X.AbstractC89994Hs, com.facebook.stash.core.Stash
    public boolean hasKey(String str) {
        C24750yX.A0G(str, 0);
        int iHashCode = ((this.A00 + 527) * 31) + str.hashCode();
        A01(iHashCode, 42991636);
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A01;
        lightweightQuickPerformanceLogger.markerStart(42991636, iHashCode, "stash_name", this.A03);
        try {
            boolean zHasKey = this.A02.hasKey(str);
            short s = zHasKey ? (short) 2 : (short) 3;
            return zHasKey;
        } finally {
            lightweightQuickPerformanceLogger.markerEnd(42991636, iHashCode, (short) 3);
        }
    }

    @Override // p000X.AbstractC89994Hs, com.facebook.stash.core.Stash
    public boolean removeAll() {
        int i = this.A00;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA00 = A00(this, i, 42991639);
        try {
            return this.A02.removeAll();
        } finally {
            lightweightQuickPerformanceLoggerA00.markerEnd(42991639, i, (short) 2);
        }
    }

    @Override // p000X.AbstractC89994Hs, com.facebook.stash.core.Stash
    public boolean touch(String str) {
        C24750yX.A0G(str, 0);
        int iHashCode = ((this.A00 + 527) * 31) + str.hashCode();
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA00 = A00(this, iHashCode, 42993851);
        try {
            boolean z = this.A02.touch(str);
            short s = z ? (short) 2 : (short) 3;
            return z;
        } finally {
            lightweightQuickPerformanceLoggerA00.markerEnd(42993851, iHashCode, (short) 3);
        }
    }
}
