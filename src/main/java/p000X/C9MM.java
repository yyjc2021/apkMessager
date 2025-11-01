package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;

/* renamed from: X.9MM, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9MM extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Drawable A05;
    public FbUserSession A06;
    public C29X A07;
    public String A08;
    public String A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A01, "android.widget.Button", 0));
        String str = this.A09;
        if (str != null) {
            c29xA0d = AbstractC165637oT.A0U(c29xA0d, str, 0);
        }
        C29X c29xA00 = c29xA0d.A00(this.A07);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C9JV c9jvA05 = C9PX.A05(c41681s62);
        FbUserSession fbUserSession = this.A06;
        C9PX c9px = c9jvA05.A00;
        c9px.A05 = fbUserSession;
        c9jvA05.A02.set(1);
        c9px.A00 = this.A02;
        c9px.A01 = ((AbstractC88894Cm) c9jvA05).A02.A05(C01882._name_removed__res_0x7f190002);
        BitSet bitSet = c9jvA05.A02;
        bitSet.set(0);
        Drawable drawable = this.A05;
        C9PX c9px2 = c9jvA05.A00;
        c9px2.A04 = drawable;
        bitSet.set(2);
        c9px2.A02 = this.A03;
        c9jvA05.A1P(this.A04);
        c2h4A0V.A00(c9jvA05.A2N());
        C2IM c2imA05 = C2IK.A05(c41681s62, 0);
        c2imA05.A1z(AnonymousClass277.TOP, C01882._name_removed__res_0x7f190004);
        c2imA05.A34(this.A08);
        c2imA05.A2o(this.A00);
        c2imA05.A2l(1);
        c2imA05.A2t(this.A01);
        return new C2YA(AbstractC165607oQ.A0a(c2imA05.A2N(), c41681s6, c2h4A0V, c29xA00), null, c03rArrA1R);
    }
}
