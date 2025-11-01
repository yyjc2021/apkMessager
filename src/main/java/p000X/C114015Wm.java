package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Arrays;

/* renamed from: X.5Wm */
/* loaded from: classes4.dex */
public final class C114015Wm extends AbstractC93944aY {
    public final C42271tO A00;
    public final MigColorScheme A01;
    public final String A02;
    public final int A03;
    public final int A04;
    public final C89744Gn A05;
    public final S2B A06;
    public final S2B A07;
    public final String A08;
    public final String A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;

    public C114015Wm(C141436jZ c141436jZ) {
        this.A03 = c141436jZ.A00;
        this.A04 = c141436jZ.A01;
        this.A0C = c141436jZ.A0B;
        this.A08 = c141436jZ.A0C;
        this.A06 = c141436jZ.A04;
        this.A07 = c141436jZ.A05;
        this.A05 = c141436jZ.A02;
        this.A09 = c141436jZ.A07;
        this.A02 = c141436jZ.A08;
        MigColorScheme migColorScheme = c141436jZ.A06;
        if (migColorScheme == null) {
            C24750yX.A0O("colorScheme");
            throw C0RU.createAndThrow();
        }
        this.A01 = migColorScheme;
        this.A0B = c141436jZ.A0A;
        this.A0A = c141436jZ.A09;
        this.A00 = c141436jZ.A03;
    }

    public static final C94024ag A00(C41681s6 c41681s6, C114015Wm c114015Wm, int i, int i2) {
        C94034ah c94034ahA05 = C94024ag.A05(c41681s6);
        c94034ahA05.A2P(i2);
        c94034ahA05.A2Q(c114015Wm.A03);
        if (i == 0) {
            i = c114015Wm.A04;
        }
        c94034ahA05.A2R(i);
        c94034ahA05.A2L(c114015Wm.A08);
        c94034ahA05.A2S(c114015Wm.A06);
        S2B s2b = c114015Wm.A07;
        C94024ag c94024ag = c94034ahA05.A01;
        c94024ag.A04 = s2b;
        c94034ahA05.A1l(c114015Wm.A05);
        c94034ahA05.A29(c114015Wm.A09);
        c94034ahA05.A2A(c114015Wm.A02);
        c94034ahA05.A27(null);
        c94024ag.A09 = c114015Wm.A0B;
        c94034ahA05.A2T(c114015Wm.A01);
        c94034ahA05.A2M(c114015Wm.A0A);
        c94034ahA05.A28("android.widget.Button");
        c94024ag.A0A = c114015Wm.A0C;
        return c94034ahA05.A2N();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C114015Wm) {
                C114015Wm c114015Wm = (C114015Wm) obj;
                if (this.A03 != c114015Wm.A03 || this.A04 != c114015Wm.A04 || !AbstractC54002ao.A01(this.A08, c114015Wm.A08) || !AbstractC54002ao.A01(this.A09, c114015Wm.A09) || !AbstractC54002ao.A01(this.A02, c114015Wm.A02) || this.A0B != c114015Wm.A0B || this.A0A != c114015Wm.A0A || this.A01 != c114015Wm.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.A03), Integer.valueOf(this.A04), this.A08, this.A09, this.A02, null});
    }
}
