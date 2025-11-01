package p000X;

import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.common.stringformat.StringFormatUtil;
import java.text.DecimalFormat;

/* renamed from: X.4gH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C96874gH {
    public static final DecimalFormat A04 = new DecimalFormat("##0.0");
    public long A00;
    public long A01;
    public long A02;
    public long A03;

    public static String A00(long j) {
        String str;
        String str2;
        if (j < OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED) {
            return AbstractC10760Rg.A0K(j, "B");
        }
        DecimalFormat decimalFormat = A04;
        double d = j;
        if (j < 1048576) {
            str = decimalFormat.format(d / 1024.0d);
            str2 = "%sKB";
        } else {
            str = decimalFormat.format(d / 1048576.0d);
            str2 = "%sMB";
        }
        return StringFormatUtil.formatStrLocaleSafe(str2, str);
    }

    public String toString() {
        return StringFormatUtil.formatStrLocaleSafe("Wifi received: %s, Wifi sent: %s, Mobile received: %s, Mobile sent: %s, Total: %s", A00(this.A02), A00(this.A03), A00(this.A00), A00(this.A01), A00(this.A02 + this.A03 + this.A00 + this.A01));
    }
}
