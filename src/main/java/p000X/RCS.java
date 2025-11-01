package p000X;

import java.io.File;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes10.dex */
public final class RCS implements InterfaceC55739Rne {
    public int A00;
    public C52741Psb A01;

    @Override // p000X.InterfaceC55739Rne
    public boolean AF8(File file) {
        C24750yX.A0G(file, 0);
        long usableSpace = file.getUsableSpace();
        if (usableSpace >= this.A00 * 1048576) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            C09U c09u = new C09U(fileArrListFiles);
            while (c09u.hasNext()) {
                File file2 = (File) c09u.next();
                C52741Psb c52741Psb = this.A01;
                C24750yX.A0F(file2);
                c52741Psb.A00(file2, C18N.A0x(Locale.ROOT, "%s: backupDir=%s, spaceLeft=%d", Arrays.copyOf(new Object[]{"SpaceRunsOutCleaner", file, Long.valueOf(usableSpace)}, 3)));
            }
        }
        return true;
    }
}
