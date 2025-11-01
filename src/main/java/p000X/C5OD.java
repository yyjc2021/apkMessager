package p000X;

import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5OD, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5OD extends C7M2 implements InterfaceC165477o2 {
    public static final AnonymousClass289 A0I;
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public ThreadKey A0A;
    public C141526ji A0B;
    public C141496jf A0C;
    public C4GU A0D;
    public AnonymousClass289 A0E;
    public boolean A0F;
    public boolean A0G;
    public volatile boolean A0H;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A0I = new AnonymousClass289(InterfaceC161587hM.class, "ProactiveWarningOpenMessagingDataSource");
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.5OD) */
    @NeverInline
    public static final synchronized void A00(C5OD c5od) {
        synchronized (c5od) {
            C190288xi c190288xi = (C190288xi) c5od.A07.A00.get();
            if (c190288xi.A00 != null) {
                c190288xi.A00();
            }
        }
    }

    public static final boolean A01(C5OD c5od, ThreadKey threadKey) {
        C118945is c118945is = (C118945is) C273418w.A0D(c5od.A08);
        String strA14 = AbstractC93734aB.A14(threadKey);
        FbUserSession fbUserSession = c5od.A00;
        return c118945is.A01(fbUserSession, strA14, 0) || ((C118945is) C273418w.A0D(c5od.A08)).A01(fbUserSession, AbstractC93734aB.A14(threadKey), 1);
    }

    @Override // p000X.InterfaceC165477o2
    public AnonymousClass289 Auy() {
        return this.A0E;
    }

    @Override // p000X.InterfaceC163107ju
    public void CrH(int i) {
        if (i != 1) {
            C5Rw.A01(C2BG.A00, CallerContext.A0B("OpFetchThreadSummary"), (C5Rw) C273418w.A0D(this.A06), this.A0A, true, false).A02(new C21182ABm(this, 0));
        }
    }
}
