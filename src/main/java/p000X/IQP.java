package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes8.dex */
public final class IQP extends C1H4 {
    public Uri A00;
    public C0X0 A01;
    public FbUserSession A02;
    public ThreadKey A03;
    public C6J9 A04;
    public String A05;
    public String A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    public static final void A05(IQP iqp, PlayerOrigin playerOrigin, C131276Fw c131276Fw, C7c1 c7c1) {
        C167227rv c167227rvA07 = c131276Fw.A07(playerOrigin, iqp.A06);
        C24750yX.A0G(c167227rvA07, 0);
        C6IC c6icA07 = c167227rvA07.A07();
        if (c6icA07 != null) {
            c6icA07.A0A(c7c1);
        }
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA00 = C273518x.A00(66885);
        C41681s6 c41681s6 = c479229a.A06;
        C27801Bb c27801BbA0U = ECF.A0U(C41681s6.A00(c41681s6), 98661);
        ThreadKey threadKey = this.A03;
        String str = this.A06;
        Object objA00 = C2J4.A00(c479229a, new C56252Rz4(this, 35), new Object[]{threadKey, str, this.A05});
        C2JG c2jgA00 = C2JB.A00(c479229a, C43409Kf0.A00);
        PlayerOrigin playerOrigin = (PlayerOrigin) C2J4.A00(c479229a, new C56252Rz4(objA00, 37), new Object[]{objA00});
        C2JG c2jgA002 = C2JB.A00(c479229a, new C56252Rz4(this, 36));
        AbstractC188128tk abstractC188128tk = (AbstractC188128tk) C2J4.A00(c479229a, new C56252Rz4(this, 34), AbstractC36436HSr.A1b(str, false));
        Object objA002 = C2J4.A00(c479229a, new C22368AkU(0, c2jgA002, c273418wA00, this, playerOrigin), new Object[]{str, C273418w.A0D(c273418wA00), playerOrigin, c2jgA002});
        C29Y c29y = C29X.A02;
        C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC93754aD.A0S(C0RG.A01, 1.0f, 1), new C22419AlJ(0, this, playerOrigin, objA00, c479229a, c273418wA00), 2);
        C43772Kku c43772Kku = new C43772Kku(16, c2jgA00, objA00);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(AbstractC165627oS.A0Y(c29xA0W, num, c43772Kku), new C3RB(num, 0.5f));
        if (!AbstractC165627oS.A1Y(c2jgA002)) {
            c29xA0d = AbstractC165627oS.A0Y(c29xA0d, C0RG.A0j, new C29972E3n(3, c273418wA00, playerOrigin, this));
        }
        C88Z c88zA05 = C88Y.A05(c41681s6);
        c88zA05.A2Q(this.A02);
        c88zA05.A2T(abstractC188128tk);
        c88zA05.A2S(playerOrigin);
        c88zA05.A2W(this.A09);
        c88zA05.A2R(C6I3.A0F);
        c88zA05.A2V(this.A07);
        C6J9 c6j9 = this.A04;
        c88zA05.A2U(c6j9);
        List listA07 = C24750yX.A07(c27801BbA0U.get());
        C88Y c88y = c88zA05.A01;
        c88y.A0M = listA07;
        c88zA05.A2P((float) c6j9.A00);
        c88y.A0U = this.A0A;
        AbstractC49322Fi.A00(c88zA05, c29xA0d);
        c88y.A0J = ImmutableList.m411of(objA002);
        return c88zA05.A2N();
    }
}
