package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.DbQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28475DbQ implements HOZ {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ ThreadKey A03;

    public C28475DbQ(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A03 = threadKey;
        this.A01 = c0x0;
        this.A00 = context;
        this.A02 = fbUserSession;
    }

    @Override // p000X.HOZ
    public final void onClick(View view) {
        C24750yX.A0G(view, 0);
        C27834D8r c27834D8r = (C27834D8r) C272118f.A01(69309);
        ThreadKey threadKey = this.A03;
        C27834D8r.A01(EnumC26019CNt.THREAD_INFO, threadKey, c27834D8r, null, null);
        C0X0 c0x0 = this.A01;
        Activity activity = c0x0.A05.A00;
        if (activity != null) {
            Context context = this.A00;
            FbUserSession fbUserSession = this.A02;
            ((C143036mS) C273418w.A0D(C273318u.A01(context, 82658))).A0M(context, c0x0, C2ON.A0s, threadKey, new C22534AnD(6, activity, context, threadKey, view, fbUserSession), Dp5.A00);
        }
    }
}
