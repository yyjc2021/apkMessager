package p000X;

import android.content.Context;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.01i */
/* loaded from: classes.dex */
public final class C055101i {
    public static final FilenameFilter A07;
    public static final FilenameFilter A08;
    public int A00 = 0;
    public long A01 = 0;
    public C01j A02 = new C01j();
    public File A03;
    public File A04;
    public File A05;
    public final File A06;

    static {
        final int i = 0;
        A07 = new FilenameFilter(i) { // from class: X.181

            /* renamed from: $t */
            public final int f67$t;

            {
                this.f67$t = i;
            }

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                String str2;
                switch (this.f67$t) {
                    case 0:
                        if (!str.startsWith("override-")) {
                            if (!str.endsWith(".log") && !str.endsWith(".zip")) {
                                str2 = ".tmp";
                                break;
                            } else {
                                return true;
                            }
                        } else {
                            return false;
                        }
                        break;
                    case 1:
                        if (!str.startsWith("override-")) {
                            return false;
                        }
                        str2 = ".log";
                        break;
                    default:
                        return false;
                }
                return str.endsWith(str2);
            }
        };
        final int i2 = 1;
        A08 = new FilenameFilter(i2) { // from class: X.181

            /* renamed from: $t */
            public final int f67$t;

            {
                this.f67$t = i2;
            }

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                String str2;
                switch (this.f67$t) {
                    case 0:
                        if (!str.startsWith("override-")) {
                            if (!str.endsWith(".log") && !str.endsWith(".zip")) {
                                str2 = ".tmp";
                                break;
                            } else {
                                return true;
                            }
                        } else {
                            return false;
                        }
                        break;
                    case 1:
                        if (!str.startsWith("override-")) {
                            return false;
                        }
                        str2 = ".log";
                        break;
                    default:
                        return false;
                }
                return str.endsWith(str2);
            }
        };
    }

    public static List A00(C055101i c055101i, File file) {
        File[] fileArrListFiles = file.listFiles(new AnonymousClass183(c055101i, 2));
        return fileArrListFiles == null ? Collections.EMPTY_LIST : Arrays.asList(fileArrListFiles);
    }

    public static void A01(C055101i c055101i, File file, File file2, FilenameFilter[] filenameFilterArr, long j) {
        if (file.exists() || file.isDirectory()) {
            ArrayList arrayList = new ArrayList();
            for (FilenameFilter filenameFilter : filenameFilterArr) {
                File[] fileArrListFiles = file.listFiles(filenameFilter);
                arrayList.addAll(fileArrListFiles == null ? Collections.EMPTY_LIST : Arrays.asList(fileArrListFiles));
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                File file3 = (File) it.next();
                if (file3.lastModified() < jCurrentTimeMillis) {
                    boolean zA03 = A03(c055101i, file3, AnonymousClass001.A0F(file2, file3.getName()));
                    C01j c01j = c055101i.A02;
                    if (zA03) {
                        c01j.A05++;
                    } else {
                        c01j.A04++;
                    }
                }
            }
        }
    }

    public static void A02(C055101i c055101i, File file, FilenameFilter[] filenameFilterArr, int i) {
        if (file.exists() || file.isDirectory()) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int i2 = 0;
            do {
                File[] fileArrListFiles = file.listFiles(filenameFilterArr[i2]);
                arrayListA0t.addAll(fileArrListFiles == null ? Collections.EMPTY_LIST : Arrays.asList(fileArrListFiles));
                i2++;
            } while (i2 < 2);
            if (arrayListA0t.size() > i) {
                Collections.sort(arrayListA0t, new C270417n(c055101i, 2));
                Iterator it = arrayListA0t.subList(0, arrayListA0t.size() - i).iterator();
                while (it.hasNext()) {
                    boolean zDelete = ((File) it.next()).delete();
                    C01j c01j = c055101i.A02;
                    if (zDelete) {
                        c01j.A06++;
                    } else {
                        c01j.A04++;
                    }
                }
            }
        }
    }

    public static boolean A03(C055101i c055101i, File file, File file2) {
        if (file.renameTo(file2)) {
            return true;
        }
        c055101i.A02.A03++;
        if (file.exists() && !file.delete()) {
            c055101i.A02.A02++;
        }
        return false;
    }

    public C055101i(Context context) {
        File file = new File(context.getFilesDir(), "profilo");
        this.A06 = file;
        if (!file.exists() && !file.mkdirs()) {
            throw AnonymousClass001.A0P("Unable to initialize Profilo folder");
        }
        this.A05 = new File(this.A06, "upload");
        this.A03 = new File(this.A06, "crash_dumps");
        this.A04 = new File(this.A06, "mmap_buffer");
    }

    public void A04(File file, boolean z) {
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            name = name.substring(0, iLastIndexOf);
        }
        String strA0Z = AbstractC10760Rg.A0Z(name, ".log");
        if (z) {
            strA0Z = AbstractC10760Rg.A0Z("override-", strA0Z);
        }
        File file2 = this.A05;
        if (!file2.isDirectory() && !file2.mkdirs()) {
            this.A02.A01++;
            return;
        }
        boolean zRenameTo = file.renameTo(AnonymousClass001.A0F(file2, strA0Z));
        C01j c01j = this.A02;
        if (zRenameTo) {
            c01j.A00++;
        } else {
            c01j.A03++;
        }
        File file3 = this.A06;
        long j = this.A01;
        FilenameFilter filenameFilter = A07;
        FilenameFilter filenameFilter2 = A08;
        A01(this, file2, file3, new FilenameFilter[]{filenameFilter, filenameFilter2}, j);
        A02(this, file3, new FilenameFilter[]{filenameFilter, filenameFilter2}, this.A00);
    }
}
