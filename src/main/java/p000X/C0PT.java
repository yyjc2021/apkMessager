package p000X;

import java.io.File;

/* renamed from: X.0PT, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0PT {
    public static void A00(InterfaceC17060jZ interfaceC17060jZ, File file) {
        interfaceC17060jZ.Ci9(file);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    A00(interfaceC17060jZ, file2);
                } else {
                    interfaceC17060jZ.DLB(file2);
                }
            }
        }
        interfaceC17060jZ.Ci0(file);
    }

    public static void A01(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                A02(file2);
            }
        }
    }

    public static boolean A02(File file) {
        if (file.isDirectory()) {
            A01(file);
        }
        return file.delete();
    }
}
