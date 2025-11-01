package p000X;

import java.io.File;
import java.io.IOException;

/* renamed from: X.4g7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC96814g7 {
    public static final int A00(File file, File file2, boolean z) throws IOException {
        C24750yX.A0G(file, 0);
        C24750yX.A0G(file2, 1);
        if (!file.exists()) {
            if (!file2.isDirectory()) {
                file2.mkdirs();
            }
            return 5;
        }
        if (C24750yX.areEqual(C1SX.A00(file2), C1SX.A00(file))) {
            if (file2.isDirectory()) {
                return 9;
            }
            file2.mkdirs();
            return 9;
        }
        String strA00 = C1SX.A00(file);
        String strA002 = C1SX.A00(file2);
        String str = File.separator;
        C24750yX.A0D(str);
        C24750yX.A0G(strA002, 0);
        if (!strA002.endsWith(str)) {
            strA002 = AbstractC10760Rg.A0Z(strA002, str);
        }
        if (AbstractC18140lj.A0d(strA00, strA002, false)) {
            if (!z) {
                return 18;
            }
            File file3 = new File(file2.getParent(), AbstractC10760Rg.A0Z(file.getName(), "__tmp"));
            int iA00 = A00(file, file3, true);
            if ((iA00 & 1) == 1) {
                return A00(file3, file2, true);
            }
            C0PT.A02(file3);
            return iA00;
        }
        if (file2.isFile()) {
            return 50;
        }
        int i = 0;
        if (file2.isDirectory()) {
            if (!z) {
                return 18;
            }
            C0PT.A02(file2);
            i = 64;
        }
        String strA003 = C1SX.A00(file2);
        String strA004 = C1SX.A00(file);
        C24750yX.A0G(strA004, 0);
        if (!strA004.endsWith(str)) {
            strA004 = AbstractC10760Rg.A0Z(strA004, str);
        }
        if (!AbstractC18140lj.A0d(strA003, strA004, false)) {
            File parentFile = file2.getParentFile();
            if (parentFile != null && !parentFile.isDirectory()) {
                parentFile.mkdirs();
            }
            return i | (file.renameTo(file2) ? 1 : 2);
        }
        File file4 = new File(file.getParent(), AbstractC10760Rg.A0Z(file.getName(), "__tmp"));
        int iA002 = A00(file, file4, true);
        if ((iA002 & 1) == 1) {
            iA002 = A00(file4, file2, true);
        } else {
            C0PT.A02(file4);
        }
        return iA002 | i;
    }
}
