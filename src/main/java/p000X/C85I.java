package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.orca.R$dimen.C01882;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.85I, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C85I extends C1H4 {
    public static final CallerContext A0I;
    public static final ContextChain A0J;
    public final int A00;
    public final C4ZN A01;
    public final Integer A02;
    public final String A03;
    public final String A04;
    public final boolean A05;
    public final boolean A06;
    public final int A07;
    public final C29X A08;
    public final InterfaceC22189AhI A09;
    public final InterfaceC22076AfC A0A;
    public final InterfaceC22077AfD A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final Map A0F;
    public final Function1 A0G;
    public final C08Q A0H;

    static {
        ContextChain contextChain = new ContextChain((ContextChain) null, MDo.__redex_internal_original_name, "StickerMessageComponent");
        A0J = contextChain;
        A0I = CallerContext.A05(contextChain, "StickerMessageComponent");
    }

    public C85I(C4ZN c4zn, C29X c29x, InterfaceC22189AhI interfaceC22189AhI, InterfaceC22076AfC interfaceC22076AfC, InterfaceC22077AfD interfaceC22077AfD, Integer num, String str, String str2, String str3, String str4, String str5, Map map, Function1 function1, C08Q c08q, int i, int i2, boolean z, boolean z2) {
        C24750yX.A0G(str, 1);
        this.A03 = str;
        this.A0B = interfaceC22077AfD;
        this.A04 = str2;
        this.A08 = c29x;
        this.A0C = str3;
        this.A02 = num;
        this.A01 = c4zn;
        this.A05 = z;
        this.A07 = i;
        this.A00 = i2;
        this.A06 = z2;
        this.A09 = interfaceC22189AhI;
        this.A0A = interfaceC22076AfC;
        this.A0F = map;
        this.A0G = function1;
        this.A0E = str4;
        this.A0D = str5;
        this.A0H = c08q;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1282862g c1282862gB3z;
        Integer num;
        Drawable drawable;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C186528qB(this, 34));
        InterfaceC22189AhI interfaceC22189AhI = this.A09;
        if (interfaceC22189AhI != null) {
            Context context = c479229a.A06.A0C;
            C24750yX.A0C(context);
            c1282862gB3z = interfaceC22189AhI.B3z(context, C0RG.A0N);
        } else {
            c1282862gB3z = null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        Context context2 = c41681s6.A0C;
        C24750yX.A0C(context2);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context2, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (!((Boolean) c2jgA00.A00()).booleanValue() || c1282862gB3z == null || (num = c1282862gB3z.A06) == null || (drawable = c1282862gB3z.A00) == null) {
            Map map = this.A0F;
            if (map != null) {
                AbstractC148016vC.A00(A0J, map);
            }
            Boolean boolValueOf = Boolean.valueOf(this.A05);
            String str = this.A03;
            Object objA00 = C2J4.A00(c479229a, new C186528qB(this, 35), new Object[]{boolValueOf, str, this.A04, Integer.valueOf(this.A00), this.A01, this.A02, Boolean.valueOf(this.A06)});
            C24750yX.A0C(objA00);
            return this.A0B.AJO(fbUserSessionA06, c41681s6, this.A08, (C82W) objA00, str, this.A0C, this.A0E, this.A0D, this.A0G, this.A0H, this.A07);
        }
        Object obj = this.A0A;
        if (obj == null) {
            obj = C21451ANf.A00;
        }
        C29Y c29y = C29X.A02;
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(C61672qw.A00(null, num2, 1.0f, 1), C0RG.A15, 0, AbstractC165617oR.A08(c41681s6, C01882._name_removed__res_0x7f190025)), C0RG.A0j, 0, AbstractC165617oR.A08(c41681s6, C01882._name_removed__res_0x7f190025));
        int iIntValue = num.intValue();
        Drawable drawable2 = iIntValue == 0 ? null : context2.getDrawable(iIntValue);
        Integer num3 = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0P(C61692qy.A01(c29xA00, num3, drawable2, 2), num3, 0), C0RG.A1G, new C22428AlS(30, fbUserSessionA06, obj, c2jgA00, c479229a), 2);
        C29X c29xA0R = AbstractC165637oT.A0R(null, num2, 2, true);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawable, c2h4A0V.A00, 0);
        c49312FhA0g.A2T(ImageView.ScaleType.FIT_XY);
        c49312FhA0g.A0V(1.0f);
        AbstractC49322Fi.A00(c49312FhA0g, c29xA01);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA0g);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0R);
    }
}
