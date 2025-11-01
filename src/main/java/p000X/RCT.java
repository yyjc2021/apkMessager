package p000X;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes10.dex */
public final class RCT implements InterfaceC55739Rne {
    public double A00;
    public C52741Psb A01;

    @Override // p000X.InterfaceC55739Rne
    public boolean AF8(File file) {
        C24750yX.A0G(file, 0);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayListA0v = AnonymousClass001.A0v(AbstractC50864Ofz.A1H(fileArrListFiles, fileArrListFiles.length));
            long usableSpace = (long) (file.getUsableSpace() * this.A00);
            long length = 0;
            for (File file2 : fileArrListFiles) {
                length += file2.length();
            }
            if (length >= usableSpace) {
                C0VB.A02(arrayListA0v, new LAc(C55372Rgl.A00));
                long length2 = length;
                while (length2 > usableSpace) {
                    File file3 = (File) arrayListA0v.remove(0);
                    if (file3 != null) {
                        length2 -= file3.length();
                        this.A01.A00(file3, C18N.A0x(Locale.ROOT, "%s: backupSizeSum=%d", Arrays.copyOf(AbstractC50863Ofy.A1Z("SpaceStrategyCleaner", length), 2)));
                    }
                }
            }
        }
        return false;
    }
}
