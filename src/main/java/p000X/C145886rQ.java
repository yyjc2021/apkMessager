package p000X;

import com.facebook.user.profilepic.PicSquare;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.6rQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145886rQ implements C4Lg {
    public static volatile EnumC51172Oe A08;
    public static volatile Integer A09;
    public final int A00;
    public final InterfaceC76023eN A01;
    public final EnumC51172Oe A02;
    public final ImmutableList A03;
    public final ImmutableList A04;
    public final String A05;
    public final Set A06;
    public final boolean A07;

    public C145886rQ(InterfaceC76023eN interfaceC76023eN, EnumC51172Oe enumC51172Oe, ImmutableList immutableList, ImmutableList immutableList2, String str, Set set, int i, boolean z) {
        this.A05 = str;
        this.A03 = immutableList;
        this.A07 = z;
        this.A00 = i;
        this.A01 = interfaceC76023eN;
        this.A02 = enumC51172Oe;
        this.A04 = immutableList2;
        this.A06 = Collections.unmodifiableSet(set);
    }

    @Override // p000X.C4Lg
    public String AkC() {
        return this.A05;
    }

    @Override // p000X.C4Lg
    public ImmutableList AkD() {
        return this.A03;
    }

    @Override // p000X.C4Lg
    public int B2h() {
        return this.A00;
    }

    @Override // p000X.C4Lg
    public PicSquare B5X() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4Lg
    public InterfaceC76023eN B7i() {
        return this.A01;
    }

    @Override // p000X.C4Lg
    public EnumC51172Oe BJY() {
        if (this.A06.contains("tileBadge")) {
            return this.A02;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = EnumC51172Oe.A0T;
                }
            }
        }
        return A08;
    }

    @Override // p000X.C4Lg
    public Integer BJa() {
        if (this.A06.contains("tileRing")) {
            return null;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = C0RG.A00;
                }
            }
        }
        return A09;
    }

    @Override // p000X.C4Lg
    public int BJu() {
        return 0;
    }

    @Override // p000X.C4Lg
    public ImmutableList BMX() {
        return this.A04;
    }

    @Override // p000X.C4Lg
    public boolean Bbr() {
        return this.A07;
    }

    @Override // p000X.C4Lg
    public boolean D9G() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C145886rQ) {
                C145886rQ c145886rQ = (C145886rQ) obj;
                if (!C24750yX.areEqual(this.A05, c145886rQ.A05) || !C24750yX.areEqual(this.A03, c145886rQ.A03) || this.A07 != c145886rQ.A07 || this.A00 != c145886rQ.A00 || !C24750yX.areEqual(this.A01, c145886rQ.A01) || BJY() != c145886rQ.BJY() || BJa() != c145886rQ.BJa() || !C24750yX.areEqual(this.A04, c145886rQ.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (C2N6.A04(this.A01, ((C2N6.A02(C2N6.A04(this.A03, C2N6.A03(this.A05)), this.A07) * 31) + this.A00) * 31) * 31) + 1237;
        EnumC51172Oe enumC51172OeBJY = BJY();
        int iOrdinal = (iA04 * 31) + (enumC51172OeBJY == null ? -1 : enumC51172OeBJY.ordinal());
        Integer numBJa = BJa();
        return C2N6.A04(this.A04, ((iOrdinal * 31) + (numBJa != null ? numBJa.intValue() : -1)) * 31);
    }
}
