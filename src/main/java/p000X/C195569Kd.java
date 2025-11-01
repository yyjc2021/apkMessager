package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.9Kd */
/* loaded from: classes5.dex */
public final class C195569Kd extends C1H4 {
    public C1GB A00;
    public EnumC113145Sj A01;
    public String A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Object objA00 = C2J4.A00(c479229a, new C187438rn(45, c479229a, this), new Object[0]);
        C2JG c2jgA00 = C2JB.A00(c479229a, AZA.A00);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        Boolean bool = (Boolean) c2jgA00.A00();
        boolean zBooleanValue = bool.booleanValue();
        String str = this.A02;
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C22431AlV(23, fbUserSessionA0G, this, zBooleanValue), new Object[]{str, bool});
        Object objA002 = C2J4.A00(c479229a, new C22462Am2(c2jgA00, 14), new Object[0]);
        C2JI.A00(c479229a, new C187438rn(44, objA002, this), new Object[]{str, objA002});
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(null, C0RG.A0Y, 0, Double.doubleToRawLongBits(96.0d)), C0RG.A00, objA00, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C2GO c2goA0e = AbstractC165607oQ.A0e(drawable != null ? AbstractC165607oQ.A0g(drawable, c2h4A0V2.A00, 0).A2N() : null, c2h4A0V2.A00);
        c2goA0e.A0R();
        c2goA0e.A0Q();
        c2h4A0V2.A00(c2goA0e.A2N());
        return AbstractC165617oR.A0H(AbstractC165607oQ.A0Z(this.A00, c41681s62, c2h4A0V2, c29xA01), c41681s6, c2h4A0V);
    }
}
