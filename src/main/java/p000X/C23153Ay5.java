package p000X;

import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ay5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23153Ay5 extends ViewModel {
    public static final BQX A07 = A00(C17700kr.A00);
    public Bundle A00;
    public C27603CyQ A01;
    public CBG A02;
    public C123075qq A03;
    public String A04;
    public C0WC A05;
    public C0WF A06;

    public static final BQX A00(List list) {
        Long lA0Z = C18O.A0Z();
        C17700kr c17700kr = C17700kr.A00;
        C23928BRf c23928BRf = new C23928BRf(null, null, c17700kr, 0, 0);
        C23928BRf c23928BRf2 = new C23928BRf(null, null, c17700kr, 0, 0);
        BQX bqx = new BQX();
        bqx.A07 = "";
        bqx.A04 = "";
        bqx.A03 = lA0Z;
        bqx.A06 = "";
        bqx.A05 = "";
        bqx.A02 = lA0Z;
        bqx.A08 = null;
        bqx.A01 = c23928BRf;
        bqx.A00 = c23928BRf2;
        bqx.A09 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bqx;
    }

    public static final String A01(long j) {
        StringBuilder sbA0k;
        String str;
        long j2 = j / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
        long j3 = j2 / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
        long j4 = j3 / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
        if (j4 > 1) {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append(j4);
            str = " GB";
        } else {
            sbA0k = AnonymousClass001.A0k();
            if (j3 > 1) {
                sbA0k.append(j3);
                str = " MB";
            } else {
                sbA0k.append(j2);
                str = " KB";
            }
        }
        return AnonymousClass001.A0e(str, sbA0k);
    }

    public static final String A02(C25780CCs c25780CCs, Integer num, Integer num2, Long l, String str, boolean z) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("size=");
        sbA0k.append(c25780CCs.mResultSet.getNullableInteger(0, 23));
        sbA0k.append('x');
        sbA0k.append(c25780CCs.mResultSet.getNullableInteger(0, 22));
        sbA0k.append(", Scan=");
        sbA0k.append(num);
        sbA0k.append(" fileSize=");
        sbA0k.append(l != null ? A01(l.longValue()) : null);
        sbA0k.append(AbstractC93724aA.A00(18));
        sbA0k.append(c25780CCs.mResultSet.getString(0, 21));
        sbA0k.append(AbstractC93724aA.A00(535));
        sbA0k.append(str);
        sbA0k.append(C18M.A00(261));
        sbA0k.append(num2);
        sbA0k.append(", hasDataObject=");
        sbA0k.append(z);
        return sbA0k.toString();
    }
}
