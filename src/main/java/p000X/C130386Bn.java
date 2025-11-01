package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.6Bn */
/* loaded from: classes4.dex */
public final class C130386Bn implements InterfaceC22285Aj5 {
    public static volatile Capabilities A0H;
    public static volatile HeterogeneousMap A0I;
    public static volatile C130466Ca A0J;
    public static volatile InterfaceC22186AhF A0K;
    public static volatile C130586Cm A0L;
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final Capabilities A04;
    public final HeterogeneousMap A05;
    public final C130466Ca A06;
    public final InterfaceC22186AhF A07;
    public final C130586Cm A08;
    public final C5W0 A09;
    public final ImmutableList A0A;
    public final ImmutableList A0B;
    public final ImmutableList A0C;
    public final String A0D;
    public final Throwable A0E;
    public final Set A0F;
    public final boolean A0G;

    public C130386Bn(C130356Bk c130356Bk) {
        this.A04 = c130356Bk.A04;
        this.A01 = c130356Bk.A01;
        this.A0D = c130356Bk.A0D;
        this.A0E = c130356Bk.A0E;
        this.A0G = c130356Bk.A0G;
        this.A02 = c130356Bk.A02;
        this.A03 = c130356Bk.A03;
        this.A07 = c130356Bk.A07;
        this.A00 = c130356Bk.A00;
        this.A06 = c130356Bk.A06;
        ImmutableList immutableList = c130356Bk.A0A;
        String str = "messages";
        if (immutableList != null) {
            this.A0A = immutableList;
            this.A05 = c130356Bk.A05;
            immutableList = c130356Bk.A0B;
            str = "nonParticipantSenderList";
            if (immutableList != null) {
                this.A0B = immutableList;
                immutableList = c130356Bk.A0C;
                str = "participants";
                if (immutableList != null) {
                    this.A0C = immutableList;
                    this.A08 = c130356Bk.A08;
                    this.A09 = c130356Bk.A09;
                    this.A0F = Collections.unmodifiableSet(c130356Bk.A0F);
                    return;
                }
            }
        }
        C2N6.A07(immutableList, str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC22285Aj5
    public Capabilities Ae2() {
        if (this.A0F.contains("capabilities")) {
            return this.A04;
        }
        if (A0H == null) {
            synchronized (this) {
                if (A0H == null) {
                    A0H = Capabilities.A02;
                }
            }
        }
        return A0H;
    }

    @Override // p000X.InterfaceC22285Aj5
    public InterfaceC22186AhF Awd() {
        if (this.A0F.contains("loadMoreData")) {
            return this.A07;
        }
        if (A0K == null) {
            synchronized (this) {
                if (A0K == null) {
                    A0K = C81L.A00;
                }
            }
        }
        return A0K;
    }

    @Override // p000X.InterfaceC22285Aj5
    public C130466Ca AyK() {
        if (this.A0F.contains("mediaBlurStatuses")) {
            return this.A06;
        }
        if (A0J == null) {
            synchronized (this) {
                if (A0J == null) {
                    A0J = C130466Ca.A01;
                }
            }
        }
        return A0J;
    }

    @Override // p000X.InterfaceC22285Aj5
    public HeterogeneousMap B06() {
        if (this.A0F.contains("metadata")) {
            return this.A05;
        }
        if (A0I == null) {
            synchronized (this) {
                if (A0I == null) {
                    Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                    A0I = C35811gf.A02();
                }
            }
        }
        return A0I;
    }

    @Override // p000X.InterfaceC22285Aj5
    public C130586Cm BJ4() {
        if (this.A0F.contains("threadReadState")) {
            return this.A08;
        }
        if (A0L == null) {
            synchronized (this) {
                if (A0L == null) {
                    A0L = AbstractC130576Cl.A00;
                }
            }
        }
        return A0L;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C130386Bn) {
                C130386Bn c130386Bn = (C130386Bn) obj;
                if (!C24750yX.areEqual(Ae2(), c130386Bn.Ae2()) || this.A01 != c130386Bn.A01 || !C24750yX.areEqual(this.A0D, c130386Bn.A0D) || !C24750yX.areEqual(this.A0E, c130386Bn.A0E) || this.A0G != c130386Bn.A0G || this.A02 != c130386Bn.A02 || this.A03 != c130386Bn.A03 || !C24750yX.areEqual(Awd(), c130386Bn.Awd()) || this.A00 != c130386Bn.A00 || !C24750yX.areEqual(AyK(), c130386Bn.AyK()) || !C24750yX.areEqual(this.A0A, c130386Bn.A0A) || !C24750yX.areEqual(B06(), c130386Bn.B06()) || !C24750yX.areEqual(this.A0B, c130386Bn.A0B) || !C24750yX.areEqual(this.A0C, c130386Bn.A0C) || !C24750yX.areEqual(BJ4(), c130386Bn.BJ4()) || !C24750yX.areEqual(this.A09, c130386Bn.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A09, C2N6.A04(BJ4(), C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(B06(), C2N6.A04(this.A0A, C2N6.A04(AyK(), (C2N6.A04(Awd(), C2N6.A01(C2N6.A01(C2N6.A02(C2N6.A04(this.A0E, C2N6.A04(this.A0D, C2N6.A01(C2N6.A03(Ae2()), this.A01))), this.A0G), this.A02), this.A03)) * 31) + this.A00)))))));
    }
}
