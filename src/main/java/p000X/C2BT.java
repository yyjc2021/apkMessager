package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2BT */
/* loaded from: classes2.dex */
public final class C2BT {
    public Lifecycle A00;
    public InterfaceC75783dc A01;
    public final Context A02;
    public final FbUserSession A03;
    public final C0M4 A04;
    public final C2BU A05;
    public final C2BS A06;
    public final UserKey A07;

    public /* synthetic */ C2BT(Context context, FbUserSession fbUserSession, C0M4 c0m4, C2BS c2bs, UserKey userKey) {
        C2BU c2bu = (C2BU) C272118f.A01(67386);
        C2BG c2bg = C2BG.A00;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        C24750yX.A0G(c2bs, 3);
        C24750yX.A0G(c0m4, 4);
        C24750yX.A0G(c2bu, 5);
        C24750yX.A0G(c2bg, 8);
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A06 = c2bs;
        this.A04 = c0m4;
        this.A05 = c2bu;
        this.A07 = userKey;
        this.A01 = null;
        this.A00 = c2bg;
    }

    public final C48402Bh A00() {
        FbUserSession fbUserSession = this.A03;
        UserKey userKey = this.A07;
        InterfaceC75783dc interfaceC75783dc = this.A01;
        Lifecycle lifecycle = this.A00;
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) userKey);
        if (interfaceC75783dc == null) {
            interfaceC75783dc = (InterfaceC75783dc) C1C7.A01(null, null, fbUserSession, 66232);
        }
        if (immutableListM411of == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        ListenableFuture listenableFutureA02 = C2AA.A02(new C62552sP((Function1) new C48362Bd(), 4), interfaceC75783dc.ATJ(immutableListM411of), C26G.A01);
        if (!lifecycle.equals(C2BG.A00)) {
            listenableFutureA02 = AbstractC33076FjY.A00(lifecycle, listenableFutureA02);
        }
        return AbstractC48372Be.A00(this.A04, listenableFutureA02, "OpFetchUserByKey failed", "OpFetchUserByKey failed", new C63642uP(this.A05));
    }

    public final void A01(final C4Bx c4Bx) {
        C2BV c2bv = new Executor() { // from class: X.2BV
            public C2BV() {
            }

            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                if (runnable != null) {
                    Looper mainLooper = Looper.getMainLooper();
                    if (C24750yX.areEqual(mainLooper.getThread(), Thread.currentThread())) {
                        runnable.run();
                    } else {
                        new Handler(mainLooper).post(new Runnable() { // from class: X.2ji
                            public static final String __redex_internal_original_name = "OpFetchUserByKeyBuilder$callback$executor$1$execute$lambda$1$$inlined$onMainThread$1";
                            public final /* synthetic */ Runnable A00;

                            public RunnableC58492ji(Runnable runnable2) {
                                runnable = runnable2;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                runnable.run();
                            }
                        });
                    }
                }
            }
        };
        C4E6 c4e6A03 = C4E6.A03(A00());
        C24750yX.A0C(c4e6A03);
        C1E6.A0E(new C4LW() { // from class: X.3kz
            @Override // p000X.C4LW
            public void onFailure(Throwable th) {
                C24750yX.A0G(th, 0);
                c4Bx.onFailure(th);
            }

            @Override // p000X.C4LW
            public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                User user = (User) obj;
                if (user == null) {
                    c4Bx.onFailure(AnonymousClass001.A0T(AbstractC56223RyW.A00(92)));
                } else {
                    c4Bx.CY1(user);
                }
            }
        }, c4e6A03, c2bv);
    }

    public final void A02(InterfaceC75793dd interfaceC75793dd) {
        C4E6 c4e6A03 = C4E6.A03(A00());
        C24750yX.A0C(c4e6A03);
        C1E6.A0E(new C62932t1(interfaceC75793dd, this, 1), c4e6A03, C26G.A01);
    }
}
