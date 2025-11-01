package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.QRf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53605QRf {
    public float A00;
    public long A01;
    public long A02;
    public long A03;
    public C132756Mc A04;
    public InbandTelemetryBweEstimate A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public final int A0B;
    public final long A0C;
    public final long A0D;
    public final long A0E;
    public final long A0F;
    public final C132756Mc A0G;
    public final C132756Mc A0H;
    public final C132756Mc A0I;
    public final String A0J;
    public final String A0K;
    public final StringBuilder A0L;
    public final ArrayList A0M;
    public final Map A0N;
    public final Map A0O;
    public final boolean A0P;
    public final C132756Mc[] A0Q;
    public final List A0R;

    public C53605QRf(C132756Mc c132756Mc, C132756Mc c132756Mc2, C132756Mc c132756Mc3, String str, String str2, String str3, String str4, String str5, String str6, List list, C132756Mc[] c132756McArr, float f, int i, long j, long j2, long j3, long j4, boolean z) {
        AbstractC93744aC.A1L(c132756McArr, 6, list);
        this.A0G = c132756Mc;
        this.A0Q = c132756McArr;
        this.A0H = c132756Mc2;
        this.A0I = c132756Mc3;
        this.A0B = i;
        this.A0R = list;
        this.A0K = str;
        this.A0J = str2;
        this.A0P = z;
        this.A09 = str3;
        this.A07 = str4;
        this.A08 = str5;
        this.A0A = str6;
        this.A00 = f;
        this.A0M = AnonymousClass001.A0t();
        this.A0L = AnonymousClass001.A0k();
        this.A0F = j3 / 1000;
        this.A0E = j4 / 1000;
        this.A0C = j2 / 1000;
        this.A0D = j / 1000;
        this.A0O = AnonymousClass001.A0w();
        this.A0N = AnonymousClass001.A0w();
    }

    public final String A00() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        for (Pfq pfq : this.A0R) {
            AbstractC50864Ofz.A1S(sbA0k);
            sbA0k.append(pfq.shortName);
        }
        return C24750yX.A03(sbA0k);
    }

    public final String A01() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator itA0z = C18N.A0z(this.A0M);
        while (itA0z.hasNext()) {
            String str = ((EnumC52239Phj) C18N.A0o(itA0z)).shortName;
            AbstractC50864Ofz.A1S(sbA0k);
            sbA0k.append(str);
        }
        return C24750yX.A03(sbA0k);
    }

    public final void A02(Pfs pfs, String str) {
        C24750yX.A0I(pfs, str);
        String str2 = pfs.shortName;
        StringBuilder sb = this.A0L;
        String strA0k = AbstractC10760Rg.A0k(str2, " ", str);
        C24750yX.A0C(strA0k);
        AbstractC50864Ofz.A1S(sb);
        sb.append(strA0k);
    }

    public final void A03(String str, int i, long j, long j2, long j3, long j4) {
        if (str == null || str.length() == 0) {
            str = "default";
        }
        Map map = this.A0O;
        C52639Pql c52639Pql = new C52639Pql();
        c52639Pql.A01 = j;
        c52639Pql.A02 = j2;
        c52639Pql.A00 = i;
        c52639Pql.A04 = j3;
        c52639Pql.A03 = j4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map.put(str, c52639Pql);
    }
}
