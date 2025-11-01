package p000X;

import java.io.File;
import java.io.FileFilter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;

/* renamed from: X.4Mr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC91004Mr {
    public static final Iterator A01 = AnonymousClass001.A0u(0).iterator();
    public final File A00;

    public AbstractC91004Mr(File file) {
        this.A00 = file;
    }

    public Iterator A00() {
        if (!(this instanceof AbstractC91014Ms)) {
            return A01;
        }
        final AbstractC91014Ms abstractC91014Ms = (AbstractC91014Ms) this;
        File file = ((AbstractC91004Mr) abstractC91014Ms).A00;
        FileFilter fileFilter = abstractC91014Ms.A00;
        Comparator comparator = abstractC91014Ms.A01;
        final Object[] objArrListFiles = fileFilter != null ? file.listFiles(fileFilter) : file.listFiles();
        if (objArrListFiles != null) {
            Object[] objArrCopyOf = Arrays.copyOf(objArrListFiles, objArrListFiles.length);
            try {
                Arrays.sort(objArrCopyOf, comparator);
                objArrListFiles = objArrCopyOf;
            } catch (IllegalArgumentException unused) {
            }
        } else {
            objArrListFiles = new File[0];
        }
        final Iterator it = new Iterator(objArrListFiles) { // from class: X.40L
            public int A00;
            public int A01;
            public final Object[] A02;

            {
                this.A02 = objArrListFiles;
                this.A00 = objArrListFiles.length;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.A01 < this.A00;
            }

            @Override // java.util.Iterator
            public Object next() {
                Object[] objArr = this.A02;
                int i = this.A01;
                this.A01 = i + 1;
                return objArr[i];
            }

            @Override // java.util.Iterator
            public void remove() {
                throw AnonymousClass001.A0p();
            }
        };
        return new Iterator() { // from class: X.40M
            @Override // java.util.Iterator
            public boolean hasNext() {
                return it.hasNext();
            }

            @Override // java.util.Iterator
            public /* bridge */ /* synthetic */ Object next() {
                AbstractC91014Ms abstractC91014Ms2 = abstractC91014Ms;
                File file2 = (File) it.next();
                if (abstractC91014Ms2 instanceof C40N) {
                    return new C862940a(file2);
                }
                if (abstractC91014Ms2 instanceof C40O) {
                    C40N c40n = new C40N(file2, abstractC91014Ms2.A02);
                    ((AbstractC91014Ms) c40n).A00 = C40Z.A00;
                    return c40n;
                }
                if (abstractC91014Ms2 instanceof C40P) {
                    C40O c40o = new C40O(file2, abstractC91014Ms2.A02);
                    ((AbstractC91014Ms) c40o).A00 = C40J.A03;
                    return c40o;
                }
                boolean z = abstractC91014Ms2 instanceof C40Q;
                boolean z2 = abstractC91014Ms2.A02;
                if (z) {
                    C40P c40p = new C40P(file2, z2);
                    ((AbstractC91014Ms) c40p).A00 = C40J.A03;
                    return c40p;
                }
                C40Q c40q = new C40Q(file2, z2);
                ((AbstractC91014Ms) c40q).A00 = C40J.A03;
                return c40q;
            }

            @Override // java.util.Iterator
            public void remove() {
                it.remove();
                throw null;
            }
        };
    }
}
