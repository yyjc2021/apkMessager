package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class D9Y {
    public static final int A00;
    public static final int A01;

    static {
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        A00 = enumC45451zD.A00();
        A01 = enumC45451zD.A00();
    }

    public static AnonymousClass578 A00(U9Q u9q, C29T c29t, MigColorScheme migColorScheme, CharSequence charSequence, int i, int i2, int i3, long j, boolean z) {
        AnonymousClass578 anonymousClass578 = new AnonymousClass578();
        anonymousClass578.A03 = j;
        anonymousClass578.A07 = charSequence;
        anonymousClass578.A05 = c29t;
        anonymousClass578.A04 = u9q;
        anonymousClass578.A01 = i2;
        anonymousClass578.A02 = i3;
        anonymousClass578.A00 = i;
        anonymousClass578.A06 = migColorScheme;
        anonymousClass578.A08 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return anonymousClass578;
    }

    public static AnonymousClass578 A01(MigColorScheme migColorScheme, CharSequence charSequence, int i, int i2, int i3) {
        return A00(C29V.A0B, C29T.A04, migColorScheme, charSequence, i, i2, i3, -1L, true);
    }

    public static AnonymousClass578 A02(MigColorScheme migColorScheme, CharSequence charSequence, int i, int i2, int i3) {
        return A00(C29V.A0B, C29T.A04, migColorScheme, charSequence, i, i2, i3, -1L, false);
    }
}
