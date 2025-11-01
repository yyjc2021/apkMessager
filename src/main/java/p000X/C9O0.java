package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.9O0, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9O0 extends C1H4 {
    public static final CallerContext A02 = CallerContext.A0B("AvatarThreadViewComponent");
    public final Uri A00;
    public final String A01;

    public C9O0(String str, Uri uri) {
        C18P.A1I(str, uri);
        this.A01 = str;
        this.A00 = uri;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA00 = C273518x.A00(68570);
        C2JG c2jgA00 = C2JB.A00(c479229a, AZ8.A00);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, AZ7.A00);
        InterfaceC162197iL interfaceC162197iL = (InterfaceC162197iL) C2J4.A00(c479229a, new C187438rn(42, c479229a, this), new Object[0]);
        C53F c53f = (C53F) C2J4.A00(c479229a, AZ9.A00, new Object[0]);
        Object objA00 = C2J4.A00(c479229a, new C187438rn(43, c1075453gA00, c2jgA00), new Object[]{c1075453gA00});
        AbstractC36459HTy abstractC36459HTy = (AbstractC36459HTy) C2J4.A00(c479229a, new C187348rc(35, c273418wA00, c1075453gA00, this), new Object[]{c1075453gA00});
        C2JI.A00(c479229a, new C187348rc(34, objA00, c273418wA00, this), new Object[]{this.A01, objA00});
        C53E c53eA06 = C53C.A06(c479229a.A06);
        c53eA06.A00.A03 = C53D.A04;
        c53eA06.A2S(interfaceC162197iL);
        c53eA06.A0U(AbstractC165627oS.A1Y(c2jgA00) ? 1.0f : 0.0f);
        c53eA06.A0a(130.0f);
        c53eA06.A0G();
        c53eA06.A2R(c53f);
        c53eA06.A2T(A02);
        c53eA06.A2Q(abstractC36459HTy);
        return AbstractC165617oR.A0E(c53eA06);
    }
}
