package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6YB, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6YB implements C2YB {
    public final C6Y4 A00;
    public final MigColorScheme A01;

    public C6YB(C6Y4 c6y4, MigColorScheme migColorScheme) {
        this.A00 = c6y4;
        this.A01 = migColorScheme;
    }

    @Override // p000X.C2YB
    public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
        C6YA c6ya = (C6YA) obj;
        C24750yX.A0I(c41681s6, c6ya);
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        BZD bzdA06 = C25495BxX.A06(c41681s6);
        bzdA06.A2P(fbUserSessionA09);
        bzdA06.A2Q(this.A01);
        CharSequence charSequence = c6ya.A0A;
        C25495BxX c25495BxX = bzdA06.A01;
        c25495BxX.A0I = charSequence;
        c25495BxX.A0H = c6ya.A09;
        c25495BxX.A0A = c6ya.A05;
        c25495BxX.A0B = c6ya.A06;
        c25495BxX.A00 = c6ya.A01;
        C1GB c1gb = c6ya.A03;
        c25495BxX.A04 = c1gb == null ? null : c1gb.makeShallowCopy();
        Boolean boolValueOf = Boolean.valueOf(c6ya.A0C);
        C25495BxX c25495BxX2 = bzdA06.A01;
        c25495BxX2.A0F = boolValueOf;
        c25495BxX2.A0M = Integer.valueOf(c6ya.A00);
        c25495BxX2.A01 = c6ya.A02;
        c25495BxX2.A0L = c6ya.A0B;
        CharSequence charSequence2 = c6ya.A08;
        if (charSequence2 != null) {
            bzdA06.A01.A0P = ImmutableList.m411of((Object) C83G.A01(charSequence2.toString()));
        }
        ImmutableList immutableList = c6ya.A07;
        if (immutableList == null || immutableList.isEmpty()) {
            C27334Css c27334Css = c6ya.A04;
            if (c27334Css != null) {
                bzdA06.A01.A09 = c27334Css;
            }
        } else {
            bzdA06.A01.A02 = new GaF(2, fbUserSessionA09, c41681s6, c6ya, this);
        }
        C25495BxX c25495BxXA2N = bzdA06.A2N();
        C24750yX.A0C(c25495BxXA2N);
        return c25495BxXA2N;
    }
}
