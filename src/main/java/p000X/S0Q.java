package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes11.dex */
public class S0Q {
    public static final S0Q A0V;

    @Deprecated
    public static final S0Q A0W;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final int A0C;
    public final int A0D;
    public final int A0E;
    public final int A0F;
    public final C6LB A0G;
    public final ImmutableList A0H;
    public final ImmutableList A0I;
    public final ImmutableList A0J;
    public final ImmutableList A0K;
    public final ImmutableList A0L;
    public final ImmutableMap A0M;
    public final ImmutableSet A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;

    static {
        ImmutableList immutableListM410of = ImmutableList.m410of();
        ImmutableList immutableListM410of2 = ImmutableList.m410of();
        S0Q s0q = new S0Q(C6LB.A00, ImmutableList.m410of(), ImmutableList.m410of(), ImmutableList.m410of(), immutableListM410of2, immutableListM410of, AnonymousClass001.A0w(), AnonymousClass001.A0x());
        A0V = s0q;
        A0W = s0q;
    }

    public S0Q(C6LB c6lb, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, ImmutableList immutableList4, ImmutableList immutableList5, HashMap map, HashSet hashSet) {
        this.A06 = Integer.MAX_VALUE;
        this.A05 = Integer.MAX_VALUE;
        this.A04 = Integer.MAX_VALUE;
        this.A03 = Integer.MAX_VALUE;
        this.A0A = 0;
        this.A09 = 0;
        this.A08 = 0;
        this.A07 = 0;
        this.A0F = Integer.MAX_VALUE;
        this.A0E = Integer.MAX_VALUE;
        this.A0R = true;
        this.A0U = true;
        this.A0L = immutableList5;
        this.A0K = immutableList4;
        this.A0D = 0;
        this.A0H = immutableList;
        this.A0B = 0;
        this.A02 = Integer.MAX_VALUE;
        this.A01 = Integer.MAX_VALUE;
        this.A0I = immutableList2;
        this.A0G = c6lb;
        this.A0J = immutableList3;
        this.A0C = 0;
        this.A0T = true;
        this.A00 = 0;
        this.A0S = false;
        this.A0Q = false;
        this.A0P = false;
        this.A0O = false;
        this.A0M = ImmutableMap.copyOf((Map) map);
        this.A0N = ImmutableSet.A08(hashSet);
    }

    public S0Q(S0S s0s) {
        this.A06 = s0s.A06;
        this.A05 = s0s.A05;
        this.A04 = s0s.A04;
        this.A03 = s0s.A03;
        this.A0A = s0s.A0A;
        this.A09 = s0s.A09;
        this.A08 = s0s.A08;
        this.A07 = s0s.A07;
        this.A0F = s0s.A0F;
        this.A0E = s0s.A0E;
        this.A0R = s0s.A0R;
        this.A0U = s0s.A0U;
        this.A0L = s0s.A0L;
        this.A0K = s0s.A0K;
        this.A0D = s0s.A0D;
        this.A0H = s0s.A0H;
        this.A0B = s0s.A0B;
        this.A02 = s0s.A02;
        this.A01 = s0s.A01;
        this.A0I = s0s.A0I;
        this.A0G = s0s.A0G;
        this.A0J = s0s.A0J;
        this.A0C = s0s.A0C;
        this.A0T = s0s.A0T;
        this.A00 = s0s.A00;
        this.A0S = s0s.A0S;
        this.A0Q = s0s.A0Q;
        this.A0P = s0s.A0P;
        this.A0O = s0s.A0O;
        this.A0M = ImmutableMap.copyOf((Map) s0s.A0M);
        this.A0N = ImmutableSet.A08(s0s.A0N);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                S0Q s0q = (S0Q) obj;
                if (this.A06 != s0q.A06 || this.A05 != s0q.A05 || this.A04 != s0q.A04 || this.A03 != s0q.A03 || this.A0A != s0q.A0A || this.A09 != s0q.A09 || this.A08 != s0q.A08 || this.A07 != s0q.A07 || this.A0U != s0q.A0U || this.A0F != s0q.A0F || this.A0E != s0q.A0E || this.A0R != s0q.A0R || !this.A0L.equals(s0q.A0L) || !this.A0K.equals(s0q.A0K) || this.A0D != s0q.A0D || !this.A0H.equals(s0q.A0H) || this.A0B != s0q.A0B || this.A02 != s0q.A02 || this.A01 != s0q.A01 || !this.A0I.equals(s0q.A0I) || !this.A0G.equals(s0q.A0G) || !this.A0J.equals(s0q.A0J) || this.A0C != s0q.A0C || this.A0T != s0q.A0T || this.A00 != s0q.A00 || this.A0S != s0q.A0S || this.A0Q != s0q.A0Q || this.A0P != s0q.A0P || this.A0O != s0q.A0O || !this.A0M.equals(s0q.A0M) || !this.A0N.equals(s0q.A0N)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A0N, AnonymousClass002.A03(this.A0M, (((((((((((((AnonymousClass002.A03(this.A0J, AnonymousClass002.A03(this.A0G, AnonymousClass002.A03(this.A0I, (((((AnonymousClass002.A03(this.A0H, (AnonymousClass002.A03(this.A0K, AnonymousClass002.A03(this.A0L, (((((((((((((((((((((((this.A06 + 31) * 31) + this.A05) * 31) + this.A04) * 31) + this.A03) * 31) + this.A0A) * 31) + this.A09) * 31) + this.A08) * 31) + this.A07) * 31) + (this.A0U ? 1 : 0)) * 31) + this.A0F) * 31) + this.A0E) * 31) + (this.A0R ? 1 : 0)) * 31)) + this.A0D) * 31) + this.A0B) * 31) + this.A02) * 31) + this.A01) * 31))) + this.A0C) * 31) + (this.A0T ? 1 : 0)) * 31) + this.A00) * 31) + (this.A0S ? 1 : 0)) * 31) + (this.A0Q ? 1 : 0)) * 31) + (this.A0P ? 1 : 0)) * 31) + (this.A0O ? 1 : 0)) * 31));
    }
}
