package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Arrays;

/* renamed from: X.9Sq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197509Sq extends AbstractC93944aY {
    public int A00;
    public C42271tO A01;
    public C9HC A02;
    public S2B A03;
    public MigColorScheme A04;
    public String A05;
    public String A06;
    public boolean A07;

    @Override // p000X.AbstractC93944aY
    public int A02() {
        return EnumC45451zD.A07.A00();
    }

    @Override // p000X.AbstractC93944aY
    public C1GB A03(C41681s6 c41681s6, int i, int i2) {
        C24750yX.A0G(c41681s6, 0);
        C94034ah c94034ahA05 = C94024ag.A05(c41681s6);
        float f = i2;
        c94034ahA05.A2P(f);
        int i3 = this.A00;
        c94034ahA05.A2Q(i3);
        c94034ahA05.A2R(i);
        c94034ahA05.A2L(this.A05);
        c94034ahA05.A2S(this.A03);
        c94034ahA05.A2A(this.A06);
        c94034ahA05.A27(null);
        MigColorScheme migColorScheme = this.A04;
        c94034ahA05.A2T(migColorScheme);
        c94034ahA05.A2M(this.A07);
        AbstractC165607oQ.A1M(c94034ahA05);
        C94024ag c94024ag = c94034ahA05.A01;
        c94024ag.A0A = true;
        Drawable drawableA0A = c41681s6.A0E.A0A(i3);
        Context context = c41681s6.A0C;
        AbstractC165637oT.A12(context);
        C42271tO c42271tO = this.A01;
        C9HC c9hc = this.A02;
        if (drawableA0A != null && c42271tO != null) {
            int i4 = i2 / 2;
            int i5 = (-i2) / 8;
            if (c9hc != null) {
                i4 = (int) (c9hc.A00 * f);
                i5 = (int) (f * c9hc.A01);
            }
            c94024ag.A02 = C2G7.A00(context, new C45901zy(drawableA0A, i4, i5, 0, 0), c42271tO, migColorScheme);
        }
        return c94034ahA05.A2N();
    }

    @Override // p000X.AbstractC93944aY
    public String A04() {
        return AbstractC93764aE.A0b("TitleBarActionWithBadgeButton(testKey=", this.A06);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C197509Sq) {
                C197509Sq c197509Sq = (C197509Sq) obj;
                if (this.A00 == c197509Sq.A00 && AbstractC54002ao.A01(this.A05, c197509Sq.A05) && AbstractC54002ao.A01(this.A06, c197509Sq.A06) && this.A07 == c197509Sq.A07 && this.A04 == c197509Sq.A04) {
                    C42271tO c42271tO = this.A01;
                    if (AbstractC54002ao.A01(c42271tO, c42271tO)) {
                        C9HC c9hc = this.A02;
                        if (AbstractC54002ao.A01(c9hc, c9hc)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.A00), 0, this.A05, this.A06, null});
    }
}
