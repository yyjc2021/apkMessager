package p000X;

import android.net.Uri;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.p2p.logging.P2pPaymentsLoggingExtraData;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.Ja1 */
/* loaded from: classes8.dex */
public final class C40972Ja1 {
    public final Uri A00;
    public final EnumC56804SWm A01;
    public final C58462jc A02;
    public final I8B A03;
    public final CurrencyAmount A04;
    public final P2pPaymentsLoggingExtraData A05;
    public final C40283J8d A06;
    public final I6E A07;
    public final C45908LmE A08;
    public final User A09;
    public final User A0A;
    public final User A0B;
    public final ImmutableList A0C;
    public final ImmutableList A0D;
    public final ImmutableList A0E;
    public final Boolean A0F;
    public final Long A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final MJ7 A0M;
    public final User A0N;
    public final Set A0O;

    public C40972Ja1(C40834JUl c40834JUl) {
        this.A0C = c40834JUl.A0E;
        this.A04 = c40834JUl.A05;
        this.A07 = c40834JUl.A08;
        this.A06 = c40834JUl.A07;
        this.A0D = c40834JUl.A0F;
        this.A00 = c40834JUl.A00;
        this.A0H = c40834JUl.A0J;
        ImmutableList immutableList = c40834JUl.A0G;
        C2N6.A07(immutableList, "individualRequests");
        this.A0E = immutableList;
        this.A0I = c40834JUl.A0K;
        this.A05 = c40834JUl.A06;
        this.A02 = c40834JUl.A03;
        this.A0J = c40834JUl.A0L;
        this.A0K = c40834JUl.A0M;
        this.A09 = c40834JUl.A0A;
        this.A0M = c40834JUl.A01;
        this.A0N = c40834JUl.A0B;
        this.A0A = c40834JUl.A0C;
        this.A03 = c40834JUl.A04;
        this.A0L = c40834JUl.A0N;
        this.A0B = c40834JUl.A0D;
        Boolean bool = c40834JUl.A0H;
        C2N6.A07(bool, "shouldHideDetails");
        this.A0F = bool;
        this.A08 = c40834JUl.A09;
        this.A0G = c40834JUl.A0I;
        this.A01 = c40834JUl.A02;
        this.A0O = Collections.unmodifiableSet(c40834JUl.A0O);
    }

    private Long A00() {
        if (this.A0O.contains("sendTime")) {
            return null;
        }
        synchronized (this) {
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40972Ja1) {
                C40972Ja1 c40972Ja1 = (C40972Ja1) obj;
                if (!C24750yX.areEqual(this.A0C, c40972Ja1.A0C) || !C24750yX.areEqual(this.A04, c40972Ja1.A04) || !C24750yX.areEqual(this.A07, c40972Ja1.A07) || !C24750yX.areEqual(this.A06, c40972Ja1.A06) || !C24750yX.areEqual(this.A0D, c40972Ja1.A0D) || !C24750yX.areEqual(this.A00, c40972Ja1.A00) || !C24750yX.areEqual(this.A0H, c40972Ja1.A0H) || !C24750yX.areEqual(this.A0E, c40972Ja1.A0E) || !C24750yX.areEqual(this.A0I, c40972Ja1.A0I) || !C24750yX.areEqual(this.A05, c40972Ja1.A05) || !C24750yX.areEqual(this.A02, c40972Ja1.A02) || !C24750yX.areEqual(this.A0J, c40972Ja1.A0J) || !C24750yX.areEqual(this.A0K, c40972Ja1.A0K) || !C24750yX.areEqual(this.A09, c40972Ja1.A09) || this.A0M != c40972Ja1.A0M || !C24750yX.areEqual(this.A0N, c40972Ja1.A0N) || !C24750yX.areEqual(this.A0A, c40972Ja1.A0A) || !C24750yX.areEqual(this.A03, c40972Ja1.A03) || !C24750yX.areEqual(this.A0L, c40972Ja1.A0L) || !C24750yX.areEqual(A00(), c40972Ja1.A00()) || !C24750yX.areEqual(this.A0B, c40972Ja1.A0B) || !C24750yX.areEqual(this.A0F, c40972Ja1.A0F) || !C24750yX.areEqual(this.A08, c40972Ja1.A08) || !C24750yX.areEqual(this.A0G, c40972Ja1.A0G) || this.A01 != c40972Ja1.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A0G, C2N6.A04(this.A08, C2N6.A04(this.A0F, C2N6.A04(this.A0B, C2N6.A04(A00(), C2N6.A04(this.A0L, C2N6.A04(this.A03, C2N6.A04(this.A0A, C2N6.A04(this.A0N, (C2N6.A04(this.A09, C2N6.A04(this.A0K, C2N6.A04(this.A0J, C2N6.A04(this.A02, C2N6.A04(this.A05, (C2N6.A04(this.A0I, C2N6.A04(this.A0E, C2N6.A04(this.A0H, C2N6.A04(this.A00, C2N6.A04(this.A0D, C2N6.A04(this.A06, C2N6.A04(this.A07, C2N6.A04(this.A04, C2N6.A03(this.A0C))))))))) * 31) + 1237)))) * 31) * 31) + AbstractC165647oU.A08(this.A0M)))))))) * 31));
        EnumC56804SWm enumC56804SWm = this.A01;
        return (iA04 * 31) + (enumC56804SWm != null ? enumC56804SWm.ordinal() : -1);
    }
}
