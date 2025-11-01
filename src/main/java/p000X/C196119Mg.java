package p000X;

import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.9Mg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196119Mg extends C1H4 {
    public static final CallerContext A01 = CallerContext.A0B("ProfileDirectoryProfileImageComponent");
    public static final C53F A02;
    public String A00;

    static {
        C53G c53gA0E = AbstractC165607oQ.A0E();
        ((HTF) c53gA0E).A05 = C53U.A01(18.0f, 18.0f, 18.0f, 18.0f);
        A02 = new C53F(c53gA0E);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String str = this.A00;
        if (str == null || str.length() == 0) {
            return null;
        }
        C53E c53eA06 = C53C.A06(c479229a.A06);
        c53eA06.A2P(C0C4.A04(str));
        c53eA06.A0p(56.0f);
        c53eA06.A0a(56.0f);
        c53eA06.A2G(true);
        c53eA06.A2T(A01);
        c53eA06.A2R(A02);
        c53eA06.A0L();
        c53eA06.A0D();
        return c53eA06.A00;
    }
}
