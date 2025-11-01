package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BgI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24469BgI extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public AnonymousClass473 A02;
    public CharSequence A03;
    public Function1 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA0H = AbstractC22354AkF.A0H();
        C273418w c273418wA0Q = AbstractC22354AkF.A0Q();
        C2JG c2jgA00 = C2JB.A00(c479229a, C22408Al8.A08(c273418wA0H, this, 3));
        Boolean bool = (Boolean) c2jgA00.A00();
        boolean zBooleanValue = bool.booleanValue();
        C27464CvY c27464CvY = (C27464CvY) C2J4.A00(c479229a, C29223DpA.A00, new Object[0]);
        C41681s6 c41681s6 = c479229a.A06;
        DBB dbbA00 = c27464CvY.A00(c41681s6, this.A01);
        CharSequence charSequence = this.A03;
        DBB.A06(dbbA00, new DRI(1, c273418wA0Q, c273418wA0H, this, c2jgA00), charSequence != null ? charSequence : "", "", !AbstractC165627oS.A1Y(c2jgA00));
        C2JI.A00(c479229a, new C22430AlU(5, this, zBooleanValue), new Object[]{bool});
        C29Y c29y = C29X.A02;
        return DBB.A00(c41681s6, AbstractC165627oS.A0V(c41681s6), AbstractC22362AkN.A0M(AbstractC165637oT.A0P(null, C0RG.A00, 0), 56.0d, 0), dbbA00);
    }
}
