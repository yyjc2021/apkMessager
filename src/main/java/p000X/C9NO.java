package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9NO */
/* loaded from: classes5.dex */
public final class C9NO extends C1H4 {
    public final C89744Gn A00;
    public final C29X A01;
    public final C9YR A02;
    public final MigColorScheme A03;
    public final CharSequence A04;
    public final boolean A05;

    @NeverInline
    public C9NO(C89744Gn c89744Gn, C29X c29x, C9YR c9yr, MigColorScheme migColorScheme, CharSequence charSequence, boolean z) {
        C24750yX.A0G(migColorScheme, 1);
        this.A03 = migColorScheme;
        this.A04 = charSequence;
        this.A02 = c9yr;
        this.A05 = z;
        this.A01 = c29x;
        this.A00 = c89744Gn;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        EnumC44601xd enumC44601xd = EnumC44601xd.A09;
        C79083lw c79083lwA05 = C79073lv.A05(c479229a.A06);
        c79083lwA05.A2T(this.A03);
        C9YR c9yr = this.A02;
        C9YR c9yr2 = C9YR.A03;
        int i = C01892.messenger_button_icons_cross_24;
        if (c9yr == c9yr2) {
            i = C01892.messenger_button_icons_cross_28;
        }
        c79083lwA05.A2R(i);
        c79083lwA05.A2P(c9yr.sizeDp);
        c79083lwA05.A2M(this.A05);
        c79083lwA05.A01.A05 = enumC44601xd;
        AbstractC49322Fi.A00(c79083lwA05, this.A01);
        c79083lwA05.A1a(this.A00);
        CharSequence charSequence = this.A04;
        if (charSequence == null || AbstractC18130li.A0Q(charSequence)) {
            c79083lwA05.A2Q(2132020102);
        } else {
            c79083lwA05.A2U(charSequence.toString());
        }
        return c79083lwA05.A2O();
    }
}
