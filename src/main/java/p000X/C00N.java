package p000X;

import android.content.Context;
import com.facebook.acra.util.minidump.MinidumpReader;
import java.io.File;
import java.io.RandomAccessFile;

/* renamed from: X.00N, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C00N {
    public static File A00(Context context, String str) {
        File[] fileArrListFiles = context.getDir("minidumps", 0).listFiles(new AnonymousClass182(1));
        if (fileArrListFiles == null) {
            return null;
        }
        String strSubstring = str.substring(str.indexOf(45) + 1);
        for (File file : fileArrListFiles) {
            String name = file.getName();
            if (file.length() == 0) {
                C18960nH.A0F("lacrima", "The minidump file is empty during matching!");
                return null;
            }
            if (name.contains(strSubstring)) {
                return file;
            }
            if (name.startsWith("_")) {
                try {
                    RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(file);
                    try {
                        String customData = new MinidumpReader(randomAccessFileA0I).getCustomData(AbstractC19630oQ.A4p.name);
                        if (customData != null && str.contains(customData)) {
                            randomAccessFileA0I.close();
                            return file;
                        }
                        randomAccessFileA0I.close();
                    } finally {
                    }
                } catch (Throwable th) {
                    AbstractC23000uN.A00().C3q("MinidumpFind", th, null);
                    C18960nH.A0N("lacrima", "Could not read minidump, file size: %d.", Long.valueOf(file.length()), th);
                }
            }
        }
        return null;
    }
}
