package com.facebook.messaging.xma.template.plugins.core.cta.extrabody;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.A5k;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165637oT;
import p000X.AbstractC43861wL;
import p000X.AbstractC474926y;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass273;
import p000X.BZ8;
import p000X.C0RG;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C25471Bx9;
import p000X.C26D;
import p000X.C26u;
import p000X.C273418w;
import p000X.C29T;
import p000X.C29V;
import p000X.C29X;
import p000X.C29Y;
import p000X.C2H1;
import p000X.C41681s6;
import p000X.C56812gb;
import p000X.C56832gd;
import p000X.C56842ge;
import p000X.C61672qw;
import p000X.C61682qx;
import p000X.EnumC45451zD;
import p000X.EnumC49722Gy;
import p000X.InterfaceC22305AjS;

/* loaded from: classes5.dex */
public final class XmaBodyExtraImplementation {
    public final FbUserSession A00;
    public final C273418w A01;
    public final InterfaceC22305AjS A02;

    @NeverInline
    public XmaBodyExtraImplementation(FbUserSession fbUserSession, InterfaceC22305AjS interfaceC22305AjS) {
        C24750yX.A0G(fbUserSession, 2);
        this.A02 = interfaceC22305AjS;
        this.A00 = fbUserSession;
        this.A01 = AbstractC165607oQ.A0O();
    }

    public static final void A00(FbUserSession fbUserSession, C26u c26u, C41681s6 c41681s6, MigColorScheme migColorScheme, String str, String str2, String str3, String str4, float f, int i) {
        int i2 = i;
        C56812gb c56812gb = new C56812gb(null, A5k.A03(str4));
        List list = c56812gb.A01;
        List list2 = c56812gb.A00;
        int size = list != null ? list.size() : list2 != null ? list2.size() : 0;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A1B(1);
        c26uA01.A2L(str2);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2U();
        anonymousClass273A01.A1B(2);
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A09;
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        anonymousClass273A01.A2P(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61672qw.A00(C61682qx.A00(null, C0RG.A0B, 0, C18O.A05(enumC45451zD)), C0RG.A01, 1.0f, 1), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
        C56842ge c56842geA0m = AbstractC165607oQ.A0m(fbUserSession, c41681s6);
        c56842geA0m.A0L();
        c56842geA0m.A2V(c56812gb);
        if (i2 < size) {
            i2 = size;
        }
        C56832gd c56832gd = c56842geA0m.A01;
        c56832gd.A00 = i2;
        AbstractC165637oT.A1K(c56842geA0m);
        c56842geA0m.A2S(3);
        c56842geA0m.A2W(true);
        c56842geA0m.A2U(migColorScheme);
        c56832gd.A0B = true;
        c56832gd.A01 = migColorScheme.Az7();
        anonymousClass273A01.A2O(c56842geA0m);
        AbstractC93744aC.A1E(anonymousClass273A01, enumC45451zD);
        c26uA01.A2O(anonymousClass273A01);
        BZ8 bz8A05 = C25471Bx9.A05(c41681s6);
        bz8A05.A1B(2);
        bz8A05.A2Q(f);
        bz8A05.A00.A02 = migColorScheme.AbD();
        bz8A05.A2P(8.0f);
        int[] iArr = {migColorScheme.AjM()};
        C25471Bx9 c25471Bx9 = bz8A05.A00;
        c25471Bx9.A06 = iArr;
        c25471Bx9.A05 = true;
        c25471Bx9.A04 = AbstractC10760Rg.A0Z("poll", str3);
        bz8A05.A0v(6.0f);
        c26uA01.A2O(bz8A05);
        c26u.A2O(c26uA01);
    }
}
