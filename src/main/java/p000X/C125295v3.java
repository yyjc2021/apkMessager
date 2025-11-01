package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.HashMultimap;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.5v3 */
/* loaded from: classes4.dex */
public final class C125295v3 {
    public ThreadKey A00;
    public String A01;
    public String A02;
    public final C273418w A04;
    public final C273418w A07;
    public final C125305v4 A0A;
    public final C4G6 A0B;
    public final Map A0C;
    public final ConcurrentMap A0D;
    public final AtomicBoolean A0E;
    public final C125305v4 A0F;
    public final C273418w A09 = C273318u.A00(65552);
    public final C273418w A08 = C273518x.A00(16398);
    public final C273418w A06 = C273318u.A00(16416);
    public final C273418w A05 = C273318u.A00(68415);
    public final C273418w A03 = C273518x.A00(16424);

    public C125295v3() {
        C273418w c273418wA00 = C273518x.A00(131160);
        this.A04 = c273418wA00;
        this.A07 = C273518x.A00(82346);
        this.A01 = "";
        this.A02 = "";
        this.A0A = new C125305v4((InterfaceC17960lN) c273418wA00.A00.get());
        this.A0F = new C125305v4((InterfaceC17960lN) this.A04.A00.get());
        this.A0E = new AtomicBoolean(false);
        this.A0B = new HashMultimap();
        this.A0C = new HashMap();
        this.A0D = new ConcurrentHashMap();
    }

