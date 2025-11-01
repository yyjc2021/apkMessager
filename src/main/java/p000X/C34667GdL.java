package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ExecutionException;

/* renamed from: X.GdL */
/* loaded from: classes7.dex */
public final class C34667GdL implements CallerContextable {
    public static final String __redex_internal_original_name = "ThreadKeyUtil";
    public C1XD A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;

    public static ListenableFuture A00(ThreadKey threadKey) {
        C113085Ry c113085RyA02 = ((C5Rw) AbstractC93744aC.A0b(99300)).A02(threadKey);
        c113085RyA02.A02 = true;
        c113085RyA02.A01 = CallerContext.A06(C34667GdL.class);
        return c113085RyA02.A00();
    }

    @Deprecated
    public ThreadKey A01(Context context, String str, boolean z, boolean z2) {
        try {
            return (ThreadKey) A03(context, str, z2, z).get();
        } catch (InterruptedException | ExecutionException e) {
            C18960nH.A0R(__redex_internal_original_name, e, "Unable to generate key from thread.");
            return null;
        }
    }

    public SettableFuture A02(Context context, String str) {
        SettableFuture settableFutureA0f = C18N.A0f();
        User userA0i = AbstractC22355AkG.A0i(AbstractC22352AkD.A0g(), str);
        FbUserSession fbUserSession = this.A01;
        C112705Py c112705Py = (C112705Py) C1C7.A04(fbUserSession, 82990);
        C112695Px c112695Px = (C112695Px) AbstractC272018e.A07(context, 82912);
        C4H6 c4h6A00 = c112705Py.A00(userA0i, false);
        SettableFuture settableFutureA04 = c112695Px.A04(fbUserSession, userA0i, false);
        C31041Qx c31041Qx = new C31041Qx(ImmutableList.copyOf(new ListenableFuture[]{c4h6A00, settableFutureA04}), true);
        HGI hgi = new HGI(14, c4h6A00, settableFutureA04, c112695Px);
        C1E5 c1e5 = C1E5.A01;
        C1E6.A0E(new EJ7(this, settableFutureA0f, str, 9), c31041Qx.A01(hgi, c1e5), c1e5);
        return settableFutureA0f;
    }

    public SettableFuture A03(Context context, final String str, boolean z, boolean z2) throws NumberFormatException {
        ThreadKey threadKeyA0A;
        final SettableFuture settableFutureA0f = C18N.A0f();
        if (!z2) {
            final C112695Px c112695Px = (C112695Px) AbstractC272018e.A07(context, 82912);
            ((C2BR) AbstractC272018e.A07(context, 66826)).A00(context, this.A01, C18N.A0a(str)).A02(new InterfaceC75793dd() { // from class: X.GkH
                @Override // p000X.InterfaceC75793dd
                public final void CQL(User user) {
                    C34667GdL c34667GdL = this;
                    String str2 = str;
                    C112695Px c112695Px2 = c112695Px;
                    SettableFuture settableFuture = settableFutureA0f;
                    if (user == null) {
                        C18960nH.A0F(C34667GdL.__redex_internal_original_name, "Failed to fetch user object, building from threadId");
                        user = AbstractC22355AkG.A0i(AbstractC22352AkD.A0g(), str2);
                    }
                    C1E6.A0D(ED8.A00(settableFuture, c34667GdL, 62), c112695Px2.A04(c34667GdL.A01, user, false));
                }
            });
            return settableFutureA0f;
        }
        try {
            long j = Long.parseLong(str);
            if (z) {
                C5Q4 c5q4 = (C5Q4) C1C7.A04(this.A01, 68027);
                threadKeyA0A = ThreadKey.A01(j);
                if (!C18N.A1X(C1CO.A08(), 2342155866781194206L)) {
                    try {
                        if (c5q4.A06(threadKeyA0A) == null) {
                            threadKeyA0A = null;
                        }
                    } catch (IllegalArgumentException e) {
                        C18960nH.A0N(__redex_internal_original_name, "ThreadKey %s does not exist to get data from", threadKeyA0A, e);
                        threadKeyA0A = null;
                    }
                }
            } else {
                threadKeyA0A = ThreadKey.A0A(j);
            }
        } catch (NumberFormatException e2) {
            C18960nH.A0H(__redex_internal_original_name, "Unable to generate key from threadId input", e2);
            threadKeyA0A = null;
        }
        settableFutureA0f.set(threadKeyA0A);
        return settableFutureA0f;
    }
}
