package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.D3f, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27770D3f {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public List A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public Function1 A0A;
    public C08Q A0B;
    public boolean A0C;
    public boolean A0D;

    public static final void A00(C27770D3f c27770D3f) {
        Function0 function0;
        if (!c27770D3f.A0C || c27770D3f.A0D) {
            return;
        }
        int i = c27770D3f.A00 + 1;
        if (i < c27770D3f.A06.size()) {
            A01(c27770D3f, i);
            return;
        }
        AbstractC272018e.A05(68418);
        if (!C18N.A1X(C1CO.A0A(c27770D3f.A02), 36320077411008511L) || (function0 = c27770D3f.A07) == null) {
            return;
        }
        function0.invoke();
    }

    public static final void A01(C27770D3f c27770D3f, int i) {
        if (i < 0 || i >= c27770D3f.A06.size() || c27770D3f.A0D) {
            return;
        }
        c27770D3f.A0D = true;
        NoteWithUserInfo noteWithUserInfo = (NoteWithUserInfo) c27770D3f.A06.get(i);
        User user = noteWithUserInfo.A01;
        SettableFuture settableFutureA0f = C18N.A0f();
        SettableFuture settableFutureA04 = ((C112695Px) C273418w.A0D(c27770D3f.A04)).A04(c27770D3f.A02, user, false);
        C273418w.A0J(c27770D3f.A03, new C28520DcA(12, settableFutureA0f, c27770D3f, user), settableFutureA04);
        C273418w.A0J(c27770D3f.A03, new H8L(i, 5, c27770D3f, noteWithUserInfo), settableFutureA0f);
    }
}
