package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.FsV, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33611FsV {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.support.supportfolder.SupportFolderKillSwitch");
            try {
                try {
                    FbUserSession fbUserSessionA02 = C1BN.A02();
                    AbstractC272018e.A05(147980);
                    A01 = Boolean.valueOf(C18N.A1V(C1DO.A0A, C1CO.A0A(fbUserSessionA02), 36322388098435932L));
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