    public static final void A00(FbUserSession fbUserSession, final C125295v3 c125295v3, final int i, final int i2, final long j) {
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 66587);
        MailboxCallback mailboxCallback = new MailboxCallback(c125295v3) { // from class: X.2xZ
            public final /* synthetic */ C125295v3 A03;

            {
                this.A03 = c125295v3;
            }

            @Override // com.facebook.msys.mca.MailboxCallback
            public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
                Boolean bool = (Boolean) obj;
                if (!bool.booleanValue()) {
                    C18960nH.A0N("ThreadPresenceManager", "Failed to report thread co presence for %d, %d, %d", C18O.A1a(Integer.valueOf(i), Long.valueOf(j), i2));
                }
                C65352xc c65352xc = (C65352xc) C273418w.A0D(this.A03.A07);
                C05A.A0D(C18N.A17(TraceFieldType.Protocol, "UPI"), C18N.A17("is_post_success", bool));
                c65352xc.A00();
            }
        };
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        mailboxFutureImpl.D4A(mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new S1U(i, i2, 0, j, mailboxFeature, mailboxFutureImpl))) {
            return;
        }
        mailboxFutureImpl.cancel(false);
    }

    public static /* synthetic */ void A01(FbUserSession fbUserSession, C125295v3 c125295v3, String str, String str2, int i) {
        C7Xh c7Xh;
        boolean z;
        C201659hZ c201659hZ = new C201659hZ();
        c201659hZ.A00 = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C18O.A1N(str2, 2, FbInjector.A00());
        String strA0Z = AbstractC10760Rg.A0Z(ConstantsKt.CAMERA_ID_FRONT, ConstantsKt.CAMERA_ID_FRONT);
        synchronized (c125295v3) {
            ConcurrentMap concurrentMap = c125295v3.A0D;
            c7Xh = (C7Xh) concurrentMap.get(str);
            if (c7Xh == null) {
                c7Xh = new C7Xh();
                C7Xh c7Xh2 = (C7Xh) concurrentMap.putIfAbsent(str, c7Xh);
                if (c7Xh2 != null) {
                    c7Xh = c7Xh2;
                }
            }
        }
        ((InterfaceC17960lN) C273418w.A0D(c125295v3.A04)).now();
        int i2 = i & 3;
        if (!c7Xh.A00.containsKey(strA0Z) || c7Xh.A00.get(strA0Z) == null) {
            z = false;
        } else {
            Object obj = c7Xh.A00.get(strA0Z);
            C24750yX.A0F(obj);
            z = ((C7PX) obj).A00;
        }
        if (i2 == 0) {
            if (c7Xh.A00.containsKey(strA0Z)) {
                c7Xh.A00.remove(strA0Z);
            }
        } else if (i2 == 1) {
            boolean zContainsKey = c7Xh.A00.containsKey(strA0Z);
            ConcurrentMap concurrentMap2 = c7Xh.A00;
            if (zContainsKey) {
                C7PX c7px = new C7PX();
                c7px.A00 = true;
                concurrentMap2.replace(strA0Z, c7px);
            } else {
                C7PX c7px2 = new C7PX();
                c7px2.A00 = true;
                concurrentMap2.putIfAbsent(strA0Z, c7px2);
            }
            if (str != null && str.equals(c125295v3.A01) && !z) {
                c125295v3.A03(fbUserSession, c125295v3.A00, str, 2);
            }
        }
        C273418w.A0E(c125295v3.A08).execute(new AVE(fbUserSession, c201659hZ, c125295v3, str, str2));
    }

    public static final boolean A02(FbUserSession fbUserSession, C125295v3 c125295v3) {
        if (!((C182888j7) c125295v3.A05.A00.get()).A00(fbUserSession)) {
            return true;
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession2 = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36311736579592013L) || ((Boolean) AbstractC272018e.A05(16675)).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0006  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void A03(FbUserSession fbUserSession, ThreadKey threadKey, String str, int i) {
        long j;
        if (str != null) {
            j = str.length() != 0 ? Long.parseLong(str) : 0L;
        }
        if (!A02(fbUserSession, this) && this.A0E.get() && j > 0) {
            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
            if (fbUserSessionImpl.A04 || !AbstractC18140lj.A0c(fbUserSessionImpl.A00, str, true)) {
                if (i == 1) {
                    C125305v4 c125305v4 = this.A0A;
                    if (c125305v4.A00 <= -1 || c125305v4.A01.now() - c125305v4.A00 >= LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT || !C24750yX.areEqual(str, this.A01)) {
                        this.A00 = threadKey;
                        if (str == null) {
                            C24750yX.A0F(str);
                        }
                        this.A01 = str;
                        c125305v4.A00 = ((InterfaceC17960lN) this.A04.A00.get()).now();
                        this.A0F.A00 = -1L;
                        this.A02 = "";
                    }
                } else if (i == 0) {
                    C125305v4 c125305v42 = this.A0A;
                    if (c125305v42.A00 > -1) {
                        C125305v4 c125305v43 = this.A0F;
                        if (c125305v43.A00 <= -1 || !C24750yX.areEqual(str, this.A02) || (c125305v43.A00 > -1 && c125305v43.A01.now() - c125305v43.A00 >= LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT)) {
                            c125305v43.A00 = c125305v42.A00;
                            this.A02 = this.A01;
                            c125305v42.A00 = -1L;
                            this.A00 = null;
                            this.A01 = "";
                        }
                    }
                }
            }
        }
    }

    public final void A04(FbUserSession fbUserSession, C205869pf c205869pf, String str) {
        C24750yX.A0G(c205869pf, 3);
        C4G6 c4g6 = this.A0B;
        if (c4g6.AWR(str).isEmpty() && !A02(fbUserSession, this)) {
            C273418w.A07(this.A03).A01();
            c4g6.CoB(str);
            c4g6.Cjv(str, c205869pf);
            this.A0C.put(str, AnonymousClass001.A0x());
            return;
        }
        C65352xc c65352xc = (C65352xc) C273418w.A0D(this.A07);
        C03R c03rA17 = C18N.A17("activeStatus", Boolean.valueOf(((C182888j7) C273418w.A0D(this.A05)).A00(fbUserSession)));
        C1BN.A09();
        C05A.A0D(c03rA17, C18N.A17("isThreadPresenceEnabled", C18P.A0b(C1CO.A08(), 36311736579592013L)), C18N.A17("isUpiThreadPresenceEnabled", true), C18N.A17("threadHasListener", Boolean.valueOf(!c4g6.AWR(str).isEmpty())));
        c65352xc.A00();
    }

    public synchronized boolean A05(String str) {
        boolean z;
        C7Xh c7Xh;
        z = false;
        if (str != null) {
            FbUserSession fbUserSession = C19p.A07;
            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) C1BN.A06((InterfaceC90234Iy) this.A09.A00.get());
            if ((fbUserSessionImpl.A04 || !fbUserSessionImpl.A00.equalsIgnoreCase(str)) && (c7Xh = (C7Xh) this.A0D.get(str)) != null) {
                if (c7Xh.A00.size() > 0) {
                    z = true;
                }
            }
        }
        return z;
    }
}
