package p000X;

import java.io.File;

/* renamed from: X.N4o */
/* loaded from: classes9.dex */
public abstract class AbstractC48426N4o {
    public static final void A00(File file) {
        String[] list;
        if (file.exists()) {
            if (!(file.isDirectory() && ((list = file.list()) == null || list.length == 0)) && file.isDirectory()) {
                String[] list2 = file.list();
                if (list2 != null) {
                    C09U c09u = new C09U(list2);
                    while (c09u.hasNext()) {
                        A01(AnonymousClass001.A0F(file, (String) c09u.next()));
                    }
                }
                file.delete();
            }
        }
    }

    public static final void A01(File file) {
        String[] list;
        C24750yX.A0G(file, 0);
        if (!file.isFile()) {
            A00(file);
            return;
        }
        if (file.exists()) {
            if (file.isDirectory() && ((list = file.list()) == null || list.length == 0)) {
                return;
            }
            file.delete();
        }
    }
}
