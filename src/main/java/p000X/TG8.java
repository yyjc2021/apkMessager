package p000X;

import android.net.Uri;
import com.google.common.collect.ImmutableList;

/* loaded from: classes11.dex */
public final class TG8 {
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final Uri A06;
    public final Uri A07;
    public final Uri A08;
    public final PgT A09;
    public final MJ8 A0A;
    public final MJ2 A0B;
    public final EnumC26022CNw A0C;
    public final ImmutableList A0D;
    public final ImmutableList A0E;
    public final ImmutableList A0F;
    public final Long A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final String A0O;
    public final String A0P;
    public final String A0Q;
    public final String A0R;
    public final String A0S;
    public final String A0T;
    public final String A0U;
    public final boolean A0V;
    public final boolean A0W;
    public final boolean A0X;
    public final boolean A0Y;
    public final boolean A0Z;
    public final boolean A0a;

    public TG8(TLS tls) {
        this.A0H = tls.A0H;
        this.A0I = tls.A0I;
        this.A0J = tls.A0J;
        this.A0K = tls.A0K;
        ImmutableList immutableList = tls.A0D;
        C2N6.A07(immutableList, AbstractC44809L6o.A00(97));
        this.A0D = immutableList;
        String str = tls.A0L;
        C2N6.A07(str, "artistName");
        this.A0L = str;
        this.A01 = tls.A01;
        this.A02 = tls.A02;
        this.A0V = tls.A0V;
        this.A0E = tls.A0E;
        this.A06 = tls.A06;
        this.A07 = tls.A07;
        this.A0A = tls.A0A;
        this.A0M = tls.A0M;
        Uri uri = tls.A08;
        C2N6.A07(uri, "downloadUri");
        this.A08 = uri;
        this.A0W = tls.A0W;
        this.A03 = tls.A03;
        String str2 = tls.A0N;
        C2N6.A07(str2, "id");
        this.A0N = str2;
        this.A00 = tls.A00;
        this.A0X = tls.A0X;
        this.A0Y = tls.A0Y;
        this.A0Z = tls.A0Z;
        this.A0a = tls.A0a;
        this.A0O = tls.A0O;
        this.A0F = tls.A0F;
        this.A0C = tls.A0C;
        this.A04 = tls.A04;
        this.A0P = tls.A0P;
        this.A05 = tls.A05;
        this.A0Q = tls.A0Q;
        this.A0R = tls.A0R;
        this.A09 = tls.A09;
        this.A0S = tls.A0S;
        this.A0G = tls.A0G;
        this.A0T = tls.A0T;
        this.A0B = tls.A0B;
        String str3 = tls.A0U;
        C2N6.A07(str3, "title");
        this.A0U = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TG8) {
                TG8 tg8 = (TG8) obj;
                if (!C24750yX.areEqual(this.A0H, tg8.A0H) || !C24750yX.areEqual(this.A0I, tg8.A0I) || !C24750yX.areEqual(this.A0J, tg8.A0J) || !C24750yX.areEqual(this.A0K, tg8.A0K) || !C24750yX.areEqual(this.A0D, tg8.A0D) || !C24750yX.areEqual(this.A0L, tg8.A0L) || this.A01 != tg8.A01 || this.A02 != tg8.A02 || this.A0V != tg8.A0V || !C24750yX.areEqual(this.A0E, tg8.A0E) || !C24750yX.areEqual(this.A06, tg8.A06) || !C24750yX.areEqual(this.A07, tg8.A07) || this.A0A != tg8.A0A || !C24750yX.areEqual(this.A0M, tg8.A0M) || !C24750yX.areEqual(this.A08, tg8.A08) || this.A0W != tg8.A0W || this.A03 != tg8.A03 || !C24750yX.areEqual(this.A0N, tg8.A0N) || this.A00 != tg8.A00 || this.A0X != tg8.A0X || this.A0Y != tg8.A0Y || this.A0Z != tg8.A0Z || this.A0a != tg8.A0a || !C24750yX.areEqual(this.A0O, tg8.A0O) || !C24750yX.areEqual(this.A0F, tg8.A0F) || this.A0C != tg8.A0C || this.A04 != tg8.A04 || !C24750yX.areEqual(this.A0P, tg8.A0P) || this.A05 != tg8.A05 || !C24750yX.areEqual(this.A0Q, tg8.A0Q) || !C24750yX.areEqual(this.A0R, tg8.A0R) || this.A09 != tg8.A09 || !C24750yX.areEqual(this.A0S, tg8.A0S) || !C24750yX.areEqual(this.A0G, tg8.A0G) || !C24750yX.areEqual(this.A0T, tg8.A0T) || this.A0B != tg8.A0B || !C24750yX.areEqual(this.A0U, tg8.A0U)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A0T, C2N6.A04(this.A0G, C2N6.A04(this.A0S, (C2N6.A04(this.A0R, C2N6.A04(this.A0Q, (C2N6.A04(this.A0P, (((C2N6.A04(this.A0F, C2N6.A04(this.A0O, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(AbstractC36440HSv.A05(C2N6.A04(this.A0N, (C2N6.A02(C2N6.A04(this.A08, C2N6.A04(this.A0M, (C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A0E, C2N6.A02((((C2N6.A04(this.A0L, C2N6.A04(this.A0D, C2N6.A04(this.A0K, C2N6.A04(this.A0J, C2N6.A04(this.A0I, C2N6.A03(this.A0H)))))) * 31) + this.A01) * 31) + this.A02, this.A0V)))) * 31) + AbstractC165647oU.A08(this.A0A))), this.A0W) * 31) + this.A03), this.A00), this.A0X), this.A0Y), this.A0Z), this.A0a))) * 31) + AbstractC165647oU.A08(this.A0C)) * 31) + this.A04) * 31) + this.A05)) * 31 * 31) + AbstractC165647oU.A08(this.A09))));
        MJ2 mj2 = this.A0B;
        return C2N6.A04(this.A0U, (iA04 * 31) + (mj2 != null ? mj2.ordinal() : -1));
    }
}
