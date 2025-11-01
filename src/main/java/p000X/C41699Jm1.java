package p000X;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jm1 */
/* loaded from: classes8.dex */
public final class C41699Jm1 {
    public Context A00;
    public Handler A01;
    public FbUserSession A02;
    public C4M7 A03;
    public C0M4 A04;
    public JW7 A05;
    public Integer A06;
    public Runnable A07;
    public Runnable A08;

    public C41699Jm1() {
        TextUtils.isEmpty(null);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A00(C41699Jm1 c41699Jm1) {
        c41699Jm1.A01.postDelayed(c41699Jm1.A08, C18N.A0B(AbstractC93744aC.A0L(((C41593Jk9) AbstractC272018e.A05(82532)).A00), 36594564472768826L));
    }

    public void A01(FbUserSession fbUserSession) {
        C119465kB c119465kBA01 = this.A03.A01(fbUserSession);
        C42328K3h c42328K3h = new C42328K3h(this, 7);
        InterfaceC44515Kxx interfaceC44515Kxx = (InterfaceC44515Kxx) C1C7.A04(fbUserSession, 115530);
        InterfaceC44515Kxx interfaceC44515Kxx2 = (InterfaceC44515Kxx) C1C7.A04(fbUserSession, 100930);
        InterfaceC44552KyY interfaceC44552KyY = c119465kBA01.A00;
        C119515kG c119515kG = new C119515kG();
        C42337K3q c42337K3q = new C42337K3q();
        c42337K3q.A02 = interfaceC44515Kxx;
        c42337K3q.A01 = interfaceC44515Kxx2;
        c42337K3q.A03 = interfaceC44552KyY;
        C119525kH c119525kH = new C119525kH(c119515kG, interfaceC44552KyY);
        c42337K3q.A00 = c119525kH;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c119525kH.A00(new C42331K3k(c42328K3h, c42337K3q, 2));
    }
}
