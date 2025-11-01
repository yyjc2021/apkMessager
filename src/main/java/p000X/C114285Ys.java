package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.5Ys */
/* loaded from: classes4.dex */
public final class C114285Ys {
    public final FbUserSession A00;
    public final C0M4 A01 = new C271818c(16424);
    public final C0M4 A02 = new C271818c(67424);
    public final C0M4 A03 = new C271918d(67495);
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C114295Yt A08;

    public C114285Ys(FbUserSession fbUserSession) {
        this.A06 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 66827);
        Integer num = C1C7.A00;
        this.A04 = new C29931Lm(fbUserSession, 68027);
        this.A00 = fbUserSession;
        this.A05 = new C29931Lm(fbUserSession, 69180);
        this.A07 = new C29931Lm(fbUserSession, 66825);
        this.A08 = new C114295Yt(fbUserSession);
    }

    public static SettableFuture A00(ThreadKey threadKey, C114285Ys c114285Ys, String str, boolean z) {
        int iA00 = C5SD.A00(threadKey);
        C37771kB c37771kB = (C37771kB) C1C7.A04(c114285Ys.A00, 98354);
        Executor executor = (Executor) AbstractC272018e.A05(16441);
        SettableFuture settableFuture = new SettableFuture();
        C1070751e c1070751eA01 = c37771kB.A01(0, null, String.valueOf(threadKey.A0x()), str, iA00, 0, 0, threadKey.A0x(), false, false, false, z, true, false, true, false);
        c1070751eA01.Cwv(executor);
        c1070751eA01.D4A(new C94G(iA00, 0, threadKey, c114285Ys, settableFuture, executor));
        return settableFuture;
    }

    public SettableFuture A01(int i, boolean z) {
        Executor executor = (Executor) C272118f.A01(16414);
        final SettableFuture settableFuture = new SettableFuture();
        this.A08.A00(new InterfaceC21957AdG() { // from class: X.2wq
            @Override // p000X.InterfaceC21957AdG
            public final void CQR(List list) {
                SettableFuture settableFuture2 = settableFuture;
                if (list == null) {
                    settableFuture2.set(ImmutableList.m410of());
                    return;
                }
                try {
                    settableFuture2.set(ImmutableList.copyOf((Collection) list));
                } catch (Exception e) {
                    settableFuture2.setException(e);
                }
            }
        }, null, null, EnumC28011By.A0M.dbName, null, null, executor, i, true, true, z, false, false, false, false, false, false, false);
        return settableFuture;
    }
}
