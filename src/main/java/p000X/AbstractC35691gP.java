package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1gP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC35691gP {
    public static int A00 = -1;
    public static Boolean A01;

    /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.friendsinboxunit.inboxunit.FriendsInboxUnitKillSwitch");
            try {
                try {
                    C273418w c273418wA00 = C273518x.A00(131091);
                    C34331dm c34331dm = (C34331dm) C272118f.A01(67365);
                    Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    C24750yX.A0C(contextA00);
                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                    FbUserSession fbUserSession = C19p.A07;
                    if (c34331dm.A03(C1BN.A06(interfaceC90234Iy), 12)) {
                        boolean z = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c273418wA00.A00.get())).Ac4(2342156605514259890L);
                        A01 = Boolean.valueOf(z);
                        A00 = i;
                    }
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
