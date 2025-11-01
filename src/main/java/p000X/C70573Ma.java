package p000X;

import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.MessagingInteractionStateManager;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Ma */
/* loaded from: classes2.dex */
public final class C70573Ma {
    public static final SparseArray A04;
    public static final SparseArray A05;
    public C0NH A00;
    public MessagingPerformanceLogger A01;
    public Map A02;
    public Map A03;

    static {
        SparseArray sparseArray = new SparseArray();
        Boolean bool = Boolean.TRUE;
        sparseArray.append(100, bool);
        sparseArray.append(101, bool);
        sparseArray.append(102, bool);
        A04 = sparseArray;
        SparseArray sparseArray2 = new SparseArray();
        sparseArray2.append(201, bool);
        sparseArray2.append(202, bool);
        sparseArray2.append(203, bool);
        sparseArray2.append(204, bool);
        A05 = sparseArray2;
    }

    public static final C70573Ma A00() {
        C0NH c0nhA0D = C18O.A0D();
        MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) C272118f.A01(66918);
        C70573Ma c70573Ma = new C70573Ma();
        c70573Ma.A00 = c0nhA0D;
        c70573Ma.A01 = messagingPerformanceLogger;
        c70573Ma.A02 = AnonymousClass001.A0w();
        c70573Ma.A03 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c70573Ma;
    }

    private synchronized void A01() {
        Iterator itA0u = C18O.A0u(this.A03);
        while (itA0u.hasNext()) {
            C3Cg c3Cg = (C3Cg) itA0u.next();
            if (A02(c3Cg)) {
                itA0u.remove();
                Map map = this.A02;
                Message message = c3Cg.A02;
                SettableFuture settableFuture = (SettableFuture) map.remove(message.A1q);
                if (settableFuture != null) {
                    settableFuture.set(new C64802wd(message, AnonymousClass001.A1P(c3Cg.A00, 101), c3Cg.A01 == 203));
                }
            }
        }
    }

    public static boolean A02(C3Cg c3Cg) {
        int i;
        if (c3Cg.A00 != 100) {
            ThreadKey threadKey = c3Cg.A02.A0V;
            Preconditions.checkNotNull(threadKey);
            if (threadKey.A1U() || (i = c3Cg.A01) == 203 || i == 204) {
                return true;
            }
        }
        return false;
    }

    public synchronized SettableFuture A03(Message message) {
        SettableFuture settableFutureA0f;
        String str = message.A1q;
        Map map = this.A03;
        C3Cg c3Cg = (C3Cg) map.get(str);
        if (c3Cg != null) {
            this.A00.DBI("SendLifeCycleManager_old_state", AnonymousClass001.A0Z(c3Cg, "Send already in progress? oldState = ", AnonymousClass001.A0k()));
        }
        C3Cg c3Cg2 = new C3Cg();
        c3Cg2.A00 = 100;
        c3Cg2.A01 = 200;
        c3Cg2.A02 = message;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map.put(str, c3Cg2);
        settableFutureA0f = C18N.A0f();
        this.A02.put(str, settableFutureA0f);
        return settableFutureA0f;
    }

    public synchronized void A04(String str, int i) {
        short s;
        C02M.A05("SendLifeCycleManager.setInsertPendingState", 312878191);
        try {
            Preconditions.checkNotNull(A04.get(i));
            MessagingPerformanceLogger messagingPerformanceLogger = this.A01;
            switch (i) {
                case 100:
                    s = 54;
                    break;
                case 101:
                    s = 55;
                    break;
                default:
                    s = 56;
                    break;
            }
            messagingPerformanceLogger.A0s(str, s);
            C3Cg c3Cg = (C3Cg) this.A03.get(str);
            if (c3Cg != null) {
                c3Cg.A00 = i;
                A01();
            }
            C02M.A00(1367599777);
        } catch (Throwable th) {
            C02M.A00(-1229211798);
            throw th;
        }
    }

    public synchronized void A05(String str, int i) {
        boolean zA02;
        boolean zA1U;
        short s;
        short s2;
        Preconditions.checkNotNull(A05.get(i));
        C3Cg c3Cg = (C3Cg) this.A03.get(str);
        if (c3Cg != null) {
            c3Cg.A01 = i;
            A01();
            zA02 = A02(c3Cg);
        } else {
            zA02 = false;
        }
        MessagingPerformanceLogger messagingPerformanceLogger = this.A01;
        C24750yX.A0G(str, 0);
        FbUserSession fbUserSessionA02 = C1BN.A02();
        C102184ps c102184psA03 = MessagingPerformanceLogger.A03(messagingPerformanceLogger);
        C24750yX.A0G(fbUserSessionA02, 0);
        int iHashCode = str.hashCode();
        C0M4 c0m4 = c102184psA03.A04.A00;
        MessagingInteractionStateManager messagingInteractionStateManager = (MessagingInteractionStateManager) c0m4.get();
        long j = (iHashCode & KeyPairVersion.UINT32MAX) | (5505025 << 32);
        AnonymousClass033 anonymousClass033 = messagingInteractionStateManager.A00;
        synchronized (anonymousClass033) {
            zA1U = AnonymousClass001.A1U(anonymousClass033.A07(false, j));
        }
        if (!zA1U) {
            MessagingInteractionStateManager messagingInteractionStateManager2 = (MessagingInteractionStateManager) c0m4.get();
            MessagingInteractionStateManager.A00(messagingInteractionStateManager2, 5505025, iHashCode);
            messagingInteractionStateManager2.A01.markerStart(5505025, iHashCode);
            C102184ps.A00(c102184psA03).markerTag(5505025, iHashCode, "non_specified_start");
        }
        if (zA02) {
            switch (i) {
                case 201:
                    s2 = 48;
                    break;
                case 202:
                    s2 = 49;
                    break;
                case 203:
                    s2 = 2;
                    break;
                default:
                    s2 = 3;
                    break;
            }
            C102184ps c102184psA032 = MessagingPerformanceLogger.A03(messagingPerformanceLogger);
            ((MessagingInteractionStateManager) C273418w.A0D(c102184psA032.A04)).A01(5505025, iHashCode, s2);
            C0GD c0gd = (C0GD) c102184psA032.A06.remove(str);
            if (c0gd != null) {
                C0GD.A00(c0gd);
            }
            MessagingPerformanceLogger.A0F(messagingPerformanceLogger);
        } else {
            switch (i) {
                case 201:
                    s = 48;
                    break;
                case 202:
                    s = 49;
                    break;
                case 203:
                    s = 2;
                    break;
                default:
                    s = 3;
                    break;
            }
            messagingPerformanceLogger.A0s(str, s);
        }
    }
}
