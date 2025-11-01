package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Ffe */
/* loaded from: classes7.dex */
public final class C32944Ffe {
    public Context A00;
    public FbUserSession A01;
    public C1Ae A02;
    public C273418w A03;
    public C273418w A04;
    public AnonymousClass214 A05;
    public C30424EMn A06;
    public C35407GrX A07;

    public final void A00(FbUserSession fbUserSession, Context context) {
        this.A01 = fbUserSession;
        this.A00 = context;
        InterfaceC76673fl interfaceC76673fl = this.A02.A00.A00;
        this.A05 = (AnonymousClass214) C1C7.A03(interfaceC76673fl, fbUserSession, 66117);
        C273318u.A06(interfaceC76673fl, 98617);
        this.A07 = new C35407GrX(fbUserSession, context);
    }
}
