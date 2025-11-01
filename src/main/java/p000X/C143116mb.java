package p000X;

import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;

/* renamed from: X.6mb */
/* loaded from: classes4.dex */
public final class C143116mb {
    public final C273418w A00 = C273518x.A00(131136);

    @NeverInline
    public C143116mb() {
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ImmutableList A00(C143116mb c143116mb) {
        ImmutableList immutableListM410of;
        File fileA02 = c143116mb.A02();
        if (fileA02 != null) {
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            File[] fileArrListFiles = fileA02.listFiles(new FileFilter() { // from class: X.7ei
                @Override // java.io.FileFilter
                public final boolean accept(File file) {
                    return file.isDirectory();
                }
            });
            if (fileArrListFiles != null) {
                C09U c09u = new C09U(fileArrListFiles);
                while (c09u.hasNext()) {
                    builderA0x.add(c09u.next());
                }
                immutableListM410of = builderA0x.build();
            } else {
                immutableListM410of = ImmutableList.m410of();
            }
        }
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }

    public static final File A01(C143116mb c143116mb) throws FileNotFoundException {
        File fileAZS = ((C46H) C273418w.A0D(c143116mb.A00)).AZS(1416197309);
        if (fileAZS.exists()) {
            return fileAZS;
        }
        throw new FileNotFoundException(AnonymousClass001.A0Z(fileAZS, "couldn't create ", AnonymousClass001.A0k()));
    }

    public final File A02() {
        File fileBOo = ((C46H) this.A00.A00.get()).BOo(1416197309);
        if (fileBOo.exists() && fileBOo.isDirectory()) {
            return fileBOo;
        }
        return null;
    }
}
