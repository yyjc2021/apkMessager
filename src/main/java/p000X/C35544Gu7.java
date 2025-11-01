package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Gu7, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35544Gu7 implements InterfaceC165357np {
    public MessageDeepLinkInfo A00;
    public boolean A01;
    public ThreadKey A03;
    public String A04;
    public boolean A05;
    public final Context A06;
    public final FbUserSession A07;
    public final C273418w A09;
    public final C273418w A0A;
    public final C0K4 A0B = AnonymousClass016.A00(C0RG.A0C, new C22443Alj(this, 11));
    public final C273418w A08 = AbstractC165607oQ.A0O();
    public int A02 = -1;

    public C35544Gu7(FbUserSession fbUserSession, Context context) {
        this.A06 = context;
        this.A07 = fbUserSession;
        this.A0A = C273318u.A01(context, 100192);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 99856);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C35544Gu7 c35544Gu7, String str, boolean z) {
        Long lValueOf;
        ImmutableList immutableList;
        MessageDeepLinkInfo messageDeepLinkInfo;
        ThreadKey threadKey = c35544Gu7.A03;
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        int i = c35544Gu7.A02;
        if (i < 20) {
            i = -1;
        }
        C02M.A05("ThreadViewFragment.refreshDataInternal", -1191890485);
        String str2 = null;
        try {
            if (i != -1) {
                MessageDeepLinkInfo messageDeepLinkInfo2 = c35544Gu7.A00;
                if (messageDeepLinkInfo2 != null) {
                    long j = messageDeepLinkInfo2.A01;
                    if (j < 0 || j <= 10000000000L || j >= 10000000000000L) {
                        j = -1;
                    }
                    lValueOf = Long.valueOf(j);
                    immutableList = null;
                }
                C02M.A00(-315300396);
            }
            if (ThreadKey.A0t(threadKey)) {
                try {
                    C0M4 c0m4 = c35544Gu7.A09.A00;
                    if (((GKE) c0m4.get()).A04.containsKey(threadKey)) {
                        immutableList = GKE.A01(threadKey, (GKE) c0m4.get()).A01;
                        lValueOf = null;
                        i = 0;
                    }
                } catch (C79293mL e) {
                    C273418w.A06(c35544Gu7.A08).softReport("SyncPrimaryDataSource", AnonymousClass001.A0Z(threadKey, "PendingThreadsManager doesn't have pending thread key: ", AnonymousClass001.A0k()), e);
                }
                C02M.A00(-315300396);
            }
            MessageDeepLinkInfo messageDeepLinkInfo3 = c35544Gu7.A00;
            if (messageDeepLinkInfo3 != null) {
                long j2 = messageDeepLinkInfo3.A01;
                if (j2 < 0 || j2 <= 10000000000L || j2 >= 10000000000000L) {
                    j2 = -1;
                }
                lValueOf = Long.valueOf(j2);
                immutableList = null;
                i = 20;
            }
            C02M.A00(-315300396);
            CallerContext callerContextA0D = CallerContext.A0D("SyncPrimaryDataSource", str);
            if (immutableList != null) {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            if (!ThreadKey.A0t(threadKey) && lValueOf != null && lValueOf.longValue() == -1 && (messageDeepLinkInfo = c35544Gu7.A00) != null) {
                str2 = messageDeepLinkInfo.A04;
            }
            String str3 = c35544Gu7.A04;
            G5r g5r = new G5r();
            g5r.A05 = FKI.THREAD_VIEW;
            g5r.A02 = c35544Gu7.A07;
            g5r.A04 = threadKey;
            g5r.A03 = callerContextA0D;
            g5r.A08 = str3;
            if (immutableList != null) {
                g5r.A06 = immutableList;
            } else {
                if (lValueOf != null) {
                    g5r.A01 = lValueOf.longValue();
                }
                g5r.A00 = i;
                g5r.A09 = boolValueOf != null ? boolValueOf.booleanValue() : false;
                g5r.A07 = str2;
            }
            ((EGW) C18N.A0q(c35544Gu7.A0B)).A0K(new GKV(g5r));
            C02M.A00(-315300396);
        } catch (Throwable th) {
            C02M.A00(-602382266);
            throw th;
        }
    }

    private final void A01(String str, String str2, int i, boolean z) {
        G5r g5r = new G5r();
        g5r.A05 = FKI.MORE_MESSAGES;
        ThreadKey threadKey = this.A03;
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        g5r.A04 = threadKey;
        g5r.A0B = true;
        g5r.A00 = i;
        g5r.A03 = CallerContext.A0D("SyncPrimaryDataSource", str);
        g5r.A07 = str2;
        g5r.A08 = this.A04;
        g5r.A0A = z;
        ((EGW) C18N.A0q(this.A0B)).A0K(new GKV(g5r));
    }

    @Override // p000X.InterfaceC164797mm
    public void ANO(MessageDeepLinkInfo messageDeepLinkInfo, String str, boolean z) {
        this.A00 = messageDeepLinkInfo;
        A01(str, messageDeepLinkInfo.A04, 20, z);
    }

    @Override // p000X.InterfaceC164797mm
    public void BeK(String str) {
        A01(str, null, 20, true);
    }

    @Override // p000X.InterfaceC164797mm
    public void BeL(String str) {
        BeM(str, 20);
    }

    @Override // p000X.InterfaceC164797mm
    public void BeM(String str, int i) {
        A01(str, null, i, false);
    }

    @Override // p000X.InterfaceC164797mm
    public /* synthetic */ void CZl(FbUserSession fbUserSession) {
    }

    @Override // p000X.InterfaceC164797mm
    public /* synthetic */ void Ca7(FbUserSession fbUserSession) {
    }

    @Override // p000X.InterfaceC165357np
    public void D41(int i) {
        this.A02 = i;
    }

    @Override // p000X.InterfaceC165357np
    public void DDy(FbUserSession fbUserSession, ThreadKey threadKey, C180658ec c180658ec, MessageDeepLinkInfo messageDeepLinkInfo, String str) {
        ThreadKey threadKey2 = this.A03;
        if (threadKey2 != null && !threadKey2.equals(threadKey)) {
            throw C18N.A0k();
        }
        this.A03 = threadKey;
        this.A00 = messageDeepLinkInfo;
        this.A04 = str;
        ((EGW) C18N.A0q(this.A0B)).A04 = new EGY(this, c180658ec, 5);
        C0M4 c0m4 = this.A0A.A00;
        ((C32810FcV) c0m4.get()).A06 = new H06(this);
        this.A05 = true;
        this.A01 = false;
        C32810FcV c32810FcV = (C32810FcV) c0m4.get();
        c32810FcV.A05 = threadKey;
        c32810FcV.A07 = ThreadKey.A0R(threadKey);
        ((C32810FcV) c0m4.get()).A00.Cm1();
        A00(this, AbstractC93724aA.A00(1645), false);
    }

    @Override // p000X.InterfaceC164797mm
    public void DH9(String str) {
        if (this.A00 != null) {
            this.A00 = null;
            if (this.A05) {
                ((EGW) C18N.A0q(this.A0B)).AEA();
                A00(this, str, true);
            }
        }
    }

    @Override // p000X.InterfaceC165357np
    public void DHF(FbUserSession fbUserSession) {
        this.A04 = null;
        this.A05 = false;
        this.A01 = false;
        ((C32810FcV) C273418w.A0D(this.A0A)).A00.DGl();
        ((EGW) C18N.A0q(this.A0B)).AEA();
    }
}
