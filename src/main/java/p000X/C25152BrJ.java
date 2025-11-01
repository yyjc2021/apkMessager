package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.BrJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25152BrJ extends C1H4 {
    public static final CallerContext A03 = CallerContext.A0B("QuicksilverFbIconSpec");
    public final FbUserSession A00;
    public final C29X A01;
    public final boolean A02;

    public C25152BrJ(FbUserSession fbUserSession, C29X c29x, boolean z) {
        C24750yX.A0G(fbUserSession, 3);
        this.A02 = z;
        this.A01 = c29x;
        this.A00 = fbUserSession;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29X c29x = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        I1T i1tA01 = AbstractC41831JpM.A01(c2h4A0V.A00);
        i1tA01.A0s(SY2.A0f);
        i1tA01.A0r();
        i1tA01.A0t(C18N.A1X(new C27190CqL(this.A00).A01, 72343166413514369L) ? EnumC40079Izt.SIZE_32 : EnumC40079Izt.SIZE_24);
        i1tA01.A0v(this.A02 ? EnumC41571rt.A0d : EnumC41571rt.A07);
        return AbstractC165617oR.A0J(i1tA01.A0T(A03), c41681s6, c2h4A0V, c29x);
    }
}
