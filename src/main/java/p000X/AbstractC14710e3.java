package p000X;

import android.system.Os;
import android.system.OsConstants;
import java.io.File;
import java.io.FilenameFilter;

/* renamed from: X.0e3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC14710e3 {
    public static final int A00;

    static {
        int iSysconf = (int) Os.sysconf(OsConstants._SC_NPROCESSORS_CONF);
        if (iSysconf < 0) {
            File fileA0G = AnonymousClass001.A0G("/sys/devices/system/cpu/");
            iSysconf = (fileA0G.exists() && fileA0G.isDirectory()) ? fileA0G.listFiles(new FilenameFilter() { // from class: X.0e2
                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str) {
                    return str.matches("cpu\\d+");
                }
            }).length : 0;
        }
        A00 = iSysconf;
    }
}
