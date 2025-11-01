package p000X;

import android.content.Context;
import java.io.File;
import java.io.FileFilter;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.UUID;

/* renamed from: X.0q2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0q2 {
    public static final List A05 = AnonymousClass001.A0u(2);
    public final Context A00;
    public final Object A01 = AnonymousClass001.A0S();
    public final Map A02 = AnonymousClass001.A0w();
    public final C0q0 A03;
    public final File A04;

    public static void A00(C0q2 c0q2, File file, String str) {
        File[] fileArrListFiles;
        synchronized (c0q2.A01) {
            File[] fileArrListFiles2 = file.listFiles();
            if (fileArrListFiles2 != null) {
                for (File file2 : fileArrListFiles2) {
                    if (file2.getName().endsWith("_attach.txt")) {
                        Properties properties = new Properties();
                        try {
                            FileReader fileReader = new FileReader(file2);
                            try {
                                properties.load(fileReader);
                                fileReader.close();
                                Iterator<String> it = properties.stringPropertyNames().iterator();
                                while (it.hasNext()) {
                                    String property = properties.getProperty(AnonymousClass001.A0h(it));
                                    try {
                                        Map map = c0q2.A02;
                                        if (map.get(property) != null && AnonymousClass001.A02(map.get(property)) == 1) {
                                            File fileA0G = AnonymousClass001.A0G(property);
                                            if (!fileA0G.getPath().startsWith("/system/")) {
                                                fileA0G.delete();
                                            }
                                        }
                                        Integer num = (Integer) map.get(property);
                                        if (num != null) {
                                            int iIntValue = num.intValue();
                                            if (iIntValue == 1) {
                                                map.remove(property);
                                            } else {
                                                map.put(property, Integer.valueOf(iIntValue - 1));
                                            }
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            } catch (Throwable th2) {
                                try {
                                    fileReader.close();
                                } catch (Throwable th3) {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                                }
                                throw th2;
                            }
                        } catch (IllegalArgumentException e) {
                            AbstractC23000uN.A00().C3q("DelAttachments", e, null);
                            C18960nH.A0F("lacrima", "malformed Unicode present in input, ignoring it.");
                        }
                    }
                    C20580q9 c20580q9A00 = C20580q9.A00(str);
                    synchronized (c20580q9A00.A03) {
                        try {
                            File file3 = c20580q9A00.A02;
                            if (file3 == null) {
                                C06D.A03(file3, "Did you call FixedLengthFiles.init()?");
                                throw C0RU.createAndThrow();
                            }
                            if (file2.length() != c20580q9A00.A01 || (fileArrListFiles = c20580q9A00.A02.listFiles()) == null || fileArrListFiles.length >= c20580q9A00.A00 || !file2.renameTo(new File(c20580q9A00.A02, AbstractC10760Rg.A0Z(UUID.randomUUID().toString(), "_prop.txt")))) {
                                file2.delete();
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
                file.delete();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004b A[Catch: IOException -> 0x004f, TRY_LEAVE, TryCatch #0 {IOException -> 0x004f, blocks: (B:11:0x0041, B:13:0x004b), top: B:18:0x0041 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(C0q2 c0q2, String str, int i, long j) {
        File[] fileArrListFiles = AnonymousClass001.A0F(c0q2.A04, "reports").listFiles(new AnonymousClass186(str, 0));
        if (fileArrListFiles != null) {
            HashMap mapA0w = AnonymousClass001.A0w();
            int length = fileArrListFiles.length;
            for (File file : fileArrListFiles) {
                mapA0w.put(file, Long.valueOf(file.lastModified()));
            }
            Arrays.sort(fileArrListFiles, new C270717q(mapA0w, 0));
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (int i2 = 0; i2 < length; i2++) {
                File file2 = fileArrListFiles[i2];
                if (i2 >= length - i) {
                    try {
                        if (file2.lastModified() < jCurrentTimeMillis - j) {
                            c0q2.A04(file2);
                        }
                    } catch (IOException e) {
                        AbstractC23000uN.A00().C3q("DeleteTooManyReports", e, null);
                        C18960nH.A0O("lacrima", "Cannot delete report dir: %s", file2.getName(), e);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(File file, FileFilter fileFilter, List list, Set set, boolean z) {
        AbstractC14480df.A01("buildFiles");
        try {
            File[] fileArrListFiles = file.listFiles(fileFilter);
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    try {
                        String canonicalPath = file2.getCanonicalPath();
                        if (!file2.isDirectory()) {
                            list.add(new C20530q1(file2, z));
                        } else if (!set.contains(canonicalPath)) {
                            set.add(canonicalPath);
                            if (!canonicalPath.contains("reports")) {
                                boolean z2 = z;
                                A02(file2, fileFilter, list, set, z2);
                            }
                        }
                    } catch (IOException e) {
                        AbstractC23000uN.A00().C3q("GlobalCleanBuildFile", e, null);
                    }
                }
            }
        } finally {
            AbstractC14480df.A00();
        }
    }

    public void A03() {
        int iIndexOf;
        String strSubstring;
        AbstractC14480df.A01("updateRefCounts");
        HashMap mapA0w = AnonymousClass001.A0w();
        try {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            HashSet hashSetA0x = AnonymousClass001.A0x();
            synchronized (this.A01) {
                A02(this.A04, new AnonymousClass184(0), arrayListA0t, hashSetA0x, false);
                Map map = this.A02;
                map.clear();
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    C20530q1 c20530q1 = (C20530q1) it.next();
                    Properties properties = new Properties();
                    try {
                        FileReader fileReader = new FileReader(c20530q1.A00);
                        try {
                            properties.load(fileReader);
                            fileReader.close();
                        } catch (Throwable th) {
                            try {
                                fileReader.close();
                            } catch (Throwable th2) {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                            }
                            throw th;
                        }
                    } catch (IllegalArgumentException e) {
                        AbstractC23000uN.A00().C3q("MalformUnicode", e, null);
                        C18960nH.A0F("lacrima", "malformed Unicode present in input, ignoring it.");
                    }
                    Iterator<String> it2 = properties.stringPropertyNames().iterator();
                    while (it2.hasNext()) {
                        String property = properties.getProperty(it2.next());
                        if (property != null) {
                            if (c20530q1.A01) {
                                File file = c20530q1.A00;
                                int iIndexOf2 = property.indexOf("sess_");
                                if (iIndexOf2 >= 0 && (iIndexOf = property.indexOf(47, iIndexOf2)) >= 0 && (strSubstring = property.substring(iIndexOf2, iIndexOf)) != null) {
                                    Set hashSet = (Set) mapA0w.get(strSubstring);
                                    if (hashSet == null) {
                                        hashSet = new HashSet();
                                        mapA0w.put(strSubstring, hashSet);
                                    }
                                    hashSet.add(file.getCanonicalPath());
                                }
                            }
                            Integer num = (Integer) map.get(property);
                            if (num == null) {
                                map.put(property, 1);
                            } else {
                                map.put(property, Integer.valueOf(num.intValue() + 1));
                            }
                        }
                    }
                }
            }
        } finally {
            AbstractC14480df.A00();
        }
    }

    public void A04(File file) {
        synchronized (C0q2.class) {
            Iterator it = A05.iterator();
            while (it.hasNext()) {
                it.next();
            }
            A00(this, file, "reports");
        }
    }

    public C0q2(Context context, C0q0 c0q0, File file) {
        this.A00 = context;
        this.A04 = file;
        this.A03 = c0q0;
    }
}
