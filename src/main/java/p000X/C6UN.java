package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6UN */
/* loaded from: classes4.dex */
public final class C6UN extends C79Z {
    public String A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C4EB A03;
    public final C0M4 A04;
    public final InterfaceC164467mE A07;
    public final InterfaceC163717ku A08;
    public final InterfaceC1519378y A09;
    public final C49Y A0A;
    public final C0M4 A06 = new C271818c(65723);
    public final C0M4 A05 = new C271818c(132068);
    public final C6UO A0C = (C6UO) C272118f.A01(49324);
    public final C186188pa A0B = (C186188pa) AbstractC272018e.A05(65545);
    public final C6UP A0D = (C6UP) AbstractC272018e.A05(49325);

    public C6UN(Context context, FbUserSession fbUserSession, InterfaceC163697ks interfaceC163697ks, InterfaceC164467mE interfaceC164467mE, InterfaceC165037nE interfaceC165037nE, InterfaceC163717ku interfaceC163717ku, InterfaceC1519378y interfaceC1519378y) {
        this.A02 = fbUserSession;
        C49Y c49y = (C49Y) C28231Dh.A01(context, 65619);
        this.A0A = c49y;
        this.A01 = context;
        this.A04 = new C271918d(context, 132049);
        interfaceC163697ks.Cm5(this);
        this.A08 = interfaceC163717ku;
        this.A07 = interfaceC164467mE;
        this.A09 = interfaceC1519378y;
        C187698sN c187698sN = new C187698sN(interfaceC165037nE, this, 6);
        C1Dq c1Dq = new C1Dq((C4DX) c49y);
        c1Dq.A05(c187698sN, "com.facebook.messaging.payment.ACTION_PAYMENT_TRANSACTION_CACHE_UPDATED");
        c1Dq.A05(c187698sN, "com.facebook.messaging.payment.ACTION_PAYMENT_REQUEST_CACHE_UPDATED");
        c1Dq.A05(c187698sN, "com.facebook.messaging.payment.ACTION_PAYMENT_CARD_CACHE_UPDATED");
        this.A03 = c1Dq.A02();
    }
}
