package p000X;

import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes11.dex */
public abstract class S0S {
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A06 = Integer.MAX_VALUE;
    public int A05 = Integer.MAX_VALUE;
    public int A04 = Integer.MAX_VALUE;
    public int A03 = Integer.MAX_VALUE;
    public int A0F = Integer.MAX_VALUE;
    public int A0E = Integer.MAX_VALUE;
    public boolean A0R = true;
    public boolean A0U = true;
    public ImmutableList A0L = ImmutableList.m410of();
    public ImmutableList A0K = ImmutableList.m410of();
    public int A0D = 0;
    public ImmutableList A0H = ImmutableList.m410of();
    public int A0B = 0;
    public int A02 = Integer.MAX_VALUE;
    public int A01 = Integer.MAX_VALUE;
    public ImmutableList A0I = ImmutableList.m410of();
    public C6LB A0G = C6LB.A00;
    public ImmutableList A0J = ImmutableList.m410of();
    public int A0C = 0;
    public boolean A0T = true;
    public int A00 = 0;
    public boolean A0S = false;
    public boolean A0Q = false;
    public boolean A0P = false;
    public boolean A0O = false;
    public HashMap A0M = AnonymousClass001.A0w();
    public HashSet A0N = AnonymousClass001.A0x();

    public static ImmutableList A01(String[] strArr) {
        ImmutableList.Builder builder = ImmutableList.builder();
        AbstractC116205dI.A01(strArr);
        int length = strArr.length;
        for (int i = 0; i < length; i = 1) {
            String str = strArr[i];
            AbstractC116205dI.A01(str);
            builder.add((Object) Util.A0K(str));
        }
        return builder.build();
    }

    public static void A02(S0S s0s, S0Q s0q) {
        s0s.A06 = s0q.A06;
        s0s.A05 = s0q.A05;
        s0s.A04 = s0q.A04;
        s0s.A03 = s0q.A03;
        s0s.A0A = s0q.A0A;
        s0s.A09 = s0q.A09;
        s0s.A08 = s0q.A08;
        s0s.A07 = s0q.A07;
        s0s.A0F = s0q.A0F;
        s0s.A0E = s0q.A0E;
        s0s.A0R = s0q.A0R;
        s0s.A0U = s0q.A0U;
        s0s.A0L = s0q.A0L;
        s0s.A0K = s0q.A0K;
        s0s.A0D = s0q.A0D;
        s0s.A0H = s0q.A0H;
        s0s.A0B = s0q.A0B;
        s0s.A02 = s0q.A02;
        s0s.A01 = s0q.A01;
        s0s.A0I = s0q.A0I;
        s0s.A0G = s0q.A0G;
        s0s.A0J = s0q.A0J;
        s0s.A0C = s0q.A0C;
        s0s.A0T = s0q.A0T;
        s0s.A00 = s0q.A00;
        s0s.A0S = s0q.A0S;
        s0s.A0Q = s0q.A0Q;
        s0s.A0P = s0q.A0P;
        s0s.A0O = s0q.A0O;
        s0s.A0N = new HashSet(s0q.A0N);
        s0s.A0M = AbstractC50863Ofy.A12(s0q.A0M);
    }

    public void A03(int i) {
        AnonymousClass001.A1J(this.A0N, i);
    }

    public void A04(Set set) {
        HashSet hashSet = this.A0N;
        hashSet.clear();
        hashSet.addAll(set);
    }

    public void A05(String... strArr) {
        this.A0H = A01(strArr);
    }

    public void A06(String... strArr) {
        this.A0J = A01(strArr);
        this.A0T = false;
    }
}
