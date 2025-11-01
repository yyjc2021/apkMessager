package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.Bms, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24877Bms extends C1H4 {
    public static final CallerContext A01 = CallerContext.A0B("EmojiPongAvatarComponent");
    public String A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String str = this.A00;
        if (str == null) {
            C41681s6 c41681s6 = c479229a.A06;
            return C2H5.A03(c41681s6, AbstractC165627oS.A0V(c41681s6));
        }
        C27803D5d c27803D5d = new C27803D5d(1, str, true);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A0J = true;
        c53gA0E.A0K = true;
        ((HTF) c53gA0E).A02 = c27803D5d;
        C53F c53fA0G = AbstractC22352AkD.A0G(c53gA0E);
        Uri uriA0F = AbstractC93734aB.A0F(str);
        AbstractC36459HTy abstractC36459HTy = (AbstractC36459HTy) C2J4.A00(c479229a, new C29102DnB(C2JB.A00(c479229a, C29315Dqe.A00), 8), new Object[0]);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(C61672qw.A00(null, C0RG.A01, 100.0f, 0), C0RG.A00, 100.0f, 0);
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V);
        c53eA0L.A00.A03 = C53D.A04;
        c53eA0L.A2P(uriA0F);
        c53eA0L.A2R(c53fA0G);
        c53eA0L.A0a(100.0f);
        c53eA0L.A2T(A01);
        c53eA0L.A2Q(abstractC36459HTy);
        c53eA0L.A0V(0.5625f);
        AbstractC22356AkH.A1B(c53eA0L, c2h4A0V);
        return C2H5.A0B(c41681s62, c2h4A0V, c29xA00);
    }
}
