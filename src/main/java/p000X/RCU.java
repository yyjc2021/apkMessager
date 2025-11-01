package p000X;

import java.io.File;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes10.dex */
public final class RCU implements InterfaceC55739Rne {
    public InterfaceC55720RnL A00;
    public C52741Psb A01;

    @Override // p000X.InterfaceC55739Rne
    public boolean AF8(File file) {
        C24750yX.A0G(file, 0);
        long usableSpace = file.getUsableSpace();
        long jAMU = this.A00.AMU();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            C09U c09u = new C09U(fileArrListFiles);
            while (c09u.hasNext()) {
                File file2 = (File) c09u.next();
                if (jAMU - file2.lastModified() > 172800000) {
                    this.A01.A00(file2, C18N.A0x(Locale.ROOT, "%s: spaceLeft=%d, ttlMs=%d, now=%d, lastModified=%d", Arrays.copyOf(new Object[]{"TimeStrategyCleaner", Long.valueOf(usableSpace), 172800000L, Long.valueOf(jAMU), Long.valueOf(file2.lastModified())}, 5)));
                }
            }
        }
        return false;
    }
}
