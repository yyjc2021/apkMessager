package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;

/* renamed from: X.01o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C055301o {
    public static final Object A01 = new Object();
    public final File A00;

    @NeverInline
    public String A01(String str) {
        File file = this.A00;
        String strA0k = null;
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        try {
            strA0k = AbstractC10760Rg.A0k(file.getCanonicalPath(), File.separator, str);
            return strA0k;
        } catch (IOException unused) {
            return strA0k;
        }
    }

    public File[] A02(String str) {
        File file = this.A00;
        if (!file.isDirectory() || !file.exists()) {
            file = null;
        }
        if (file != null) {
            final String strA0Z = AbstractC10760Rg.A0Z(A00(str), ".buff");
            File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: X.0z1
                @Override // java.io.FilenameFilter
                public boolean accept(File file2, String str2) {
                    return str2.contains(strA0Z);
                }
            });
            if (fileArrListFiles != null) {
                return fileArrListFiles;
            }
        }
        return null;
    }

    public C055301o(File file) {
        this.A00 = file;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A00(String str) {
        char c;
        char c2;
        Object objValueOf;
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 'A') {
                if (cCharAt > 'Z') {
                    if (cCharAt >= 'a') {
                        c2 = 'z';
                        if (cCharAt <= c2) {
                            objValueOf = "_";
                        }
                    } else {
                        c = '_';
                        if (cCharAt != c || cCharAt == '.') {
                        }
                    }
                }
                objValueOf = Character.valueOf(cCharAt);
            } else if (cCharAt >= '0') {
                c2 = '9';
                if (cCharAt <= c2) {
                    objValueOf = Character.valueOf(cCharAt);
                }
            } else {
                c = '-';
                if (cCharAt != c) {
                }
                objValueOf = Character.valueOf(cCharAt);
            }
            sb.append(objValueOf);
        }
        return sb.toString();
    }
}
