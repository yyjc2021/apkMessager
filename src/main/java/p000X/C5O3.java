package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.5O3, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5O3 extends AnonymousClass794 implements InterfaceC165477o2 {
    public boolean A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C171117yn A05;
    public final C171067yi A06;
    public final ThreadKey A07;
    public final C4GU A08;
    public final C28051Cd A09;
    public final C28051Cd A0A;
    public final Context A0B;
    public final AnonymousClass289 A0C;

    public C5O3(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A0B = context;
        this.A01 = fbUserSession;
        this.A07 = threadKey;
        this.A02 = C273318u.A01(context, 147655);
        this.A03 = C273518x.A00(65663);
        this.A04 = C273318u.A01(context, 16689);
        this.A02.A00.get();
        this.A06 = new C171067yi(context, fbUserSession, threadKey);
        this.A08 = new C1920593i(this, 1);
        this.A05 = new C171117yn(this);
        C28051Cd c28051Cd = C1DM.A4D;
        this.A0A = C5S3.A07(threadKey);
        this.A09 = C5S3.A05(threadKey);
        this.A0C = AbstractC171127yo.A00;
    }

    @Override // p000X.InterfaceC165477o2
    public AnonymousClass289 Auy() {
        return this.A0C;
    }
}
