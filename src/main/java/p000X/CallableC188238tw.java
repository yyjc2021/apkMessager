package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.concurrent.Callable;

/* renamed from: X.8tw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class CallableC188238tw implements Callable {

    /* renamed from: $t */
    public final int f557$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public CallableC188238tw(int i, Object obj, Object obj2, Object obj3) {
        this.f557$t = i;
        this.A02 = obj2;
        this.A01 = obj;
        this.A00 = obj3;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        switch (this.f557$t) {
            case 0:
                return C6UY.A00((FbUserSession) this.A00, (C6UY) this.A02, (C1521379v) this.A01);
            case 1:
                return C1O9.A02((FbUserSession) this.A02).A06(C84793wt.A00(((AbstractC91064Mx) ((AB1) this.A00).ACR()).A03()));
            case 2:
                C207339sj c207339sj = (C207339sj) C273418w.A0D(((C96H) this.A02).A02);
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
                List list = (List) this.A01;
                C24750yX.A0G(list, 1);
                SettableFuture settableFutureA0f = C18N.A0f();
                if (list.isEmpty()) {
                    settableFutureA0f.set(new BTM(C18P.A0i(), "Skipped", "Null input", C17700kr.A00, 3));
                } else {
                    String strA0w = C18N.A0w(list, 0);
                    String str = (String) AbstractC12100Xa.A0a(list, 1);
                    if (c207339sj.A00 == 0) {
                        C20050pB.loadLibrary("dynamic_pytorch_impl", 16);
                        C20050pB.loadLibrary("torch-code-gen", 16);
                        C20050pB.loadLibrary("pytorch_jni_lite", 16);
                        c207339sj.A00 = 1;
                    }
                    ListenableFuture listenableFutureA00 = ((C123945sU) C1C7.A05(anonymousClass473, 131871)).A00();
                    C273418w.A0J(c207339sj.A01, new C49927O4m(c207339sj, settableFutureA0f, strA0w, str, 1), listenableFutureA00);
                }
                return settableFutureA0f.get();
            default:
                C22491AmV c22491AmV = (C22491AmV) C273418w.A0D(((C8BU) this.A02).A00);
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                ImmutableList immutableListA00 = c22491AmV.A00(fbUserSession, (ImmutableList) this.A01);
                AnonymousClass922 anonymousClass922 = (AnonymousClass922) AbstractC29061Hl.A06(fbUserSession, 66389);
                synchronized (anonymousClass922) {
                    C4GG it = immutableListA00.reverse().iterator();
                    while (it.hasNext()) {
                        User user = (User) it.next();
                        if (user == null) {
                            Preconditions.checkNotNull(user);
                            throw C0RU.createAndThrow();
                        }
                        anonymousClass922.A01.Cju(user.A0n, user);
                        break;
                    }
                }
                ((C48332Ba) AbstractC29061Hl.A06(fbUserSession, 65744)).A03(immutableListA00);
                return immutableListA00;
        }
    }
}
