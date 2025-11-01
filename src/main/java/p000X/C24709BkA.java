package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BkA */
/* loaded from: classes6.dex */
public final class C24709BkA extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public FbUserSession A03;
    public C89744Gn A04;
    public C29X A05;
    public String A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Drawable drawable = (Drawable) AbstractC22357AkI.A0k(c479229a, this, AnonymousClass001.A1a(Integer.valueOf(this.A00), this.A01), 10);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C22405Al5(this, 2));
        C03R[] c03rArrA1Q = AbstractC165647oU.A1Q();
        C41681s6 c41681s6 = c479229a.A06;
        C94094an c94094anA05 = C94084am.A05(c41681s6);
        c94094anA05.A1Q(drawable);
        c94094anA05.A00.A00 = this.A02;
        c94094anA05.A1A(C01882._name_removed__res_0x7f190002);
        c94094anA05.A21(AnonymousClass277.HORIZONTAL, C01882._name_removed__res_0x7f19000e);
        c94094anA05.A00.A0G = this.A06;
        c94094anA05.A2Q(C01882._name_removed__res_0x7f190017);
        c94094anA05.A00.A08 = C2I4.A03.A00(C41681s6.A00(c41681s6));
        C29X c29x = this.A05;
        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(C0RG.A1G, function1A01, 2);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        AbstractC49322Fi.A00(c94094anA05, AbstractC165607oQ.A0d(c29x, c61692qyA0t));
        c94094anA05.A0D();
        C94084am c94084am = c94094anA05.A00;
        C24750yX.A0C(c94084am);
        return AbstractC22352AkD.A0V(c94084am, c03rArrA1Q, null);
    }
}
