package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6ot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144476ot implements C2YB {
    public final InterfaceC22212Ahp A00;

    public C144476ot(InterfaceC22212Ahp interfaceC22212Ahp) {
        this.A00 = interfaceC22212Ahp;
    }

    @Override // p000X.C2YB
    public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
        C27334Css c27334CssA00;
        DWN dwn = (DWN) obj;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, dwn);
        C174088Ay c174088Ay = dwn.A02;
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        BZD bzdA06 = C25495BxX.A06(c41681s6);
        bzdA06.A2P(fbUserSessionA09);
        bzdA06.A2Q(c174088Ay.A07);
        String str = dwn.A06;
        C25495BxX c25495BxX = bzdA06.A01;
        c25495BxX.A0I = str;
        c25495BxX.A0N = dwn.A04;
        c25495BxX.A08 = dwn.A01;
        c25495BxX.A06 = dwn.A00;
        c25495BxX.A0Q = zA0Q;
        c25495BxX.A00 = new A7j(this, c174088Ay, zA0Q ? 1 : 0);
        bzdA06.A1l(new C49332Fj(new C29971E3m(zA0Q ? 1 : 0, c174088Ay, this)));
        String str2 = c174088Ay.A0N;
        C25495BxX c25495BxX2 = bzdA06.A01;
        c25495BxX2.A0H = str2;
        c25495BxX2.A07 = c174088Ay.A06;
        c25495BxX2.A05 = c174088Ay.A05;
        c25495BxX2.A0M = c174088Ay.A0F;
        c25495BxX2.A01 = c174088Ay.A03;
        CharSequence charSequence = dwn.A03;
        if (charSequence != null) {
            String string = charSequence.toString();
            C24750yX.A0G(string, 0);
            boolean zA0W = C24750yX.A0W("ls:", zA0Q ? 1 : 0, string);
            String string2 = charSequence.toString();
            if (zA0W) {
                ImmutableList immutableListM411of = ImmutableList.m411of((Object) C83G.A01(string2));
                c25495BxX2 = bzdA06.A01;
                c25495BxX2.A0P = immutableListM411of;
            } else {
                c25495BxX2 = bzdA06.A01;
                c25495BxX2.A0O = string2;
            }
        }
        Integer num = c174088Ay.A0E;
        if (num != null) {
            c25495BxX2.A0L = num;
        }
        View.OnClickListener onClickListener = c174088Ay.A02;
        if (onClickListener != null) {
            String str3 = c174088Ay.A0I;
            C24750yX.A0C(str3);
            c27334CssA00 = AbstractC47232Mef.A00(onClickListener, str3);
        } else {
            c27334CssA00 = null;
        }
        C25495BxX c25495BxX3 = bzdA06.A01;
        c25495BxX3.A09 = c27334CssA00;
        Long l = c174088Ay.A0G;
        if (l != null) {
            long jLongValue = l.longValue();
            String str4 = c174088Ay.A0J;
            C24750yX.A0C(str4);
            C27334Css c27334CssA002 = AbstractC47232Mef.A00(new A7r(c174088Ay, this, 0, jLongValue), str4);
            c25495BxX3 = bzdA06.A01;
            c25495BxX3.A0A = c27334CssA002;
            c25495BxX3.A0E = Boolean.valueOf(c174088Ay.A0P);
        }
        Long l2 = c174088Ay.A0H;
        if (l2 != null) {
            long jLongValue2 = l2.longValue();
            String str5 = c174088Ay.A0L;
            C24750yX.A0C(str5);
            C27334Css c27334CssA003 = AbstractC47232Mef.A00(new A7r(c174088Ay, this, zA0Q ? 1 : 0, jLongValue2), str5);
            c25495BxX3 = bzdA06.A01;
            c25495BxX3.A0B = c27334CssA003;
        }
        Integer num2 = c174088Ay.A0D;
        if (num2 != null) {
            c25495BxX3.A0K = num2;
        }
        Float f = c174088Ay.A0C;
        if (f != null) {
            c25495BxX3.A0J = f;
        }
        Boolean bool = c174088Ay.A0B;
        if (bool != null) {
            c25495BxX3.A0G = bool;
        }
        Boolean bool2 = c174088Ay.A0A;
        if (bool2 != null) {
            c25495BxX3.A0F = bool2;
        }
        Boolean bool3 = c174088Ay.A09;
        if (bool3 != null) {
            c25495BxX3.A0D = bool3;
        }
        C25495BxX c25495BxXA2N = bzdA06.A2N();
        C24750yX.A0C(c25495BxXA2N);
        return c25495BxXA2N;
    }
}
