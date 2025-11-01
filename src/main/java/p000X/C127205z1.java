package p000X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01925;
import java.util.ArrayList;

/* renamed from: X.5z1 */
/* loaded from: classes4.dex */
public final class C127205z1 extends C1H4 {
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final FbUserSession A05;
    public final C29T A06;
    public final MigColorScheme A07;
    public final C2I4 A08;
    public final Integer A09;
    public final String A0A;
    public final String A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;

    public C127205z1(FbUserSession fbUserSession, C29T c29t, MigColorScheme migColorScheme, C2I4 c2i4, Integer num, String str, String str2, int i, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(str, 2);
        C24750yX.A0G(migColorScheme, 6);
        this.A05 = fbUserSession;
        this.A0B = str;
        this.A0A = str2;
        this.A0E = z;
        this.A0C = z2;
        this.A07 = migColorScheme;
        this.A00 = i;
        this.A06 = c29t;
        this.A08 = c2i4;
        this.A09 = num;
        this.A01 = j;
        this.A02 = j2;
        this.A04 = j3;
        this.A03 = j4;
        this.A0D = z3;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Context contextA00;
        C24750yX.A0G(c479229a, 0);
        String str = this.A0B;
        boolean z = this.A0E;
        C29T c29t = this.A06;
        int i = AbstractC49822Hj.A03(c29t).textSizeSp;
        final MigColorScheme migColorScheme = this.A07;
        final Integer num = this.A09;
        SpannableStringBuilder spannableStringBuilderA00 = AbstractC127215z2.A00(migColorScheme, num, str, i, z, false);
        String str2 = this.A0A;
        if (str2 != null) {
            spannableStringBuilderA00.append((CharSequence) " \u00b7 ").append((CharSequence) str2);
        }
        EnumC49622Gn enumC49622Gn = this.A0D ? EnumC49622Gn.FLEX_START : EnumC49622Gn.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        final FbUserSession fbUserSession = this.A05;
        final int i2 = this.A00;
        final boolean z2 = this.A0C;
        final long j = this.A01;
        final long j2 = this.A02;
        c2h4.A00(new C1H4(fbUserSession, migColorScheme, num, i2, j, j2, z2) { // from class: X.5z3
            public final int A00;
            public final long A01;
            public final long A02;
            public final FbUserSession A03;
            public final MigColorScheme A04;
            public final Integer A05;
            public final boolean A06;

            {
                C24750yX.A0G(fbUserSession, 1);
                C24750yX.A0G(migColorScheme, 2);
                this.A03 = fbUserSession;
                this.A04 = migColorScheme;
                this.A00 = i2;
                this.A06 = z2;
                this.A01 = j;
                this.A02 = j2;
                this.A05 = num;
            }

            @Override // p000X.C1H4
            public C1GB render(C479229a c479229a2) {
                C24750yX.A0G(c479229a2, 0);
                boolean z3 = this.A06;
                Integer num2 = this.A05;
                int iIntValue = num2 != null ? num2.intValue() : this.A04.B7P();
                C29Y c29y = C29X.A02;
                long j3 = this.A00 | 9221401712017801216L;
                Integer num3 = C0RG.A00;
                return new C5LK(null, null, new C29X(new C29X(new C29X(new C29X(new C29X(null, new C61682qx(num3, 0, j3)), new C61682qx(C0RG.A0C, 0, j3)), new C61692qy(num3, C28u.CENTER, 1)), new C61682qx(C0RG.A0A, 0, this.A02)), new C61682qx(C0RG.A0B, 0, this.A01)), Integer.valueOf(C01925.messenger_notes_soundwave), Integer.valueOf(iIntValue), "notes_sound_wave", "messenger_notes_soundwave", 0.5f, -1, z3);
            }
        });
        float f = AbstractC49822Hj.A03(c29t).textSizeSp;
        C2I4 c2i4A04 = this.A08;
        if (c2i4A04 != null) {
            contextA00 = c2h4.A00.A0C;
            C24750yX.A0C(contextA00);
        } else {
            c2i4A04 = AbstractC49822Hj.A04(c29t);
            contextA00 = C41681s6.A00(c2h4.A00);
        }
        c2h4.A00(new C127235z4(c2i4A04.A00(contextA00), migColorScheme, spannableStringBuilderA00, num, f, C2H6.A00(AbstractC480329m.A01(c2h4), this.A04), C2H6.A00(AbstractC480329m.A01(c2h4), this.A03)));
        return C2H5.A0g(c41681s6, c2h4, null, null, null, null, enumC49622Gn, null, false);
    }
}
