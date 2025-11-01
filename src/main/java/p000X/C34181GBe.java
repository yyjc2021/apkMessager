package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GBe, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34181GBe {
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final EnumC52332Tp A05;
    public final C2MG A06;
    public final EnumC32503FMv A07;
    public final C1CS A08;
    public final ImmutableList A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;

    /* JADX WARN: Removed duplicated region for block: B:10:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C34181GBe(EnumC52332Tp enumC52332Tp, C2MG c2mg, EnumC32503FMv enumC32503FMv, C1CS c1cs, ImmutableList immutableList, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, long j, long j2, long j3, long j4, long j5, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        boolean z9;
        C18P.A1J(str, enumC32503FMv);
        this.A0D = str;
        this.A0H = str2;
        this.A07 = enumC32503FMv;
        this.A0C = str3;
        this.A0E = str4;
        this.A0G = str5;
        this.A0J = str6;
        this.A0I = str7;
        this.A09 = immutableList;
        this.A0K = z;
        this.A08 = c1cs;
        this.A04 = j;
        this.A0N = z2;
        this.A03 = j2;
        this.A0A = str8;
        this.A01 = j3;
        this.A02 = j4;
        this.A0B = str9;
        this.A05 = enumC52332Tp;
        this.A0Q = z3;
        this.A0R = z4;
        this.A0L = z5;
        this.A0M = z6;
        this.A0P = z7;
        this.A06 = c2mg;
        this.A0F = str10;
        this.A0O = z8;
        this.A00 = j5;
        if (enumC32503FMv == EnumC32503FMv.A09 || AbstractC34391GLo.A01(enumC32503FMv) || str3 != null || str4 != null) {
            z9 = true;
        } else {
            z9 = false;
            if (str5 != null) {
            }
        }
        Preconditions.checkArgument(z9, "%s items must have a name", enumC32503FMv);
    }

    public final boolean A00(Integer num) {
        C24750yX.A0G(num, 0);
        long j = this.A04;
        int i = 1 - num.intValue() != 0 ? 2 : 1;
        return ((j & ((long) (1 << i))) >> i) == 1;
    }
}
