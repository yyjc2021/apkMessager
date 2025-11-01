package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8Kq */
/* loaded from: classes5.dex */
public final class C8Kq extends C8r3 {
    public boolean A00;
    public int[] A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final InterfaceC21970AdT A08;
    public final Context A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8Kq(FbUserSession fbUserSession, Context context) {
        super("GradientCallBackgroundPresenter");
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        this.A02 = fbUserSession;
        this.A09 = context;
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        this.A07 = C273318u.A01(context, 68627);
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 66443);
        this.A04 = C273518x.A00(114922);
        this.A05 = C273518x.A00(65574);
        this.A08 = new C91M(this, 3);
        this.A01 = C91U.A00();
    }
}
