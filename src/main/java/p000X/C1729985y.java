package p000X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.util.TriState;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import java.util.Map;

/* renamed from: X.85y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1729985y extends C1H4 {
    public final float A00;
    public final FbUserSession A01;
    public final CallerContext A02;
    public final InterfaceC60151UAv A03;
    public final C53F A04;
    public final C29X A05;
    public final C6BA A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final Map A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;

    public C1729985y(FbUserSession fbUserSession, CallerContext callerContext, InterfaceC60151UAv interfaceC60151UAv, C53F c53f, C29X c29x, C6BA c6ba, String str, String str2, String str3, Map map, float f, boolean z, boolean z2, boolean z3) {
        C18O.A1P(fbUserSession, 1, map);
        C24750yX.A0G(c6ba, 8);
        this.A01 = fbUserSession;
        this.A02 = callerContext;
        this.A09 = str;
        this.A08 = str2;
        this.A00 = f;
        this.A04 = c53f;
        this.A0A = map;
        this.A06 = c6ba;
        this.A0C = z;
        this.A0B = z2;
        this.A03 = interfaceC60151UAv;
        this.A05 = c29x;
        this.A07 = str3;
        this.A0D = z3;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String str;
        C24750yX.A0G(c479229a, 0);
        boolean z = this.A0C;
        if (z && (str = this.A07) != null && str.length() != 0) {
            AnonymousClass861.A01(str, this.A0D);
        }
        C2JG c2jgA00 = C2JB.A00(c479229a, new C186528qB(this, 33));
        C41681s6 c41681s6 = c479229a.A06;
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        InterfaceC162197iL interfaceC162197iL = (InterfaceC162197iL) C2J4.A00(c479229a, new C186738qX(17, C1BN.A06(interfaceC90234Iy), this, c2jgA00), new Object[]{this.A09, this.A08, Boolean.valueOf(z), this.A06, c2jgA00.A00()});
        if (z && c2jgA00.A00() == TriState.UNSET) {
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            c49312FhA05.A2S(new ColorDrawable(context.getColor(C01872._name_removed__res_0x7f1800de)));
            c49312FhA05.A0q(100.0f);
            c49312FhA05.A0V(this.A00);
            c49312FhA05.A0Y(1.0f);
            c49312FhA05.A1C(((AbstractC88894Cm) c49312FhA05).A02.A05(C01882._name_removed__res_0x7f190013));
            AbstractC49322Fi.A00(c49312FhA05, this.A05);
            return c49312FhA05.A2N();
        }
        String str2 = this.A07;
        if (str2 != null && str2.length() != 0) {
            AnonymousClass861.A00(str2, "load_image_start");
        }
        C03R[] c03rArr = {new C03R(C53582a8.class, new C53582a8(195771409088126L))};
        C53E c53eA06 = C53C.A06(c41681s6);
        c53eA06.A2T(this.A02);
        c53eA06.A2O(this.A00);
        c53eA06.A2R(this.A04);
        Boolean boolValueOf = Boolean.valueOf(this.A0B);
        C53C c53c = c53eA06.A00;
        c53c.A07 = boolValueOf;
        c53eA06.A2S(interfaceC162197iL);
        c53eA06.A2Q(this.A03);
        c53c.A03 = C53C.A0A;
        c53eA06.A0Y(1.0f);
        c53eA06.A1C(c53eA06.A02.A05(C01882._name_removed__res_0x7f190013));
        AbstractC49322Fi.A00(c53eA06, this.A05);
        c53eA06.A0D();
        C53C c53c2 = c53eA06.A00;
        C24750yX.A0C(c53c2);
        return new C2YA(c53c2, c03rArr, null);
    }
}
