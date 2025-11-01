package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.renderer.components.layoutmanager.ThreadMessageListLayoutManager;
import redex.C$StoreFenceHelper;

/* renamed from: X.R4w, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54415R4w implements C4FC {
    public int A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    @Override // p000X.C4FC
    public C44141wo AKn(Context context, int i, boolean z, boolean z2) {
        C24750yX.A0G(context, 0);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        boolean z3 = this.A01;
        boolean z4 = this.A02;
        int i2 = this.A00;
        boolean z5 = this.A03;
        C24750yX.A0G(fbUserSessionA08, 1);
        ThreadMessageListLayoutManager threadMessageListLayoutManager = new ThreadMessageListLayoutManager(context, 1, true);
        threadMessageListLayoutManager.A02 = fbUserSessionA08;
        threadMessageListLayoutManager.A07 = z5;
        threadMessageListLayoutManager.A04 = new C135906Yv(context, threadMessageListLayoutManager, i2, false);
        C52656Pr4 c52656Pr4 = new C52656Pr4();
        c52656Pr4.A00 = threadMessageListLayoutManager;
        c52656Pr4.A02 = z3;
        c52656Pr4.A03 = z4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        threadMessageListLayoutManager.A03 = c52656Pr4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C44141wo(threadMessageListLayoutManager);
    }
}
