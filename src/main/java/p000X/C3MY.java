package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;

/* renamed from: X.3MY */
/* loaded from: classes2.dex */
public final class C3MY {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public boolean A09;
    public final ArrayList A0A = AnonymousClass001.A0t();

    public static StringBuilder A00(C3MY c3my) {
        StringBuilder sb = new StringBuilder();
        sb.append("outlier=");
        sb.append(c3my.A04);
        sb.append(" fail=");
        sb.append(c3my.A03);
        sb.append(" cancel=");
        sb.append(c3my.A01);
        return sb;
    }

    public static void A01(C3MY c3my, StringBuilder sb) {
        sb.append("o=");
        sb.append(c3my.A04);
        sb.append(" f=");
        sb.append(c3my.A03);
        sb.append(" c=");
        sb.append(c3my.A01);
        sb.append(" s=");
        sb.append(c3my.A07);
        sb.append(" d=");
        sb.append(c3my.A02);
        sb.append(" v=");
        sb.append(c3my.A08);
        sb.append(" sc=");
        sb.append(c3my.A05);
        sb.append(" sn=");
        sb.append(c3my.A06);
    }

    public static void A02(C3MY c3my, StringBuilder sb) {
        sb.append(" success=");
        sb.append(c3my.A07);
        sb.append(" distinct=");
        sb.append(c3my.A02);
        sb.append(" view=");
        sb.append(c3my.A08);
        sb.append(" source cache=");
        sb.append(c3my.A05);
        sb.append(" source network=");
        sb.append(c3my.A06);
    }

    public final String A03(boolean z) {
        StringBuilder sbA00;
        String str;
        String strA0M;
        if (z) {
            sbA00 = AnonymousClass001.A0k();
            A01(this, sbA00);
            str = " tsn=";
        } else {
            sbA00 = A00(this);
            A02(this, sbA00);
            str = " time since navigation=";
        }
        sbA00.append(str);
        int i = this.A00;
        if (i == Integer.MIN_VALUE) {
            strA0M = XplatRemoteAsset.UNKNOWN;
        } else {
            NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
            numberFormat.setMaximumFractionDigits(2);
            String str2 = numberFormat.format(i / 1000.0d);
            C24750yX.A0C(str2);
            strA0M = AbstractC10760Rg.A0M(str2, 's');
        }
        return AnonymousClass001.A0e(strA0M, sbA00);
    }

    public String toString() {
        StringBuilder sbA00 = A00(this);
        sbA00.append(" distinct=");
        sbA00.append(this.A02);
        sbA00.append(" view=");
        sbA00.append(this.A08);
        sbA00.append(" success=");
        sbA00.append(this.A07);
        sbA00.append(" cache=");
        sbA00.append(this.A05);
        sbA00.append(" network=");
        return AbstractC50863Ofy.A0u(sbA00, this.A06);
    }
}
