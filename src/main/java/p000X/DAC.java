package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class DAC {
    public static final AnonymousClass576 A00(EnumC34141dR enumC34141dR, C2JK c2jk, S2B s2b, MigColorScheme migColorScheme, String str) {
        C24750yX.A0G(migColorScheme, 3);
        return new AnonymousClass576(enumC34141dR, c2jk, null, s2b, migColorScheme, C0RG.A0C, str, 0, true);
    }

    public static final AnonymousClass576 A01(EnumC34141dR enumC34141dR, C2JK c2jk, S2B s2b, MigColorScheme migColorScheme, String str) {
        C24750yX.A0G(migColorScheme, 3);
        Integer num = C0RG.A0C;
        EnumC79033lr enumC79033lr = EnumC79033lr.A04;
        AnonymousClass576 anonymousClass576 = new AnonymousClass576();
        anonymousClass576.A01 = enumC34141dR;
        anonymousClass576.A02 = c2jk;
        anonymousClass576.A09 = true;
        anonymousClass576.A06 = migColorScheme;
        anonymousClass576.A07 = num;
        anonymousClass576.A08 = str;
        if (s2b == null) {
            s2b = S2B.A01;
        }
        anonymousClass576.A05 = s2b;
        anonymousClass576.A00 = 0;
        anonymousClass576.A04 = enumC79033lr;
        anonymousClass576.A03 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return anonymousClass576;
    }

    public static final AnonymousClass576 A02(EnumC34141dR enumC34141dR, C2JK c2jk, S2B s2b, MigColorScheme migColorScheme, String str) {
        C24750yX.A0G(migColorScheme, 2);
        return new AnonymousClass576(enumC34141dR, c2jk, null, s2b, migColorScheme, C0RG.A0N, str, 0, true);
    }

    public static final AnonymousClass576 A03(EnumC34141dR enumC34141dR, C2JK c2jk, MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 2);
        return new AnonymousClass576(enumC34141dR, c2jk, null, S2B.A01, migColorScheme, C0RG.A0C, null, 0, false);
    }

    public static final AnonymousClass576 A04(EnumC34141dR enumC34141dR, C2JK c2jk, MigColorScheme migColorScheme) {
        return new AnonymousClass576(enumC34141dR, c2jk, null, S2B.A01, migColorScheme, C0RG.A0N, null, 0, false);
    }
}
