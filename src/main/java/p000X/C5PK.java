package p000X;

import android.system.ErrnoException;
import android.system.Os;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import java.io.File;
import java.io.IOException;

/* renamed from: X.5PK, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5PK {
    public static final long A00(File file) {
        C24750yX.A0G(file, 0);
        long jA00 = 0;
        if (!file.exists()) {
            return 0L;
        }
        if (file.isFile()) {
            return file.length();
        }
        File[] fileArrA04 = A04(file);
        if (fileArrA04 == null || fileArrA04.length == 0) {
            return 0L;
        }
        C09U c09u = new C09U(fileArrA04);
        while (c09u.hasNext()) {
            jA00 += A00((File) c09u.next());
        }
        return jA00;
    }

    public static final C5PR A01(File file) {
        C24750yX.A0G(file, 0);
        if (!file.exists() || A03(file)) {
            return new C5PR(0L, 0L, 0L);
        }
        if (!file.isDirectory()) {
            return A02(file, false);
        }
        C5PR c5prA02 = A02(file, true);
        File[] fileArrA04 = A04(file);
        if (fileArrA04 == null || fileArrA04.length == 0) {
            return c5prA02;
        }
        long j = c5prA02.A00;
        long j2 = c5prA02.A02;
        C09U c09u = new C09U(fileArrA04);
        long j3 = 1;
        while (c09u.hasNext()) {
            C5PR c5prA01 = A01((File) c09u.next());
            j += c5prA01.A00;
            j2 += c5prA01.A02;
            j3 += c5prA01.A01;
        }
        return new C5PR(j, j2, j3);
    }

    public static final C5PR A02(File file, boolean z) {
        long jCeil;
        long length = file.length();
        if (length < 0) {
            AbstractC17300kB.A06("BigFoot", AbstractC10760Rg.A0Z("The size for the file (-1) possibly caused by casting issue on the OS. File = ", file.getAbsolutePath()));
            return new C5PR(0L, 0L, 1L);
        }
        if (length > 2147483647L) {
            AbstractC17300kB.A06("BigFoot", AbstractC10760Rg.A0Z("The size for the file (> 2GB) possibly caused by casting issue on the OS. File = ", file.getAbsolutePath()));
            return new C5PR(2147483647L, 2147483647L, 1L);
        }
        try {
            jCeil = Os.lstat(C1SX.A00(file)).st_blocks * 512;
        } catch (ErrnoException | NoSuchMethodError e) {
            InterfaceC17310kC interfaceC17310kC = AbstractC17300kB.A00;
            if (interfaceC17310kC.BYv(5)) {
                interfaceC17310kC.mo5w("BigFoot", "The lstat method failed to return a valid response", e);
            }
        }
        if (jCeil == -1 || (jCeil == 0 && length != 0)) {
            jCeil = ((long) Math.ceil((length * 1.0f) / 4096.0f)) * OdexSchemeArtXdex.STATE_PGO_NEEDED;
        }
        if (z) {
            length = 0;
        }
        return new C5PR(length, jCeil, 1L);
    }

    public static final boolean A03(File file) {
        C24750yX.A0G(file, 0);
        try {
            if (file.getParent() != null) {
                file = AnonymousClass001.A0F(file.getParentFile().getCanonicalFile(), file.getName());
            }
            return !C24750yX.areEqual(file.getCanonicalFile(), file.getAbsoluteFile());
        } catch (IOException unused) {
            return false;
        }
    }

    public static final File[] A04(File file) {
        File[] fileArrListFiles = null;
        if (!file.isDirectory()) {
            return null;
        }
        try {
            fileArrListFiles = file.listFiles();
            return fileArrListFiles;
        } catch (Exception e) {
            AbstractC17300kB.A09("BigFoot", AbstractC10760Rg.A0Z("The path is invalid: ", file.getAbsolutePath()), e);
            return fileArrListFiles;
        }
    }
}
