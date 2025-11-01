package p000X;

import java.io.File;
import java.io.FileFilter;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Iterator;

/* renamed from: X.40J, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C40J implements Iterator {
    public static final FileFilter A03 = new C50871Og8(1);
    public static final Comparator A04;
    public static final Comparator A05;
    public C40W A00;
    public boolean A01;
    public final ArrayDeque A02 = new ArrayDeque();

    static {
        final int i = 1;
        final int i2 = 0;
        A05 = new Comparator(i2) { // from class: X.4Mg

            /* renamed from: $t */
            public final int f354$t;

            {
                this.f354$t = i2;
            }

            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int i3;
                switch (this.f354$t) {
                    case 0:
                        File file = (File) obj;
                        File file2 = (File) obj2;
                        i3 = -1;
                        if (file.lastModified() == file2.lastModified()) {
                            String name = file.getName();
                            String name2 = file2.getName();
                            int length = name.length();
                            int length2 = name2.length();
                            if (length <= length2) {
                                if (length2 <= length) {
                                    return name2.compareTo(name);
                                }
                                return 1;
                            }
                        } else if (file.lastModified() <= file2.lastModified()) {
                            return 1;
                        }
                        return i3;
                    case 1:
                        File file3 = (File) obj;
                        File file4 = (File) obj2;
                        i3 = -1;
                        if (file3.lastModified() != file4.lastModified()) {
                            return file3.lastModified() < file4.lastModified() ? -1 : 1;
                        }
                        String name3 = file3.getName();
                        String name4 = file4.getName();
                        int length3 = name3.length();
                        int length4 = name4.length();
                        if (length3 >= length4) {
                            if (length4 >= length3) {
                                return name3.compareTo(name4);
                            }
                            return 1;
                        }
                        return i3;
                    default:
                        return 0;
                }
            }
        };
        A04 = new Comparator(i) { // from class: X.4Mg

            /* renamed from: $t */
            public final int f354$t;

            {
                this.f354$t = i;
            }

            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int i3;
                switch (this.f354$t) {
                    case 0:
                        File file = (File) obj;
                        File file2 = (File) obj2;
                        i3 = -1;
                        if (file.lastModified() == file2.lastModified()) {
                            String name = file.getName();
                            String name2 = file2.getName();
                            int length = name.length();
                            int length2 = name2.length();
                            if (length <= length2) {
                                if (length2 <= length) {
                                    return name2.compareTo(name);
                                }
                                return 1;
                            }
                        } else if (file.lastModified() <= file2.lastModified()) {
                            return 1;
                        }
                        return i3;
                    case 1:
                        File file3 = (File) obj;
                        File file4 = (File) obj2;
                        i3 = -1;
                        if (file3.lastModified() != file4.lastModified()) {
                            return file3.lastModified() < file4.lastModified() ? -1 : 1;
                        }
                        String name3 = file3.getName();
                        String name4 = file4.getName();
                        int length3 = name3.length();
                        int length4 = name4.length();
                        if (length3 >= length4) {
                            if (length4 >= length3) {
                                return name3.compareTo(name4);
                            }
                            return 1;
                        }
                        return i3;
                    default:
                        return 0;
                }
            }
        };
    }

    public C40J(File file, boolean z) {
        C40K c40k = new C40K(file, z);
        ((AbstractC91014Ms) c40k).A00 = A03;
        Iterator itA00 = c40k.A00();
        while (itA00.hasNext()) {
            this.A02.addLast(new C40R((AbstractC91004Mr) itA00.next()));
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        C40W c40w;
        AbstractC91004Mr abstractC91004Mr;
        int i;
        if (!this.A01) {
            this.A01 = true;
            while (true) {
                ArrayDeque arrayDeque = this.A02;
                c40w = null;
                if (arrayDeque.isEmpty()) {
                    break;
                }
                C40R c40r = (C40R) arrayDeque.getFirst();
                abstractC91004Mr = c40r.A02;
                Iterator itA00 = c40r.A01;
                if (itA00 == null) {
                    itA00 = abstractC91004Mr.A00();
                    c40r.A01 = itA00;
                }
                if (itA00.hasNext()) {
                    c40r.A00++;
                    Iterator itA002 = c40r.A01;
                    if (itA002 == null) {
                        itA002 = abstractC91004Mr.A00();
                        c40r.A01 = itA002;
                    }
                    arrayDeque.addFirst(new C40R((AbstractC91004Mr) itA002.next()));
                    if (c40r.A00 == 1) {
                        i = 1;
                        break;
                    }
                } else {
                    arrayDeque.removeFirst();
                    i = 3;
                    if (abstractC91004Mr instanceof AbstractC91014Ms) {
                        i = 2;
                    }
                }
            }
            c40w = new C40W(abstractC91004Mr, i);
            this.A00 = c40w;
        }
        return this.A00 != null;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        if (!hasNext()) {
            throw new IllegalStateException();
        }
        C40W c40w = this.A00;
        this.A00 = null;
        this.A01 = false;
        return c40w;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass001.A0p();
    }
}
