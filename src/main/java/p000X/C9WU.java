package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Future;

/* renamed from: X.9WU */
/* loaded from: classes5.dex */
public final class C9WU extends C7M2 implements InterfaceC165477o2 {
    public static final AnonymousClass289 A0H;
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public AK4 A06;
    public C26766CjD A07;
    public ThreadKey A08;
    public EnumC28021Bz A09;
    public InterfaceC22035AeX A0A;
    public AnonymousClass289 A0B;
    public HeterogeneousMap A0C;
    public MailboxThreadSourceKey A0D;
    public Long A0E;
    public Future A0F;
    public C0K4 A0G;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A0H = new AnonymousClass289(InterfaceC161587hM.class, "MessengerCommunitiesCCDeprecationBannerDataSource");
    }

    public static final void A00(C9WU c9wu) {
        c9wu.A09(null);
        Long l = c9wu.A0E;
        if (l != null) {
            long jLongValue = l.longValue();
            AbstractC272018e.A05(69485);
            Context context = c9wu.A00;
            FbUserSession fbUserSession = c9wu.A01;
            AbstractC93754aD.A1K(context, fbUserSession);
            C209749yV.A00(fbUserSession, "THREAD_VIEW", jLongValue);
        }
    }

    public static final void A01(C9WU c9wu, Long l, boolean z) {
        SettableFuture settableFutureA00;
        if (l == null || c9wu.A09 != EnumC28021Bz.A0c) {
            settableFutureA00 = null;
            c9wu.A09(null);
            Future future = c9wu.A0F;
            if (future != null) {
                future.cancel(true);
            }
        } else {
            Future future2 = c9wu.A0F;
            boolean zA1S = AnonymousClass001.A1S(future2);
            if (z && zA1S) {
                return;
            }
            long jLongValue = l.longValue();
            if (future2 != null) {
                future2.cancel(true);
            }
            c9wu.A0F = null;
            settableFutureA00 = ((C208319ul) C273418w.A0D(c9wu.A05)).A00(c9wu.A00, c9wu.A01, new C21171ABb(c9wu), jLongValue);
        }
        c9wu.A0F = settableFutureA00;
    }

    @Override // p000X.AnonymousClass794
    public void A0A() {
        ((InterfaceC163977lN) this.A0G.getValue()).A6p(this.A06);
        C206769rK c206769rK = (C206769rK) C273418w.A0D(this.A04);
        ThreadKey threadKey = this.A08;
        C26766CjD c26766CjD = this.A07;
        C24750yX.A0I(threadKey, c26766CjD);
        c206769rK.A01 = threadKey;
        c206769rK.A00 = c26766CjD;
    }

    @Override // p000X.AnonymousClass794
    public void A0B() {
        ((InterfaceC163977lN) this.A0G.getValue()).Cp8(this.A06);
        C206769rK c206769rK = (C206769rK) C273418w.A0D(this.A04);
        c206769rK.A01 = null;
        c206769rK.A00 = null;
        Future future = this.A0F;
        if (future != null) {
            future.cancel(true);
        }
        this.A0F = null;
    }

    @Override // p000X.InterfaceC165477o2
    public AnonymousClass289 Auy() {
        return this.A0B;
    }

    @Override // p000X.InterfaceC163107ju
    public void CrH(int i) {
        if (i != 1) {
            ((InterfaceC163107ju) this.A0G.getValue()).CrH(i);
        }
    }
}
