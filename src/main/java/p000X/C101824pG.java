package p000X;

import androidx.work.OverwritingInputMerger;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import redex.C$StoreFenceHelper;

/* renamed from: X.4pG */
/* loaded from: classes4.dex */
public final class C101824pG {
    public static final C0L8 A0O;
    public static final String A0P;
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public C101884pM A0B;
    public C101854pJ A0C;
    public C101854pJ A0D;
    public EnumC101844pI A0E;
    public Integer A0F;
    public Integer A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public boolean A0K;
    public final int A0L;
    public final int A0M;
    public final String A0N;

    static {
        String strA00 = C101804pE.A00("WorkSpec");
        C24750yX.A0C(strA00);
        A0P = strA00;
        A0O = new C0L8() { // from class: X.4pH
            @Override // p000X.C0L8
            public final Object apply(Object obj) {
                C7TM c7tm;
                long jA00;
                List<C123905sP> list = (List) obj;
                if (list == null) {
                    return null;
                }
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                for (C123905sP c123905sP : list) {
                    List list2 = c123905sP.A0F;
                    C101854pJ c101854pJ = !list2.isEmpty() ? (C101854pJ) C18N.A0p(list2) : C101854pJ.A01;
                    UUID uuidFromString = UUID.fromString(c123905sP.A0E);
                    C24750yX.A0C(uuidFromString);
                    EnumC101844pI enumC101844pI = c123905sP.A0D;
                    HashSet hashSetA0y = C18N.A0y(c123905sP.A0G);
                    C101854pJ c101854pJ2 = c123905sP.A0C;
                    int i = c123905sP.A05;
                    int i2 = c123905sP.A04;
                    C101884pM c101884pM = c123905sP.A0B;
                    long j = c123905sP.A08;
                    long j2 = c123905sP.A09;
                    if (j2 != 0) {
                        long j3 = c123905sP.A07;
                        c7tm = new C7TM();
                        c7tm.A01 = j2;
                        c7tm.A00 = j3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        c7tm = null;
                    }
                    if (enumC101844pI == EnumC101844pI.ENQUEUED) {
                        boolean zA1T = C18O.A1T(i);
                        jA00 = AbstractC103714t6.A00(c123905sP.A03, i, c123905sP.A00, c123905sP.A01, c123905sP.A02, j, c123905sP.A07, j2, c123905sP.A0A, zA1T, AnonymousClass001.A1N((j2 > 0L ? 1 : (j2 == 0L ? 0 : -1))));
                    } else {
                        jA00 = Long.MAX_VALUE;
                    }
                    int i3 = c123905sP.A06;
                    C24750yX.A0G(c101854pJ, 5);
                    C123915sQ c123915sQ = new C123915sQ();
                    c123915sQ.A0B = uuidFromString;
                    c123915sQ.A09 = enumC101844pI;
                    c123915sQ.A0A = hashSetA0y;
                    c123915sQ.A06 = c101854pJ2;
                    c123915sQ.A07 = c101854pJ;
                    c123915sQ.A01 = i;
                    c123915sQ.A00 = i2;
                    c123915sQ.A05 = c101884pM;
                    c123915sQ.A03 = j;
                    c123915sQ.A08 = c7tm;
                    c123915sQ.A04 = jA00;
                    c123915sQ.A02 = i3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA1R.add(c123915sQ);
                }
                return arrayListA1R;
            }
        };
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C101824pG(String str, String str2) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(str2, 2);
        EnumC101844pI enumC101844pI = EnumC101844pI.ENQUEUED;
        String name = OverwritingInputMerger.class.getName();
        C24750yX.A0C(name);
        C101854pJ c101854pJ = C101854pJ.A01;
        C101884pM c101884pM = C101884pM.A09;
        Integer num = C0RG.A00;
        this(c101884pM, c101854pJ, c101854pJ, enumC101844pI, num, num, str, str2, name, null, 0, 0, 0, 0, -256, 0L, 0L, 0L, LocationComponentOptions.STALE_STATE_DELAY_MS, -1L, 0L, -1L, Long.MAX_VALUE, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long A00() {
        boolean z;
        if (this.A0E == EnumC101844pI.ENQUEUED) {
            z = this.A02 > 0;
        }
        int i = this.A02;
        Integer num = this.A0F;
        long j = this.A03;
        long j2 = this.A07;
        int i2 = this.A01;
        long j3 = this.A06;
        return AbstractC103714t6.A00(num, i, i2, j, j2, this.A05, this.A04, j3, this.A09, z, j3 != 0);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C101824pG) {
                C101824pG c101824pG = (C101824pG) obj;
                if (!C24750yX.areEqual(this.A0N, c101824pG.A0N) || this.A0E != c101824pG.A0E || !C24750yX.areEqual(this.A0J, c101824pG.A0J) || !C24750yX.areEqual(this.A0H, c101824pG.A0H) || !C24750yX.areEqual(this.A0C, c101824pG.A0C) || !C24750yX.areEqual(this.A0D, c101824pG.A0D) || this.A05 != c101824pG.A05 || this.A06 != c101824pG.A06 || this.A04 != c101824pG.A04 || !C24750yX.areEqual(this.A0B, c101824pG.A0B) || this.A02 != c101824pG.A02 || this.A0F != c101824pG.A0F || this.A03 != c101824pG.A03 || this.A07 != c101824pG.A07 || this.A08 != c101824pG.A08 || this.A0A != c101824pG.A0A || this.A0K != c101824pG.A0K || this.A0G != c101824pG.A0G || this.A01 != c101824pG.A01 || this.A0L != c101824pG.A0L || this.A09 != c101824pG.A09 || this.A00 != c101824pG.A00 || this.A0M != c101824pG.A0M || !C24750yX.areEqual(this.A0I, c101824pG.A0I)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.A0N.hashCode() * 31) + this.A0E.hashCode()) * 31) + this.A0J.hashCode()) * 31) + this.A0H.hashCode()) * 31) + this.A0C.hashCode()) * 31) + this.A0D.hashCode()) * 31;
        long j = this.A05;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.A06;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.A04;
        int iHashCode2 = (((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.A0B.hashCode()) * 31) + this.A02) * 31;
        int iIntValue = this.A0F.intValue();
        int iHashCode3 = (iHashCode2 + (1 != iIntValue ? "EXPONENTIAL" : "LINEAR").hashCode() + iIntValue) * 31;
        long j4 = this.A03;
        int i3 = (iHashCode3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.A07;
        int i4 = (i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.A08;
        int i5 = (i4 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.A0A;
        int iA02 = (((i5 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + AbstractC56782gY.A02(this.A0K)) * 31;
        int iIntValue2 = this.A0G.intValue();
        int iHashCode4 = (((((iA02 + (1 != iIntValue2 ? "RUN_AS_NON_EXPEDITED_WORK_REQUEST" : "DROP_WORK_REQUEST").hashCode() + iIntValue2) * 31) + this.A01) * 31) + this.A0L) * 31;
        long j8 = this.A09;
        int i6 = (((((iHashCode4 + ((int) (j8 ^ (j8 >>> 32)))) * 31) + this.A00) * 31) + this.A0M) * 31;
        String str = this.A0I;
        return i6 + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return AbstractC10760Rg.A0a("{WorkSpec: ", this.A0N, '}');
    }

    public C101824pG(C101884pM c101884pM, C101854pJ c101854pJ, C101854pJ c101854pJ2, EnumC101844pI enumC101844pI, Integer num, Integer num2, String str, String str2, String str3, String str4, int i, int i2, int i3, int i4, int i5, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, boolean z) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(str2, 3);
        C24750yX.A0G(str3, 4);
        this.A0N = str;
        this.A0E = enumC101844pI;
        this.A0J = str2;
        this.A0H = str3;
        this.A0C = c101854pJ;
        this.A0D = c101854pJ2;
        this.A05 = j;
        this.A06 = j2;
        this.A04 = j3;
        this.A0B = c101884pM;
        this.A02 = i;
        this.A0F = num;
        this.A03 = j4;
        this.A07 = j5;
        this.A08 = j6;
        this.A0A = j7;
        this.A0K = z;
        this.A0G = num2;
        this.A01 = i2;
        this.A0L = i3;
        this.A09 = j8;
        this.A00 = i4;
        this.A0M = i5;
        this.A0I = str4;
    }
}
