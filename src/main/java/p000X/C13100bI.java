package p000X;

import android.os.Process;
import java.io.File;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/* renamed from: X.0bI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C13100bI extends AbstractC13010b9 {
    public final Set A01 = AnonymousClass001.A0x();
    public final List A00 = new LinkedList();

    public static void A02(C13100bI c13100bI) {
        File[] fileArrListFiles;
        File fileA0G = AnonymousClass001.A0G(AbstractC10760Rg.A0i("/proc/", "/task/", Process.myPid()));
        if (fileA0G.exists() && fileA0G.canRead() && (fileArrListFiles = fileA0G.listFiles()) != null) {
            for (File file : fileArrListFiles) {
                try {
                    int i = Integer.parseInt(file.getName());
                    if (i != -1) {
                        Set set = c13100bI.A01;
                        Integer numValueOf = Integer.valueOf(i);
                        if (!set.contains(numValueOf)) {
                            set.add(numValueOf);
                            c13100bI.A00.add(new C13060bE(i));
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }
}
