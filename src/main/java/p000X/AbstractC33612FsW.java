package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.FsW, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33612FsW {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.threadlist.multiselect.folder.ThreadlistMultiselectFolderKillSwitch");
            try {
                try {
                    A01 = true;
                    A00 = i;
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                c1ye.A01();
            }
        }
        return A01.booleanValue();
    }
}
