package p000X;

import java.io.File;

/* renamed from: X.0PM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0PM {
    public final void A00(File file, String[] strArr) {
        C24750yX.A0I(file, strArr);
        String name = file.getName();
        for (String str : strArr) {
            if (str != null) {
                try {
                    C24750yX.A0F(name);
                    if (new C03L(str).A08(name)) {
                        return;
                    }
                } catch (Exception unused) {
                    if (C24750yX.areEqual(name, str)) {
                        return;
                    }
                }
            }
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                C24750yX.A0F(file2);
                A00(file2, strArr);
            }
        }
        file.delete();
    }
}
