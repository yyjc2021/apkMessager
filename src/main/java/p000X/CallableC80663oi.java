package p000X;

import android.util.Pair;
import java.io.File;
import java.util.concurrent.Callable;

/* renamed from: X.3oi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class CallableC80663oi implements Callable {
    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        int length;
        Object obj;
        String[] list = new File("/proc/self/task").list();
        if (list == null || (length = list.length) == 0) {
            return null;
        }
        StringBuilder sbA0l = AnonymousClass001.A0l(length * 16);
        for (String str : list) {
            try {
                Pair pairA00 = AbstractC17930lJ.A00(AbstractC10760Rg.A0k("/proc/self/task/", str, "/comm"));
                if (((Integer) pairA00.second).intValue() == 0 && (obj = pairA00.first) != null) {
                    String str2 = (String) obj;
                    if (str2.length() != 0) {
                        if (str2.startsWith("X.")) {
                            sbA0l.append(str2);
                        } else {
                            boolean z = false;
                            for (int i = 0; i < str2.length(); i++) {
                                char cCharAt = str2.charAt(i);
                                if (cCharAt >= '0') {
                                    if (cCharAt <= '9') {
                                        if (!z) {
                                            sbA0l.append("###");
                                            z = true;
                                        }
                                    }
                                } else if (cCharAt == ' ') {
                                    cCharAt = '_';
                                }
                                sbA0l.append(cCharAt);
                                z = false;
                            }
                        }
                        sbA0l.append(',');
                    }
                }
            } catch (Exception unused) {
            }
        }
        return sbA0l.substring(0, sbA0l.length() - 1);
    }
}
