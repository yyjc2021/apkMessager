package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.FsB, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33593FsB {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.nativepagereply.homescreenshortcut.BusinessInboxHomeScreenShortcutKillSwitch");
            try {
                try {
                    C272118f.A01(66068);
                    C1BN.A09();
                    A01 = Boolean.valueOf(C18N.A1V(C1DO.A07, C1CO.A08(), 36310787394569602L));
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
