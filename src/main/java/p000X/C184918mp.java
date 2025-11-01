package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8mp */
/* loaded from: classes5.dex */
public final class C184918mp {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;

    @NeverInline
    public C184918mp(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 68027);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 66407);
        this.A03 = C273318u.A00(83142);
    }

    @NeverInline
    public C2AC A00(long j) {
        SettableFuture settableFuture = new SettableFuture();
        ((C131266Fs) this.A02.A00.get()).A01(new C187358rd(settableFuture, 30), j);
        return C2AA.A00(new InterfaceC878647k() { // from class: X.939
            @Override // p000X.InterfaceC878647k
            public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) {
                Number number = (Number) obj;
                return C1E6.A09(number == null ? null : ThreadKey.A01(number.longValue()));
            }
        }, settableFuture, C1E5.A01);
    }

    @NeverInline
    public C2AC A01(long j) {
        SettableFuture settableFuture = new SettableFuture();
        ((C131266Fs) this.A02.A00.get()).A01(new C187358rd(settableFuture, 30), j);
        return C2AA.A00(new InterfaceC878647k() { // from class: X.91E
            @Override // p000X.InterfaceC878647k
            public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) {
                Number number = (Number) obj;
                return C1E6.A09(number == null ? null : ThreadKey.A02(number.longValue()));
            }
        }, settableFuture, C1E5.A01);
    }
}
