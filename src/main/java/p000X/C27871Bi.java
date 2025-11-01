package p000X;

import java.io.File;
import java.io.FileFilter;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.1Bi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C27871Bi implements FileFilter {
    public static final C27871Bi A00 = new C27871Bi();

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        String name = file.getName();
        C24750yX.A0F(name);
        if (!AbstractC18140lj.A0d(name, "cpu", false)) {
            return false;
        }
        Iterable iterableA09 = AbstractC066207a.A09(3, name.length());
        if (!(iterableA09 instanceof Collection) || !((Collection) iterableA09).isEmpty()) {
            Iterator it = iterableA09.iterator();
            while (it.hasNext()) {
                if (!Character.isDigit(name.charAt(((AbstractC09700Me) it).A00()))) {
                    return false;
                }
            }
        }
        return true;
    }
}
