package p000X;

import java.util.Arrays;
import java.util.List;

/* renamed from: X.9hV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201629hV {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public EnumC39767Iua A05;
    public Integer A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public List A0D;
    public List A0E;
    public List A0F;
    public List A0G;
    public List A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C201629hV) {
                C201629hV c201629hV = (C201629hV) obj;
                if (this.A05 != c201629hV.A05 || !AbstractC18140lj.A0c(this.A0C, c201629hV.A0C, false) || this.A03 != c201629hV.A03 || this.A04 != c201629hV.A04 || this.A0J != c201629hV.A0J || !C24750yX.areEqual(this.A0A, c201629hV.A0A) || !C24750yX.areEqual(this.A07, c201629hV.A07) || !C24750yX.areEqual(this.A0B, c201629hV.A0B) || !C24750yX.areEqual(this.A0D, c201629hV.A0D) || !C24750yX.areEqual(this.A0G, c201629hV.A0G) || !C24750yX.areEqual(this.A0F, c201629hV.A0F) || !C24750yX.areEqual(this.A0H, c201629hV.A0H) || !C24750yX.areEqual(this.A06, c201629hV.A06) || this.A0L != c201629hV.A0L || this.A0O != c201629hV.A0O || this.A0N != c201629hV.A0N || this.A0K != c201629hV.A0K || this.A0M != c201629hV.A0M || this.A00 != c201629hV.A00 || this.A01 != c201629hV.A01 || this.A0I != c201629hV.A0I || !C24750yX.areEqual(this.A08, c201629hV.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A05, this.A0C, null, null, Integer.valueOf(this.A03), Integer.valueOf(this.A04), this.A0A, Boolean.valueOf(this.A0J), this.A07, this.A0B, null, null, this.A0D, this.A0G, this.A0F, this.A0H, Boolean.valueOf(this.A0I), this.A06, Boolean.valueOf(this.A0L), Boolean.valueOf(this.A0O), Boolean.valueOf(this.A0N), Boolean.valueOf(this.A0K), Boolean.valueOf(this.A0M), Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A08});
    }
}
