package p000X;

import android.util.Log;
import com.facebook.soloader.SoLoaderDSONotFoundError;
import com.facebook.soloader.SoLoaderULError;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.0fF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15430fF implements InterfaceC17550kb {
    public int A00 = 0;

    @Override // p000X.InterfaceC17550kb
    public boolean Cld(UnsatisfiedLinkError unsatisfiedLinkError, C15G[] c15gArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        if (unsatisfiedLinkError instanceof SoLoaderULError) {
            SoLoaderULError soLoaderULError = (SoLoaderULError) unsatisfiedLinkError;
            String str = soLoaderULError.mSoName;
            String message = soLoaderULError.getMessage();
            if (str == null) {
                Log.e("SoLoader", "No so name provided in ULE, cannot recover");
            } else if (!(soLoaderULError instanceof SoLoaderDSONotFoundError)) {
                if (message == null || !(message.contains("/app/") || message.contains("/mnt/"))) {
                    return false;
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Reunpacking BackupSoSources due to ");
                sbA0k.append(soLoaderULError);
                sbA0k.append(", retrying for specific library ");
                Log.e("SoLoader", AnonymousClass001.A0e(str, sbA0k));
                for (C15G c15g : c15gArr) {
                    if (c15g != null && (c15g instanceof C11V)) {
                        try {
                            Log.e("SoLoader", AbstractC10760Rg.A0Z("Preparing BackupSoSource for the first time ", "BackupSoSource"));
                            c15g.A08(0);
                            for (C15G c15g2 : c15gArr) {
                                if (c15g2 != null && (c15g2 instanceof AnonymousClass144) && !(c15g2 instanceof C11V)) {
                                    ((AnonymousClass144) c15g2).A00 |= 1;
                                }
                            }
                            return true;
                        } catch (Exception e) {
                            Log.e("SoLoader", AbstractC10760Rg.A12("Encountered an exception while reunpacking BackupSoSource ", "BackupSoSource", " for library ", str, ": "), e);
                            return false;
                        }
                    }
                }
            } else if ((this.A00 & 1) != 0) {
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("Reunpacking BackupSoSources due to ");
                sbA0k2.append(soLoaderULError);
                sbA0k2.append(", retrying for specific library ");
                Log.e("SoLoader", AnonymousClass001.A0e(str, sbA0k2));
                try {
                    for (C15G c15g3 : c15gArr) {
                        if (c15g3 != null && (c15g3 instanceof C11V)) {
                            C11V c11v = (C11V) c15g3;
                            C262914o c262914o = new C262914o(c11v);
                            try {
                                C24190xA[] c24190xAArrA01 = c262914o.A01();
                                int length = c24190xAArrA01.length;
                                int i = 0;
                                while (true) {
                                    if (i >= length) {
                                        z = false;
                                        break;
                                    }
                                    if (c24190xAArrA01[i].A01.equals(str)) {
                                        Log.e("SoLoader", AbstractC10760Rg.A0x("Found ", str, " in ", "BackupSoSource"));
                                        z = true;
                                        break;
                                    }
                                    i++;
                                }
                                c262914o.close();
                                if (z) {
                                    Log.e("SoLoader", AbstractC10760Rg.A0Z("Preparing ", "BackupSoSource"));
                                    c11v.A08(0);
                                    return true;
                                }
                            } finally {
                            }
                        }
                    }
                } catch (IOException e2) {
                    Log.e("SoLoader", AnonymousClass001.A0Z(e2, "Failed to run recovery for backup so source due to: ", AnonymousClass001.A0k()));
                    return false;
                }
            }
        }
        return false;
    }
}
